package com.example.demo.jwt;

import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String Secret_Key;

    public String generateToken(String email, String role) {
        long nowMillis = System.currentTimeMillis();
        long expMillis = nowMillis + (60 * 60 * 1000);
        String header = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
        String payload = "{\"email\":\"" + email + "\",\"role\":\"" + role + "\",\"exp\":" + expMillis + "}";
        String encodedHeader = base64encode(header);
        String encodedPayload = base64encode(payload);
        String signature = hmacSha256(encodedHeader + "." + encodedPayload, Secret_Key);
        return encodedHeader + "." + encodedPayload + "." + signature;
    }

    public boolean validateToken(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) return false;
            String headerPayload = parts[0] + "." + parts[1];
            String signature = parts[2];
            if (!hmacSha256(headerPayload, Secret_Key).equals(signature)) return false;
            String payloadJSON = new String(Base64.getDecoder().decode(parts[1]), StandardCharsets.UTF_8);
            long exp = Long.parseLong(payloadJSON.split("\"exp\":")[1].replace("}", ""));
            return exp > System.currentTimeMillis();
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
    }

    public String extractEmail(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) {
                return null;
            }
            String payloadJson = new String(Base64.getDecoder().decode(parts[1]), StandardCharsets.UTF_8);
            JSONObject jsonPayload = new JSONObject(payloadJson);
            return jsonPayload.getString("email");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public String extractRole(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) {
                return null;
            }
            String payloadJson = new String(Base64.getDecoder().decode(parts[1]), StandardCharsets.UTF_8);
            JSONObject jsonPayload = new JSONObject(payloadJson);
            return jsonPayload.getString("role");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private static String base64encode(String data) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(data.getBytes(StandardCharsets.UTF_8));
    }

    private String hmacSha256(String data, String secret) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("Error signing JWT", e);
        }
    }
}