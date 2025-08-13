import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Scanner;


public class PasswordManager {
    private static final String FILE_NAME = "passwords.dat";
    private static final String KEY_FILE_NAME = "aeskey.dat";
    private static SecretKey secretKey;
    private String encryptedMasterPassword;
    private List<PasswordEntry> entries = new ArrayList<>();

    //StringBuilder
    public static void main(String[] args) {
        PasswordManager manager = new PasswordManager();
        loadOrGenerateKey();
        //add new update for commit

        if (manager.initialize()) {
           manager.run();
            System.out.println(2);  // manager.saveEntries();
        }
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nPassword Manager");
            System.out.println("1. Add Password");
            System.out.println("2. View Passwords");
            System.out.println("3. Remove Password");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    addPassword(scanner);
                    break;
                case 2:
                    // COMPLETE THIS PART: Implement viewPasswords method
                    break;
                case 3:
                    // COMPLETE THIS PART: Implement removePassword method
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");

        }
    }
    }

    private void addPassword(Scanner scanner) {
    }

    private boolean initialize() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No master password found. Setting up a new master password.");
            setMasterPassword();
        } else {
            this.loadEntries();
            if (!authenticate()) {
                return false;
            }
        }
        return true;
    }

    private boolean authenticate() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Master Password: ");
        String enteredPassword = scanner.nextLine();
        String encryptedEnteredPassword =encrypt(enteredPassword);// COMPLETE THIS PART: Encrypt the entered password
        return encryptedMasterPassword.equals(encryptedEnteredPassword);
    }

    private void loadEntries() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            this.encryptedMasterPassword = (String) ois.readObject();
            entries = (List<PasswordEntry>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No saved passwords found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading passwords: " + e.getMessage());
        }
    }

    private void setMasterPassword() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Set your Master Password: ");
        String masterPassword = scanner.nextLine();
        this.encryptedMasterPassword =encrypt(masterPassword); // COMPLETE THIS PART: Encrypt the master password
                saveEntries();
    }

    private void saveEntries() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(encryptedMasterPassword);
            oos.writeObject(entries);
        } catch (IOException e) {
            System.out.println("Error saving passwords: " + e.getMessage());
        }
    }

    private String encrypt(String data) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);

            byte[] encryptedBytes = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            throw new RuntimeException("Error encrypting data", e);
        }
    }
    private static void loadOrGenerateKey() {
        File keyFile = new File(KEY_FILE_NAME);
        if (keyFile.exists()) {
            try (FileInputStream fis = new FileInputStream(keyFile)) {
                byte[] keyBytes = fis.readAllBytes();
                secretKey = new SecretKeySpec(keyBytes, "AES");
            } catch (IOException e) {
                throw new RuntimeException("Error loading encryption key", e);
            }
        } else {
            try {
                KeyGenerator keyGen = KeyGenerator.getInstance("AES");
                keyGen.init(128);
                secretKey = keyGen.generateKey();
                try (FileOutputStream fos = new FileOutputStream(KEY_FILE_NAME)) {
                    fos.write(secretKey.getEncoded());
                }
            } catch (Exception e) {
                throw new RuntimeException("Error generating encryption key", e);
            }
        }
    }
} 