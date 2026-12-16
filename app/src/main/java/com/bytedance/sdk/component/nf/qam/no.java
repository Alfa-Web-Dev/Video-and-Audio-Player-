package com.bytedance.sdk.component.nf.qam;

import com.inmobi.media.core.config.models.AdConfig;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class no {
    private static final char[] sh = null;
    private final String jdl;
    final int lej;
    final String nf;
    private final String nih;
    private final List<String> no;
    final String qam;
    private final List<String> qgq;
    private final String wc;
    private final String xi;

    public static final class qam {
        int jdl;
        String lej;
        String nf;
        List<String> no;
        String qam;
        String qgq;
        String sh;
        final List<String> wc;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.nf.qam.no$qam$qam, reason: collision with other inner class name */
        static final enum EnumC0062qam extends Enum<EnumC0062qam> {
            public static final EnumC0062qam jdl = null;
            public static final EnumC0062qam lej = null;
            public static final EnumC0062qam nf = null;
            public static final EnumC0062qam qam = null;
            public static final EnumC0062qam sh = null;
            private static final /* synthetic */ EnumC0062qam[] wc = null;

            static {
                EnumC0062qam r3 = new EnumC0062qam("SUCCESS", 0);
                qam = r3;
                EnumC0062qam r4 = new EnumC0062qam("MISSING_SCHEME", 1);
                nf = r4;
                EnumC0062qam r5 = new EnumC0062qam("UNSUPPORTED_SCHEME", 2);
                lej = r5;
                EnumC0062qam r6 = new EnumC0062qam("INVALID_PORT", 3);
                sh = r6;
                EnumC0062qam r7 = new EnumC0062qam("INVALID_HOST", 4);
                jdl = r7;
                wc = new EnumC0062qam[]{r3, r4, r5, r6, r7};
            }

            private EnumC0062qam(String r3, int r4) {
                super(r3, r4);
            }

            public static EnumC0062qam valueOf(String r3) {
                return (EnumC0062qam) Enum.valueOf(EnumC0062qam.class, r3);
            }

            public static EnumC0062qam[] values() {
                return (EnumC0062qam[]) wc.clone();
            }
        }

        public qam() {
            this.nf = "";
            this.lej = "";
            this.jdl = -1;
            ArrayList r3 = new ArrayList();
            this.wc = r3;
            r3.add("");
        }

        private boolean jdl(String r3) {
            if (r3.equals(".") == false) goto L5;
            return true;
        L5:
            if (r3.equalsIgnoreCase("%2e") == true) goto L11;
            return false;
        L11:
            return true;
        }

        private boolean wc(String r3) {
            if (r3.equals("..") == false) goto L5;
            return true;
        L5:
            if (r3.equalsIgnoreCase("%2e.") == false) goto L7;
            return true;
        L7:
            if (r3.equalsIgnoreCase(".%2e") == false) goto L9;
            return true;
        L9:
            if (r3.equalsIgnoreCase("%2e%2e") == true) goto L17;
            return false;
        L17:
            return true;
        }

        public qam lej(String r3) {
            if (r3 == null) goto L6;
            return qam(r3, true);
        L6:
            throw new NullPointerException("encodedPathSegments == null");
        }

        public qam nf(String r3) {
            if (r3 == null) goto L10;
            String r4 = jdl(r3, 0, r3.length());
            if (r4 == null) goto L8;
            this.sh = r4;
            return this;
        L8:
            throw new IllegalArgumentException("unexpected host: ".concat(r3));
        L10:
            throw new NullPointerException("host == null");
        }

        public qam qam(String r3) {
            if (r3 == null) goto L14;
            if (r3.equalsIgnoreCase("http") == false) goto L8;
            this.qam = "http";
            return this;
        L8:
            if (r3.equalsIgnoreCase("https") == false) goto L12;
            this.qam = "https";
            return this;
        L12:
            throw new IllegalArgumentException("unexpected scheme: ".concat(r3));
        L14:
            throw new NullPointerException("scheme == null");
        }

        public qam sh(String r7) {
            if (r7 == null) goto L4;
            List<String> r8 = no.nf(no.qam(r7, " \"'<>#", true, false, true, true));
        L5:
            this.no = r8;
            return this;
        L4:
            r8 = null;
            goto L5
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append(this.qam);
            r3.append("://");
            if (this.nf.isEmpty() == true) goto L5;
        L6:
            r3.append(this.nf);
            if (this.lej.isEmpty() == true) goto L9;
            r3.append(':');
            r3.append(this.lej);
        L9:
            r3.append('@');
        L11:
            if (this.sh.indexOf(58) == (-1)) goto L13;
            r3.append('[');
            r3.append(this.sh);
            r3.append(']');
        L14:
            int r4 = qam();
            if (r4 == no.qam(this.qam)) goto L17;
            r3.append(':');
            r3.append(r4);
        L17:
            no.qam(r3, this.wc);
            if (this.no == null) goto L21;
            r3.append('?');
            no.nf(r3, this.no);
        L21:
            if (this.qgq == null) goto L24;
            r3.append('#');
            r3.append(this.qgq);
        L24:
            return r3.toString();
        L13:
            r3.append(this.sh);
            goto L14
        L5:
            if (this.lej.isEmpty() == true) goto L11;
            goto L6
        }

        private static String jdl(String r3, int r4, int r5) {
            return com.bytedance.sdk.component.nf.qam.nf.xi.qam(no.qam(r3, r4, r5, false));
        }

        private void lej() {
            List<String> r3 = this.wc;
            if (r3.remove(r3.size() - 1).isEmpty() == true) goto L5;
        L8:
            this.wc.add("");
            return;
        L5:
            if (this.wc.isEmpty() == true) goto L8;
            List<String> r4 = this.wc;
            r4.set(r4.size() - 1, "");
        }

        private static int sh(String r3, int r4, int r5) {
        L2:
            if (r4 >= r5) goto L14;
            char r6 = r3.charAt(r4);
            if (r6 == ':') goto L13;
            if (r6 != '[') goto L12;
        L8:
            r4 = r4 + 1;
            if (r4 >= r5) goto L12;
            if (r3.charAt(r4) != ']') goto L8;
        L12:
            r4 = r4 + 1;
            goto L2
        L13:
            return r4;
        L14:
            return r5;
        }

        private static int wc(String r11, int r12, int r13) {
            int r14 = Integer.parseInt(no.qam(r11, r12, r13, "", false, false, false, true, null));     // Catch: NumberFormatException -> L9
            if (r14 > 0) goto L6;
        L8:
            return -1;
        L6:
            if (r14 > 65535) goto L8;
            return r14;
        L9:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X4=", "c/o5hTauZYOiX95RiBSy", "S+8/hgaMZtWU", 671);
            return -1;
        }

        public no nf() {
            if (this.qam == null) goto L11;
            if (this.sh == null) goto L9;
            return new no(this);
        L9:
            throw new IllegalStateException("host == null");
        L11:
            throw new IllegalStateException("scheme == null");
        }

        private static int lej(String r3, int r4, int r5) {
            int r6 = 0;
        L3:
            if (r4 >= r5) goto L9;
            char r7 = r3.charAt(r4);
            if (r7 == '\\') goto L8;
            if (r7 != '/') goto L9;
        L8:
            r6 = r6 + 1;
            r4 = r4 + 1;
        L9:
            return r6;
        }

        int qam() {
            int r3 = this.jdl;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            return no.qam(this.qam);
        }

        private qam qam(String r8, boolean r9) {
            int r3 = 0;
        L3:
            int r4 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r8, r3, r8.length(), "/\\");
            if (r4 >= r8.length()) goto L6;
            boolean r5 = true;
        L7:
            qam(r8, r3, r4, r5, r9);
            r3 = r4 + 1;
            if (r3 > r8.length()) goto L9;
            r8 = r8;
            r9 = r9;
            goto L3
        L9:
            return this;
        L6:
            r5 = false;
            goto L7
        }

        private static int nf(String r7, int r8, int r9) {
            if ((r9 - r8) >= 2) goto L5;
            return -1;
        L5:
            char r3 = r7.charAt(r8);
            if (r3 < 'a') goto L8;
            if (r3 > 'z') goto L8;
        L11:
            r8 = r8 + 1;
            if (r8 >= r9) goto L31;
            char r4 = r7.charAt(r8);
            if (r4 < 'a') goto L16;
            if (r4 <= 'z') goto L11;
        L16:
            if (r4 < 'A') goto L19;
            if (r4 <= 'Z') goto L11;
        L19:
            if (r4 < '0') goto L23;
            if (r4 <= '9') goto L11;
        L23:
            if (r4 == '+') goto L11;
            if (r4 == '-') goto L11;
            if (r4 == '.') goto L11;
            if (r4 != ':') goto L31;
            return r8;
        L31:
            return -1;
        L8:
            if (r3 < 'A') goto L31;
            if (r3 <= 'Z') goto L11;
            goto L31
        }

        public qam qam(String r8, String r9) {
            if (r8 == null) goto L13;
            if (this.no != null) goto L6;
            this.no = new ArrayList();
        L6:
            this.no.add(no.qam(r8, " \"'<>#&=", true, false, true, true));
            List<String> r10 = this.no;
            if (r9 == null) goto L9;
            String r11 = no.qam(r9, " \"'<>#&=", true, false, true, true);
        L10:
            r10.add(r11);
            return this;
        L9:
            r11 = null;
            goto L10
        L13:
            throw new NullPointerException("encodedName == null");
        }

        EnumC0062qam qam(no r20, String r21) {
            String r3 = r21;
            int r4 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r3, 0, r3.length());
            int r10 = com.bytedance.sdk.component.nf.qam.nf.xi.nf(r3, r4, r3.length());
            if (nf(r3, r4, r10) != (-1)) goto L5;
            if (r20 == null) goto L77;
            this.qam = r20.qam;
        L14:
            int r5 = lej(r3, r4, r10);
            char r13 = '#';
            if (r5 >= 2) goto L26;
            if (r20 == null) goto L26;
            if (r20.qam.equals(this.qam) == false) goto L26;
            this.nf = r20.nf();
            this.lej = r20.lej();
            this.sh = r20.nf;
            this.jdl = r20.lej;
            this.wc.clear();
            this.wc.addAll(r20.sh());
            if (r4 != r10) goto L23;
        L24:
            sh(r20.jdl());
        L25:
            String r6 = r3;
        L65:
            int r7 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r6, r4, r10, "?#");
            qam(r6, r4, r7);
            if (r7 < r10) goto L68;
        L70:
            if (r7 >= r10) goto L75;
            if (r6.charAt(r7) != '#') goto L75;
            this.qgq = no.qam(r6, r7 + 1, r10, "", true, false, false, false, null);
        L75:
            return EnumC0062qam.qam;
        L68:
            if (r6.charAt(r7) != '?') goto L70;
            int r8 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r6, r7, r10, '#');
            this.no = no.nf(no.qam(r6, r7 + 1, r8, " \"'<>#", true, false, true, true, null));
            r7 = r8;
            goto L70
        L23:
            if (r3.charAt(r4) != '#') goto L25;
        L26:
            int r9 = r4 + r5;
            boolean r15 = false;
            boolean r16 = false;
        L27:
            int r11 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r3, r9, r10, "@/\\?#");
            if (r11 == r10) goto L30;
            byte r12 = r3.charAt(r11);
        L31:
            if (r12 == (-1)) goto L53;
            if (r12 == r13) goto L53;
            if (r12 == 47) goto L53;
            if (r12 == 92) goto L53;
            if (r12 == 63) goto L53;
            if (r12 != 64) goto L27;
            if (r15 == true) goto L51;
            int r14 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r3, r9, r11, ':');
            String r17 = no.qam(r21, r9, r14, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
            if (r16 == false) goto L46;
            r17 = this.nf + "%40" + r17;
        L46:
            this.nf = r17;
            if (r14 == r11) goto L49;
            int r18 = r11;
            this.lej = no.qam(r21, r14 + 1, r18, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
            r15 = true;
        L50:
            String r19 = r21;
            r16 = true;
        L52:
            r9 = r18 + 1;
            r3 = r19;
            r13 = '#';
            goto L27
        L49:
            r18 = r11;
            goto L50
        L51:
            r18 = r11;
            StringBuilder r110 = new StringBuilder();
            r110.append(this.lej);
            r110.append("%40");
            r19 = r21;
            r110.append(no.qam(r19, r9, r18, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
            this.lej = r110.toString();
        L53:
            r6 = r3;
            int r22 = r9;
            int r23 = sh(r6, r22, r11);
            int r24 = r23 + 1;
            if (r24 >= r11) goto L59;
            this.sh = jdl(r6, r22, r23);
            int r25 = wc(r6, r24, r11);
            this.jdl = r25;
            if (r25 != (-1)) goto L61;
            return EnumC0062qam.sh;
        L61:
            if (this.sh == null) goto L63;
            r4 = r11;
            goto L65
        L63:
            return EnumC0062qam.jdl;
        L59:
            this.sh = jdl(r6, r22, r23);
            this.jdl = no.qam(this.qam);
            goto L61
        L30:
            r12 = -1;
            goto L31
        L77:
            return EnumC0062qam.nf;
        L5:
            if (r3.regionMatches(true, r4, "https:", 0, 6) == false) goto L7;
            this.qam = "https";
            r4 = r4 + 6;
            r3 = r21;
            goto L14
        L7:
            r3 = r21;
            if (r3.regionMatches(true, r4, "http:", 0, 5) == false) goto L11;
            this.qam = "http";
            r4 = r4 + 5;
            goto L14
        L11:
            return EnumC0062qam.lej;
        }

        private void qam(String r11, int r12, int r13) {
            if (r12 == r13) goto L21;
            char r3 = r11.charAt(r12);
            if (r3 != '/') goto L7;
        L11:
            this.wc.clear();
            this.wc.add("");
            r12 = r12 + 1;
        L10:
            int r6 = r12;
        L12:
            if (r6 >= r13) goto L25;
            int r7 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r11, r6, r13, "/\\");
            if (r7 >= r13) goto L16;
            boolean r8 = true;
        L17:
            String r5 = r11;
            qam(r5, r6, r7, r8, true);
            if (r8 == false) goto L20;
            r7 = r7 + 1;
        L20:
            r6 = r7;
            r11 = r5;
            goto L12
        L16:
            r8 = false;
            goto L17
        L25:
            return;
        L7:
            if (r3 == '\\') goto L11;
            List<String> r4 = this.wc;
            r4.set(r4.size() - 1, "");
            goto L10
        }

        private void qam(String r10, int r11, int r12, boolean r13, boolean r14) {
            String r15 = no.qam(r10, r11, r12, " \"<>^`{}|/\\?#", r14, false, false, true, null);
            if (jdl(r15) == false) goto L6;
            return;
        L6:
            if (wc(r15) == false) goto L9;
            lej();
            return;
        L9:
            List<String> r16 = this.wc;
            if (r16.get(r16.size() - 1).isEmpty() == false) goto L12;
            List<String> r17 = this.wc;
            r17.set(r17.size() - 1, r15);
        L13:
            if (r13 == false) goto L16;
            this.wc.add("");
            return;
        L16:
            return;
        L12:
            this.wc.add(r15);
            goto L13
        }
    }

    static {
        sh = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    no(qam r5) {
        this.qam = r5.qam;
        this.jdl = qam(r5.nf, false);
        this.wc = qam(r5.lej, false);
        this.nf = r5.sh;
        this.lej = r5.qam();
        this.no = qam(r5.wc, false);
        List<String> r3 = r5.no;
        String r4 = null;
        if (r3 == null) goto L5;
        List<String> r6 = qam(r3, true);
    L6:
        this.qgq = r6;
        String r7 = r5.qgq;
        if (r7 == null) goto L9;
        r4 = qam(r7, false);
    L9:
        this.xi = r4;
        this.nih = r5.toString();
        return;
    L5:
        r6 = null;
        goto L6
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof no) == true) goto L5;
        return false;
    L5:
        if (((no) r3).nih.equals(this.nih) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.nih.hashCode();
    }

    public String jdl() {
        if (this.qgq != null) goto L6;
        return null;
    L6:
        int r3 = this.nih.indexOf(63) + 1;
        String r4 = this.nih;
        int r5 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r4, r3, r4.length(), '#');
        return this.nih.substring(r3, r5);
    }

    public String lej() {
        if (this.wc.isEmpty() == false) goto L6;
        return "";
    L6:
        int r3 = this.nih.indexOf(58, this.qam.length() + 3) + 1;
        int r4 = this.nih.indexOf(64);
        return this.nih.substring(r3, r4);
    }

    public String nf() {
        if (this.jdl.isEmpty() == false) goto L6;
        return "";
    L6:
        int r3 = this.qam.length() + 3;
        String r4 = this.nih;
        int r5 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r4, r3, r4.length(), ":@");
        return this.nih.substring(r3, r5);
    }

    public URL qam() {
        return new URL(this.nih);
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X4=", "c/o5hTauZQ==", "Tvwh", 56);
        throw new RuntimeException(e);
    }

    public List<String> sh() {
        int r3 = this.nih.indexOf(47, this.qam.length() + 3);
        String r4 = this.nih;
        int r5 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r4, r3, r4.length(), "?#");
        ArrayList r6 = new ArrayList();
    L3:
        if (r3 >= r5) goto L5;
        int r7 = r3 + 1;
        int r8 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(this.nih, r7, r5, '/');
        r6.add(this.nih.substring(r7, r8));
        r3 = r8;
        goto L3
    L5:
        return r6;
    }

    public String toString() {
        return this.nih;
    }

    public static int qam(String r3) {
        if (r3.equals("http") == false) goto L7;
        return 80;
    L7:
        if (r3.equals("https") == false) goto L10;
        return 443;
    L10:
        return -1;
    }

    public static no lej(String r3) {
        qam r4 = new qam();
        if (r4.qam(null, r3) == qam.EnumC0062qam.qam) goto L5;
        return null;
    L5:
        return r4.nf();
    }

    static void nf(StringBuilder r5, List<String> r6) {
        int r3 = r6.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        String r7 = r6.get(r4);
        String r8 = r6.get(r4 + 1);
        if (r4 <= 0) goto L7;
        r5.append('&');
    L7:
        r5.append(r7);
        if (r8 == null) goto L10;
        r5.append('=');
        r5.append(r8);
    L10:
        r4 = r4 + 2;
        goto L3
    }

    static void qam(StringBuilder r3, List<String> r4) {
        int r5 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.append('/');
        r3.append(r4.get(r6));
        r6 = r6 + 1;
        goto L3
    }

    static String qam(String r3, boolean r4) {
        return qam(r3, 0, r3.length(), r4);
    }

    private List<String> qam(List<String> r5, boolean r6) {
        int r3 = r5.size();
        ArrayList r4 = new ArrayList(r3);
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L10;
        String r8 = r5.get(r7);
        if (r8 == null) goto L7;
        String r9 = qam(r8, r6);
    L8:
        r4.add(r9);
        r7 = r7 + 1;
        goto L3
    L7:
        r9 = null;
        goto L8
    L10:
        return Collections.unmodifiableList(r4);
    }

    static List<String> nf(String r5) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L4:
        if (r4 > r5.length()) goto L15;
        int r6 = r5.indexOf(38, r4);
        if (r6 != (-1)) goto L8;
        r6 = r5.length();
    L8:
        int r7 = r5.indexOf(61, r4);
        if (r7 == (-1)) goto L13;
        if (r7 > r6) goto L13;
        r3.add(r5.substring(r4, r7));
        r3.add(r5.substring(r7 + 1, r6));
    L14:
        r4 = r6 + 1;
    L13:
        r3.add(r5.substring(r4, r6));
        r3.add(null);
        goto L14
    L15:
        return r3;
    }

    static String qam(String r3, int r4, int r5, boolean r6) {
        int r7 = r4;
    L3:
        if (r7 >= r5) goto L14;
        char r8 = r3.charAt(r7);
        if (r8 == '%') goto L11;
        if (r8 != '+') goto L10;
        if (r6 == true) goto L11;
    L10:
        r7 = r7 + 1;
    L11:
        com.bytedance.sdk.component.nf.qam.nf.qam r9 = new com.bytedance.sdk.component.nf.qam.nf.qam();
        r9.qam(r3, r4, r7);
        qam(r9, r3, r7, r5, r6);
        return r9.lej();
    L14:
        return r3.substring(r4, r5);
    }

    static void qam(com.bytedance.sdk.component.nf.qam.nf.qam r5, String r6, int r7, int r8, boolean r9) {
    L2:
        if (r7 >= r8) goto L17;
        int r3 = r6.codePointAt(r7);
        if (r3 != 37) goto L12;
        int r4 = r7 + 2;
        if (r4 >= r8) goto L12;
        int r10 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r6.charAt(r7 + 1));
        int r11 = com.bytedance.sdk.component.nf.qam.nf.xi.qam(r6.charAt(r4));
        if (r10 == (-1)) goto L15;
        if (r11 == (-1)) goto L15;
        r5.nf((r10 << 4) + r11);
        r7 = r4;
    L16:
        r7 = r7 + Character.charCount(r3);
    L15:
        r5.qam(r3);
    L12:
        if (r3 != 43) goto L15;
        if (r9 == false) goto L15;
        r5.nf(32);
        goto L16
    }

    static boolean qam(String r3, int r4, int r5) {
        int r6 = r4 + 2;
        if (r6 < r5) goto L5;
        return false;
    L5:
        if (r3.charAt(r4) == '%') goto L7;
        return false;
    L7:
        if (com.bytedance.sdk.component.nf.qam.nf.xi.qam(r3.charAt(r4 + 1)) != (-1)) goto L9;
        return false;
    L9:
        if (com.bytedance.sdk.component.nf.qam.nf.xi.qam(r3.charAt(r6)) == (-1)) goto L15;
        return true;
    L15:
        return false;
    }

    static String qam(String r10, int r11, int r12, String r13, boolean r14, boolean r15, boolean r16, boolean r17, Charset r18) {
        int r3 = r11;
    L3:
        if (r3 >= r12) goto L27;
        int r4 = r10.codePointAt(r3);
        if (r4 < 32) goto L24;
        if (r4 == 127) goto L24;
        if (r4 < 128) goto L12;
        if (r17 == true) goto L24;
    L12:
        if (r13.indexOf(r4) != (-1)) goto L24;
        if (r4 != 37) goto L20;
        if (r14 == false) goto L24;
        if (r15 == false) goto L20;
        if (qam(r10, r3, r12) == false) goto L24;
    L20:
        if (r4 != 43) goto L23;
        if (r16 == true) goto L24;
    L23:
        r3 = r3 + Character.charCount(r4);
    L24:
        com.bytedance.sdk.component.nf.qam.nf.qam r5 = new com.bytedance.sdk.component.nf.qam.nf.qam();
        r5.qam(r10, r11, r3);
        qam(r5, r10, r3, r12, r13, r14, r15, r16, r17, r18);
        return r5.lej();
    L27:
        return r10.substring(r11, r12);
    }

    static void qam(com.bytedance.sdk.component.nf.qam.nf.qam r6, String r7, int r8, int r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14, Charset r15) {
        com.bytedance.sdk.component.nf.qam.nf.qam r3 = null;
    L3:
        if (r8 >= r9) goto L49;
        int r4 = r7.codePointAt(r8);
        if (r11 == false) goto L15;
        if (r4 == 9) goto L48;
        if (r4 == 10) goto L48;
        if (r4 == 12) goto L48;
        if (r4 != 13) goto L15;
    L48:
        r8 = r8 + Character.charCount(r4);
    L15:
        if (r4 != 43) goto L22;
        if (r13 == false) goto L22;
        if (r11 == false) goto L19;
        String r5 = "+";
    L20:
        r6.qam(r5);
        goto L48
    L19:
        r5 = "%2B";
    L22:
        if (r4 >= 32) goto L24;
    L37:
        if (r3 != null) goto L39;
        r3 = new com.bytedance.sdk.component.nf.qam.nf.qam();
    L39:
        if (r15 != null) goto L41;
    L44:
        r3.qam(r4);
    L46:
        if (r3.qam() == true) goto L48;
        byte r16 = r3.nf();
        int r17 = r16 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r6.nf(37);
        char[] r18 = sh;
        r6.nf(r18[(r17 >> 4) & 15]);
        r6.nf(r18[r16 & 15]);
        goto L46
    L41:
        if (r15.equals(com.bytedance.sdk.component.nf.qam.nf.xi.qam) == true) goto L44;
        r3.qam(r7, r8, Character.charCount(r4) + r8, r15);
        goto L46
    L24:
        if (r4 == 127) goto L37;
        if (r4 < 128) goto L29;
        if (r14 == true) goto L37;
    L29:
        if (r10.indexOf(r4) != (-1)) goto L37;
        if (r4 != 37) goto L36;
        if (r11 == false) goto L37;
        if (r12 == false) goto L36;
        if (qam(r7, r8, r9) == false) goto L37;
    L36:
        r6.qam(r4);
        goto L48
    }

    static String qam(String r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        return qam(r9, 0, r9.length(), r10, r11, r12, r13, r14, null);
    }
}
