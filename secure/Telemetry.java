import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.*;
public class Telemetry {                    // Fix 6: HMAC-SHA256 + replay protection
  static final Set<String> seen = new HashSet<>();
  public static String sign(byte[] key, String ts, String body) throws Exception {
    Mac m = Mac.getInstance("HmacSHA256");
    m.init(new SecretKeySpec(key, "HmacSHA256"));
    return HexFormat.of().formatHex(m.doFinal((ts + "." + body).getBytes("UTF-8")));
  }
  public static synchronized int handle(byte[] key, String body, String sig, String ts) throws Exception {
    if (body == null || sig == null || ts == null || body.length() > 4096) return 401;
    long t;
    try { t = Long.parseLong(ts); } catch (NumberFormatException e) { return 401; }
    if (Math.abs(System.currentTimeMillis() / 1000 - t) > 60) return 401;
    if (!MessageDigest.isEqual(sign(key, ts, body).getBytes(), sig.getBytes())) return 401;
    return seen.add(sig) ? 200 : 409;       // 409 = replayed message
  }
}
