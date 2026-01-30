package in.healthica.wrapr;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.net.ssl.*;

import org.apache.log4j.Logger;

import java.security.cert.X509Certificate;
import java.io.*;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import in.healthica.wrapr.*;

public class WrapR {
	static org.apache.log4j.Logger log				=	Logger.getLogger(WrapR.class);

    private static final Gson gson = new Gson();

    public static void disableSSLVerification() {

        try {
            /* Start of Fix */
            TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
                public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
                public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                public void checkServerTrusted(X509Certificate[] certs, String authType) { }

            } };

            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

            // Create all-trusting host name verifier
            HostnameVerifier allHostsValid = new HostnameVerifier() {
                public boolean verify(String hostname, SSLSession session) { return true; }
            };
            // Install the all-trusting host verifier
            HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
            /* End of the fix*/
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    // login into wrapr 
    public static JsonObject login(String baseURL, String clientId, String clientSecret, String facility, String perms) {
    	 disableSSLVerification();
        String key1 = AES.generateKey(); 
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("key1", key1);
        jsonObject.addProperty("timestamp", System.currentTimeMillis() / 1000);
        String data = gson.toJson(jsonObject);
        
        try {
            URI uri = new URI(baseURL + "v3/auth/login");
            HttpURLConnection conn = (HttpURLConnection) uri.toURL().openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json");

            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("hid", clientId);
            requestBody.addProperty("key1", AES.encrypt(data, clientSecret));
            requestBody.addProperty("perms", perms);
            requestBody.addProperty("hfr", facility);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = requestBody.toString().getBytes(StandardCharsets.UTF_8);
                os.write(input);
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine);
                    }

                    AuthDTO result = gson.fromJson(response.toString(), AuthDTO.class);
                    if (!result.isStatus()) return null;

                    String decryptedData = AES.decrypt(result.getKey2(), key1);
                    AuthDTO dec = gson.fromJson(decryptedData, AuthDTO.class);
                    
                    JsonObject dataJson = new JsonObject();
                    dataJson.addProperty("status", result.isStatus());
                    dataJson.addProperty("key1", key1);
                    dataJson.addProperty("key2", dec.getKey2());
                    dataJson.addProperty("token", dec.getToken());
                    dataJson.addProperty("expiry", dec.getExpiry());

                    return dataJson;
                }
            }
        } catch (Exception e) {
        
            e.printStackTrace();
        }
        return null;
    }
    
    // verify auth-challenge header
    public static boolean verifyAuth(String auth, String secret) {
        StringBuilder payload = new StringBuilder();
        StringBuilder signature = new StringBuilder();

        for (int i = 0; i < auth.length(); i++) {
            if (i % 2 == 0) {
                payload.append(auth.charAt(i));
            } else {
                signature.append(auth.charAt(i));
            }
        }

        String generatedSignature = hmacSHA256(payload.toString(), secret);
        return generatedSignature != null && generatedSignature.equals(signature.toString());
    }

    // encrypt using hmacSHA256
    private static String hmacSHA256(String data, String key) {
        try {
            SecretKey secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKey);
            byte[] hmacBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hmacBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}

