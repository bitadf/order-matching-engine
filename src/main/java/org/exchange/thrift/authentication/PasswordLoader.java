package org.exchange.thrift.authentication;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.github.cdimascio.dotenv.Dotenv;
import org.apache.kafka.common.protocol.types.Field;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PasswordLoader {

    private Dotenv dotenv = null;
    private String PASSWORD_KEY = null;

    private static PasswordLoader instance = null;
    private String savedUsername = null;
    private String savedPassword = null;

    public String getPASSWORD_KEY(){
        return PASSWORD_KEY;
    }
    public String getSavedUsername(){
        return savedUsername;
    }
    public String getSavedPassword(){
        return savedPassword;
    }

    public static PasswordLoader getInstance(){
        if(instance==null){
            instance = new PasswordLoader();
        }
        return instance;
    }

    public boolean loadPassword(){
        boolean result = false;
        dotenv = Dotenv.configure()
                .directory("./")
                .filename("secrets.env")
                .load();
        PASSWORD_KEY = dotenv.get("THRIFT_PASSWORD_KEY");
        if(PASSWORD_KEY==null || PASSWORD_KEY.trim().isEmpty()){
            throw new RuntimeException("Thrift password key is empty");
        }else result =true;
        return result ;
    }

    public void getSavedUserPass(){
        try{
            var inputStream = getClass().getClassLoader().getResourceAsStream("info.json");
            if(inputStream==null)throw new RuntimeException("info.json not found for thrift authentication");

            String jsonString = new String(inputStream.readAllBytes() , StandardCharsets.UTF_8);
            JsonObject root = JsonParser.parseString(jsonString).getAsJsonObject();

            JsonObject dataObj = root.getAsJsonObject("data");
            if (dataObj == null) {
                throw new RuntimeException("Missing 'data' object in info.json for thrift authentication");
            }
            savedUsername = dataObj.get("username").getAsString();
            savedPassword = dataObj.get("password").getAsString();

        } catch (IOException e) {
            throw new RuntimeException("Reading info.json failed for thrift authentication" + e.getMessage());
        }
    }
    public void passwordLoaderInit(){
        loadPassword();
        getSavedUserPass();
    }

}
