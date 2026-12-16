package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public class PglCryptUtils {
    public static final int BASE64_FAILED = 504;
    public static final int COMPRESS_FAILED = 503;
    public static final int CRYPT_OK = 0;
    public static final int CYPHER_VERSION = 4;
    public static final int DECRYPT_FAILED = 506;
    public static final int ENCRYPT_FAILED = 505;
    public static final int INPUT_INVALID = 502;
    public static final String KEY_CYPHER = "cypher";
    public static final String KEY_MESSAGE = "message";
    public static final int LOAD_SO_FAILED = 501;
    public static final int UNKNOWN_ERR = 507;
    private static volatile boolean nf = true;
    private static volatile PglCryptUtils qam;

    static {
    }

    private PglCryptUtils() {
    }

    public static native byte[] bc(int r3, byte[] r4);

    public static PglCryptUtils getInstance() {
        if (qam != null) goto L20;
        monitor-enter(PglCryptUtils.class);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (qam == null) goto L21;
    L15:
        monitor-exit(PglCryptUtils.class);     // Catch: Throwable -> L13
        goto L20
    L21:
        System.loadLibrary("pglarmor");     // Catch: Throwable -> L10
    L12:
        qam = new PglCryptUtils();     // Catch: Throwable -> L13
        goto L15
    L10:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "XOs5vA2vfcaOSdI=", 41);     // Catch: Throwable -> L13
        nf = false;     // Catch: Throwable -> L13
    L20:
        return qam;
    }

    private static byte[] qam(String r9) {
        GZIPOutputStream r4 = null;
        if (r9 != null) goto L5;
    L43:
        return null;
    L5:
        if (r9.length() == 0) goto L43;
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: Throwable -> L23 Exception -> L25
        GZIPOutputStream r7 = new GZIPOutputStream(r6);     // Catch: Throwable -> L19 Exception -> L21
        r7.write(r9.getBytes("utf-8"));     // Catch: Throwable -> L15 Exception -> L17
        r7.close();     // Catch: Exception -> L13
        byte[] r5 = r6.toByteArray();     // Catch: Exception -> L13
        r6.close();     // Catch: Exception -> L13
        return r5;
    L17:
        e = e;
    L28:
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "WOEghRG5etTSbc1UnA==", 228);     // Catch: Throwable -> L15
        Log.e("ARMOR", e.toString());     // Catch: Throwable -> L15
        if (r7 == null) goto L31;
        r7.close();     // Catch: Exception -> L13
    L31:
        if (r6 == null) goto L54;
        byte[] r8 = r6.toByteArray();     // Catch: Exception -> L13
        r6.close();     // Catch: Exception -> L13
        return r8;
    L54:
        return null;
    L15:
        th = th;
        r4 = r7;
    L34:
        if (r4 != null) goto L44;
    L38:
        if (r6 == null) goto L42;
        r6.toByteArray();     // Catch: Exception -> L36
        r6.close();     // Catch: Exception -> L36
    L36:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "WOEghRG5etTSbc1UnA==", 239);
        Log.e("ARMOR", e.toString());
    L42:
        throw th;
    L44:
        r4.close();     // Catch: Exception -> L36
        goto L38
    L21:
        e = e;
        r7 = null;
    L19:
        th = th;
        goto L34
    L13:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "WOEghRG5etTSbc1UnA==", 239);
        Log.e("ARMOR", e.toString());
        return null;
    L25:
        e = e;
        r6 = null;
        r7 = null;
    L23:
        th = th;
        r6 = null;
        goto L34
    }

    public Pair<Integer, String> cypher4Decrypt(String r7) {
        if (nf == false) goto L5;
        if (r7 == null) goto L35;
        if (r7.length() == 0) goto L35;
        byte[] r8 = Base64.decode(r7, 0);
        if (r8 == null) goto L33;
        if (r8.length == 0) goto L33;
        byte[] r9 = bc(1011, r8);     // Catch: Throwable -> L18
    L20:
        if (r9 == null) goto L31;
        if (r9.length == 0) goto L31;
        String r10 = qam(r9);
        if (TextUtils.isEmpty(r10) == false) goto L29;
        return new Pair(503, null);
    L29:
        return new Pair(0, r10);
    L31:
        return new Pair(506, null);
    L18:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "WPc9nQauPeOFScVEnAU=", IjkMediaMeta.FF_PROFILE_H264_HIGH_444);
        Log.e("ARMOR", th.toString());
        r9 = null;
    L33:
        return new Pair(504, null);
    L35:
        return new Pair(502, null);
    L5:
        return new Pair(501, null);
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject r4) throws JSONException {
        Pair<Integer, String> r5 = cypher4EncryptWithNoWrapBase64(r4.toString());
        if (r5 != null) goto L7;
        return new Pair(507, null);
    L7:
        if (((Integer) r5.first).intValue() != 0) goto L15;
        JSONObject r3 = new JSONObject();
        String r6 = (String) r5.second;
        if (TextUtils.isEmpty(r6) == true) goto L11;
        r3.put(KEY_MESSAGE, r6);
        r3.put("cypher", 4);
        return new Pair(0, r3);
    L11:
        return new Pair(504, null);
    L15:
        return new Pair(r5.first, null);
    }

    public Pair<Integer, String> cypher4EncryptWithNoWrapBase64(String r3) {
        if (nf == true) goto L7;
        return new Pair(501, null);
    L7:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        byte[] r4 = qam(r3);
        if (r4 == null) goto L30;
        if (r4.length == 0) goto L30;
        Pair<Integer, byte[]> r5 = cypher4Encrypt(r4);
        if (r5 != null) goto L20;
        return new Pair(507, null);
    L20:
        if (((Integer) r5.first).intValue() != 0) goto L28;
        String r6 = Base64.encodeToString((byte[]) r5.second, 2);
        if (TextUtils.isEmpty(r6) == false) goto L26;
        return new Pair(504, null);
    L26:
        return new Pair(0, r6);
    L28:
        return new Pair(r5.first, null);
    L30:
        return new Pair(503, null);
    L9:
        return new Pair(502, null);
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] r6) {
        if (nf == false) goto L5;
        if (r6 == null) goto L24;
        if (r6.length == 0) goto L24;
        byte[] r7 = bc(1010, r6);     // Catch: Throwable -> L13
    L15:
        if (r7 == null) goto L22;
        if (r7.length == 0) goto L22;
        return new Pair(0, r7);
    L22:
        return new Pair(505, null);
    L13:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "WPc9nQauPeKOScVEnAU=", Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        Log.e("ARMOR", th.toString());
        r7 = null;
    L24:
        return new Pair(502, null);
    L5:
        return new Pair(501, null);
    }

    private static String qam(byte[] r12) {
        GZIPInputStream r4 = null;
        String r5 = null;
        r4 = null;
        r4 = null;
        if (r12 != null) goto L5;
    L53:
        return null;
    L5:
        if (r12.length == 0) goto L53;
        ByteArrayInputStream r6 = new ByteArrayInputStream(r12);     // Catch: Throwable -> L28 Exception -> L30
        ByteArrayOutputStream r13 = new ByteArrayOutputStream();     // Catch: Throwable -> L28 Exception -> L30
        GZIPInputStream r7 = new GZIPInputStream(r6);     // Catch: Throwable -> L24 Exception -> L26
        byte[] r8 = new byte[1024];     // Catch: Throwable -> L15 Exception -> L17
    L12:
        int r9 = r7.read(r8);     // Catch: Throwable -> L15 Exception -> L17
        if (r9 == (-1)) goto L19;
        r13.write(r8, 0, r9);     // Catch: Throwable -> L15 Exception -> L17
        goto L12
    L19:
        r5 = r13.toString("utf-8");     // Catch: Throwable -> L15 Exception -> L17
        r6.close();     // Catch: Throwable -> L15 Exception -> L17
        r7.close();     // Catch: Exception -> L22
        r13.close();     // Catch: Exception -> L22
        return r5;
    L22:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "X+sumg6se8KTWfFPgxyHMlL+", 278);
        Log.e("ARMOR", e.toString());
        return r5;
    L17:
        e = move-exception;
        String r10 = r5;
        r4 = r7;
        Exception r11 = e;
    L33:
        lej.qam(r11, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "X+sumg6se8KTWfFPgxyHMlL+", 268);     // Catch: Throwable -> L24
        Log.e("ARMOR", r11.toString());     // Catch: Throwable -> L24
        if (r4 != null) goto L59;
    L38:
        if (r13 == null) goto L43;
        r13.close();     // Catch: Exception -> L36
    L36:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "X+sumg6se8KTWfFPgxyHMlL+", 278);
        Log.e("ARMOR", e.toString());
    L43:
        return r10;
    L59:
        r4.close();     // Catch: Exception -> L36
    L15:
        Throwable th = th;
    L44:
        if (r7 != null) goto L61;
    L48:
        if (r13 == null) goto L52;
        r13.close();     // Catch: Exception -> L46
    L46:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5wWrCtJ9z2B", "a+khthGledO1Xt5Rnw==", "X+sumg6se8KTWfFPgxyHMlL+", 278);
        Log.e("ARMOR", e.toString());
    L52:
        throw th;
    L61:
        r7.close();     // Catch: Exception -> L46
    L26:
        e = move-exception;
        r11 = e;
        r10 = null;
    L24:
        th = move-exception;
        r7 = r4;
        th = th;
        goto L44
    L30:
        e = move-exception;
        r13 = null;
        r11 = e;
        r10 = null;
    L28:
        th = move-exception;
        r7 = null;
        th = th;
        r13 = null;
        goto L44
    }
}
