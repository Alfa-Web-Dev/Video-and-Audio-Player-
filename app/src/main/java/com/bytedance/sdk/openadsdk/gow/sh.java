package com.bytedance.sdk.openadsdk.gow;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.rmk;
import com.bytedance.sdk.openadsdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    private static volatile Pattern jdl;
    private static volatile Pattern lej;
    private static volatile Pattern nf;
    private static final String[] no = null;
    private static volatile String[] qam;
    private static final String[] qgq = null;
    private static volatile Pattern sh;
    private static volatile Pattern wc;

    static {
        no = new String[]{"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.bytedance.overseas.sdk", "com.bykv.vk", "com.pgl.ssdk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
        qgq = new String[]{"java.", "javax.", "android.", "androidx.", "com.android.", "dalvik.", "kotlin.", "kotlinx.", "sun.", "libcore.", "org."};
    }

    private static String jdl(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L15;
        return "";
    L15:
        int r4 = r3.indexOf(40);     // Catch: Throwable -> L14
        if (r4 <= 0) goto L9;
        r3 = r3.substring(0, r4);     // Catch: Throwable -> L14
    L9:
        int r5 = r3.lastIndexOf(46);     // Catch: Throwable -> L14
        if (r5 > 0) goto L12;
        return "";
    L12:
        return r3.substring(0, r5);
    L14:
        return "";
    }

    private static String lej(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L18;
        return "";
    L18:
        String r6 = r5.trim();     // Catch: Throwable -> L17
        if (r6.startsWith("at ") == true) goto L8;
        return "";
    L8:
        String r7 = r6.substring(3);     // Catch: Throwable -> L17
        int r3 = r7.indexOf(40);     // Catch: Throwable -> L17
        int r4 = r7.lastIndexOf(41);     // Catch: Throwable -> L17
        if (r3 <= 0) goto L20;
        if (r4 <= r3) goto L21;
        String r8 = r7.substring(0, r3);     // Catch: Throwable -> L17
        String r9 = r7.substring(r3 + 1, r4);     // Catch: Throwable -> L17
        int r10 = r9.indexOf(58);     // Catch: Throwable -> L17
        if (r10 < 0) goto L15;
        r9 = r9.substring(0, r10);     // Catch: Throwable -> L17
    L15:
        return r8 + "(" + r9 + ")";
    L21:
        return r7;
    L20:
        return r7;
    L17:
        return "";
    }

    public static String nf(String r3, int r4) {
    L8:
        return "getStackTrace error";
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "full stack empty";
    L6:
        return qam(r3, r4);
    }

    public static String qam(String r3, int r4) {
    L19:
        return "extractStackTrace error";
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "fullStack is empty";
    L6:
        String[] r5 = r3.split("\\r?\\n");     // Catch: Throwable -> L19
        if (r4 > 0) goto L11;
        r4 = 20;
    L11:
        if (r5.length <= r4) goto L13;
        String r6 = qam(r5, r4);     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r6) == true) goto L18;
        return r6;
    L18:
        return nf(r5, r4);
    L13:
        return r3.trim();
    }

    private static String sh(String r3) {
        return jdl(lej(r3));
    }

    private static boolean wc(String r3) {
        return nf(r3, qgq);
    }

    private static Pattern sh() {
        Pattern r3 = sh;     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        return r3;
    L5:
        Pattern r4 = Pattern.compile("\\b(?=[A-Za-z0-9_-]{8,}\\b)(?=[A-Za-z0-9_-]*\\d)(?=[A-Za-z0-9_-]*[A-Za-z])[A-Za-z0-9_-]+\\b");     // Catch: Throwable -> L7
        sh = r4;     // Catch: Throwable -> L7
        return r4;
    L7:
        return null;
    }

    private static Pattern wc() {
        Pattern r3 = wc;     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        return r3;
    L5:
        Pattern r4 = Pattern.compile("@[0-9a-fA-F]+");     // Catch: Throwable -> L7
        wc = r4;     // Catch: Throwable -> L7
        return r4;
    L7:
        return null;
    }

    private static void nf(boolean[] r3, int r4, int r5) {
        if (r3 != null) goto L14;
        return;
    L14:
        if (r3.length == 0) goto L18;
        if (r4 >= r5) goto L19;
    L7:
        if (r4 >= r5) goto L21;
        int r6 = qam(r3);     // Catch: Throwable -> L13
        if (r6 < 0) goto L22;
        r3[r6] = true;     // Catch: Throwable -> L13
        r4 = r4 + 1;
        goto L7
    L22:
        return;
    L21:
        return;
    L19:
        return;
    L18:
        return;
    }

    private static Pattern jdl() {
        Pattern r3 = jdl;     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        return r3;
    L5:
        Pattern r4 = Pattern.compile("\\b\\d+\\b");     // Catch: Throwable -> L7
        jdl = r4;     // Catch: Throwable -> L7
        return r4;
    L7:
        return null;
    }

    private static String nf(String[] r3, int r4) {
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L10
        int r6 = Math.min(r4, r3.length);     // Catch: Throwable -> L10
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L8;
        if (r5.length() <= 0) goto L7;
        r5.append('\n');     // Catch: Throwable -> L10
    L7:
        r5.append(r3[r7]);     // Catch: Throwable -> L10
        r7 = r7 + 1;     // Catch: Throwable -> L10
        goto L3
    L8:
        return r5.toString();
    L10:
        return "";
    }

    public static String qam(Throwable r3) {
        if (r3 != null) goto L12;
        return "";
    L12:
        String r4 = Log.getStackTraceString(r3);     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r4) == true) goto L8;
        return r4;
    L8:
        return r3.toString();
    L10:
        return "get full stack error";
    }

    private static Pattern lej() {
        Pattern r3 = lej;     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        return r3;
    L5:
        Pattern r4 = Pattern.compile("\\b[0-9a-fA-F]{8,}\\b");     // Catch: Throwable -> L7
        lej = r4;     // Catch: Throwable -> L7
        return r4;
    L7:
        return null;
    }

    private static String nf(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L23;
        return "";
    L23:
        String r4 = r3.trim();     // Catch: Throwable -> L22
        Pattern r5 = nf();     // Catch: Throwable -> L22
        if (r5 == null) goto L9;
        r4 = r5.matcher(r4).replaceAll("{id}");     // Catch: Throwable -> L22
    L9:
        Pattern r6 = lej();     // Catch: Throwable -> L22
        if (r6 == null) goto L12;
        r4 = r6.matcher(r4).replaceAll("{id}");     // Catch: Throwable -> L22
    L12:
        Pattern r7 = sh();     // Catch: Throwable -> L22
        if (r7 == null) goto L15;
        r4 = r7.matcher(r4).replaceAll("{id}");     // Catch: Throwable -> L22
    L15:
        Pattern r8 = wc();     // Catch: Throwable -> L22
        if (r8 == null) goto L18;
        r4 = r8.matcher(r4).replaceAll("@{id}");     // Catch: Throwable -> L22
    L18:
        Pattern r9 = jdl();     // Catch: Throwable -> L22
        if (r9 == null) goto L25;
        return r9.matcher(r4).replaceAll("{num}");
    L25:
        return r4;
    L22:
        return "";
    }

    public static String qam(Throwable r3, String r4) {
        if (r3 != null) goto L13;
    L11:
        return "";
    L13:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        String r5 = rmk.qam(r3.getClass().getSimpleName() + '\n' + nf(r3.getMessage()) + '\n' + qam(r4.split("\\r?\\n")));     // Catch: Throwable -> L12
        if (r5 != null) goto L10;
        return "";
    L10:
        return r5;
    }

    private static String qam(String[] r9, int r10) {
        if (r9 != null) goto L39;
    L38:
        return "";
    L39:
    L36:
        return null;
    L5:
        if (r9.length == 0) goto L38;
        if (r10 <= 0) goto L38;
        String[] r3 = qam();     // Catch: Throwable -> L36
        boolean[] r4 = new boolean[r9.length];     // Catch: Throwable -> L36
        ArrayList r5 = new ArrayList();     // Catch: Throwable -> L36
        boolean r6 = false;
        r5.add(0);     // Catch: Throwable -> L36
        int r7 = 1;
    L10:
        if (r7 >= r9.length) goto L18;
        String r8 = r9[r7];     // Catch: Throwable -> L36
        if (qam(r8) == false) goto L15;
        r5.add(Integer.valueOf(r7));     // Catch: Throwable -> L36
        int r11 = r7 + 1;     // Catch: Throwable -> L36
        qam(r4, r11, r11);     // Catch: Throwable -> L36
    L15:
        if (qam(r8, r3) == false) goto L17;
        r5.add(Integer.valueOf(r7));     // Catch: Throwable -> L36
        qam(r4, r7 - 1, r7 + 2);     // Catch: Throwable -> L36
        r6 = true;
    L17:
        r7 = r7 + 1;     // Catch: Throwable -> L36
        goto L10
    L18:
        if (r6 == true) goto L20;
        return "";
    L20:
        boolean[] r12 = new boolean[r9.length];     // Catch: Throwable -> L36
        int r13 = qam(r5, r12, r10);     // Catch: Throwable -> L36
        if (r13 >= r10) goto L23;
        int r14 = 1;
    L26:
        if (r14 >= r9.length) goto L34;
        if (r13 >= r10) goto L34;
        if (r4[r14] == false) goto L33;
        if (r12[r14] == true) goto L33;
        r12[r14] = true;     // Catch: Throwable -> L36
        r13 = r13 + 1;     // Catch: Throwable -> L36
    L33:
        r14 = r14 + 1;     // Catch: Throwable -> L36
    L34:
        nf(r12, r13, r10);     // Catch: Throwable -> L36
        return qam(r9, r12);
    L23:
        return qam(r9, r12);
    }

    private static boolean nf(String r5, String[] r6) {
        if (TextUtils.isEmpty(r5) == true) goto L17;
        if (r6 == null) goto L17;
        if (r6.length == 0) goto L17;
        int r3 = r6.length;     // Catch: Throwable -> L18
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L17;
        String r7 = r6[r4];     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r7) == true) goto L16;
        if (r5.startsWith(r7) == false) goto L16;
        return true;
    L16:
        r4 = r4 + 1;
    L17:
        return false;
    }

    private static Pattern nf() {
        Pattern r3 = nf;     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        return r3;
    L5:
        Pattern r4 = Pattern.compile("\\b[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}\\b");     // Catch: Throwable -> L7
        nf = r4;     // Catch: Throwable -> L7
        return r4;
    L7:
        return null;
    }

    private static int qam(List<Integer> r7, boolean[] r8, int r9) {
        if (r7 != null) goto L46;
    L44:
        return 0;
    L46:
        if (r7.isEmpty() == true) goto L44;
        if (r8 == null) goto L44;
        if (r9 <= 0) goto L44;
        boolean[] r3 = new boolean[r8.length];     // Catch: Throwable -> L45
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L45
        Iterator<Integer> r10 = r7.iterator();     // Catch: Throwable -> L45
    L11:
        if (r10.hasNext() == false) goto L20;
        Integer r5 = r10.next();     // Catch: Throwable -> L45
        int r6 = r5.intValue();     // Catch: Throwable -> L45
        if (r6 < 0) goto L11;
        if (r6 >= r8.length) goto L11;
        if (r3[r6] == true) goto L11;
        r3[r6] = true;     // Catch: Throwable -> L45
        r4.add(r5);     // Catch: Throwable -> L45
        goto L11
    L20:
        if (r4.isEmpty() == false) goto L23;
        return 0;
    L23:
        if (r8[0] == true) goto L25;
        r8[0] = true;     // Catch: Throwable -> L45
        int r11 = 1;
    L27:
        if (r4.size() > r9) goto L35;
        Iterator r12 = r4.iterator();     // Catch: Throwable -> L45
    L30:
        if (r12.hasNext() == false) goto L34;
        int r13 = ((Integer) r12.next()).intValue();     // Catch: Throwable -> L45
        if (r8[r13] == true) goto L30;
        r8[r13] = true;     // Catch: Throwable -> L45
        r11 = r11 + 1;     // Catch: Throwable -> L45
        goto L30
    L34:
        return r11;
    L35:
        int r14 = Math.max(1, r4.size() - (r9 - 1));     // Catch: Throwable -> L45
    L37:
        if (r14 >= r4.size()) goto L43;
        int r15 = ((Integer) r4.get(r14)).intValue();     // Catch: Throwable -> L45
        if (r8[r15] == true) goto L42;
        r8[r15] = true;     // Catch: Throwable -> L45
        r11 = r11 + 1;
    L42:
        r14 = r14 + 1;
        goto L37
    L43:
        return r11;
    L25:
        r11 = 0;
        goto L27
    }

    private static void qam(boolean[] r3, int r4, int r5) {
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.length == 0) goto L15;
        int r6 = Math.max(1, r4);     // Catch: Throwable -> L11
        int r7 = Math.min(r3.length - 1, r5);     // Catch: Throwable -> L11
    L7:
        if (r6 > r7) goto L17;
        r3[r6] = true;     // Catch: Throwable -> L11
        r6 = r6 + 1;
        goto L7
    L17:
        return;
    L15:
        return;
    }

    private static int qam(boolean[] r5) {
        int r3 = Integer.MAX_VALUE;
        int r4 = 0;
        int r6 = -1;
    L15:
    L14:
        return -1;
    L4:
        if (r4 >= r5.length) goto L13;
        if (r5[r4] == true) goto L12;
        int r7 = qam(r5, r4);     // Catch: Throwable -> L14
        if (r7 < r3) goto L11;
        if (r7 != r3) goto L12;
        if (r4 <= r6) goto L12;
    L11:
        r6 = r4;
        r3 = r7;
    L12:
        r4 = r4 + 1;
        goto L15
    L13:
        return r6;
    }

    private static int qam(boolean[] r4, int r5) {
        int r3 = 0;
        int r6 = Integer.MAX_VALUE;
    L11:
    L10:
        return Integer.MAX_VALUE;
    L4:
        if (r3 >= r4.length) goto L9;
        if (r4[r3] == false) goto L8;
        r6 = Math.min(r6, Math.abs(r3 - r5));     // Catch: Throwable -> L10
    L8:
        r3 = r3 + 1;
        goto L11
    L9:
        return r6;
    }

    private static boolean qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (r3.startsWith("Caused by:") == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean qam(String r3, String[] r4) {
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (r4 == null) goto L11;
        if (r4.length == 0) goto L11;
        return nf(sh(r3), r4);
    L11:
        return false;
    }

    private static String[] qam() {
        String[] r3 = qam;     // Catch: Throwable -> L26
        if (r3 == null) goto L5;
        return r3;
    L5:
        JSONObject r4 = lej.qam();     // Catch: Throwable -> L26
        if (r4 == null) goto L8;
        JSONArray r5 = r4.optJSONArray("pkg_prefix_list");     // Catch: Throwable -> L26
        if (r5 == null) goto L25;
        if (r5.length() <= 0) goto L25;
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L26
        int r7 = 0;
    L15:
        if (r7 >= r5.length()) goto L21;
        String r8 = r5.optString(r7, "");     // Catch: Throwable -> L26
        if (TextUtils.isEmpty(r8) == true) goto L19;
        r6.add(r8);     // Catch: Throwable -> L26
    L19:
        r7 = r7 + 1;     // Catch: Throwable -> L26
        goto L15
    L21:
        if (r6.isEmpty() == true) goto L25;
        String[] r9 = (String[]) r6.toArray(new String[0]);     // Catch: Throwable -> L26
        qam = r9;     // Catch: Throwable -> L26
        return r9;
    L8:
        return no;
    L25:
        return no;
    }

    private static String qam(String[] r3, boolean[] r4) {
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L14
        int r6 = 0;
    L4:
        if (r6 >= r3.length) goto L12;
        if (r4[r6] == false) goto L11;
        if (r5.length() <= 0) goto L10;
        r5.append('\n');     // Catch: Throwable -> L14
    L10:
        r5.append(r3[r6]);     // Catch: Throwable -> L14
    L11:
        r6 = r6 + 1;     // Catch: Throwable -> L14
        goto L4
    L12:
        return r5.toString();
    L14:
        return "";
    }

    private static String qam(String[] r9) {
        if (r9 != null) goto L29;
    L27:
        return "";
    L29:
        if (r9.length <= 1) goto L27;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L28
        String[] r4 = qam();     // Catch: Throwable -> L28
        boolean r5 = false;
        int r6 = 1;
    L9:
        if (r6 >= r9.length) goto L25;
        String r7 = lej(r9[r6]);     // Catch: Throwable -> L28
        if (TextUtils.isEmpty(r7) == true) goto L24;
        String r8 = jdl(r7);     // Catch: Throwable -> L28
        if (TextUtils.isEmpty(r8) == true) goto L24;
        if (r5 == true) goto L19;
        if (nf(r8, r4) == false) goto L24;
        r5 = true;
    L19:
        if (wc(r8) == true) goto L25;
        if (r3.length() <= 0) goto L23;
        r3.append('\n');     // Catch: Throwable -> L28
    L23:
        r3.append(r7);     // Catch: Throwable -> L28
    L24:
        r6 = r6 + 1;     // Catch: Throwable -> L28
    L25:
        return r3.toString();
    }
}
