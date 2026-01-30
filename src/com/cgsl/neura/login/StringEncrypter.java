package com.cgsl.neura.login;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

public class StringEncrypter {
	 static org.apache.log4j.Logger log				=	Logger.getLogger(StringEncrypter.class);
	//Logger log=Logger.getLogger(StringEncrypter.class);
    Cipher ecipher;
    Cipher dcipher;
    StringEncrypter(SecretKey key, String algorithm) {
        try {
            ecipher 				= 	Cipher.getInstance(algorithm);
            dcipher 				= 	Cipher.getInstance(algorithm);
            ecipher.init(Cipher.ENCRYPT_MODE, key);
            dcipher.init(Cipher.DECRYPT_MODE, key);
        } catch (NoSuchPaddingException e) {
            log.info("EXCEPTION: NoSuchPaddingException");
        } catch (NoSuchAlgorithmException e) {
        	 log.info("EXCEPTION: NoSuchAlgorithmException");
        } catch (InvalidKeyException e) {
        	 log.info("EXCEPTION: InvalidKeyException");
        }
    }    
   public StringEncrypter(String passPhrase) {
        byte[] salt = {
            (byte)0xA9, (byte)0x9B, (byte)0xC8, (byte)0x32,
            (byte)0x56, (byte)0x34, (byte)0xE3, (byte)0x03
        };
        int iterationCount 			= 	19;

        try {
            KeySpec keySpec 		= 	new PBEKeySpec(passPhrase.toCharArray(), salt, iterationCount);
            SecretKey key	 		= 	SecretKeyFactory.getInstance("PBEWithMD5AndDES").generateSecret(keySpec);
            ecipher 				= 	Cipher.getInstance(key.getAlgorithm());
            dcipher 				= 	Cipher.getInstance(key.getAlgorithm());
            AlgorithmParameterSpec paramSpec = new PBEParameterSpec(salt, iterationCount);
            ecipher.init(Cipher.ENCRYPT_MODE, key, paramSpec);
            dcipher.init(Cipher.DECRYPT_MODE, key, paramSpec);
        } catch (InvalidAlgorithmParameterException e) {
        	 log.info("EXCEPTION: InvalidAlgorithmParameterException");
        } catch (InvalidKeySpecException e) {
        	 log.info("EXCEPTION: InvalidKeySpecException");
        } catch (NoSuchPaddingException e) {
        	 log.info("EXCEPTION: NoSuchPaddingException");
        } catch (NoSuchAlgorithmException e) {
        	 log.info("EXCEPTION: NoSuchAlgorithmException");
        } catch (InvalidKeyException e) {
        	 log.info("EXCEPTION: InvalidKeyException");
        }
    }
	public String encrypt(String str) {
        try {
            byte[] utf8 			= 	str.getBytes("UTF8");
            byte[] enc 				=	ecipher.doFinal(utf8);
            return Base64.encodeBase64String(enc);
        } catch (BadPaddingException e) {
        } catch (IllegalBlockSizeException e) {
        } catch (UnsupportedEncodingException e) {
        }// catch (IOException e) {  }
        return null;
    }
    public String decrypt(String str) {
        try {
            byte[] dec 				= 	Base64.decodeBase64(str);
            byte[] utf8 			= 	dcipher.doFinal(dec);
            return new String(utf8, "UTF8");
        } catch (BadPaddingException e) {
        } catch (IllegalBlockSizeException e) {
        } catch (UnsupportedEncodingException e) {
        } //catch (IOException e) {  }
        return null;
    }
    public static void main(String[] args){
    	StringEncrypter encript=new StringEncrypter("My Pass Phrase");
    	System.out.println("String----"+encript.encrypt("31/12/2020"));
    	
    	System.out.println("Decrypt---df"+encript.decrypt("FBjMZosa2A4mhTn8maNp7g=="));
    	
    }
}