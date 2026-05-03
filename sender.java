import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public class sender {
    private static final String ALGO = "HmacSHA256";

    public static String generateHmac(String message, String key) throws Exception {
        Mac mac = Mac.getInstance(ALGO);
        SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), ALGO);
        mac.init(keySpec);

        byte[] hash = mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
        return bytesToHex(hash);
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        String key = "sharedsecret";
        String message = "Hello from sender";

        String hmac = generateHmac(message, key);

        System.out.println("SENT MESSAGE: " + message);
        System.out.println("SENT HMAC: " + hmac);
    }
}