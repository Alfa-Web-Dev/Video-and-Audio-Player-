package com.google.crypto.tink.shaded.protobuf;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
final class Utf8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Processor f40744a = null;

    private static class DecodeUtil {
        static /* bridge */ /* synthetic */ void a(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) {
            h(r3, r4, r5, r6, r7, r8);
        }

        static /* bridge */ /* synthetic */ void b(byte r3, char[] r4, int r5) {
            i(r3, r4, r5);
        }

        static /* bridge */ /* synthetic */ void c(byte r3, byte r4, byte r5, char[] r6, int r7) {
            j(r3, r4, r5, r6, r7);
        }

        static /* bridge */ /* synthetic */ void d(byte r3, byte r4, char[] r5, int r6) {
            k(r3, r4, r5, r6);
        }

        static /* bridge */ /* synthetic */ boolean e(byte r3) {
            return n(r3);
        }

        static /* bridge */ /* synthetic */ boolean f(byte r3) {
            return o(r3);
        }

        static /* bridge */ /* synthetic */ boolean g(byte r3) {
            return p(r3);
        }

        private static void h(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) {
            if (m(r4) == true) goto L13;
            if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L13;
            if (m(r5) == true) goto L13;
            if (m(r6) == true) goto L13;
            int r9 = ((((r3 & 7) << 18) | (r(r4) << 12)) | (r(r5) << 6)) | r(r6);
            r7[r8] = l(r9);
            r7[r8 + 1] = q(r9);
            return;
        L13:
            throw InvalidProtocolBufferException.i();
        }

        private static void i(byte r3, char[] r4, int r5) {
            r4[r5] = (char) r3;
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
            throw InvalidProtocolBufferException.i();
        }

        private static void k(byte r3, byte r4, char[] r5, int r6) {
            if (r3 < (-62)) goto L9;
            if (m(r4) == true) goto L9;
            r5[r6] = (char) (((r3 & 31) << 6) | r(r4));
            return;
        L9:
            throw InvalidProtocolBufferException.i();
        }

        private static char l(int r3) {
            return (char) ((r3 >>> 10) + 55232);
        }

        private static boolean m(byte r3) {
            if (r3 <= (-65)) goto L6;
            return true;
        L6:
            return false;
        }

        private static boolean n(byte r3) {
            if (r3 < 0) goto L5;
            return true;
        L5:
            return false;
        }

        private static boolean o(byte r3) {
            if (r3 >= (-16)) goto L6;
            return true;
        L6:
            return false;
        }

        private static boolean p(byte r3) {
            if (r3 >= (-32)) goto L6;
            return true;
        L6:
            return false;
        }

        private static char q(int r3) {
            return (char) ((r3 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        }

        private static int r(byte r3) {
            return r3 & 63;
        }
    }

    static abstract class Processor {
        Processor() {
        }

        private static int m(ByteBuffer r7, int r8, int r9) {
            int r10 = r8 + Utf8.a(r7, r8, r9);
        L3:
            if (r10 >= r9) goto L4;
            int r3 = r10 + 1;
            byte r4 = r7.get(r10);
            if (r4 < 0) goto L9;
            r10 = r3;
            goto L3
        L9:
            if (r4 < (-32)) goto L10;
            if (r4 < (-16)) goto L22;
            if (r3 >= (r9 - 2)) goto L41;
            int r5 = r10 + 2;
            byte r6 = r7.get(r3);
            if (r6 > (-65)) goto L50;
            if ((((r4 << 28) + (r6 + 112)) >> 30) != 0) goto L50;
            int r11 = r10 + 3;
            if (r7.get(r5) > (-65)) goto L50;
            r10 = r10 + 4;
            if (r7.get(r11) <= (-65)) goto L3;
        L50:
            return -1;
        L41:
            return Utf8.e(r7, r4, r3, r9 - r3);
        L22:
            if (r3 >= (r9 - 1)) goto L24;
            int r12 = r10 + 2;
            byte r13 = r7.get(r3);
            if (r13 > (-65)) goto L37;
            if (r4 != (-32)) goto L31;
            if (r13 < (-96)) goto L37;
        L31:
            if (r4 != (-19)) goto L34;
            if (r13 >= (-96)) goto L37;
        L34:
            if (r7.get(r12) > (-65)) goto L37;
            r10 = r10 + 3;
        L37:
            return -1;
        L24:
            return Utf8.e(r7, r4, r3, r9 - r3);
        L10:
            if (r3 >= r9) goto L11;
            if (r4 < (-62)) goto L18;
            if (r7.get(r3) > (-65)) goto L18;
            r10 = r10 + 2;
        L18:
            return -1;
        L11:
            return r4;
        L4:
            return 0;
        }

        final String a(ByteBuffer r3, int r4, int r5) {
            if (r3.hasArray() == false) goto L7;
            int r6 = r3.arrayOffset();
            return b(r3.array(), r6 + r4, r5);
        L7:
            if (r3.isDirect() == false) goto L11;
            return d(r3, r4, r5);
        L11:
            return c(r3, r4, r5);
        }

        abstract String b(byte[] r3, int r4, int r5);

        final String c(ByteBuffer r8, int r9, int r10) {
            if (((r9 | r10) | ((r8.limit() - r9) - r10)) < 0) goto L42;
            int r3 = r9 + r10;
            char[] r5 = new char[r10];
            int r4 = 0;
        L5:
            if (r9 >= r3) goto L10;
            byte r6 = r8.get(r9);
            if (DecodeUtil.e(r6) == false) goto L10;
            r9 = r9 + 1;
            DecodeUtil.b(r6, r5, r4);
            r4 = r4 + 1;
        L10:
            int r7 = r4;
        L11:
            if (r9 >= r3) goto L40;
            int r11 = r9 + 1;
            byte r12 = r8.get(r9);
            if (DecodeUtil.e(r12) == true) goto L14;
            if (DecodeUtil.g(r12) == true) goto L23;
            if (DecodeUtil.f(r12) == true) goto L30;
            if (r11 >= (r3 - 2)) goto L38;
            byte r13 = r8.get(r11);
            int r14 = r9 + 3;
            byte r15 = r8.get(r9 + 2);
            r9 = r9 + 4;
            DecodeUtil.a(r12, r13, r15, r8.get(r14), r5, r7);
            r7 = r7 + 2;
            goto L11
        L38:
            throw InvalidProtocolBufferException.i();
        L30:
            if (r11 >= (r3 - 1)) goto L33;
            int r16 = r9 + 2;
            r9 = r9 + 3;
            DecodeUtil.c(r12, r8.get(r11), r8.get(r16), r5, r7);
            r7 = r7 + 1;
            goto L11
        L33:
            throw InvalidProtocolBufferException.i();
        L23:
            if (r11 >= r3) goto L26;
            r9 = r9 + 2;
            DecodeUtil.d(r12, r8.get(r11), r5, r7);
            r7 = r7 + 1;
            goto L11
        L26:
            throw InvalidProtocolBufferException.i();
        L14:
            int r17 = r7 + 1;
            DecodeUtil.b(r12, r5, r7);
            int r18 = r11;
        L15:
            if (r18 >= r3) goto L20;
            byte r19 = r8.get(r18);
            if (DecodeUtil.e(r19) == false) goto L20;
            r18 = r18 + 1;
            DecodeUtil.b(r19, r5, r17);
            r17 = r17 + 1;
        L20:
            r7 = r17;
            r9 = r18;
            goto L11
        L40:
            return new String(r5, 0, r7);
        L42:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r8.limit()), Integer.valueOf(r9), Integer.valueOf(r10)}));
        }

        abstract String d(ByteBuffer r3, int r4, int r5);

        abstract int e(String r3, byte[] r4, int r5, int r6);

        final void f(String r5, ByteBuffer r6) {
            if (r6.hasArray() == false) goto L7;
            int r3 = r6.arrayOffset();
            Java8Compatibility.c(r6, Utf8.i(r5, r6.array(), r6.position() + r3, r6.remaining()) - r3);
            return;
        L7:
            if (r6.isDirect() == false) goto L10;
            h(r5, r6);
            return;
        L10:
            g(r5, r6);
        }

        final void g(String r9, ByteBuffer r10) {
            int r3 = r9.length();
            int r4 = r10.position();
            int r5 = 0;
        L4:
            if (r5 >= r3) goto L8;
            char r6 = r9.charAt(r5);     // Catch: IndexOutOfBoundsException -> L36
            if (r6 >= 128) goto L8;
            r10.put(r4 + r5, (byte) r6);     // Catch: IndexOutOfBoundsException -> L36
            r5 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L36
            goto L4
        L37:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        L8:
            if (r5 != r3) goto L11;
            Java8Compatibility.c(r10, r4 + r5);     // Catch: IndexOutOfBoundsException -> L36
            return;
        L11:
            int r7 = r4 + r5;     // Catch: IndexOutOfBoundsException -> L36
        L12:
            if (r5 >= r3) goto L34;
            char r8 = r9.charAt(r5);     // Catch: IndexOutOfBoundsException -> L36
            if (r8 >= 128) goto L17;
            r10.put(r7, (byte) r8);     // Catch: IndexOutOfBoundsException -> L36
        L33:
            r5 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L36
            r7 = r7 + 1;     // Catch: IndexOutOfBoundsException -> L36
            goto L12
        L17:
            if (r8 >= 2048) goto L20;
            int r11 = r7 + 1;     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r7, (byte) ((r8 >>> 6) | 192));     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r11, (byte) ((r8 & '?') | 128));     // Catch: IndexOutOfBoundsException -> L36
            r7 = r11;
            goto L33
        L20:
            if (r8 >= 55296) goto L22;
        L32:
            int r12 = r7 + 1;     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r7, (byte) ((r8 >>> '\f') | 224));     // Catch: IndexOutOfBoundsException -> L36
            r7 = r7 + 2;     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r12, (byte) (((r8 >>> 6) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r7, (byte) ((r8 & '?') | 128));     // Catch: IndexOutOfBoundsException -> L36
            goto L33
        L22:
            if (57343 < r8) goto L32;
            int r13 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L36
            if (r13 == r3) goto L31;
            char r14 = r9.charAt(r13);     // Catch: IndexOutOfBoundsException -> L36
            if (Character.isSurrogatePair(r8, r14) == false) goto L29;
            int r15 = Character.toCodePoint(r8, r14);     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r7, (byte) ((r15 >>> 18) | 240));     // Catch: IndexOutOfBoundsException -> L36
            int r16 = r7 + 2;     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r7 + 1, (byte) (((r15 >>> 12) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L36
            r7 = r7 + 3;     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r16, (byte) (((r15 >>> 6) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L36
            r10.put(r7, (byte) ((r15 & 63) | 128));     // Catch: IndexOutOfBoundsException -> L36
            r5 = r13;
            goto L33
        L29:
            r5 = r13;
        L31:
            throw new UnpairedSurrogateException(r5, r3);     // Catch: IndexOutOfBoundsException -> L36
        L34:
            Java8Compatibility.c(r10, r7);     // Catch: IndexOutOfBoundsException -> L36
        }

        abstract void h(String r3, ByteBuffer r4);

        final boolean i(ByteBuffer r3, int r4, int r5) {
            if (k(0, r3, r4, r5) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        final boolean j(byte[] r3, int r4, int r5) {
            if (l(0, r3, r4, r5) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        final int k(int r3, ByteBuffer r4, int r5, int r6) {
            if (r4.hasArray() == false) goto L7;
            int r7 = r4.arrayOffset();
            return l(r3, r4.array(), r5 + r7, r7 + r6);
        L7:
            if (r4.isDirect() == false) goto L11;
            return o(r3, r4, r5, r6);
        L11:
            return n(r3, r4, r5, r6);
        }

        abstract int l(int r3, byte[] r4, int r5, int r6);

        final int n(int r7, ByteBuffer r8, int r9, int r10) {
            if (r7 == 0) goto L55;
            if (r9 < r10) goto L5;
            return r7;
        L5:
            byte r3 = (byte) r7;
            if (r3 >= (-32)) goto L15;
            if (r3 < (-62)) goto L13;
            int r11 = r9 + 1;
            if (r8.get(r9) > (-65)) goto L13;
        L12:
            r9 = r11;
        L13:
            return -1;
        L15:
            if (r3 >= (-16)) goto L33;
            byte r12 = (byte) (~(r7 >> 8));
            if (r12 != 0) goto L23;
            int r13 = r9 + 1;
            byte r14 = r8.get(r9);
            if (r13 >= r10) goto L21;
            r9 = r13;
            r12 = r14;
            goto L23
        L21:
            return Utf8.c(r3, r14);
        L23:
            if (r12 <= (-65)) goto L25;
        L32:
            return -1;
        L25:
            if (r3 != (-32)) goto L28;
            if (r12 < (-96)) goto L32;
        L28:
            if (r3 != (-19)) goto L30;
            if (r12 >= (-96)) goto L32;
        L30:
            r11 = r9 + 1;
            if (r8.get(r9) <= (-65)) goto L12;
        L33:
            byte r4 = (byte) (~(r7 >> 8));
            if (r4 != 0) goto L40;
            int r15 = r9 + 1;
            r4 = r8.get(r9);
            if (r15 >= r10) goto L38;
            byte r16 = 0;
        L41:
            if (r16 != 0) goto L47;
            int r17 = r15 + 1;
            byte r18 = r8.get(r15);
            if (r17 >= r10) goto L45;
            r16 = r18;
            r15 = r17;
            goto L47
        L45:
            return Utf8.d(r3, r4, r18);
        L47:
            if (r4 <= (-65)) goto L49;
        L53:
            return -1;
        L49:
            if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L53;
            if (r16 > (-65)) goto L53;
            r9 = r15 + 1;
            if (r8.get(r15) <= (-65)) goto L55;
        L38:
            return Utf8.c(r3, r4);
        L40:
            r16 = (byte) (r7 >> 16);
            r15 = r9;
        L55:
            return m(r8, r9, r10);
        }

        abstract int o(int r3, ByteBuffer r4, int r5, int r6);
    }

    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        private static int p(byte[] r3, int r4, int r5) {
        L2:
            if (r4 >= r5) goto L6;
            if (r3[r4] < 0) goto L6;
            r4 = r4 + 1;
        L6:
            if (r4 < r5) goto L10;
            return 0;
        L10:
            return q(r3, r4, r5);
        }

        private static int q(byte[] r7, int r8, int r9) {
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
            if (r3 >= (r9 - 2)) goto L36;
            int r5 = r8 + 2;
            byte r6 = r7[r3];
            if (r6 > (-65)) goto L45;
            if ((((r4 << 28) + (r6 + 112)) >> 30) != 0) goto L45;
            int r10 = r8 + 3;
            if (r7[r5] > (-65)) goto L45;
            r8 = r8 + 4;
            if (r7[r10] <= (-65)) goto L2;
        L45:
            return -1;
        L36:
            return Utf8.f(r7, r3, r9);
        L19:
            if (r3 >= (r9 - 1)) goto L21;
            int r11 = r8 + 2;
            byte r12 = r7[r3];
            if (r12 > (-65)) goto L32;
            if (r4 != (-32)) goto L28;
            if (r12 < (-96)) goto L32;
        L28:
            if (r4 != (-19)) goto L30;
            if (r12 >= (-96)) goto L32;
        L30:
            r8 = r8 + 3;
            if (r7[r11] <= (-65)) goto L2;
        L32:
            return -1;
        L21:
            return Utf8.f(r7, r3, r9);
        L9:
            if (r3 >= r9) goto L10;
            if (r4 < (-62)) goto L15;
            r8 = r8 + 2;
            if (r7[r3] <= (-65)) goto L2;
        L15:
            return -1;
        L10:
            return r4;
        L3:
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String b(byte[] r8, int r9, int r10) {
            if (((r9 | r10) | ((r8.length - r9) - r10)) < 0) goto L42;
            int r3 = r9 + r10;
            char[] r5 = new char[r10];
            int r4 = 0;
        L5:
            if (r9 >= r3) goto L10;
            byte r6 = r8[r9];
            if (DecodeUtil.e(r6) == false) goto L10;
            r9 = r9 + 1;
            DecodeUtil.b(r6, r5, r4);
            r4 = r4 + 1;
        L10:
            int r7 = r4;
        L11:
            if (r9 >= r3) goto L40;
            int r11 = r9 + 1;
            byte r12 = r8[r9];
            if (DecodeUtil.e(r12) == true) goto L14;
            if (DecodeUtil.g(r12) == true) goto L23;
            if (DecodeUtil.f(r12) == true) goto L30;
            if (r11 >= (r3 - 2)) goto L38;
            byte r13 = r8[r11];
            int r14 = r9 + 3;
            byte r15 = r8[r9 + 2];
            r9 = r9 + 4;
            DecodeUtil.a(r12, r13, r15, r8[r14], r5, r7);
            r7 = r7 + 2;
            goto L11
        L38:
            throw InvalidProtocolBufferException.i();
        L30:
            if (r11 >= (r3 - 1)) goto L33;
            int r16 = r9 + 2;
            r9 = r9 + 3;
            DecodeUtil.c(r12, r8[r11], r8[r16], r5, r7);
            r7 = r7 + 1;
            goto L11
        L33:
            throw InvalidProtocolBufferException.i();
        L23:
            if (r11 >= r3) goto L26;
            r9 = r9 + 2;
            DecodeUtil.d(r12, r8[r11], r5, r7);
            r7 = r7 + 1;
            goto L11
        L26:
            throw InvalidProtocolBufferException.i();
        L14:
            int r17 = r7 + 1;
            DecodeUtil.b(r12, r5, r7);
            int r18 = r11;
        L15:
            if (r18 >= r3) goto L20;
            byte r19 = r8[r18];
            if (DecodeUtil.e(r19) == false) goto L20;
            r18 = r18 + 1;
            DecodeUtil.b(r19, r5, r17);
            r17 = r17 + 1;
        L20:
            r7 = r17;
            r9 = r18;
            goto L11
        L40:
            return new String(r5, 0, r7);
        L42:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r8.length), Integer.valueOf(r9), Integer.valueOf(r10)}));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String d(ByteBuffer r3, int r4, int r5) {
            return c(r3, r4, r5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int e(String r8, byte[] r9, int r10, int r11) {
            int r3 = r8.length();
            int r12 = r11 + r10;
            int r4 = 0;
        L4:
            if (r4 >= r3) goto L10;
            int r5 = r4 + r10;
            if (r5 >= r12) goto L10;
            char r6 = r8.charAt(r4);
            if (r6 >= 128) goto L10;
            r9[r5] = (byte) r6;
            r4 = r4 + 1;
        L10:
            if (r4 == r3) goto L12;
            int r13 = r10 + r4;
        L14:
            if (r4 >= r3) goto L51;
            char r7 = r8.charAt(r4);
            if (r7 >= 128) goto L20;
            if (r13 >= r12) goto L20;
            r9[r13] = (byte) r7;
            r13 = r13 + 1;
        L37:
            r4 = r4 + 1;
        L20:
            if (r7 >= 2048) goto L25;
            if (r13 > (r12 - 2)) goto L25;
            int r14 = r13 + 1;
            r9[r13] = (byte) ((r7 >>> 6) | 960);
            r13 = r13 + 2;
            r9[r14] = (byte) ((r7 & '?') | 128);
        L25:
            if (r7 < 55296) goto L28;
            if (57343 < r7) goto L28;
        L31:
            if (r13 > (r12 - 4)) goto L41;
            int r15 = r4 + 1;
            if (r15 == r8.length()) goto L40;
            char r16 = r8.charAt(r15);
            if (Character.isSurrogatePair(r7, r16) == false) goto L38;
            int r17 = Character.toCodePoint(r7, r16);
            r9[r13] = (byte) ((r17 >>> 18) | 240);
            r9[r13 + 1] = (byte) (((r17 >>> 12) & 63) | 128);
            int r18 = r13 + 3;
            r9[r13 + 2] = (byte) (((r17 >>> 6) & 63) | 128);
            r13 = r13 + 4;
            r9[r18] = (byte) ((r17 & 63) | 128);
            r4 = r15;
            goto L37
        L38:
            r4 = r15;
        L40:
            throw new UnpairedSurrogateException(r4 - 1, r3);
        L41:
            if (55296 > r7) goto L50;
            if (r7 > 57343) goto L50;
            int r19 = r4 + 1;
            if (r19 == r8.length()) goto L48;
            if (Character.isSurrogatePair(r7, r8.charAt(r19)) == true) goto L50;
        L48:
            throw new UnpairedSurrogateException(r4, r3);
        L50:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        L28:
            if (r13 > (r12 - 3)) goto L31;
            r9[r13] = (byte) ((r7 >>> '\f') | 480);
            int r20 = r13 + 2;
            r9[r13 + 1] = (byte) (((r7 >>> 6) & 63) | 128);
            r13 = r13 + 3;
            r9[r20] = (byte) ((r7 & '?') | 128);
            goto L37
        L51:
            return r13;
        L12:
            return r10 + r3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        void h(String r3, ByteBuffer r4) {
            g(r3, r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int l(int r7, byte[] r8, int r9, int r10) {
            if (r7 == 0) goto L55;
            if (r9 < r10) goto L5;
            return r7;
        L5:
            byte r3 = (byte) r7;
            if (r3 >= (-32)) goto L15;
            if (r3 < (-62)) goto L13;
            int r11 = r9 + 1;
            if (r8[r9] > (-65)) goto L13;
        L12:
            r9 = r11;
        L13:
            return -1;
        L15:
            if (r3 >= (-16)) goto L33;
            byte r12 = (byte) (~(r7 >> 8));
            if (r12 != 0) goto L23;
            int r13 = r9 + 1;
            byte r14 = r8[r9];
            if (r13 >= r10) goto L21;
            r9 = r13;
            r12 = r14;
            goto L23
        L21:
            return Utf8.c(r3, r14);
        L23:
            if (r12 <= (-65)) goto L25;
        L32:
            return -1;
        L25:
            if (r3 != (-32)) goto L28;
            if (r12 < (-96)) goto L32;
        L28:
            if (r3 != (-19)) goto L30;
            if (r12 >= (-96)) goto L32;
        L30:
            r11 = r9 + 1;
            if (r8[r9] <= (-65)) goto L12;
        L33:
            byte r4 = (byte) (~(r7 >> 8));
            if (r4 != 0) goto L40;
            int r15 = r9 + 1;
            r4 = r8[r9];
            if (r15 >= r10) goto L38;
            byte r16 = 0;
        L41:
            if (r16 != 0) goto L47;
            int r17 = r15 + 1;
            byte r18 = r8[r15];
            if (r17 >= r10) goto L45;
            r16 = r18;
            r15 = r17;
            goto L47
        L45:
            return Utf8.d(r3, r4, r18);
        L47:
            if (r4 <= (-65)) goto L49;
        L53:
            return -1;
        L49:
            if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L53;
            if (r16 > (-65)) goto L53;
            r9 = r15 + 1;
            if (r8[r15] <= (-65)) goto L55;
        L38:
            return Utf8.c(r3, r4);
        L40:
            r16 = (byte) (r7 >> 16);
            r15 = r9;
        L55:
            return p(r8, r9, r10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int o(int r3, ByteBuffer r4, int r5, int r6) {
            return n(r3, r4, r5, r6);
        }
    }

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        static boolean p() {
            if (UnsafeUtil.J() == true) goto L5;
            return false;
        L5:
            if (UnsafeUtil.K() == false) goto L10;
            return true;
        L10:
            return false;
        }

        private static int q(long r10, int r12) {
            int r3 = s(r10, r12);
            long r11 = r10 + ((long) r3);
            int r13 = r12 - r3;
        L3:
            byte r4 = 0;
        L5:
            if (r13 <= 0) goto L10;
            long r5 = r11 + 1;
            r4 = UnsafeUtil.x(r11);
            if (r4 < 0) goto L9;
            r13 = r13 - 1;
            r11 = r5;
            goto L5
        L9:
            r11 = r5;
        L10:
            if (r13 == 0) goto L11;
            int r6 = r13 - 1;
            if (r4 < (-32)) goto L14;
            if (r4 < (-16)) goto L26;
            if (r6 < 3) goto L43;
            r13 = r13 - 4;
            long r7 = 1 + r11;
            byte r8 = UnsafeUtil.x(r11);
            if (r8 > (-65)) goto L52;
            if ((((r4 << 28) + (r8 + 112)) >> 30) != 0) goto L52;
            long r9 = 2 + r11;
            if (UnsafeUtil.x(r7) > (-65)) goto L52;
            r11 = r11 + 3;
            if (UnsafeUtil.x(r9) <= (-65)) goto L3;
        L52:
            return -1;
        L43:
            return u(r11, r4, r6);
        L26:
            if (r6 < 2) goto L28;
            r13 = r13 - 3;
            long r14 = 1 + r11;
            byte r15 = UnsafeUtil.x(r11);
            if (r15 > (-65)) goto L39;
            if (r4 != (-32)) goto L35;
            if (r15 < (-96)) goto L39;
        L35:
            if (r4 != (-19)) goto L37;
            if (r15 >= (-96)) goto L39;
        L37:
            r11 = r11 + 2;
            if (UnsafeUtil.x(r14) <= (-65)) goto L3;
        L39:
            return -1;
        L28:
            return u(r11, r4, r6);
        L14:
            if (r6 == 0) goto L15;
            r13 = r13 - 2;
            if (r4 < (-62)) goto L22;
            long r16 = 1 + r11;
            if (UnsafeUtil.x(r11) > (-65)) goto L22;
            r11 = r16;
        L22:
            return -1;
        L15:
            return r4;
        L11:
            return 0;
        }

        private static int r(byte[] r10, long r11, int r13) {
            int r3 = t(r10, r11, r13);
            int r14 = r13 - r3;
            long r12 = r11 + ((long) r3);
        L3:
            byte r4 = 0;
        L5:
            if (r14 <= 0) goto L10;
            long r5 = r12 + 1;
            r4 = UnsafeUtil.y(r10, r12);
            if (r4 < 0) goto L9;
            r14 = r14 - 1;
            r12 = r5;
            goto L5
        L9:
            r12 = r5;
        L10:
            if (r14 == 0) goto L11;
            int r6 = r14 - 1;
            if (r4 < (-32)) goto L14;
            if (r4 < (-16)) goto L26;
            if (r6 < 3) goto L43;
            r14 = r14 - 4;
            long r7 = 1 + r12;
            byte r8 = UnsafeUtil.y(r10, r12);
            if (r8 > (-65)) goto L52;
            if ((((r4 << 28) + (r8 + 112)) >> 30) != 0) goto L52;
            long r9 = 2 + r12;
            if (UnsafeUtil.y(r10, r7) > (-65)) goto L52;
            r12 = r12 + 3;
            if (UnsafeUtil.y(r10, r9) <= (-65)) goto L3;
        L52:
            return -1;
        L43:
            return v(r10, r4, r12, r6);
        L26:
            if (r6 < 2) goto L28;
            r14 = r14 - 3;
            long r15 = 1 + r12;
            byte r16 = UnsafeUtil.y(r10, r12);
            if (r16 > (-65)) goto L39;
            if (r4 != (-32)) goto L35;
            if (r16 < (-96)) goto L39;
        L35:
            if (r4 != (-19)) goto L37;
            if (r16 >= (-96)) goto L39;
        L37:
            r12 = r12 + 2;
            if (UnsafeUtil.y(r10, r15) <= (-65)) goto L3;
        L39:
            return -1;
        L28:
            return v(r10, r4, r12, r6);
        L14:
            if (r6 == 0) goto L15;
            r14 = r14 - 2;
            if (r4 < (-62)) goto L22;
            long r17 = 1 + r12;
            if (UnsafeUtil.y(r10, r12) > (-65)) goto L22;
            r12 = r17;
        L22:
            return -1;
        L15:
            return r4;
        L11:
            return 0;
        }

        private static int s(long r5, int r7) {
            if (r7 >= 16) goto L6;
            return 0;
        L6:
            int r3 = (int) ((-r5) & 7);
            int r4 = r3;
        L7:
            if (r4 <= 0) goto L13;
            long r6 = 1 + r5;
            if (UnsafeUtil.x(r5) < 0) goto L11;
            r4 = r4 - 1;
            r5 = r6;
            goto L7
        L11:
            return r3 - r4;
        L13:
            int r8 = r7 - r3;
        L15:
            if (r8 < 8) goto L20;
            if ((UnsafeUtil.E(r5) & (-9187201950435737472L)) != 0) goto L20;
            r5 = r5 + 8;
            r8 = r8 - 8;
        L20:
            return r7 - r8;
        }

        private static int t(byte[] r8, long r9, int r11) {
            int r3 = 0;
            if (r11 >= 16) goto L5;
            return 0;
        L5:
            int r4 = 8 - (((int) r9) & 7);
        L7:
            if (r3 >= r4) goto L12;
            long r5 = 1 + r9;
            if (UnsafeUtil.y(r8, r9) < 0) goto L10;
            r3 = r3 + 1;
            r9 = r5;
            goto L7
        L10:
            return r3;
        L12:
            int r6 = r3 + 8;
            if (r6 > r11) goto L18;
            if ((UnsafeUtil.F(r8, UnsafeUtil.f40727h + r9) & (-9187201950435737472L)) != 0) goto L18;
            r9 = r9 + 8;
            r3 = r6;
        L18:
            if (r3 >= r11) goto L23;
            long r7 = r9 + 1;
            if (UnsafeUtil.y(r8, r9) < 0) goto L21;
            r3 = r3 + 1;
            r9 = r7;
            goto L18
        L21:
            return r3;
        L23:
            return r11;
        }

        private static int u(long r3, int r4, int r5) {
            if (r5 == 0) goto L14;
            if (r5 == 1) goto L12;
            if (r5 != 2) goto L10;
            return Utf8.d(r4, UnsafeUtil.x(r3), UnsafeUtil.x(r3 + 1));
        L10:
            throw new AssertionError();
        L12:
            return Utf8.c(r4, UnsafeUtil.x(r3));
        L14:
            return Utf8.b(r4);
        }

        private static int v(byte[] r3, int r4, long r5, int r6) {
            if (r6 == 0) goto L14;
            if (r6 == 1) goto L12;
            if (r6 != 2) goto L10;
            return Utf8.d(r4, UnsafeUtil.y(r3, r5), UnsafeUtil.y(r3, r5 + 1));
        L10:
            throw new AssertionError();
        L12:
            return Utf8.c(r4, UnsafeUtil.y(r3, r5));
        L14:
            return Utf8.b(r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String b(byte[] r4, int r5, int r6) {
            Charset r3 = Internal.f40484a;
            String r7 = new String(r4, r5, r6, r3);
            if (r7.indexOf(65533) >= 0) goto L6;
        L7:
            return r7;
        L6:
            if (Arrays.equals(r7.getBytes(r3), Arrays.copyOfRange(r4, r5, r6 + r5)) == true) goto L7;
            throw InvalidProtocolBufferException.i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String d(ByteBuffer r21, int r22, int r23) {
            if (((r22 | r23) | ((r21.limit() - r22) - r23)) < 0) goto L46;
            long r3 = UnsafeUtil.k(r21) + ((long) r22);
            long r4 = ((long) r23) + r3;
            char[] r10 = new char[r23];
            int r5 = 0;
        L6:
            if (r3 >= r4) goto L11;
            byte r6 = UnsafeUtil.x(r3);
            if (DecodeUtil.e(r6) == false) goto L11;
            r3 = r3 + 1;
            DecodeUtil.b(r6, r10, r5);
            r5 = r5 + 1;
        L11:
            int r11 = r5;
        L13:
            if (r3 >= r4) goto L44;
            long r7 = r3 + 1;
            byte r8 = UnsafeUtil.x(r3);
            if (DecodeUtil.e(r8) == true) goto L16;
            if (DecodeUtil.g(r8) == true) goto L27;
            if (DecodeUtil.f(r8) == true) goto L34;
            if (r7 >= (r4 - 2)) goto L42;
            byte r9 = UnsafeUtil.x(r7);
            long r16 = r3 + 3;
            byte r12 = UnsafeUtil.x(2 + r3);
            r3 = r3 + 4;
            DecodeUtil.a(r8, r9, r12, UnsafeUtil.x(r16), r10, r11);
            r11 = r11 + 2;
            goto L13
        L42:
            throw InvalidProtocolBufferException.i();
        L34:
            if (r7 >= (r4 - 1)) goto L37;
            long r14 = 2 + r3;
            r3 = r3 + 3;
            DecodeUtil.c(r8, UnsafeUtil.x(r7), UnsafeUtil.x(r14), r10, r11);
            r11 = r11 + 1;
            goto L13
        L37:
            throw InvalidProtocolBufferException.i();
        L27:
            if (r7 >= r4) goto L30;
            r3 = r3 + 2;
            DecodeUtil.d(r8, UnsafeUtil.x(r7), r10, r11);
            r11 = r11 + 1;
            goto L13
        L30:
            throw InvalidProtocolBufferException.i();
        L16:
            int r13 = r11 + 1;
            DecodeUtil.b(r8, r10, r11);
            long r15 = r7;
        L18:
            if (r15 >= r4) goto L23;
            byte r17 = UnsafeUtil.x(r15);
            if (DecodeUtil.e(r17) == false) goto L23;
            r15 = r15 + 1;
            DecodeUtil.b(r17, r10, r13);
            r13 = r13 + 1;
        L23:
            r11 = r13;
            r3 = r15;
            goto L13
        L44:
            return new String(r10, 0, r11);
        L46:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r21.limit()), Integer.valueOf(r22), Integer.valueOf(r23)}));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int e(String r23, byte[] r24, int r25, int r26) {
            long r4 = r25;
            long r6 = ((long) r26) + r4;
            int r8 = r23.length();
            if (r8 > r26) goto L56;
            if ((r24.length - r26) < r25) goto L56;
            int r3 = 0;
        L7:
            long r10 = 1;
            if (r3 >= r8) goto L12;
            char r12 = r23.charAt(r3);
            if (r12 >= 128) goto L12;
            UnsafeUtil.R(r24, r4, (byte) r12);
            r3 = r3 + 1;
            r4 = 1 + r4;
        L12:
            if (r3 == r8) goto L14;
        L15:
            if (r3 >= r8) goto L54;
            char r13 = r23.charAt(r3);
            if (r13 >= 128) goto L22;
            if (r4 >= r6) goto L22;
            UnsafeUtil.R(r24, r4, (byte) r13);
            long r27 = r10;
            r4 = r4 + r10;
        L39:
            r3 = r3 + 1;
            r10 = r27;
        L22:
            if (r13 < 2048) goto L24;
        L26:
            r27 = r10;
            if (r13 < 55296) goto L30;
            if (57343 < r13) goto L30;
        L33:
            if (r4 > (r6 - 4)) goto L43;
            int r11 = r3 + 1;
            if (r11 == r8) goto L42;
            char r5 = r23.charAt(r11);
            if (Character.isSurrogatePair(r13, r5) == false) goto L40;
            int r7 = Character.toCodePoint(r13, r5);
            UnsafeUtil.R(r24, r4, (byte) ((r7 >>> 18) | 240));
            UnsafeUtil.R(r24, r4 + r27, (byte) (((r7 >>> 12) & 63) | 128));
            long r14 = r4 + 3;
            UnsafeUtil.R(r24, 2 + r4, (byte) (((r7 >>> 6) & 63) | 128));
            r4 = r4 + 4;
            UnsafeUtil.R(r24, r14, (byte) ((r7 & 63) | 128));
            r3 = r11;
            goto L39
        L40:
            r3 = r11;
        L42:
            throw new UnpairedSurrogateException(r3 - 1, r8);
        L43:
            if (55296 > r13) goto L52;
            if (r13 > 57343) goto L52;
            int r9 = r3 + 1;
            if (r9 == r8) goto L50;
            if (Character.isSurrogatePair(r13, r23.charAt(r9)) == true) goto L52;
        L50:
            throw new UnpairedSurrogateException(r3, r8);
        L52:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        L30:
            if (r4 > (r6 - 3)) goto L33;
            UnsafeUtil.R(r24, r4, (byte) ((r13 >>> '\f') | 480));
            long r15 = 2 + r4;
            UnsafeUtil.R(r24, r4 + r27, (byte) (((r13 >>> 6) & 63) | 128));
            r4 = r4 + 3;
            UnsafeUtil.R(r24, r15, (byte) ((r13 & '?') | 128));
            goto L39
        L24:
            if (r4 > (r6 - 2)) goto L26;
            r27 = r10;
            long r16 = r4 + r27;
            UnsafeUtil.R(r24, r4, (byte) ((r13 >>> 6) | 960));
            r4 = r4 + 2;
            UnsafeUtil.R(r24, r16, (byte) ((r13 & '?') | 128));
            goto L39
        L54:
            return (int) r4;
        L14:
            return (int) r4;
        L56:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        void h(String r27, ByteBuffer r28) {
            long r3 = UnsafeUtil.k(r28);
            long r4 = ((long) r28.position()) + r3;
            long r6 = ((long) r28.limit()) + r3;
            int r8 = r27.length();
            if (r8 > (r6 - r4)) goto L58;
            int r9 = 0;
        L5:
            long r11 = 1;
            char r13 = 128;
            if (r9 >= r8) goto L10;
            char r14 = r27.charAt(r9);
            if (r14 >= 128) goto L10;
            UnsafeUtil.Q(r4, (byte) r14);
            r9 = r9 + 1;
            r4 = 1 + r4;
        L10:
            if (r9 != r8) goto L13;
            Java8Compatibility.c(r28, (int) (r4 - r3));
            return;
        L13:
            if (r9 >= r8) goto L55;
            char r15 = r27.charAt(r9);
            if (r15 >= r13) goto L21;
            if (r4 >= r6) goto L21;
            UnsafeUtil.Q(r4, (byte) r15);
            long r18 = r11;
            r4 = r4 + r11;
        L19:
            char r16 = r13;
        L40:
            r9 = r9 + 1;
            r13 = r16;
            r11 = r18;
            r3 = r3;
        L21:
            if (r15 < 2048) goto L23;
        L25:
            r18 = r11;
            if (r15 < 55296) goto L31;
            if (57343 < r15) goto L31;
        L29:
            r3 = r3;
            if (r4 > (r6 - 4)) goto L45;
            int r12 = r9 + 1;
            if (r12 == r8) goto L43;
            char r10 = r27.charAt(r12);
            if (Character.isSurrogatePair(r15, r10) == false) goto L41;
            int r17 = Character.toCodePoint(r15, r10);
            UnsafeUtil.Q(r4, (byte) ((r17 >>> 18) | 240));
            r16 = 128;
            UnsafeUtil.Q(r4 + r18, (byte) (((r17 >>> 12) & 63) | 128));
            long r19 = r4 + 3;
            UnsafeUtil.Q(r4 + 2, (byte) (((r17 >>> 6) & 63) | 128));
            r4 = r4 + 4;
            UnsafeUtil.Q(r19, (byte) ((r17 & 63) | 128));
            r9 = r12;
            goto L40
        L41:
            r9 = r12;
        L43:
            throw new UnpairedSurrogateException(r9 - 1, r8);
        L45:
            if (55296 > r15) goto L54;
            if (r15 > 57343) goto L54;
            int r5 = r9 + 1;
            if (r5 == r8) goto L52;
            if (Character.isSurrogatePair(r15, r27.charAt(r5)) == true) goto L54;
        L52:
            throw new UnpairedSurrogateException(r9, r8);
        L54:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        L31:
            if (r4 > (r6 - 3)) goto L29;
            UnsafeUtil.Q(r4, (byte) ((r15 >>> '\f') | 480));
            long r110 = r4 + 2;
            r3 = r3;
            UnsafeUtil.Q(r4 + r18, (byte) (((r15 >>> 6) & 63) | 128));
            r4 = r4 + 3;
            UnsafeUtil.Q(r110, (byte) ((r15 & '?') | 128));
            r16 = 128;
            goto L40
        L23:
            if (r4 > (r6 - 2)) goto L25;
            r18 = r11;
            long r111 = r4 + r18;
            UnsafeUtil.Q(r4, (byte) ((r15 >>> 6) | 960));
            r4 = r4 + 2;
            UnsafeUtil.Q(r111, (byte) ((r15 & '?') | r13));
            goto L19
        L55:
            Java8Compatibility.c(r28, (int) (r4 - r3));
            return;
        L58:
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int l(int r11, byte[] r12, int r13, int r14) {
            if (((r13 | r14) | (r12.length - r14)) < 0) goto L63;
            long r3 = r13;
            long r15 = r14;
            if (r11 == 0) goto L61;
            if (r3 < r15) goto L9;
            return r11;
        L9:
            byte r4 = (byte) r11;
            if (r4 >= (-32)) goto L19;
            if (r4 < (-62)) goto L17;
            long r6 = 1 + r3;
            if (UnsafeUtil.y(r12, r3) > (-65)) goto L17;
            r3 = r6;
        L17:
            return -1;
        L19:
            if (r4 >= (-16)) goto L39;
            byte r16 = (byte) (~(r11 >> 8));
            if (r16 != 0) goto L27;
            long r8 = r3 + 1;
            r16 = UnsafeUtil.y(r12, r3);
            if (r8 >= r15) goto L25;
            r3 = r8;
            goto L27
        L25:
            return Utf8.c(r4, r16);
        L27:
            if (r16 <= (-65)) goto L29;
        L38:
            return -1;
        L29:
            if (r4 != (-32)) goto L32;
            if (r16 < (-96)) goto L38;
        L32:
            if (r4 != (-19)) goto L34;
            if (r16 >= (-96)) goto L38;
        L34:
            long r5 = r3 + 1;
            if (UnsafeUtil.y(r12, r3) > (-65)) goto L38;
        L37:
            r3 = r5;
            goto L61
        L39:
            byte r7 = (byte) (~(r11 >> 8));
            if (r7 != 0) goto L46;
            long r9 = r3 + 1;
            r7 = UnsafeUtil.y(r12, r3);
            if (r9 >= r15) goto L44;
            byte r17 = 0;
            r3 = r9;
        L47:
            if (r17 != 0) goto L53;
            long r10 = r3 + 1;
            r17 = UnsafeUtil.y(r12, r3);
            if (r10 >= r15) goto L51;
            r3 = r10;
            goto L53
        L51:
            return Utf8.d(r4, r7, r17);
        L53:
            if (r7 <= (-65)) goto L55;
        L59:
            return -1;
        L55:
            if ((((r4 << 28) + (r7 + 112)) >> 30) != 0) goto L59;
            if (r17 > (-65)) goto L59;
            r5 = r3 + 1;
            if (UnsafeUtil.y(r12, r3) <= (-65)) goto L37;
        L44:
            return Utf8.c(r4, r7);
        L46:
            r17 = (byte) (r11 >> 16);
        L61:
            return r(r12, r3, (int) (r15 - r3));
        L63:
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r12.length), Integer.valueOf(r13), Integer.valueOf(r14)}));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int o(int r10, ByteBuffer r11, int r12, int r13) {
            if (((r12 | r13) | (r11.limit() - r13)) < 0) goto L61;
            long r3 = UnsafeUtil.k(r11) + ((long) r12);
            long r14 = ((long) (r13 - r12)) + r3;
            if (r10 == 0) goto L59;
            if (r3 < r14) goto L9;
            return r10;
        L9:
            byte r15 = (byte) r10;
            if (r15 >= (-32)) goto L19;
            if (r15 < (-62)) goto L17;
            long r5 = 1 + r3;
            if (UnsafeUtil.x(r3) > (-65)) goto L17;
        L16:
            r3 = r5;
        L17:
            return -1;
        L19:
            if (r15 >= (-16)) goto L37;
            byte r16 = (byte) (~(r10 >> 8));
            if (r16 != 0) goto L27;
            long r7 = r3 + 1;
            r16 = UnsafeUtil.x(r3);
            if (r7 >= r14) goto L25;
            r3 = r7;
            goto L27
        L25:
            return Utf8.c(r15, r16);
        L27:
            if (r16 <= (-65)) goto L29;
        L36:
            return -1;
        L29:
            if (r15 != (-32)) goto L32;
            if (r16 < (-96)) goto L36;
        L32:
            if (r15 != (-19)) goto L34;
            if (r16 >= (-96)) goto L36;
        L34:
            r5 = 1 + r3;
            if (UnsafeUtil.x(r3) <= (-65)) goto L16;
        L37:
            byte r4 = (byte) (~(r10 >> 8));
            if (r4 != 0) goto L44;
            long r8 = r3 + 1;
            r4 = UnsafeUtil.x(r3);
            if (r8 >= r14) goto L42;
            byte r17 = 0;
            r3 = r8;
        L45:
            if (r17 != 0) goto L51;
            long r9 = r3 + 1;
            r17 = UnsafeUtil.x(r3);
            if (r9 >= r14) goto L49;
            r3 = r9;
            goto L51
        L49:
            return Utf8.d(r15, r4, r17);
        L51:
            if (r4 <= (-65)) goto L53;
        L57:
            return -1;
        L53:
            if ((((r15 << 28) + (r4 + 112)) >> 30) != 0) goto L57;
            if (r17 > (-65)) goto L57;
            r5 = 1 + r3;
            if (UnsafeUtil.x(r3) <= (-65)) goto L16;
        L42:
            return Utf8.c(r15, r4);
        L44:
            r17 = (byte) (r10 >> 16);
        L59:
            return q(r3, (int) (r14 - r3));
        L61:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r11.limit()), Integer.valueOf(r12), Integer.valueOf(r13)}));
        }
    }

    static {
        if (UnsafeProcessor.p() == true) goto L5;
    L7:
        Processor r3 = new SafeProcessor();
    L8:
        f40744a = r3;
        return;
    L5:
        if (Android.c() == true) goto L7;
        r3 = new UnsafeProcessor();
        goto L8
    }

    static /* bridge */ /* synthetic */ int a(ByteBuffer r3, int r4, int r5) {
        return m(r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ int b(int r3) {
        return n(r3);
    }

    static /* bridge */ /* synthetic */ int c(int r3, int r4) {
        return o(r3, r4);
    }

    static /* bridge */ /* synthetic */ int d(int r3, int r4, int r5) {
        return p(r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ int e(ByteBuffer r3, int r4, int r5, int r6) {
        return q(r3, r4, r5, r6);
    }

    static /* bridge */ /* synthetic */ int f(byte[] r3, int r4, int r5) {
        return r(r3, r4, r5);
    }

    static String g(ByteBuffer r3, int r4, int r5) {
        return f40744a.a(r3, r4, r5);
    }

    static String h(byte[] r3, int r4, int r5) {
        return f40744a.b(r3, r4, r5);
    }

    static int i(String r3, byte[] r4, int r5, int r6) {
        return f40744a.e(r3, r4, r5, r6);
    }

    static void j(String r3, ByteBuffer r4) {
        f40744a.f(r3, r4);
    }

    static int k(String r5) {
        int r3 = r5.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L7;
        if (r5.charAt(r4) >= 128) goto L7;
        r4 = r4 + 1;
    L7:
        int r6 = r3;
    L8:
        if (r4 >= r3) goto L13;
        char r7 = r5.charAt(r4);
        if (r7 >= 2048) goto L12;
        r6 = r6 + ((127 - r7) >>> 31);
        r4 = r4 + 1;
        goto L8
    L12:
        r6 = r6 + l(r5, r4);
    L13:
        if (r6 < r3) goto L16;
        return r6;
    L16:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
    }

    private static int l(String r4, int r5) {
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
        throw new UnpairedSurrogateException(r5, r3);
    L17:
        return r6;
    }

    private static int m(ByteBuffer r5, int r6, int r7) {
        int r8 = r7 - 7;
        int r3 = r6;
    L3:
        if (r3 >= r8) goto L8;
        if ((r5.getLong(r3) & (-9187201950435737472L)) != 0) goto L8;
        r3 = r3 + 8;
    L8:
        return r3 - r6;
    }

    private static int n(int r3) {
        if (r3 <= (-12)) goto L6;
        return -1;
    L6:
        return r3;
    }

    private static int o(int r3, int r4) {
        if (r3 <= (-12)) goto L5;
        return -1;
    L5:
        if (r4 <= (-65)) goto L8;
        return -1;
    L8:
        return r3 ^ (r4 << 8);
    }

    private static int p(int r3, int r4, int r5) {
        if (r3 <= (-12)) goto L5;
        return -1;
    L5:
        if (r4 > (-65)) goto L12;
        if (r5 <= (-65)) goto L9;
        return -1;
    L9:
        return (r3 ^ (r4 << 8)) ^ (r5 << 16);
    L12:
        return -1;
    }

    private static int q(ByteBuffer r3, int r4, int r5, int r6) {
        if (r6 == 0) goto L14;
        if (r6 == 1) goto L12;
        if (r6 != 2) goto L10;
        return p(r4, r3.get(r5), r3.get(r5 + 1));
    L10:
        throw new AssertionError();
    L12:
        return o(r4, r3.get(r5));
    L14:
        return n(r4);
    }

    private static int r(byte[] r3, int r4, int r5) {
        byte r6 = r3[r4 - 1];
        int r7 = r5 - r4;
        if (r7 == 0) goto L15;
        if (r7 == 1) goto L13;
        if (r7 != 2) goto L11;
        return p(r6, r3[r4], r3[r4 + 1]);
    L11:
        throw new AssertionError();
    L13:
        return o(r6, r3[r4]);
    L15:
        return n(r6);
    }

    static boolean s(ByteBuffer r3) {
        return f40744a.i(r3, r3.position(), r3.remaining());
    }

    static boolean t(byte[] r3) {
        return f40744a.j(r3, 0, r3.length);
    }

    static boolean u(byte[] r3, int r4, int r5) {
        return f40744a.j(r3, r4, r5);
    }

    static int v(int r3, ByteBuffer r4, int r5, int r6) {
        return f40744a.k(r3, r4, r5, r6);
    }

    static int w(int r3, byte[] r4, int r5, int r6) {
        return f40744a.l(r3, r4, r5, r6);
    }
}
