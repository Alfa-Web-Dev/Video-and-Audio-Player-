package ads_mobile_sdk;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
abstract class p74 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f12173a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f12174b = false;

    public static class a {
        static /* bridge */ /* synthetic */ void a(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) {
            i(r3, r4, r5, r6, r7, r8);
        }

        static /* bridge */ /* synthetic */ void b(byte r3, byte r4, byte r5, char[] r6, int r7) {
            j(r3, r4, r5, r6, r7);
        }

        static /* bridge */ /* synthetic */ void c(byte r3, byte r4, char[] r5, int r6) {
            k(r3, r4, r5, r6);
        }

        static /* bridge */ /* synthetic */ void d(byte r3, char[] r4, int r5) {
            l(r3, r4, r5);
        }

        static /* bridge */ /* synthetic */ boolean e(byte r3) {
            return o(r3);
        }

        static /* bridge */ /* synthetic */ boolean f(byte r3) {
            return p(r3);
        }

        static /* bridge */ /* synthetic */ boolean g(byte r3) {
            return q(r3);
        }

        private static char h(int r3) {
            return (char) ((r3 >>> 10) + 55232);
        }

        private static void i(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) {
            if (m(r4) == true) goto L13;
            int r9 = r4 + 112;
            if (((r9 + (r3 << 28)) >> 30) != 0) goto L13;
            if (m(r5) == true) goto L13;
            if (m(r6) == true) goto L13;
            int r10 = ((((r3 & 7) << 18) | (r(r4) << 12)) | (r(r5) << 6)) | r(r6);
            r7[r8] = h(r10);
            r7[r8 + 1] = n(r10);
            return;
        L13:
            throw ps1.d();
        }

        private static void j(byte r3, byte r4, byte r5, char[] r6, int r7) {
            if (m(r4) == true) goto L15;
            if (r3 != (-32)) goto L8;
            if (r4 < (-96)) goto L15;
        L8:
            if (r3 != (-19)) goto L11;
            if (r4 >= (-96)) goto L15;
        L11:
            if (m(r5) == true) goto L15;
            r6[r7] = (char) ((((r3 & 15) << 12) | (r(r4) << 6)) | r(r5));
            return;
        L15:
            throw ps1.d();
        }

        private static void k(byte r3, byte r4, char[] r5, int r6) {
            if (r3 < (-62)) goto L9;
            if (m(r4) == true) goto L9;
            r5[r6] = (char) (((r3 & 31) << 6) | r(r4));
            return;
        L9:
            throw ps1.d();
        }

        private static void l(byte r3, char[] r4, int r5) {
            r4[r5] = (char) r3;
        }

        private static boolean m(byte r3) {
            if (r3 <= (-65)) goto L6;
            return true;
        L6:
            return false;
        }

        private static char n(int r3) {
            return (char) ((r3 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        }

        private static boolean o(byte r3) {
            if (r3 < 0) goto L5;
            return true;
        L5:
            return false;
        }

        private static boolean p(byte r3) {
            if (r3 >= (-16)) goto L6;
            return true;
        L6:
            return false;
        }

        private static boolean q(byte r3) {
            if (r3 >= (-32)) goto L6;
            return true;
        L6:
            return false;
        }

        private static int r(byte r3) {
            return r3 & 63;
        }
    }

    public static final class b extends c {
        public b() {
        }

        @Override // ads_mobile_sdk.p74.c
        public boolean a() {
            return false;
        }

        @Override // ads_mobile_sdk.p74.c
        public String a(byte[] r8, int r9, int r10) {
            if (((r9 | r10) | ((r8.length - r9) - r10)) < 0) goto L41;
            int r3 = r9 + r10;
            char[] r5 = new char[r10];
            int r4 = 0;
        L5:
            if (r9 >= r3) goto L10;
            byte r6 = r8[r9];
            if (a.e(r6) == false) goto L10;
            r9 = r9 + 1;
            a.d(r6, r5, r4);
            r4 = r4 + 1;
        L10:
            int r7 = r4;
        L11:
            if (r9 >= r3) goto L39;
            int r11 = r9 + 1;
            byte r12 = r8[r9];
            if (a.e(r12) == true) goto L14;
            if (a.g(r12) == true) goto L22;
            if (a.f(r12) == true) goto L29;
            if (r11 >= (r3 - 2)) goto L37;
            byte r13 = r8[r11];
            int r14 = r9 + 3;
            byte r15 = r8[r9 + 2];
            r9 = r9 + 4;
            a.a(r12, r13, r15, r8[r14], r5, r7);
            r7 = r7 + 2;
            goto L11
        L37:
            throw ps1.d();
        L29:
            if (r11 >= (r3 - 1)) goto L32;
            int r16 = r9 + 2;
            r9 = r9 + 3;
            a.b(r12, r8[r11], r8[r16], r5, r7);
            r7 = r7 + 1;
            goto L11
        L32:
            throw ps1.d();
        L22:
            if (r11 >= r3) goto L25;
            r9 = r9 + 2;
            a.c(r12, r8[r11], r5, r7);
            r7 = r7 + 1;
            goto L11
        L25:
            throw ps1.d();
        L14:
            a.d(r12, r5, r7);
            r7 = r7 + 1;
            r9 = r11;
        L15:
            if (r9 >= r3) goto L11;
            byte r17 = r8[r9];
            if (a.e(r17) == false) goto L11;
            r9 = r9 + 1;
            a.d(r17, r5, r7);
            r7 = r7 + 1;
            goto L15
        L39:
            return new String(r5, 0, r7);
        L41:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r8.length), Integer.valueOf(r9), Integer.valueOf(r10)}));
        }

        @Override // ads_mobile_sdk.p74.c
        public int a(String r10, byte[] r11, int r12, int r13) {
            int r3 = r10.length();
            int r4 = r12 + r13;
            int r5 = 0;
        L4:
            if (r5 >= r3) goto L10;
            int r6 = r5 + r12;
            if (r6 >= r4) goto L10;
            char r7 = r10.charAt(r5);
            if (r7 >= 128) goto L10;
            r11[r6] = (byte) r7;
            r5 = r5 + 1;
        L10:
            if (r5 == r3) goto L12;
            int r8 = r12 + r5;
        L14:
            if (r5 >= r3) goto L51;
            char r9 = r10.charAt(r5);
            if (r9 >= 128) goto L20;
            if (r8 >= r4) goto L20;
            r11[r8] = (byte) r9;
            r8 = r8 + 1;
        L38:
            r5 = r5 + 1;
        L20:
            if (r9 >= 2048) goto L25;
            if (r8 > (r4 - 2)) goto L25;
            int r14 = r8 + 1;
            r11[r8] = (byte) ((r9 >>> 6) | 960);
            r8 = r8 + 2;
            r11[r14] = (byte) ((r9 & '?') | 128);
        L25:
            if (r9 < 55296) goto L28;
            if (57343 < r9) goto L28;
        L31:
            if (r8 > (r4 - 4)) goto L41;
            r5 = r5 + 1;
            if (r5 == r10.length()) goto L40;
            char r15 = r10.charAt(r5);
            if (Character.isSurrogatePair(r9, r15) == false) goto L40;
            int r16 = Character.toCodePoint(r9, r15);
            r11[r8] = (byte) ((r16 >>> 18) | 240);
            r11[r8 + 1] = (byte) (((r16 >>> 12) & 63) | 128);
            int r17 = r8 + 3;
            r11[r8 + 2] = (byte) (((r16 >>> 6) & 63) | 128);
            r8 = r8 + 4;
            r11[r17] = (byte) ((r16 & 63) | 128);
        L40:
            return b(r10, r11, r12, r13);
        L41:
            if (55296 > r9) goto L50;
            if (r9 > 57343) goto L50;
            int r18 = r5 + 1;
            if (r18 == r10.length()) goto L48;
            if (Character.isSurrogatePair(r9, r10.charAt(r18)) == true) goto L50;
        L48:
            return b(r10, r11, r12, r13);
        L50:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        L28:
            if (r8 > (r4 - 3)) goto L31;
            r11[r8] = (byte) ((r9 >>> '\f') | 480);
            int r19 = r8 + 2;
            r11[r8 + 1] = (byte) (((r9 >>> 6) & 63) | 128);
            r8 = r8 + 3;
            r11[r19] = (byte) ((r9 & '?') | 128);
            goto L38
        L51:
            return r8;
        L12:
            return r12 + r3;
        }
    }

    public static abstract class c {
        public c() {
        }

        public int a(String r6) {
            int r3 = r6.length();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L7;
            if (r6.charAt(r4) >= 128) goto L7;
            r4 = r4 + 1;
        L7:
            int r5 = r3;
        L8:
            if (r4 >= r3) goto L16;
            char r7 = r6.charAt(r4);
            if (r7 >= 2048) goto L20;
            r5 = r5 + ((127 - r7) >>> 31);
            r4 = r4 + 1;
            goto L8
        L20:
            r5 = r5 + p74.b(r6, r4);
        L15:
            return r6.getBytes(StandardCharsets.UTF_8).length;
        L16:
            if (r5 < r3) goto L19;
            return r5;
        L19:
            throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r5) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
        }

        public abstract int a(String r3, byte[] r4, int r5, int r6);

        public abstract String a(byte[] r3, int r4, int r5);

        public abstract boolean a();

        public int b(String r3, byte[] r4, int r5, int r6) {
            byte[] r7 = r3.getBytes(StandardCharsets.UTF_8);
            if ((r7.length - r5) > r6) goto L7;
            System.arraycopy(r7, 0, r4, r5, r7.length);
            return r5 + r7.length;
        L7:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
    }

    public static class d extends c {
        public d() {
        }

        @Override // ads_mobile_sdk.p74.c
        public boolean a() {
            return true;
        }

        @Override // ads_mobile_sdk.p74.c
        public int a(String r3, byte[] r4, int r5, int r6) {
            return b(r3, r4, r5, r6);
        }

        @Override // ads_mobile_sdk.p74.c
        public String a(byte[] r4, int r5, int r6) throws ps1 {
            Charset r3 = StandardCharsets.UTF_8;
            String r7 = new String(r4, r5, r6, r3);
            if (r7.indexOf(65533) >= 0) goto L6;
        L7:
            return r7;
        L6:
            if (Arrays.equals(r7.getBytes(r3), Arrays.copyOfRange(r4, r5, r6 + r5)) == true) goto L7;
            throw ps1.d();
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Method f12175a = null;

        static {
            f12175a = b();
        }

        public e() {
        }

        private static Method b() {
            return String.class.getMethod("encodedLength", new Class[]{Charset.class});
        L4:
            return null;
        }

        public static boolean c() {
            if (f12175a == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // ads_mobile_sdk.p74.c
        public int a(String r3) {
            return ((Integer) f12175a.invoke(r3, new Object[]{StandardCharsets.UTF_8})).intValue();
        L4:
            e = move-exception;
            throw new IllegalStateException(e);
        }
    }

    public static class f extends Exception {
        public f(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    static {
        c r3 = a();
        f12173a = r3;
        f12174b = r3.a();
    }

    public static String a(byte[] r3, int r4, int r5) throws ps1 {
        if (r5 != 0) goto L6;
        return "";
    L6:
        return f12173a.a(r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ int b(String r3, int r4) {
        return a(r3, r4);
    }

    private static boolean c(byte[] r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L6;
        if (r3[r4] < 0) goto L6;
        r4 = r4 + 1;
    L6:
        if (r4 < r5) goto L10;
        return true;
    L10:
        return d(r3, r4, r5);
    }

    private static boolean d(byte[] r7, int r8, int r9) {
    L2:
        if (r8 >= r9) goto L3;
        int r3 = r8 + 1;
        byte r4 = r7[r8];
        if (r4 < 0) goto L8;
        r8 = r3;
        goto L2
    L8:
        if (r4 < (-32)) goto L9;
        if (r4 < (-16)) goto L19;
        if (r3 >= (r9 - 2)) goto L34;
        int r5 = r8 + 2;
        byte r6 = r7[r3];
        if (r6 > (-65)) goto L43;
        if ((((r6 + 112) + (r4 << 28)) >> 30) != 0) goto L43;
        int r10 = r8 + 3;
        if (r7[r5] > (-65)) goto L43;
        r8 = r8 + 4;
        if (r7[r10] <= (-65)) goto L2;
    L43:
        return false;
    L34:
        return false;
    L19:
        if (r3 >= (r9 - 1)) goto L20;
        int r11 = r8 + 2;
        byte r12 = r7[r3];
        if (r12 > (-65)) goto L31;
        if (r4 != (-32)) goto L27;
        if (r12 < (-96)) goto L31;
    L27:
        if (r4 != (-19)) goto L29;
        if (r12 >= (-96)) goto L31;
    L29:
        r8 = r8 + 3;
        if (r7[r11] <= (-65)) goto L2;
    L31:
        return false;
    L20:
        return false;
    L9:
        if (r3 >= r9) goto L10;
        if (r4 < (-62)) goto L15;
        r8 = r8 + 2;
        if (r7[r3] <= (-65)) goto L2;
    L15:
        return false;
    L10:
        return false;
    L3:
        return true;
    }

    public static boolean b(byte[] r3, int r4, int r5) {
        return c(r3, r4, r5);
    }

    private static int a(String r4, int r5) throws f {
        int r3 = r4.length();
        int r6 = 0;
    L3:
        if (r5 >= r3) goto L17;
        char r7 = r4.charAt(r5);
        if (r7 >= 2048) goto L7;
        r6 = r6 + ((127 - r7) >>> 31);
    L16:
        r5 = r5 + 1;
        goto L3
    L7:
        r6 = r6 + 2;
        if (55296 > r7) goto L16;
        if (r7 > 57343) goto L16;
        if (Character.codePointAt(r4, r5) < 65536) goto L15;
        r5 = r5 + 1;
        goto L16
    L15:
        throw new f(r5, r3);
    L17:
        return r6;
    }

    public static boolean a(byte[] r3) {
        return c(r3, 0, r3.length);
    }

    private static c a() {
        if (dj.b() == true) goto L5;
        if (System.getenv("PROTOBUF_FORCE_MOBILE_UTF8_PROCESSOR_FOR_TESTING") == null) goto L11;
        return new b();
    L11:
        if (e.c() == false) goto L15;
        return new e();
    L15:
        return new d();
    L5:
        return new b();
    }

    public static int a(String r3) {
        return f12173a.a(r3);
    }

    public static int a(String r3, byte[] r4, int r5, int r6) {
        return f12173a.a(r3, r4, r5, r6);
    }
}
