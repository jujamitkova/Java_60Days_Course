import java.io.Serializable;

public class PasswordEntry implements Serializable {
    private String accountName;
    private String userName;
    private String encryptedPass;

    public PasswordEntry(String accountName,String userName,String encryptedPass){
        this.accountName=accountName;
        this.userName=userName;
        this.encryptedPass=encryptedPass;
    }

    public String getAccountName(){
        return accountName;
    }
    public String getUserName(){
        return userName;
    }
    public String getEncryptedPass(){
        return encryptedPass;
    }
}
