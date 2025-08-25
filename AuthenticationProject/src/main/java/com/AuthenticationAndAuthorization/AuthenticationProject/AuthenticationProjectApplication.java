package com.AuthenticationAndAuthorization.AuthenticationProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@SpringBootApplication
public class AuthenticationProjectApplication {

//	private static String generateSecretKey(){
//
//		try{
//			KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
//			keyGen.init(256);
//			SecretKey secretKey = keyGen.generateKey();
//			return Base64.getEncoder().encodeToString(secretKey.getEncoded());
//		}
//		catch (NoSuchAlgorithmException e)
//		{
//			throw new RuntimeException("Error while generating SecretKey");
//		}
//
//	}

	public static void main(String[] args) {
		SpringApplication.run(AuthenticationProjectApplication.class, args);
	}

}
