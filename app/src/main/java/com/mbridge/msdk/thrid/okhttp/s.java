package com.mbridge.msdk.thrid.okhttp;

import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.message.TokenParser;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final char[] f56766j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f56767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f56769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f56770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f56771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f56772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final List<String> f56773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final String f56774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f56775i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        String f56776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f56777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f56778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        String f56779d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f56780e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<String> f56781f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        List<String> f56782g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        String f56783h;

        public a() {
            this.f56777b = "";
            this.f56778c = "";
            this.f56780e = -1;
            ArrayList r3 = new ArrayList();
            this.f56781f = r3;
            r3.add("");
        }

        private boolean c(String r3) {
            if (r3.equals(".") == false) goto L5;
            return true;
        L5:
            if (r3.equalsIgnoreCase("%2e") == true) goto L11;
            return false;
        L11:
            return true;
        }

        public a a(int r4) {
            if (r4 <= 0) goto L8;
            if (r4 > 65535) goto L8;
            this.f56780e = r4;
            return this;
        L8:
            throw new IllegalArgumentException("unexpected port: " + r4);
        }

        public a b(String r4) {
            if (r4 == null) goto L10;
            String r3 = a(r4, 0, r4.length());
            if (r3 == null) goto L8;
            this.f56779d = r3;
            return this;
        L8:
            throw new IllegalArgumentException("unexpected host: " + r4);
        L10:
            throw new NullPointerException("host == null");
        }

        a d() {
            int r3 = this.f56781f.size();
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            this.f56781f.set(r5, s.a(this.f56781f.get(r5), "[]", true, true, false, true));
            r5 = r5 + 1;
            goto L3
        L5:
            List<String> r6 = this.f56782g;
            if (r6 == null) goto L13;
            int r7 = r6.size();
        L8:
            if (r4 >= r7) goto L13;
            String r8 = this.f56782g.get(r4);
            if (r8 == null) goto L12;
            this.f56782g.set(r4, s.a(r8, "\\^`{|}", true, true, true, true));
        L12:
            r4 = r4 + 1;
        L13:
            String r9 = this.f56783h;
            if (r9 == null) goto L16;
            this.f56783h = s.a(r9, " \"#<>\\^`{|}", true, true, false, false);
        L16:
            return this;
        }

        public a e(String r7) {
            if (r7 == null) goto L6;
            this.f56778c = s.a(r7, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        L6:
            throw new NullPointerException("password == null");
        }

        public a f(String r4) {
            if (r4 == null) goto L14;
            if (r4.equalsIgnoreCase("http") == false) goto L8;
            this.f56776a = "http";
            return this;
        L8:
            if (r4.equalsIgnoreCase("https") == false) goto L12;
            this.f56776a = "https";
            return this;
        L12:
            throw new IllegalArgumentException("unexpected scheme: " + r4);
        L14:
            throw new NullPointerException("scheme == null");
        }

        public a g(String r7) {
            if (r7 == null) goto L6;
            this.f56777b = s.a(r7, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        L6:
            throw new NullPointerException("username == null");
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            String r4 = this.f56776a;
            if (r4 == null) goto L5;
            r3.append(r4);
            r3.append("://");
        L7:
            if (this.f56777b.isEmpty() == true) goto L9;
        L10:
            r3.append(this.f56777b);
            if (this.f56778c.isEmpty() == true) goto L13;
            r3.append(':');
            r3.append(this.f56778c);
        L13:
            r3.append('@');
        L14:
            String r5 = this.f56779d;
            if (r5 == null) goto L21;
            if (r5.indexOf(58) == (-1)) goto L19;
            r3.append('[');
            r3.append(this.f56779d);
            r3.append(']');
            goto L21
        L19:
            r3.append(this.f56779d);
        L21:
            if (this.f56780e == (-1)) goto L23;
        L24:
            int r6 = b();
            String r7 = this.f56776a;
            if (r7 != null) goto L27;
        L28:
            r3.append(':');
            r3.append(r6);
        L29:
            s.b(r3, this.f56781f);
            if (this.f56782g == null) goto L33;
            r3.append('?');
            s.a(r3, this.f56782g);
        L33:
            if (this.f56783h == null) goto L36;
            r3.append('#');
            r3.append(this.f56783h);
        L36:
            return r3.toString();
        L27:
            if (r6 == s.a(r7)) goto L29;
        L23:
            if (this.f56776a == null) goto L29;
        L9:
            if (this.f56778c.isEmpty() == true) goto L14;
        L5:
            r3.append("//");
            goto L7
        }

        private void c() {
            List<String> r3 = this.f56781f;
            if (r3.remove(r3.size() - 1).isEmpty() == true) goto L5;
        L8:
            this.f56781f.add("");
            return;
        L5:
            if (this.f56781f.isEmpty() == true) goto L8;
            List<String> r4 = this.f56781f;
            r4.set(r4.size() - 1, "");
        }

        private static int e(String r7, int r8, int r9) {
            if ((r9 - r8) >= 2) goto L5;
            return -1;
        L5:
            char r3 = r7.charAt(r8);
            if (r3 < 'a') goto L8;
            if (r3 > 'z') goto L8;
        L11:
            r8 = r8 + 1;
            if (r8 >= r9) goto L32;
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
            if (r4 != ':') goto L32;
            return r8;
        L32:
            return -1;
        L8:
            if (r3 < 'A') goto L32;
            if (r3 <= 'Z') goto L11;
            goto L32
        }

        public a a(@Nullable String r7) {
            if (r7 == null) goto L4;
            List<String> r8 = s.d(s.a(r7, " \"'<>#", true, false, true, true));
        L5:
            this.f56782g = r8;
            return this;
        L4:
            r8 = null;
            goto L5
        }

        public s a() {
            if (this.f56776a == null) goto L11;
            if (this.f56779d == null) goto L9;
            return new s(this);
        L9:
            throw new IllegalStateException("host == null");
        L11:
            throw new IllegalStateException("scheme == null");
        }

        int b() {
            int r3 = this.f56780e;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            return s.a(this.f56776a);
        }

        private static int b(String r10, int r11, int r12) {
            int r13 = Integer.parseInt(s.a(r10, r11, r12, "", false, false, false, true, null));     // Catch: NumberFormatException -> L9
            if (r13 <= 0) goto L8;
            if (r13 > 65535) goto L8;
            return r13;
        L8:
            return -1;
        }

        private static int c(String r3, int r4, int r5) {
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

        private static int f(String r3, int r4, int r5) {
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

        a a(@Nullable s r20, String r21) {
            String r3 = r21;
            int r4 = com.mbridge.msdk.thrid.okhttp.internal.c.b(r3, 0, r3.length());
            int r10 = com.mbridge.msdk.thrid.okhttp.internal.c.c(r3, r4, r3.length());
            int r9 = e(r3, r4, r10);
            if (r9 != (-1)) goto L5;
            if (r20 == null) goto L77;
            this.f56776a = r20.f56767a;
        L14:
            int r5 = f(r3, r4, r10);
            char r13 = '#';
            if (r5 >= 2) goto L26;
            if (r20 == null) goto L26;
            if (r20.f56767a.equals(this.f56776a) == false) goto L26;
            this.f56777b = r20.f();
            this.f56778c = r20.b();
            this.f56779d = r20.f56770d;
            this.f56780e = r20.f56771e;
            this.f56781f.clear();
            this.f56781f.addAll(r20.d());
            if (r4 != r10) goto L23;
        L24:
            a(r20.e());
        L25:
            String r6 = r3;
        L64:
            int r7 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r6, r4, r10, "?#");
            d(r6, r4, r7);
            if (r7 < r10) goto L67;
        L69:
            if (r7 < r10) goto L71;
        L73:
            return this;
        L71:
            if (r6.charAt(r7) != '#') goto L73;
            this.f56783h = s.a(r6, r7 + 1, r10, "", true, false, false, false, null);
            goto L73
        L67:
            if (r6.charAt(r7) != '?') goto L69;
            int r8 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r6, r7, r10, '#');
            this.f56782g = s.d(s.a(r6, r7 + 1, r8, " \"'<>#", true, false, true, true, null));
            r7 = r8;
            goto L69
        L23:
            if (r3.charAt(r4) != '#') goto L25;
        L26:
            int r11 = r4 + r5;
            boolean r15 = false;
            boolean r16 = false;
        L27:
            int r12 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r3, r11, r10, "@/\\?#");
            if (r12 == r10) goto L30;
            byte r14 = r3.charAt(r12);
        L31:
            if (r14 == (-1)) goto L53;
            if (r14 == r13) goto L53;
            if (r14 == 47) goto L53;
            if (r14 == 92) goto L53;
            if (r14 == 63) goto L53;
            if (r14 != 64) goto L27;
            if (r15 == true) goto L51;
            int r17 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r3, r11, r12, ':');
            String r18 = s.a(r21, r11, r17, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
            if (r16 == false) goto L46;
            r18 = this.f56777b + "%40" + r18;
        L46:
            this.f56777b = r18;
            if (r17 == r12) goto L49;
            int r19 = r12;
            this.f56778c = s.a(r21, r17 + 1, r19, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
            r15 = true;
        L50:
            String r22 = r21;
            r16 = true;
        L52:
            r11 = r19 + 1;
            r3 = r22;
            r13 = '#';
            goto L27
        L49:
            r19 = r12;
            goto L50
        L51:
            r19 = r12;
            StringBuilder r110 = new StringBuilder();
            r110.append(this.f56778c);
            r110.append("%40");
            r22 = r21;
            r110.append(s.a(r22, r11, r19, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
            this.f56778c = r110.toString();
        L53:
            r6 = r3;
            int r23 = r11;
            int r24 = c(r6, r23, r12);
            int r25 = r24 + 1;
            if (r25 >= r12) goto L60;
            this.f56779d = a(r6, r23, r24);
            int r26 = b(r6, r25, r12);
            this.f56780e = r26;
            if (r26 != (-1)) goto L62;
            throw new IllegalArgumentException("Invalid URL port: \"" + r6.substring(r25, r12) + TokenParser.DQUOTE);
        L62:
            if (this.f56779d == null) goto L75;
            r4 = r12;
            goto L64
        L75:
            throw new IllegalArgumentException("Invalid URL host: \"" + r6.substring(r23, r24) + TokenParser.DQUOTE);
        L60:
            this.f56779d = a(r6, r23, r24);
            this.f56780e = s.a(this.f56776a);
            goto L62
        L30:
            r14 = -1;
            goto L31
        L77:
            throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
        L5:
            if (r3.regionMatches(true, r4, "https:", 0, 6) == false) goto L7;
            this.f56776a = "https";
            r4 = r4 + 6;
            r3 = r21;
            goto L14
        L7:
            r3 = r21;
            if (r3.regionMatches(true, r4, "http:", 0, 5) == false) goto L11;
            this.f56776a = "http";
            r4 = r4 + 5;
            goto L14
        L11:
            throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + r3.substring(0, r9) + "'");
        }

        private void d(String r11, int r12, int r13) {
            if (r12 == r13) goto L21;
            char r3 = r11.charAt(r12);
            if (r3 != '/') goto L7;
        L11:
            this.f56781f.clear();
            this.f56781f.add("");
            r12 = r12 + 1;
        L10:
            int r6 = r12;
        L12:
            if (r6 >= r13) goto L28;
            int r7 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r11, r6, r13, "/\\");
            if (r7 >= r13) goto L16;
            boolean r8 = true;
        L17:
            r11 = r11;
            a(r11, r6, r7, r8, true);
            if (r8 == true) goto L19;
            r6 = r7;
            goto L12
        L19:
            r6 = r7 + 1;
            goto L12
        L16:
            r8 = false;
            goto L17
        L28:
            return;
        L7:
            if (r3 == '\\') goto L11;
            List<String> r4 = this.f56781f;
            r4.set(r4.size() - 1, "");
            goto L10
        }

        private boolean d(String r3) {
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

        private void a(String r10, int r11, int r12, boolean r13, boolean r14) {
            String r15 = s.a(r10, r11, r12, " \"<>^`{}|/\\?#", r14, false, false, true, null);
            if (c(r15) == false) goto L6;
            return;
        L6:
            if (d(r15) == false) goto L9;
            c();
            return;
        L9:
            List<String> r16 = this.f56781f;
            if (r16.get(r16.size() - 1).isEmpty() == false) goto L12;
            List<String> r17 = this.f56781f;
            r17.set(r17.size() - 1, r15);
        L13:
            if (r13 == false) goto L16;
            this.f56781f.add("");
            return;
        L16:
            return;
        L12:
            this.f56781f.add(r15);
            goto L13
        }

        private static String a(String r3, int r4, int r5) {
            return com.mbridge.msdk.thrid.okhttp.internal.c.a(s.a(r3, r4, r5, false));
        }
    }

    static {
        f56766j = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    s(a r5) {
        this.f56767a = r5.f56776a;
        this.f56768b = a(r5.f56777b, false);
        this.f56769c = a(r5.f56778c, false);
        this.f56770d = r5.f56779d;
        this.f56771e = r5.b();
        this.f56772f = a(r5.f56781f, false);
        List<String> r3 = r5.f56782g;
        String r4 = null;
        if (r3 == null) goto L5;
        List<String> r6 = a(r3, true);
    L6:
        this.f56773g = r6;
        String r7 = r5.f56783h;
        if (r7 == null) goto L9;
        r4 = a(r7, false);
    L9:
        this.f56774h = r4;
        this.f56775i = r5.toString();
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static int a(String r3) {
        if (r3.equals("http") == false) goto L7;
        return 80;
    L7:
        if (r3.equals("https") == false) goto L10;
        return 443;
    L10:
        return -1;
    }

    public String b() {
        if (this.f56769c.isEmpty() == false) goto L6;
        return "";
    L6:
        int r3 = this.f56775i.indexOf(58, this.f56767a.length() + 3) + 1;
        int r4 = this.f56775i.indexOf(64);
        return this.f56775i.substring(r3, r4);
    }

    public String c() {
        int r3 = this.f56775i.indexOf(47, this.f56767a.length() + 3);
        String r4 = this.f56775i;
        int r5 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r4, r3, r4.length(), "?#");
        return this.f56775i.substring(r3, r5);
    }

    public List<String> d() {
        int r3 = this.f56775i.indexOf(47, this.f56767a.length() + 3);
        String r4 = this.f56775i;
        int r5 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r4, r3, r4.length(), "?#");
        ArrayList r6 = new ArrayList();
    L3:
        if (r3 >= r5) goto L5;
        int r7 = r3 + 1;
        int r8 = com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f56775i, r7, r5, '/');
        r6.add(this.f56775i.substring(r7, r8));
        r3 = r8;
        goto L3
    L5:
        return r6;
    }

    @Nullable
    public String e() {
        if (this.f56773g != null) goto L6;
        return null;
    L6:
        int r3 = this.f56775i.indexOf(63) + 1;
        String r4 = this.f56775i;
        int r5 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r4, r3, r4.length(), '#');
        return this.f56775i.substring(r3, r5);
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof s) == true) goto L5;
        return false;
    L5:
        if (((s) r3).f56775i.equals(this.f56775i) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public String f() {
        if (this.f56768b.isEmpty() == false) goto L6;
        return "";
    L6:
        int r3 = this.f56767a.length() + 3;
        String r4 = this.f56775i;
        int r5 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r4, r3, r4.length(), ":@");
        return this.f56775i.substring(r3, r5);
    }

    public String g() {
        return this.f56770d;
    }

    public boolean h() {
        return this.f56767a.equals("https");
    }

    public int hashCode() {
        return this.f56775i.hashCode();
    }

    public a i() {
        a r3 = new a();
        r3.f56776a = this.f56767a;
        r3.f56777b = f();
        r3.f56778c = b();
        r3.f56779d = this.f56770d;
        if (this.f56771e == a(this.f56767a)) goto L5;
        int r4 = this.f56771e;
    L6:
        r3.f56780e = r4;
        r3.f56781f.clear();
        r3.f56781f.addAll(d());
        r3.a(e());
        r3.f56783h = a();
        return r3;
    L5:
        r4 = -1;
        goto L6
    }

    public int j() {
        return this.f56771e;
    }

    @Nullable
    public String k() {
        if (this.f56773g != null) goto L6;
        return null;
    L6:
        StringBuilder r3 = new StringBuilder();
        a(r3, this.f56773g);
        return r3.toString();
    }

    public String l() {
        return c("/...").g("").e("").a().toString();
    }

    public String m() {
        return this.f56767a;
    }

    public URI n() {
        String r3 = i().d().toString();
        return new URI(r3);
    L5:
        e = move-exception;
        return URI.create(r3.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
    L9:
        throw new RuntimeException(e);
    }

    public String toString() {
        return this.f56775i;
    }

    static void a(StringBuilder r5, List<String> r6) {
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

    @Nullable
    public a c(String r3) {
        return new a().a(this, r3);
    L4:
        return null;
    }

    static void b(StringBuilder r3, List<String> r4) {
        int r5 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.append('/');
        r3.append(r4.get(r6));
        r6 = r6 + 1;
        goto L3
    }

    @Nullable
    public s e(String r3) {
        a r4 = c(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.a();
    }

    static List<String> d(String r5) {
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

    public static s b(String r3) {
        return new a().a(null, r3).a();
    }

    @Nullable
    public String a() {
        if (this.f56774h != null) goto L6;
        return null;
    L6:
        int r3 = this.f56775i.indexOf(35) + 1;
        return this.f56775i.substring(r3);
    }

    static String a(String r3, boolean r4) {
        return a(r3, 0, r3.length(), r4);
    }

    private List<String> a(List<String> r5, boolean r6) {
        int r3 = r5.size();
        ArrayList r4 = new ArrayList(r3);
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L10;
        String r8 = r5.get(r7);
        if (r8 == null) goto L7;
        String r9 = a(r8, r6);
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

    static String a(String r3, int r4, int r5, boolean r6) {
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
        com.mbridge.msdk.thrid.okio.c r9 = new com.mbridge.msdk.thrid.okio.c();
        r9.a(r3, r4, r7);
        a(r9, r3, r7, r5, r6);
        return r9.p();
    L14:
        return r3.substring(r4, r5);
    }

    static void a(com.mbridge.msdk.thrid.okio.c r5, String r6, int r7, int r8, boolean r9) {
    L2:
        if (r7 >= r8) goto L17;
        int r3 = r6.codePointAt(r7);
        if (r3 != 37) goto L12;
        int r4 = r7 + 2;
        if (r4 >= r8) goto L12;
        int r10 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r6.charAt(r7 + 1));
        int r11 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r6.charAt(r4));
        if (r10 == (-1)) goto L15;
        if (r11 == (-1)) goto L15;
        r5.c((r10 << 4) + r11);
        r7 = r4;
    L16:
        r7 = r7 + Character.charCount(r3);
    L15:
        r5.f(r3);
    L12:
        if (r3 != 43) goto L15;
        if (r9 == false) goto L15;
        r5.c(32);
        goto L16
    }

    static boolean a(String r3, int r4, int r5) {
        int r6 = r4 + 2;
        if (r6 < r5) goto L5;
        return false;
    L5:
        if (r3.charAt(r4) == '%') goto L7;
        return false;
    L7:
        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(r3.charAt(r4 + 1)) != (-1)) goto L9;
        return false;
    L9:
        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(r3.charAt(r6)) == (-1)) goto L15;
        return true;
    L15:
        return false;
    }

    static String a(String r10, int r11, int r12, String r13, boolean r14, boolean r15, boolean r16, boolean r17, Charset r18) {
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
        if (a(r10, r3, r12) == false) goto L24;
    L20:
        if (r4 != 43) goto L23;
        if (r16 == true) goto L24;
    L23:
        r3 = r3 + Character.charCount(r4);
    L24:
        com.mbridge.msdk.thrid.okio.c r5 = new com.mbridge.msdk.thrid.okio.c();
        r5.a(r10, r11, r3);
        a(r5, r10, r3, r12, r13, r14, r15, r16, r17, r18);
        return r5.p();
    L27:
        return r10.substring(r11, r12);
    }

    static void a(com.mbridge.msdk.thrid.okio.c r6, String r7, int r8, int r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14, Charset r15) {
        com.mbridge.msdk.thrid.okio.c r3 = null;
    L3:
        if (r8 >= r9) goto L50;
        int r4 = r7.codePointAt(r8);
        if (r11 == false) goto L16;
        if (r4 == 9) goto L49;
        if (r4 == 10) goto L49;
        if (r4 == 12) goto L49;
        if (r4 != 13) goto L16;
    L49:
        r8 = r8 + Character.charCount(r4);
    L16:
        if (r4 != 43) goto L23;
        if (r13 == false) goto L23;
        if (r11 == false) goto L20;
        String r5 = "+";
    L21:
        r6.b(r5);
        goto L49
    L20:
        r5 = "%2B";
    L23:
        if (r4 >= 32) goto L25;
    L38:
        if (r3 != null) goto L40;
        r3 = new com.mbridge.msdk.thrid.okio.c();
    L40:
        if (r15 != null) goto L42;
    L45:
        r3.f(r4);
    L47:
        if (r3.f() == true) goto L49;
        byte r16 = r3.readByte();
        int r17 = r16 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r6.c(37);
        char[] r18 = f56766j;
        r6.c(r18[(r17 >> 4) & 15]);
        r6.c(r18[r16 & 15]);
        goto L47
    L42:
        if (r15.equals(com.mbridge.msdk.thrid.okhttp.internal.c.f56367j) == true) goto L45;
        r3.a(r7, r8, Character.charCount(r4) + r8, r15);
        goto L47
    L25:
        if (r4 == 127) goto L38;
        if (r4 < 128) goto L30;
        if (r14 == true) goto L38;
    L30:
        if (r10.indexOf(r4) != (-1)) goto L38;
        if (r4 != 37) goto L37;
        if (r11 == false) goto L38;
        if (r12 == false) goto L37;
        if (a(r7, r8, r9) == false) goto L38;
    L37:
        r6.f(r4);
        goto L49
    }

    static String a(String r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14, Charset r15) {
        return a(r9, 0, r9.length(), r10, r11, r12, r13, r14, r15);
    }

    static String a(String r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        return a(r9, 0, r9.length(), r10, r11, r12, r13, r14, null);
    }
}
