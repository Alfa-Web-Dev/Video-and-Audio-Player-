package com.bytedance.sdk.openadsdk.bb.sh;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.muxer.WebmConstants;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.component.nf;
import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.core.nih;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> nf;
    public static HashSet<String> qam;

    static {
        qam = new AnonymousClass1();
    }

    private static void lej(String r3) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r4 = nf;
        if (r4 == null) goto L11;
        ConcurrentHashMap<String, Map<String, Object>> r5 = r4.get();
        if (r5 == null) goto L13;
        Map<String, Object> r6 = r5.get(nf(r3));
        if (r6 == null) goto L12;
        r6.clear();
        return;
    L12:
        return;
    L13:
        return;
    }

    private static String nf(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "tt_sp";
    L6:
        return r3;
    }

    private static String qam(Context r3, String r4, String r5) {
        if (qam.contains(r5) == false) goto L6;
        r4 = "pag_sp_bad_par";
    L6:
        if (jgs.qam(r3) == false) goto L9;
        return r4;
    L9:
        return r4 + "_" + jgs.lej(r3);
    }

    public static String nf(String r3, String r4, String r5) {
        if (qam() == false) goto L6;
        return r5;
    L6:
        return qam(xp.qam(), nf(r3), r4, r5);
    }

    private static void nf(Context r3, String r4, String r5) {
        String r6 = qam(r3, r4, r5);     // Catch: Throwable -> L21
        if (nih.no(r6) == false) goto L6;
        nf.qam(r3, r6).nf().qam(r5).apply();     // Catch: Throwable -> L21
        return;
    L6:
        SharedPreferences r7 = qam(r3, r6);     // Catch: Throwable -> L21
        if (r7 == null) goto L25;
        SharedPreferences.Editor r8 = r7.edit();     // Catch: Throwable -> L21
        r8.remove(r5);     // Catch: Throwable -> L21
        r8.apply();     // Catch: Throwable -> L21
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r9 = nf;     // Catch: Throwable -> L21
        if (r9 == null) goto L26;
        ConcurrentHashMap<String, Map<String, Object>> r10 = r9.get();     // Catch: Throwable -> L21
        if (r10 == null) goto L27;
        Map<String, Object> r11 = r10.get(nf(r6));     // Catch: Throwable -> L21
        if (r11 != null) goto L17;
        return;
    L17:
        if (r11.size() == 0) goto L29;
        r11.remove(r5);     // Catch: Throwable -> L21
        return;
    L29:
        return;
    L27:
        return;
    L26:
        return;
    L25:
        return;
    L21:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "SesgmhW5", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED);
    }

    private static boolean qam() {
        if (xp.qam() != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void qam(String r3, String r4, Boolean r5) {
        if (qam() == false) goto L5;
        return;
    L5:
        qam(nf(r3), r4, r5);
    }

    public static void qam(String r3, String r4, Long r5) {
        if (qam() == false) goto L5;
        return;
    L5:
        qam(nf(r3), r4, r5);
    }

    public static void qam(String r3, String r4, String r5) {
        if (qam() == false) goto L5;
        return;
    L5:
        qam(nf(r3), r4, r5);
    }

    public static void qam(String r3, String r4, Integer r5) {
        if (qam() == false) goto L5;
        return;
    L5:
        qam(nf(r3), r4, r5);
    }

    public static int qam(String r3, String r4, int r5) {
        if (qam() == false) goto L6;
        return r5;
    L6:
        return qam(xp.qam(), nf(r3), r4, r5);
    }

    private static int qam(Context r3, String r4, String r5, int r6) {
        String r7 = qam(r3, r4, r5);
        if (nih.no(r7) == true) goto L5;
        SharedPreferences r8 = qam(r3, r7);
        if (r8 != null) goto L14;
        return r6;
    L14:
        return r8.getInt(r5, r6);
    L11:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "XOs5vA2o", 146);
        return r6;
    L5:
        return nf.qam(r3, r7).qam(r5, r6);
    }

    private static void nf(Context r3, String r4) {
        String r5 = qam(xp.qam(), r4, "");
        if (nih.no(r5) == false) goto L6;
        nf.qam(r3, r5).nf().qam().apply();
        lej(r5);
        return;
    L6:
        SharedPreferences r6 = qam(r3, r5);
        if (r6 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r7 = r6.edit();
        r7.clear();
        r7.apply();
        lej(r5);
    }

    public static boolean qam(String r3, String r4, boolean r5) {
        if (qam() == false) goto L6;
        return r5;
    L6:
        return qam(xp.qam(), nf(r3), r4, r5);
    }

    private static boolean qam(Context r3, String r4, String r5, boolean r6) {
        String r7 = qam(r3, r4, r5);
        if (nih.no(r7) == true) goto L5;
        SharedPreferences r8 = qam(r3, r7);
        if (r8 != null) goto L14;
        return r6;
    L14:
        return r8.getBoolean(r5, r6);
    L11:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "XOs5twyzZcKBRA==", 168);
        return r6;
    L5:
        return nf.qam(r3, r7).qam(r5, r6);
    }

    private static Object nf(String r3, String r4) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r5 = nf;
        if (r5 == null) goto L10;
        ConcurrentHashMap<String, Map<String, Object>> r6 = r5.get();
        if (r6 == null) goto L12;
        Map<String, Object> r7 = r6.get(nf(r3));
        if (r7 != null) goto L9;
        return null;
    L9:
        return r7.get(r4);
    L12:
        return null;
    L10:
        return null;
    }

    public static long qam(String r3, String r4, long r5) {
        if (qam() == false) goto L6;
        return r5;
    L6:
        return qam(xp.qam(), nf(r3), r4, r5);
    }

    private static void nf(String r3, String r4, Object r5) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r6 = nf;
        if (r6 != null) goto L5;
    L6:
        nf = new SoftReference(new ConcurrentHashMap());
    L7:
        String r7 = nf(r3);
        ConcurrentHashMap<String, Map<String, Object>> r8 = nf.get();
        if (r8 != null) goto L10;
        return;
    L10:
        Map<String, Object> r9 = r8.get(r7);
        if (r9 != null) goto L13;
        r9 = new HashMap();
        r8.put(r7, r9);
    L13:
        r9.put(r4, r5);
        return;
    L5:
        if (r6.get() != null) goto L7;
        goto L6
    }

    private static long qam(Context r3, String r4, String r5, long r6) {
        String r7 = qam(r3, r4, r5);
        if (nih.no(r7) == true) goto L5;
        SharedPreferences r8 = qam(r3, r7);
        if (r8 != null) goto L14;
        return r6;
    L14:
        return r8.getLong(r5, r6);
    L11:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "XOs5uQyybg==", 191);
        return r6;
    L5:
        return nf.qam(r3, r7).qam(r5, r6);
    }

    private static String qam(Context r3, String r4, String r5, String r6) {
        String r7 = qam(r3, r4, r5);
        if (nih.no(r7) == true) goto L5;
        SharedPreferences r8 = qam(r3, r7);
        if (r8 != null) goto L14;
        return r6;
    L14:
        return r8.getString(r5, r6);
    L11:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "XOs5pheuYMmH", Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE);
        return r6;
    L5:
        return nf.qam(r3, r7).qam(r5, r6);
    }

    public static void qam(String r3, String r4) {
        if (qam() == false) goto L10;
        return;
    L10:
        nf(xp.qam(), nf(r3), r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "SesgmhW5", WebmConstants.MkvEbmlElement.TIMESTAMP);
    }

    public static void qam(String r4) {
        if (qam() == false) goto L10;
        return;
    L10:
        nf(xp.qam(), nf(r4));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "WOIolBE=", 274);
    }

    private static <T> void qam(String r3, String r4, T r5) {
        String r6 = qam(xp.qam(), r3, r4);
        if (nih.no(r6) == true) goto L5;
        SharedPreferences r7 = qam(xp.qam(), nf(r6));
        if (r7 != null) goto L13;
        return;
    L13:
        if (r5.equals(nf(r6, r4)) == false) goto L15;
        return;
    L15:
        SharedPreferences.Editor r8 = r7.edit();
        qam(r8, r4, r5);
        r8.apply();
        nf(r6, r4, r5);
        return;
    L5:
        if (r5.equals(nf(r6, r4)) == true) goto L17;
        nf.lej r9 = nf.qam(xp.qam(), nf(r6)).nf();
        qam(r9, r4, r5);
        r9.apply();
        nf(r6, r4, r5);
        return;
    }

    @Nullable
    public static SharedPreferences qam(Context r4, String r5) {
        if (r4 != null) goto L10;
        return null;
    L10:
        return r4.getSharedPreferences(nf(r5), 0);
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "XOs5pjM=", 373);
        vpf.lej("TTAD.TTSaveHelper", new Object[]{"getSharedPreferences error ", th.getMessage()});
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void qam(nf.lej r3, String r4, T r5) {
        if ((r5 instanceof Integer) == false) goto L6;
        r3.qam(r4, ((Integer) r5).intValue());
    L6:
        if ((r5 instanceof Long) == false) goto L9;
        r3.qam(r4, ((Long) r5).longValue());
    L9:
        if ((r5 instanceof Float) == false) goto L12;
        r3.qam(r4, ((Float) r5).floatValue());
    L12:
        if ((r5 instanceof Boolean) == false) goto L15;
        r3.qam(r4, ((Boolean) r5).booleanValue());
    L15:
        if ((r5 instanceof String) == false) goto L18;
        r3.qam(r4, (String) r5);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void qam(SharedPreferences.Editor r3, String r4, T r5) {
        if ((r5 instanceof Integer) == false) goto L6;
        r3.putInt(r4, ((Integer) r5).intValue());
    L6:
        if ((r5 instanceof Long) == false) goto L9;
        r3.putLong(r4, ((Long) r5).longValue());
    L9:
        if ((r5 instanceof Float) == false) goto L12;
        r3.putFloat(r4, ((Float) r5).floatValue());
    L12:
        if ((r5 instanceof Boolean) == false) goto L15;
        r3.putBoolean(r4, ((Boolean) r5).booleanValue());
    L15:
        if ((r5 instanceof String) == false) goto L18;
        r3.putString(r4, (String) r5);
        return;
    }
}
