package org.exchange.thrift.authentication;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordManager {
    PasswordLoader passwordLoader ;

    public PasswordManager()
    {
        passwordLoader = PasswordLoader.getInstance();
    }


    public String hashPassword(String password){
        if(password==null || password.trim().isEmpty())return null;
        return BCrypt.hashpw(password + passwordLoader.getPASSWORD_KEY() ,BCrypt.gensalt(12));
    }
    public boolean comparePassword(String password , String hashedPassword){
        if(password == null)return false;
        return BCrypt.checkpw(password + passwordLoader.getPASSWORD_KEY() ,hashedPassword);
    }
    public boolean isAdmin(String username, String password) {
        String storedUsername = passwordLoader.getSavedUsername();
        String storedHash   = passwordLoader.getSavedPassword();

        if (!storedUsername.equals(username.trim())) {
            return false;
        }
        return comparePassword(password , storedHash);
    }


}
