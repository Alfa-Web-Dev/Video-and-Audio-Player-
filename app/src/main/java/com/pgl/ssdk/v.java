package com.pgl.ssdk;

import android.text.TextUtils;
import com.google.android.gms.cast.MediaTrack;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f58752a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f58753b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f58754c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f58755d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f58756e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f58757f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f58758g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f58759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f58760i;

    static {
    }

    @DungeonFlag
    private static e a(File r6) {
        RandomAccessFile r3 = new RandomAccessFile(r6, "r");     // Catch: Throwable -> L7 g.a -> L10
        q r4 = r.a(r3, 0, r3.length());     // Catch: Throwable -> L26 g.a -> L28
        List<e> r5 = l.a(r4, c.a(r4));     // Catch: Throwable -> L26 g.a -> L28
        r3.close();     // Catch: IOException -> L25
    L15:
        if (r5 != null) goto L17;
    L18:
        r5 = k.a(r6);
    L19:
        if (r5 != null) goto L21;
    L24:
        return null;
    L21:
        if (r5.isEmpty() == true) goto L24;
        return r5.get(0);
    L17:
        if (r5.isEmpty() == false) goto L19;
    L11:
        if (r3 != null) goto L29;
    L14:
        r5 = null;
    L29:
        r3.close();     // Catch: IOException -> L27
    L8:
        if (r3 == null) goto L14;
    L10:
        r3 = null;
    L7:
        r3 = null;
        goto L8
    }

    public static long b(File r9) {
        ZipFile r3 = null;
        ZipFile r4 = new ZipFile(r9);     // Catch: Throwable -> L20 IOException -> L29
        int r5 = 1;
        long r6 = 0;
    L5:
        if (r5 != 1) goto L9;
        String r7 = "classes.dex";
    L37:
        ZipEntry r8 = r4.getEntry(r7);     // Catch: Throwable -> L14 IOException -> L19
        if (r8 != null) goto L13;
        r4.close();     // Catch: IOException -> L27
    L17:
        return r6;
    L13:
        r6 = r6 + r8.getSize();
        r5 = r5 + 1;
        goto L5
    L19:
        r3 = r4;
    L14:
        th = th;
        r3 = r4;
    L21:
        if (r3 != null) goto L35;
    L23:
        throw th;
    L35:
        r3.close();     // Catch: IOException -> L28
        goto L23
    L9:
        r7 = String.format(Locale.getDefault(), "classes%d.dex", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L14 IOException -> L19
        goto L37
    L20:
        th = th;
    L24:
        if (r3 != null) goto L33;
    L26:
        return 0;
    L33:
        r3.close();     // Catch: IOException -> L30
        goto L26
    }

    public static String c() {
        if (TextUtils.isEmpty(f58756e) == false) goto L5;
    L10:
        d();
    L12:
        return b();
    L5:
        if (TextUtils.isEmpty(f58752a) == true) goto L10;
        if (TextUtils.isEmpty(f58757f) == true) goto L10;
        if (TextUtils.isEmpty(f58753b) == false) goto L12;
        goto L10
    }

    public static void d() {
        if (TextUtils.isEmpty(f58752a) == false) goto L5;
    L6:
        f();
    L7:
        String r3 = e();
        if (TextUtils.isEmpty(r3) == true) goto L28;
        File r4 = new File(r3);
        if (r4.exists() == true) goto L13;
        return;
    L13:
        if (r4.canRead() == false) goto L25;
        f58759h = r4.length();
        f58760i = b(r4);
        f58756e = c(r4);
        if (f58758g != (-1)) goto L17;
    L18:
        Object[] r5 = (Object[]) com.pgl.ssdk.ces.a.meta(158, z.a(), r3);
        Integer r6 = (Integer) r5[0];
        String r7 = (String) r5[1];
        if (r7 == null) goto L21;
        f58757f = r7;
    L21:
        if (r6 == null) goto L27;
        f58758g = r6.intValue();
        return;
    L27:
        return;
    L17:
        if (TextUtils.isEmpty(f58757f) == true) goto L18;
        return;
    L25:
        return;
    L28:
        return;
    L5:
        if (TextUtils.isEmpty(f58753b) == false) goto L7;
        goto L6
    }

    public static String e() {
        if (z.a() != null) goto L5;
        return null;
    L5:
        String r3 = z.a().getPackageCodePath();
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return null;
    L8:
        File r4 = new File(r3);
        if (r4.exists() == true) goto L11;
    L13:
        return null;
    L11:
        if (r4.canRead() == false) goto L13;
        return r3;
    }

    public static void f() {
        String r3 = e();
        if (TextUtils.isEmpty(r3) == true) goto L16;
        File r4 = new File(r3);
        if (r4.exists() == true) goto L8;
        return;
    L8:
        if (r4.canRead() == false) goto L15;
        e r5 = a(r4);
        if (r5 == null) goto L12;
        f58752a = a(r5.a());
        f58755d = r5.b();
    L12:
        f58753b = g();
        return;
    L15:
        return;
    }

    public static String g() {
        return a(z.a().getPackageManager().getPackageInfo(z.a().getPackageName(), 64).signatures[0].toByteArray());
    L4:
        return null;
    }

    public static boolean h() {
        if (TextUtils.isEmpty(f58752a) == false) goto L5;
    L6:
        f();
    L8:
        return a();
    L5:
        if (TextUtils.isEmpty(f58753b) == false) goto L8;
        goto L6
    }

    public static String a(byte[] r7) {
        byte[] r8 = MessageDigest.getInstance("SHA1").digest(r7);     // Catch: NoSuchAlgorithmException -> L8
        StringBuilder r3 = new StringBuilder();     // Catch: NoSuchAlgorithmException -> L8
        int r4 = r8.length;     // Catch: NoSuchAlgorithmException -> L8
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L6;
        r3.append(Integer.toHexString((r8[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());     // Catch: NoSuchAlgorithmException -> L8
        r3.append(":");     // Catch: NoSuchAlgorithmException -> L8
        r5 = r5 + 1;     // Catch: NoSuchAlgorithmException -> L8
        goto L4
    L6:
        return r3.substring(0, r3.length() - 1);
    L8:
        return null;
    }

    private static String b() {
        JSONObject r3 = new JSONObject();
    L41:
        return null;
    L4:
        if (TextUtils.isEmpty(f58752a) == true) goto L8;
        r3.put(MediaTrack.ROLE_SIGN, f58752a);     // Catch: JSONException -> L41
    L8:
        if (TextUtils.isEmpty(f58755d) == true) goto L12;
        r3.put("subject", f58755d);     // Catch: JSONException -> L41
    L12:
        if (TextUtils.isEmpty(f58756e) == true) goto L16;
        r3.put("md5", f58756e);     // Catch: JSONException -> L41
    L16:
        if (TextUtils.isEmpty(f58757f) == false) goto L18;
    L19:
        long r4 = f58759h;     // Catch: JSONException -> L41
        if (r4 != 0) goto L23;
    L24:
        long r5 = f58760i;     // Catch: JSONException -> L41
        if (r5 != 0) goto L28;
    L29:
        int r6 = f58758g;     // Catch: JSONException -> L41
        if (r6 == (-1)) goto L35;
        r3.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, r6);     // Catch: JSONException -> L41
    L35:
        if (TextUtils.isEmpty(f58753b) == true) goto L39;
        r3.put("signpm", f58753b);     // Catch: JSONException -> L41
    L39:
        r3.put("rebud", a());     // Catch: JSONException -> L41
        return r3.toString();
    L28:
        r3.put("dexSize", r5);     // Catch: JSONException -> L41
        goto L29
    L23:
        r3.put("apkSize", r4);     // Catch: JSONException -> L41
        goto L24
    L18:
        r3.put("path", f58757f);     // Catch: JSONException -> L41
        goto L19
    }

    public static String c(File r4) {
        RandomAccessFile r3 = null;
        RandomAccessFile r5 = new RandomAccessFile(r4, "r");     // Catch: Throwable -> L19 Throwable -> L29
        MessageDigest r6 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Throwable -> L8 Throwable -> L18
        byte[] r7 = new byte[1048576];     // Catch: Throwable -> L8 Throwable -> L18
    L5:
        int r8 = r5.read(r7);     // Catch: Throwable -> L8 Throwable -> L18
        if (r8 == (-1)) goto L10;
        r6.update(r7, 0, r8);     // Catch: Throwable -> L8 Throwable -> L18
        goto L5
    L10:
        String r9 = new BigInteger(1, r6.digest()).toString(16);     // Catch: Throwable -> L8 Throwable -> L18
    L11:
        if (r9.length() >= 32) goto L33;
        r9 = "0".concat(r9);     // Catch: Throwable -> L8 Throwable -> L18
        goto L11
    L33:
        r5.close();     // Catch: IOException -> L27
    L16:
        return r9;
    L18:
        r3 = r5;
    L8:
        th = th;
        r3 = r5;
    L20:
        if (r3 != null) goto L35;
    L22:
        throw th;
    L35:
        r3.close();     // Catch: IOException -> L28
        goto L22
    L19:
        th = th;
    L23:
        if (r3 == null) goto L42;
        r3.close();     // Catch: IOException -> L30
        return "";
    L43:
        return "";
    L42:
        return "";
    }

    private static boolean a() {
        Boolean r3 = f58754c;
        if (r3 == null) goto L7;
        return r3.booleanValue();
    L7:
        if (TextUtils.isEmpty(f58753b) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(f58752a) == true) goto L14;
        boolean r4 = !f58753b.equals(f58752a);
        f58754c = Boolean.valueOf(r4);
        return r4;
    L14:
        return false;
    }
}
