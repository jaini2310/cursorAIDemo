package com.example.demo.config;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;

import org.jasypt.util.binary.AES256BinaryEncryptor;

import javax.crypto.KeyGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.Base64;
import java.util.Set;

public class PasswordEncryptionUtil {

    public static String encryptPassword(String password, final
    String secretKey) {
       /* StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(secretKey);*/

        AES256BinaryEncryptor encryptor = getAESInstance(secretKey);
        byte[] encryptedBytes = encryptor.encrypt(password.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decryptPassword(String encryptedPassword,
                                         final String secretKey) {
        AES256BinaryEncryptor encryptor = getAESInstance(secretKey);
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedPassword);
        byte[] decryptedBytes = encryptor.decrypt(encryptedBytes);
        return new String(decryptedBytes);
    }

    private static AES256BinaryEncryptor getAESInstance(final String secretKey) {
        AES256BinaryEncryptor encryptor = new AES256BinaryEncryptor();
        String base64Key = Base64.getEncoder().encodeToString(secretKey.getBytes());
        encryptor.setPassword(base64Key);
        return encryptor;
    }


    public static void main(String[] args) throws NoSuchAlgorithmException {
        //generate the password or secret Key if we don't have
        String password = "";
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        password = Base64.getEncoder().encodeToString(keyGen.generateKey().getEncoded());
        System.out.println("Your Secret Key: " + password);

        //encode the secret key if we have
        String secret = "ABCDABCDABCD";
        String plainText = "Hello123";
        String encodeSecret = Base64.getEncoder().encodeToString(keyGen.generateKey().getEncoded());
        System.out.println("Your Secret Key: " + encodeSecret);

        Set<String> algorithms = Security.getAlgorithms("Cipher");
        System.out.println("Available Encryption Algorithms");
        for(String algo : algorithms) {
            System.out.println(algo);
        }

        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        //encryptor.setAlgorithm("PBEWITHHMACSHA512ANDAES_256");
        encryptor.setPassword("ABCDABCDABCDABCD123");
        String encryptedValue = encryptor.encrypt(plainText);
        System.out.println(encryptedValue);

        /*SimplePBEConfig simplePBEConfig = new SimplePBEConfig();
        simplePBEConfig.setPassword(secret);
        simplePBEConfig.setAlgorithm("PBEWithHMACSHA512AndAES_256");
        simplePBEConfig.setSaltGenerator(new RandomSaltGenerator());
        encryptor.setConfig(simplePBEConfig);*/





    }
}









