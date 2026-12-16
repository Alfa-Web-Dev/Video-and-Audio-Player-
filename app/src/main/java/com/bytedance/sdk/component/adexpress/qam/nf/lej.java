package com.bytedance.sdk.component.adexpress.qam.nf;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.ssv;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lej {
    public lej() {
    }

    public void lej(List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L31;
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L32;
        File r3 = new File(qam(), com.bytedance.sdk.component.utils.jdl.qam(r8.next().qam()));
        File r4 = new File(r3 + ".tmp");
        if (r3.exists() == false) goto L16;
        r3.delete();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "X+shkBe5Xs+FRPNSmx+sJ1rqCIcRs3s=", 347);
    L16:
        if (r4.exists() == false) goto L8;
        r4.delete();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "X+shkBe5Xs+FRPNSmx+sJ1rqCIcRs3s=", 353);
        goto L8
    L32:
        return;
    }

    public List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> nf(com.bytedance.sdk.component.adexpress.qam.lej.qam r7, com.bytedance.sdk.component.adexpress.qam.lej.qam r8) {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        if (r8 != null) goto L5;
    L27:
        r4.addAll(r7.wc());
    L29:
        if (qam(r4, r5) == true) goto L32;
        return null;
    L32:
        return r3;
    L5:
        if (r8.wc().isEmpty() == true) goto L27;
        if (r7.wc().isEmpty() == false) goto L10;
        r3.addAll(r8.wc());
        goto L29
    L10:
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r6 = r7.wc().iterator();
    L12:
        if (r6.hasNext() == false) goto L21;
        com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam r9 = r6.next();
        if (r8.wc().contains(r9) == true) goto L12;
        if (r9 == null) goto L12;
        if (r9.qam() == null) goto L12;
        if (r9.nf() == null) goto L12;
        r4.add(r9);
        goto L12
    L21:
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r10 = r8.wc().iterator();
    L23:
        if (r10.hasNext() == false) goto L29;
        com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam r11 = r10.next();
        if (r7.wc().contains(r11) == true) goto L23;
        r3.add(r11);
        goto L23
    }

    public abstract File qam();

    protected boolean qam(Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r4) {
        if (r4 != null) goto L5;
    L17:
        return false;
    L5:
        if (r4.size() == 0) goto L17;
        Iterator<String> r3 = r4.keySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.qam.lej.qam r5 = r4.get(r3.next());
        if (r5 == null) goto L9;
        if (qam(r5.wc()) == true) goto L9;
        return false;
    L15:
        return true;
    }

    protected boolean qam(List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r6) {
        if (r6 != null) goto L5;
    L26:
        return false;
    L5:
        if (r6.size() <= 0) goto L26;
        if (qam() == null) goto L26;
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L24;
        com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam r3 = r7.next();
        String r4 = com.bytedance.sdk.component.utils.jdl.qam(r3.qam());
        if (TextUtils.isEmpty(r4) == true) goto L14;
        File r5 = new File(qam(), r4);
        String r8 = com.bytedance.sdk.component.utils.jdl.qam(r5);
        if (r5.exists() == false) goto L23;
        if (r5.isFile() == false) goto L23;
        if (r3.nf() == null) goto L23;
        if (r3.nf().equals(r8) == true) goto L11;
    L23:
        return false;
    L14:
        return false;
    L24:
        return true;
    }

    public static boolean lej(com.bytedance.sdk.component.adexpress.qam.lej.qam r5, com.bytedance.sdk.component.adexpress.qam.lej.qam r6) {
        if (r5 != null) goto L34;
    L33:
        return true;
    L34:
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "VesokS6pZdOJb9lahR+lHUvqLIEG", 474);
        th.getMessage();
        return false;
    L6:
        if (TextUtils.isEmpty(r5.lej()) == true) goto L33;
        if (r6 != null) goto L10;
        return false;
    L10:
        String r3 = r5.no();     // Catch: Throwable -> L15
        String r4 = r6.no();     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r4) == true) goto L18;
        if (r4.equals(r3) == true) goto L18;
        return true;
    L18:
        if (qam(r5.lej(), r6.lej()) == false) goto L20;
        return true;
    L20:
        Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r7 = r5.qam();     // Catch: Throwable -> L15
        Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r8 = r6.qam();     // Catch: Throwable -> L15
        if (r7.isEmpty() == false) goto L27;
        if (r8.isEmpty() == true) goto L25;
        return true;
    L25:
        return false;
    L27:
        if (r8.isEmpty() == false) goto L30;
        return false;
    L30:
        return qam(r7, r8);
    }

    protected boolean qam(com.bytedance.sdk.component.adexpress.qam.lej.qam.nf r5) {
        if (r5 != null) goto L5;
    L21:
        return false;
    L5:
        if (qam() == null) goto L21;
        List<Pair<String, String>> r6 = r5.nf();
        if (r6 != null) goto L10;
        return true;
    L10:
        if (r6.size() <= 0) goto L26;
        Iterator<Pair<String, String>> r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L27;
        Pair<String, String> r3 = r7.next();
        File r4 = new File(qam(), (String) r3.first);
        if (r4.exists() == false) goto L18;
        if (r4.isFile() == true) goto L13;
    L18:
        return false;
    L27:
        return true;
    L26:
        return true;
    }

    public void nf(List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L31;
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L32;
        File r3 = new File(qam(), com.bytedance.sdk.component.utils.jdl.qam(r8.next().qam()));
        File r4 = new File(r3 + ".tmp");
        if (r3.exists() == false) goto L16;
        r3.delete();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "X+EJkA+5fcI=", 291);
    L16:
        if (r4.exists() == false) goto L8;
        r4.delete();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "X+EJkA+5fcI=", 297);
        goto L8
    L32:
        return;
    }

    public List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> qam(com.bytedance.sdk.component.adexpress.qam.lej.qam r10, com.bytedance.sdk.component.adexpress.qam.lej.qam r11) {
        Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r12 = r10.qam();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        if (r12.size() != 0) goto L13;
        if (r11 == null) goto L57;
        if (r11.qam().size() == 0) goto L57;
        Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r13 = r11.qam();
        Iterator<String> r14 = r13.keySet().iterator();
    L9:
        if (r14.hasNext() == false) goto L57;
        com.bytedance.sdk.component.adexpress.qam.lej.qam r6 = r13.get(r14.next());
        if (r6 == null) goto L9;
        r3.addAll(r6.wc());
    L57:
        if (qam(r4, r5) == true) goto L60;
        return null;
    L60:
        return r3;
    L13:
        if (r11 == null) goto L49;
        if (r11.qam().size() == 0) goto L49;
        Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r15 = r11.qam();
        Iterator<String> r7 = r12.keySet().iterator();
    L19:
        if (r7.hasNext() == false) goto L57;
        String r8 = r7.next();
        com.bytedance.sdk.component.adexpress.qam.lej.qam r9 = r12.get(r8);
        com.bytedance.sdk.component.adexpress.qam.lej.qam r16 = r15.get(r8);
        if (r16 != null) goto L24;
        if (r9 == null) goto L24;
        r4.addAll(r9.wc());
    L24:
        if (r9 != null) goto L27;
        if (r16 == null) goto L27;
        r3.addAll(r16.wc());
    L27:
        if (r9 == null) goto L19;
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r17 = r9.wc().iterator();
    L30:
        if (r17.hasNext() == false) goto L40;
        com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam r18 = r17.next();
        if (r18 == null) goto L30;
        if (r16.wc().contains(r18) == true) goto L30;
        if (r18.nf() == null) goto L30;
        if (r18.qam() == null) goto L30;
        r4.add(r18);
        goto L30
    L40:
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r19 = r16.wc().iterator();
    L42:
        if (r19.hasNext() == false) goto L19;
        com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam r20 = r19.next();
        if (r20 == null) goto L42;
        if (r9.wc().contains(r20) == true) goto L42;
        r3.add(r20);
    L49:
        if (r12.size() == 0) goto L57;
        Iterator<String> r110 = r12.keySet().iterator();
    L52:
        if (r110.hasNext() == false) goto L57;
        com.bytedance.sdk.component.adexpress.qam.lej.qam r21 = r12.get(r110.next());
        if (r21 == null) goto L52;
        r4.addAll(r21.wc());
        goto L52
    }

    public static void nf(File r4, com.bytedance.sdk.component.adexpress.qam.lej.qam r5, String r6) {
        if (r5 == null) goto L30;
        if (r4 == null) goto L31;
        new File(r4, r6).delete();     // Catch: Throwable -> L9
    L12:
        if (r5.wc() == null) goto L21;
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r7 = r5.wc().iterator();
    L15:
        if (r7.hasNext() == false) goto L32;
        new File(r4, com.bytedance.sdk.component.utils.jdl.qam(r7.next().qam())).delete();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "WOIolBE=", 589);
        goto L15
    L32:
        return;
    L21:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "WOIolBE=", IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE);
        goto L12
    L31:
        return;
    }

    private boolean qam(List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r10, List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r11) {
        Iterator<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r12 = r10.iterator();
    L4:
        if (r12.hasNext() == false) goto L27;
        com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam r3 = r12.next();
        String r4 = r3.qam();
        String r5 = com.bytedance.sdk.component.utils.jdl.qam(r4);
        File r6 = new File(qam(), r5);
        File r7 = new File(r6 + ".tmp");
        if (r6.exists() == false) goto L12;
        r6.delete();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "SessmQ+lTcikRcBTgB6hLA==", Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE);
    L12:
        if (r7.exists() == true) goto L29;
    L17:
        com.bytedance.sdk.component.qgq.nf.qam r8 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().wc();
        r8.lej(r4);
        r8.qam(qam().getAbsolutePath(), r5);
        com.bytedance.sdk.component.qgq.nf r9 = r8.jdl();
        r11.add(r3);
        if (r9 == null) goto L25;
        if (r9.wc() == false) goto L25;
        if (r9.jdl() == null) goto L25;
        if (r9.jdl().exists() == true) goto L4;
    L25:
        lej(r11);
        return false;
    L29:
        r7.delete();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "SessmQ+lTcikRcBTgB6hLA==", Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE);
        goto L17
    L27:
        return true;
    }

    public boolean qam(String r6) {
        String r3 = com.bytedance.sdk.component.utils.jdl.qam(r6);
        File r4 = new File(qam().getAbsoluteFile(), r3 + ".zip");
        com.bytedance.sdk.component.qgq.nf.qam r5 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().wc();
        r5.lej(r6);
        r5.qam(r4.getParent(), r4.getName());
        com.bytedance.sdk.component.qgq.nf r7 = r5.jdl();
        if (r7.wc() == true) goto L5;
    L19:
        return false;
    L5:
        if (r7.jdl() == null) goto L19;
        if (r7.jdl().exists() == false) goto L19;
        File r8 = r7.jdl();
        ssv.qam(r8.getAbsolutePath(), r4.getParent());     // Catch: Exception -> L14
        if (r8.exists() == false) goto L16;
        r8.delete();     // Catch: Exception -> L14
        return true;
    L16:
        return true;
    L14:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "X+E6mw+zaMOyT8R8nhKoIU3r", 321);
        goto L19
    }

    public void qam(int r3) {
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().sh() == null) goto L6;
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().sh().qam(r3);
        return;
    }

    public static void qam(File r6, com.bytedance.sdk.component.adexpress.qam.lej.qam r7, String r8) {
        if (r7 == null) goto L47;
        String r9 = r7.nih();
        if (TextUtils.isEmpty(r9) == true) goto L48;
        File r3 = new File(r6, r8);
        File r10 = new File(r3 + ".tmp");
        if (r10.exists() == false) goto L11;
        r10.delete();
    L11:
        FileOutputStream r4 = null;
        FileOutputStream r5 = new FileOutputStream(r10);     // Catch: Throwable -> L24
        r5.write(r9.getBytes("utf-8"));     // Catch: Throwable -> L16
        if (r3.exists() == false) goto L18;
        r3.delete();     // Catch: Throwable -> L16
    L18:
        r10.renameTo(r3);     // Catch: Throwable -> L16
        r5.close();     // Catch: IOException -> L21
        return;
    L16:
        th = th;
        r4 = r5;
    L44:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "SO87kDO3buqPTtJR", 393);     // Catch: Throwable -> L30
        if (r4 == null) goto L46;
        r4.close();     // Catch: IOException -> L21
        return;
    L46:
        return;
    L30:
        th = move-exception;
        if (r4 != null) goto L41;
    L36:
        throw th;
    L41:
        r4.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "SO87kDO3buqPTtJR", 399);
    L24:
        th = th;
    L21:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "SO87kDO3buqPTtJR", 399);
        return;
    L48:
        return;
    }

    private static boolean qam(Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r5, Map<String, com.bytedance.sdk.component.adexpress.qam.lej.qam> r6) {
        if (r5.size() == r6.size()) goto L5;
        return true;
    L5:
        Iterator<String> r3 = r6.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L17;
        String r4 = r3.next();
        com.bytedance.sdk.component.adexpress.qam.lej.qam r7 = r5.get(r4);
        if (r7 == null) goto L10;
        com.bytedance.sdk.component.adexpress.qam.lej.qam r8 = r6.get(r4);
        if (r8 == null) goto L13;
        if (qam(r7.lej(), r8.lej()) == false) goto L7;
        return true;
    L13:
        return false;
    L10:
        return true;
    L17:
        return false;
    }

    public static boolean qam(String r6, String r7) {
        String[] r8 = r7.split("\\.");
        String[] r9 = r6.split("\\.");
        int r3 = Math.min(r8.length, r9.length);
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L20;
        int r5 = r8[r4].length() - r9[r4].length();
        if (r5 != 0) goto L18;
        int r10 = r8[r4].compareTo(r9[r4]);
        if (r10 > 0) goto L8;
        if (r10 < 0) goto L10;
        if (r4 == (r3 - 1)) goto L14;
        r4 = r4 + 1;
        goto L3
    L14:
        if (r8.length <= r9.length) goto L16;
        return true;
    L16:
        return false;
    L10:
        return false;
    L8:
        return true;
    L18:
        if (r5 <= 0) goto L20;
        return true;
    L20:
        return false;
    }

    public static boolean qam(com.bytedance.sdk.component.adexpress.qam.lej.qam r4, String r5) {
        if (r4 != null) goto L17;
        return true;
    L17:
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKjS9RViTOhO17PPZw=", "VesokTasbcaUTw==", 558);
        return false;
    L5:
        if (TextUtils.isEmpty(r4.lej()) == false) goto L8;
        return true;
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return false;
    L10:
        return qam(r4.lej(), r5);
    }
}
