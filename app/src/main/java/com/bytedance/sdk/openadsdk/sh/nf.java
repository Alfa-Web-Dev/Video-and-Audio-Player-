package com.bytedance.sdk.openadsdk.sh;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static final String jdl = null;
    public static final String lej = null;
    public static final String nf = null;
    public static final Set<String> no = null;
    public static final String qam = null;
    public static final String sh = null;
    public static final String wc = null;

    public static class lej {
        public static int lej = 100;
        public static int nf = 2;
        public static int qam = 1;

        static {
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.sh.nf$nf, reason: collision with other inner class name */
    public static class C0135nf {
        public static String lej = "direct";
        public static String nf = "openAdLandPageLinks";
        public static String qam = "openDetailPage";
        public static String sh = "saLandingPageLinks";

        static {
        }
    }

    public static class qam {
        public static String dvi = "adNavigate";
        public static String jdl = "clickEvent";
        public static String lej = "commonConvert";
        public static String nf = "download_app_ad";
        public static String nih = "native";
        public static String no = "ndr2.0";
        public static String qam = "openAdLandPageLinks";
        public static String qgq = "ugen3.0";
        public static String sh = "multiOpenCovert";
        public static String wc = "downloadStart";
        public static String xi = "LPV";

        static {
        }
    }

    static {
        qam = com.bytedance.sdk.openadsdk.sh.lej.qam.InterfaceC0134qam.qam;
        nf = com.bytedance.sdk.openadsdk.sh.lej.qam.InterfaceC0134qam.nf;
        lej = com.bytedance.sdk.openadsdk.sh.lej.qam.InterfaceC0134qam.lej;
        sh = com.bytedance.sdk.openadsdk.sh.lej.qam.InterfaceC0134qam.sh;
        jdl = com.bytedance.sdk.openadsdk.sh.lej.qam.InterfaceC0134qam.jdl;
        wc = com.bytedance.sdk.openadsdk.sh.lej.qam.InterfaceC0134qam.wc;
        no = new HashSet(Arrays.asList(new String[]{"click", "show", "insight_log"}));
    }

    public static boolean qam(String r3) {
        if ("embeded_ad".equals(r3) == false) goto L5;
        return true;
    L5:
        if ("banner_ad".equals(r3) == false) goto L7;
        return true;
    L7:
        if ("interaction".equals(r3) == false) goto L9;
        return true;
    L9:
        if ("slide_banner_ad".equals(r3) == true) goto L17;
        return false;
    L17:
        return true;
    }
}
