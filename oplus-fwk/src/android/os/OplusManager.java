package android.os;

import android.os.Build;
import android.os.SystemProperties;
import android.text.TextUtils;
import java.util.Map;

public final class OplusManager {

    // Keep a few common tags just in case the app references them directly
    public static final String TAG = "OplusManager";
    public static final String ANDROID_TAG = "ANDROID";

    public static String getBuildVersion() {
        String ver = "CPH2649_11.A.01_001_202603061606";
        if (ver == null || ver.isEmpty()) {
            return "null";
        }
        return ver;
    }

    public static String getVersionFOrAndroid() {
        if (TextUtils.isEmpty(Build.VERSION.RELEASE)) {
            return "null";
        }
        return Build.VERSION.RELEASE;
    }

    public static String getOplusRomVersion() {
        // Simplified for a custom ROM to avoid confidential prop checks
        return "V16.0.0";
    }

    // --- SAFE STUBS (Neutralized to prevent native crashes on custom ROMs) ---

    public static void onStamp(String eventId, Map<String, String> logMap) {
        // Do nothing. Fails silently so the app doesn't crash trying to reach 'stamp_service'
    }

    public static void sendQualityDCSEvent(String eventId, Map<String, String> extraMap) {
        // Do nothing.
    }

    public static int readCriticalData(int type) {
        return 0; // Safe default
    }

    public static String readCriticalData(int id, int size) {
        return null; // Safe default
    }

    public static int writeCriticalData(int id, String content) {
        return 0; // Return success/neutral
    }

    public static int writeLogToPartition(int type, String logstring, String tagString, String issue, String desc) {
        return 1; // Pretend it succeeded
    }

    public static boolean init() {
        return false; // Tell the app the background service isn't available
    }
}
