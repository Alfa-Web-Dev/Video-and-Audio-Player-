package androidx.datastore.preferences.protobuf;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
final class Utf8 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    static final int COMPLETE = 0;
    static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final Processor processor = null;

    private static class DecodeUtil {
        private DecodeUtil() {
        }

        static /* synthetic */ void access$1000(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) throws InvalidProtocolBufferException {
            handleFourBytes(r3, r4, r5, r6, r7, r8);
        }

        static /* synthetic */ boolean access$400(byte r3) {
            return isOneByte(r3);
        }

        static /* synthetic */ void access$500(byte r3, char[] r4, int r5) {
            handleOneByte(r3, r4, r5);
        }

        static /* synthetic */ boolean access$600(byte r3) {
            return isTwoBytes(r3);
        }

        static /* synthetic */ void access$700(byte r3, byte r4, char[] r5, int r6) throws InvalidProtocolBufferException {
            handleTwoBytes(r3, r4, r5, r6);
        }

        static /* synthetic */ boolean access$800(byte r3) {
            return isThreeBytes(r3);
        }

        static /* synthetic */ void access$900(byte r3, byte r4, byte r5, char[] r6, int r7) throws InvalidProtocolBufferException {
            handleThreeBytes(r3, r4, r5, r6, r7);
        }

        private static void handleFourBytes(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(r4) == true) goto L13;
            if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L13;
            if (isNotTrailingByte(r5) == true) goto L13;
            if (isNotTrailingByte(r6) == true) goto L13;
            int r9 = ((((r3 & 7) << 18) | (trailingByteValue(r4) << 12)) | (trailingByteValue(r5) << 6)) | trailingByteValue(r6);
            r7[r8] = highSurrogate(r9);
            r7[r8 + 1] = lowSurrogate(r9);
            return;
        L13:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static void handleOneByte(byte r3, char[] r4, int r5) {
            r4[r5] = (char) r3;
        }

        private static void handleThreeBytes(byte r3, byte r4, byte r5, char[] r6, int r7) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(r4) == true) goto L15;
            if (r3 != (-32)) goto L8;
            if (r4 < (-96)) goto L15;
        L8:
            if (r3 != (-19)) goto L11;
            if (r4 >= (-96)) goto L15;
        L11:
            if (isNotTrailingByte(r5) == true) goto L15;
            r6[r7] = (char) ((((r3 & 15) << 12) | (trailingByteValue(r4) << 6)) | trailingByteValue(r5));
            return;
        L15:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static void handleTwoBytes(byte r3, byte r4, char[] r5, int r6) throws InvalidProtocolBufferException {
            if (r3 < (-62)) goto L9;
            if (isNotTrailingByte(r4) == true) goto L9;
            r5[r6] = (char) (((r3 & 31) << 6) | trailingByteValue(r4));
            return;
        L9:
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        private static char highSurrogate(int r3) {
            return (char) ((r3 >>> 10) + 55232);
        }

        private static boolean isNotTrailingByte(byte r3) {
            if (r3 <= (-65)) goto L6;
            return true;
        L6:
            return false;
        }

        private static boolean isOneByte(byte r3) {
            if (r3 < 0) goto L5;
            return true;
        L5:
            return false;
        }

        private static boolean isThreeBytes(byte r3) {
            if (r3 >= (-16)) goto L6;
            return true;
        L6:
            return false;
        }

        private static boolean isTwoBytes(byte r3) {
            if (r3 >= (-32)) goto L6;
            return true;
        L6:
            return false;
        }

        private static char lowSurrogate(int r3) {
            return (char) ((r3 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        }

        private static int trailingByteValue(byte r3) {
            return r3 & 63;
        }
    }

    static abstract class Processor {
        Processor() {
        }

        final String decodeUtf8(ByteBuffer r3, int r4, int r5) throws InvalidProtocolBufferException {
            if (r3.hasArray() == false) goto L7;
            int r6 = r3.arrayOffset();
            return decodeUtf8(r3.array(), r6 + r4, r5);
        L7:
            if (r3.isDirect() == false) goto L11;
            return decodeUtf8Direct(r3, r4, r5);
        L11:
            return decodeUtf8Default(r3, r4, r5);
        }

        abstract String decodeUtf8(byte[] r3, int r4, int r5) throws InvalidProtocolBufferException;

        final String decodeUtf8Default(ByteBuffer r8, int r9, int r10) throws InvalidProtocolBufferException {
            if (((r9 | r10) | ((r8.limit() - r9) - r10)) < 0) goto L42;
            int r3 = r9 + r10;
            char[] r5 = new char[r10];
            int r4 = 0;
        L5:
            if (r9 >= r3) goto L10;
            byte r6 = r8.get(r9);
            if (DecodeUtil.access$400(r6) == false) goto L10;
            r9 = r9 + 1;
            DecodeUtil.access$500(r6, r5, r4);
            r4 = r4 + 1;
        L10:
            int r7 = r4;
        L11:
            if (r9 >= r3) goto L40;
            int r11 = r9 + 1;
            byte r12 = r8.get(r9);
            if (DecodeUtil.access$400(r12) == true) goto L14;
            if (DecodeUtil.access$600(r12) == true) goto L23;
            if (DecodeUtil.access$800(r12) == true) goto L30;
            if (r11 >= (r3 - 2)) goto L38;
            byte r13 = r8.get(r11);
            int r14 = r9 + 3;
            byte r15 = r8.get(r9 + 2);
            r9 = r9 + 4;
            DecodeUtil.access$1000(r12, r13, r15, r8.get(r14), r5, r7);
            r7 = r7 + 2;
            goto L11
        L38:
            throw InvalidProtocolBufferException.invalidUtf8();
        L30:
            if (r11 >= (r3 - 1)) goto L33;
            int r16 = r9 + 2;
            r9 = r9 + 3;
            DecodeUtil.access$900(r12, r8.get(r11), r8.get(r16), r5, r7);
            r7 = r7 + 1;
            goto L11
        L33:
            throw InvalidProtocolBufferException.invalidUtf8();
        L23:
            if (r11 >= r3) goto L26;
            r9 = r9 + 2;
            DecodeUtil.access$700(r12, r8.get(r11), r5, r7);
            r7 = r7 + 1;
            goto L11
        L26:
            throw InvalidProtocolBufferException.invalidUtf8();
        L14:
            int r17 = r7 + 1;
            DecodeUtil.access$500(r12, r5, r7);
            int r18 = r11;
        L15:
            if (r18 >= r3) goto L20;
            byte r19 = r8.get(r18);
            if (DecodeUtil.access$400(r19) == false) goto L20;
            r18 = r18 + 1;
            DecodeUtil.access$500(r19, r5, r17);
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

        abstract String decodeUtf8Direct(ByteBuffer r3, int r4, int r5) throws InvalidProtocolBufferException;

        abstract int encodeUtf8(String r3, byte[] r4, int r5, int r6);

        final void encodeUtf8(String r5, ByteBuffer r6) {
            if (r6.hasArray() == false) goto L7;
            int r3 = r6.arrayOffset();
            Java8Compatibility.position(r6, Utf8.encode(r5, r6.array(), r6.position() + r3, r6.remaining()) - r3);
            return;
        L7:
            if (r6.isDirect() == false) goto L10;
            encodeUtf8Direct(r5, r6);
            return;
        L10:
            encodeUtf8Default(r5, r6);
        }

        final void encodeUtf8Default(String r9, ByteBuffer r10) {
            int r3 = r9.length();
            int r4 = r10.position();
            int r5 = 0;
        L4:
            if (r5 >= r3) goto L8;
            char r6 = r9.charAt(r5);     // Catch: IndexOutOfBoundsException -> L56
            if (r6 >= 128) goto L8;
            r10.put(r4 + r5, (byte) r6);     // Catch: IndexOutOfBoundsException -> L56
            r5 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L56
        L54:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r9.charAt(r5) + " at index " + (r10.position() + Math.max(r5, (r4 - r10.position()) + 1)));
        L8:
            if (r5 != r3) goto L11;
            Java8Compatibility.position(r10, r4 + r5);     // Catch: IndexOutOfBoundsException -> L56
            return;
        L11:
            r4 = r4 + r5;     // Catch: IndexOutOfBoundsException -> L56
        L12:
            if (r5 >= r3) goto L51;
            char r7 = r9.charAt(r5);     // Catch: IndexOutOfBoundsException -> L56
            if (r7 >= 128) goto L18;
            r10.put(r4, (byte) r7);     // Catch: IndexOutOfBoundsException -> L56
        L50:
            r5 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L56
            r4 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L56
            goto L12
        L18:
            if (r7 >= 2048) goto L24;
            int r8 = r4 + 1;
            r10.put(r4, (byte) ((r7 >>> 6) | 192));     // Catch: IndexOutOfBoundsException -> L22
            r10.put(r8, (byte) ((r7 & '?') | 128));     // Catch: IndexOutOfBoundsException -> L22
            r4 = r8;
        L22:
            r4 = r8;
            goto L54
        L24:
            if (r7 >= 55296) goto L26;
        L46:
            int r11 = r4 + 1;
            r10.put(r4, (byte) ((r7 >>> '\f') | 224));     // Catch: IndexOutOfBoundsException -> L22
            r4 = r4 + 2;
            r10.put(r11, (byte) (((r7 >>> 6) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L56
            r10.put(r4, (byte) ((r7 & '?') | 128));     // Catch: IndexOutOfBoundsException -> L56
            goto L50
        L26:
            if (57343 < r7) goto L46;
            int r12 = r5 + 1;
            if (r12 == r3) goto L45;
            char r13 = r9.charAt(r12);     // Catch: IndexOutOfBoundsException -> L55
            if (Character.isSurrogatePair(r7, r13) == false) goto L43;
            int r14 = Character.toCodePoint(r7, r13);     // Catch: IndexOutOfBoundsException -> L55
            int r15 = r4 + 1;
            r10.put(r4, (byte) ((r14 >>> 18) | 240));     // Catch: IndexOutOfBoundsException -> L42
            int r16 = r4 + 2;
            r10.put(r15, (byte) (((r14 >>> 12) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L41
            r4 = r4 + 3;
            r10.put(r16, (byte) (((r14 >>> 6) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L55
            r10.put(r4, (byte) ((r14 & 63) | 128));     // Catch: IndexOutOfBoundsException -> L55
            r5 = r12;
        L41:
            r5 = r12;
            r4 = r16;
        L42:
            r4 = r15;
            goto L40
        L43:
            r5 = r12;
        L40:
            r5 = r12;
        L45:
            throw new UnpairedSurrogateException(r5, r3);     // Catch: IndexOutOfBoundsException -> L56
        L51:
            Java8Compatibility.position(r10, r4);     // Catch: IndexOutOfBoundsException -> L56
        }

        abstract void encodeUtf8Direct(String r3, ByteBuffer r4);

        final boolean isValidUtf8(byte[] r3, int r4, int r5) {
            if (partialIsValidUtf8(0, r3, r4, r5) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        final int partialIsValidUtf8(int r3, ByteBuffer r4, int r5, int r6) {
            if (r4.hasArray() == false) goto L7;
            int r7 = r4.arrayOffset();
            return partialIsValidUtf8(r3, r4.array(), r5 + r7, r7 + r6);
        L7:
            if (r4.isDirect() == false) goto L11;
            return partialIsValidUtf8Direct(r3, r4, r5, r6);
        L11:
            return partialIsValidUtf8Default(r3, r4, r5, r6);
        }

        abstract int partialIsValidUtf8(int r3, byte[] r4, int r5, int r6);

        final int partialIsValidUtf8Default(int r7, ByteBuffer r8, int r9, int r10) {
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
            return Utf8.access$000(r3, r14);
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
            return Utf8.access$100(r3, r4, r18);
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
            return Utf8.access$000(r3, r4);
        L40:
            r16 = (byte) (r7 >> 16);
            r15 = r9;
        L55:
            return partialIsValidUtf8(r8, r9, r10);
        }

        abstract int partialIsValidUtf8Direct(int r3, ByteBuffer r4, int r5, int r6);

        final boolean isValidUtf8(ByteBuffer r3, int r4, int r5) {
            if (partialIsValidUtf8(0, r3, r4, r5) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        private static int partialIsValidUtf8(ByteBuffer r7, int r8, int r9) {
            int r10 = r8 + Utf8.access$200(r7, r8, r9);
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
            return Utf8.access$300(r7, r4, r3, r9 - r3);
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
            return Utf8.access$300(r7, r4, r3, r9 - r3);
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
    }

    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        private static int partialIsValidUtf8NonAscii(byte[] r7, int r8, int r9) {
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
            return Utf8.access$1100(r7, r3, r9);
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
            return Utf8.access$1100(r7, r3, r9);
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

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8(byte[] r8, int r9, int r10) throws InvalidProtocolBufferException {
            if (((r9 | r10) | ((r8.length - r9) - r10)) < 0) goto L42;
            int r3 = r9 + r10;
            char[] r5 = new char[r10];
            int r4 = 0;
        L5:
            if (r9 >= r3) goto L10;
            byte r6 = r8[r9];
            if (DecodeUtil.access$400(r6) == false) goto L10;
            r9 = r9 + 1;
            DecodeUtil.access$500(r6, r5, r4);
            r4 = r4 + 1;
        L10:
            int r7 = r4;
        L11:
            if (r9 >= r3) goto L40;
            int r11 = r9 + 1;
            byte r12 = r8[r9];
            if (DecodeUtil.access$400(r12) == true) goto L14;
            if (DecodeUtil.access$600(r12) == true) goto L23;
            if (DecodeUtil.access$800(r12) == true) goto L30;
            if (r11 >= (r3 - 2)) goto L38;
            byte r13 = r8[r11];
            int r14 = r9 + 3;
            byte r15 = r8[r9 + 2];
            r9 = r9 + 4;
            DecodeUtil.access$1000(r12, r13, r15, r8[r14], r5, r7);
            r7 = r7 + 2;
            goto L11
        L38:
            throw InvalidProtocolBufferException.invalidUtf8();
        L30:
            if (r11 >= (r3 - 1)) goto L33;
            int r16 = r9 + 2;
            r9 = r9 + 3;
            DecodeUtil.access$900(r12, r8[r11], r8[r16], r5, r7);
            r7 = r7 + 1;
            goto L11
        L33:
            throw InvalidProtocolBufferException.invalidUtf8();
        L23:
            if (r11 >= r3) goto L26;
            r9 = r9 + 2;
            DecodeUtil.access$700(r12, r8[r11], r5, r7);
            r7 = r7 + 1;
            goto L11
        L26:
            throw InvalidProtocolBufferException.invalidUtf8();
        L14:
            int r17 = r7 + 1;
            DecodeUtil.access$500(r12, r5, r7);
            int r18 = r11;
        L15:
            if (r18 >= r3) goto L20;
            byte r19 = r8[r18];
            if (DecodeUtil.access$400(r19) == false) goto L20;
            r18 = r18 + 1;
            DecodeUtil.access$500(r19, r5, r17);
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

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8Direct(ByteBuffer r3, int r4, int r5) throws InvalidProtocolBufferException {
            return decodeUtf8Default(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int encodeUtf8(String r8, byte[] r9, int r10, int r11) {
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
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r7 + " at index " + r13);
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

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        void encodeUtf8Direct(String r3, ByteBuffer r4) {
            encodeUtf8Default(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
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
            return Utf8.access$000(r3, r14);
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
            return Utf8.access$100(r3, r4, r18);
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
            return Utf8.access$000(r3, r4);
        L40:
            r16 = (byte) (r7 >> 16);
            r15 = r9;
        L55:
            return partialIsValidUtf8(r8, r9, r10);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int partialIsValidUtf8Direct(int r3, ByteBuffer r4, int r5, int r6) {
            return partialIsValidUtf8Default(r3, r4, r5, r6);
        }

        private static int partialIsValidUtf8(byte[] r3, int r4, int r5) {
        L2:
            if (r4 >= r5) goto L6;
            if (r3[r4] < 0) goto L6;
            r4 = r4 + 1;
        L6:
            if (r4 < r5) goto L10;
            return 0;
        L10:
            return partialIsValidUtf8NonAscii(r3, r4, r5);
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

        static boolean isAvailable() {
            if (UnsafeUtil.hasUnsafeArrayOperations() == true) goto L5;
            return false;
        L5:
            if (UnsafeUtil.hasUnsafeByteBufferOperations() == false) goto L10;
            return true;
        L10:
            return false;
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] r8, long r9, int r11) {
            int r3 = 0;
            if (r11 >= 16) goto L5;
            return 0;
        L5:
            int r4 = 8 - (((int) r9) & 7);
        L7:
            if (r3 >= r4) goto L12;
            long r5 = 1 + r9;
            if (UnsafeUtil.getByte(r8, r9) < 0) goto L10;
            r3 = r3 + 1;
            r9 = r5;
            goto L7
        L10:
            return r3;
        L12:
            int r6 = r3 + 8;
            if (r6 > r11) goto L18;
            if ((UnsafeUtil.getLong(r8, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + r9) & (-9187201950435737472L)) != 0) goto L18;
            r9 = r9 + 8;
            r3 = r6;
        L18:
            if (r3 >= r11) goto L23;
            long r7 = r9 + 1;
            if (UnsafeUtil.getByte(r8, r9) < 0) goto L21;
            r3 = r3 + 1;
            r9 = r7;
            goto L18
        L21:
            return r3;
        L23:
            return r11;
        }

        private static int unsafeIncompleteStateFor(byte[] r3, int r4, long r5, int r6) {
            if (r6 == 0) goto L14;
            if (r6 == 1) goto L12;
            if (r6 != 2) goto L10;
            return Utf8.access$100(r4, UnsafeUtil.getByte(r3, r5), UnsafeUtil.getByte(r3, r5 + 1));
        L10:
            throw new AssertionError();
        L12:
            return Utf8.access$000(r4, UnsafeUtil.getByte(r3, r5));
        L14:
            return Utf8.access$1200(r4);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8(byte[] r4, int r5, int r6) throws InvalidProtocolBufferException {
            Charset r3 = Internal.UTF_8;
            String r7 = new String(r4, r5, r6, r3);
            if (r7.indexOf(65533) >= 0) goto L6;
        L7:
            return r7;
        L6:
            if (Arrays.equals(r7.getBytes(r3), Arrays.copyOfRange(r4, r5, r6 + r5)) == true) goto L7;
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        String decodeUtf8Direct(ByteBuffer r21, int r22, int r23) throws InvalidProtocolBufferException {
            if (((r22 | r23) | ((r21.limit() - r22) - r23)) < 0) goto L46;
            long r3 = UnsafeUtil.addressOffset(r21) + ((long) r22);
            long r4 = ((long) r23) + r3;
            char[] r10 = new char[r23];
            int r5 = 0;
        L6:
            if (r3 >= r4) goto L11;
            byte r6 = UnsafeUtil.getByte(r3);
            if (DecodeUtil.access$400(r6) == false) goto L11;
            r3 = r3 + 1;
            DecodeUtil.access$500(r6, r10, r5);
            r5 = r5 + 1;
        L11:
            int r11 = r5;
        L13:
            if (r3 >= r4) goto L44;
            long r7 = r3 + 1;
            byte r8 = UnsafeUtil.getByte(r3);
            if (DecodeUtil.access$400(r8) == true) goto L16;
            if (DecodeUtil.access$600(r8) == true) goto L27;
            if (DecodeUtil.access$800(r8) == true) goto L34;
            if (r7 >= (r4 - 2)) goto L42;
            byte r9 = UnsafeUtil.getByte(r7);
            long r16 = r3 + 3;
            byte r12 = UnsafeUtil.getByte(2 + r3);
            r3 = r3 + 4;
            DecodeUtil.access$1000(r8, r9, r12, UnsafeUtil.getByte(r16), r10, r11);
            r11 = r11 + 2;
            goto L13
        L42:
            throw InvalidProtocolBufferException.invalidUtf8();
        L34:
            if (r7 >= (r4 - 1)) goto L37;
            long r14 = 2 + r3;
            r3 = r3 + 3;
            DecodeUtil.access$900(r8, UnsafeUtil.getByte(r7), UnsafeUtil.getByte(r14), r10, r11);
            r11 = r11 + 1;
            goto L13
        L37:
            throw InvalidProtocolBufferException.invalidUtf8();
        L27:
            if (r7 >= r4) goto L30;
            r3 = r3 + 2;
            DecodeUtil.access$700(r8, UnsafeUtil.getByte(r7), r10, r11);
            r11 = r11 + 1;
            goto L13
        L30:
            throw InvalidProtocolBufferException.invalidUtf8();
        L16:
            int r13 = r11 + 1;
            DecodeUtil.access$500(r8, r10, r11);
            long r15 = r7;
        L18:
            if (r15 >= r4) goto L23;
            byte r17 = UnsafeUtil.getByte(r15);
            if (DecodeUtil.access$400(r17) == false) goto L23;
            r15 = r15 + 1;
            DecodeUtil.access$500(r17, r10, r13);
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

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int encodeUtf8(String r24, byte[] r25, int r26, int r27) {
            long r4 = r26;
            long r6 = ((long) r27) + r4;
            int r8 = r24.length();
            if (r8 > r27) goto L58;
            if ((r25.length - r27) < r26) goto L58;
            int r3 = 0;
        L7:
            long r11 = 1;
            if (r3 >= r8) goto L12;
            char r13 = r24.charAt(r3);
            if (r13 >= 128) goto L12;
            UnsafeUtil.putByte(r25, r4, (byte) r13);
            r3 = r3 + 1;
            r4 = 1 + r4;
        L12:
            if (r3 == r8) goto L14;
        L15:
            if (r3 >= r8) goto L56;
            char r14 = r24.charAt(r3);
            if (r14 >= 128) goto L22;
            if (r4 >= r6) goto L22;
            UnsafeUtil.putByte(r25, r4, (byte) r14);
            long r19 = r6;
            long r28 = r11;
            r4 = r4 + r11;
        L41:
            r3 = r3 + 1;
            r11 = r28;
            r6 = r19;
        L22:
            if (r14 < 2048) goto L24;
        L26:
            r28 = r11;
            if (r14 < 55296) goto L32;
            if (57343 < r14) goto L32;
        L30:
            r19 = r6;
            if (r4 > (r19 - 4)) goto L45;
            int r12 = r3 + 1;
            if (r12 == r8) goto L44;
            char r5 = r24.charAt(r12);
            if (Character.isSurrogatePair(r14, r5) == false) goto L42;
            int r7 = Character.toCodePoint(r14, r5);
            UnsafeUtil.putByte(r25, r4, (byte) ((r7 >>> 18) | 240));
            UnsafeUtil.putByte(r25, r4 + r28, (byte) (((r7 >>> 12) & 63) | 128));
            long r9 = r4 + 3;
            UnsafeUtil.putByte(r25, r4 + 2, (byte) (((r7 >>> 6) & 63) | 128));
            r4 = r4 + 4;
            UnsafeUtil.putByte(r25, r9, (byte) ((r7 & 63) | 128));
            r3 = r12;
            goto L41
        L42:
            r3 = r12;
        L44:
            throw new UnpairedSurrogateException(r3 - 1, r8);
        L45:
            if (55296 > r14) goto L54;
            if (r14 > 57343) goto L54;
            int r10 = r3 + 1;
            if (r10 == r8) goto L52;
            if (Character.isSurrogatePair(r14, r24.charAt(r10)) == true) goto L54;
        L52:
            throw new UnpairedSurrogateException(r3, r8);
        L54:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r14 + " at index " + r4);
        L32:
            if (r4 > (r6 - 3)) goto L30;
            UnsafeUtil.putByte(r25, r4, (byte) ((r14 >>> '\f') | 480));
            long r15 = r4 + 2;
            r19 = r6;
            UnsafeUtil.putByte(r25, r4 + r28, (byte) (((r14 >>> 6) & 63) | 128));
            r4 = r4 + 3;
            UnsafeUtil.putByte(r25, r15, (byte) ((r14 & '?') | 128));
            goto L41
        L24:
            if (r4 > (r6 - 2)) goto L26;
            r28 = r11;
            long r16 = r4 + r28;
            UnsafeUtil.putByte(r25, r4, (byte) ((r14 >>> 6) | 960));
            r4 = r4 + 2;
            UnsafeUtil.putByte(r25, r16, (byte) ((r14 & '?') | 128));
            r19 = r6;
            goto L41
        L56:
            return (int) r4;
        L14:
            return (int) r4;
        L58:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r24.charAt(r8 - 1) + " at index " + (r26 + r27));
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        void encodeUtf8Direct(String r27, ByteBuffer r28) {
            long r3 = UnsafeUtil.addressOffset(r28);
            long r4 = ((long) r28.position()) + r3;
            long r6 = ((long) r28.limit()) + r3;
            int r8 = r27.length();
            if (r8 > (r6 - r4)) goto L57;
            int r9 = 0;
        L5:
            long r12 = 1;
            char r14 = 128;
            if (r9 >= r8) goto L10;
            char r15 = r27.charAt(r9);
            if (r15 >= 128) goto L10;
            UnsafeUtil.putByte(r4, (byte) r15);
            r9 = r9 + 1;
            r4 = 1 + r4;
        L10:
            if (r9 != r8) goto L13;
            Java8Compatibility.position(r28, (int) (r4 - r3));
            return;
        L13:
            if (r9 >= r8) goto L54;
            char r16 = r27.charAt(r9);
            if (r16 < r14) goto L17;
        L19:
            long r17 = r12;
            if (r16 >= 2048) goto L26;
            if (r4 > (r6 - 2)) goto L26;
            long r13 = r4 + r17;
            UnsafeUtil.putByte(r4, (byte) ((r16 >>> 6) | 960));
            r4 = r4 + 2;
            UnsafeUtil.putByte(r13, (byte) ((r16 & '?') | 128));
        L24:
            char r5 = 128;
        L40:
            r9 = r9 + 1;
            r14 = r5;
            r12 = r17;
            r3 = r3;
            r6 = r6;
        L26:
            if (r16 < 55296) goto L31;
            if (57343 < r16) goto L31;
        L29:
            r3 = r3;
            r6 = r6;
            if (r4 > (r6 - 4)) goto L44;
            int r7 = r9 + 1;
            if (r7 == r8) goto L43;
            char r10 = r27.charAt(r7);
            if (Character.isSurrogatePair(r16, r10) == false) goto L41;
            int r11 = Character.toCodePoint(r16, r10);
            UnsafeUtil.putByte(r4, (byte) ((r11 >>> 18) | 240));
            r5 = 128;
            UnsafeUtil.putByte(r4 + r17, (byte) (((r11 >>> 12) & 63) | 128));
            long r18 = r4 + 3;
            UnsafeUtil.putByte(r4 + 2, (byte) (((r11 >>> 6) & 63) | 128));
            r4 = r4 + 4;
            UnsafeUtil.putByte(r18, (byte) ((r11 & 63) | 128));
            r9 = r7;
            goto L40
        L41:
            r9 = r7;
        L43:
            throw new UnpairedSurrogateException(r9 - 1, r8);
        L44:
            if (55296 > r16) goto L53;
            if (r16 > 57343) goto L53;
            int r19 = r9 + 1;
            if (r19 == r8) goto L51;
            if (Character.isSurrogatePair(r16, r27.charAt(r19)) == true) goto L53;
        L51:
            throw new UnpairedSurrogateException(r9, r8);
        L53:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r16 + " at index " + r4);
        L31:
            if (r4 > (r6 - 3)) goto L29;
            UnsafeUtil.putByte(r4, (byte) ((r16 >>> '\f') | 480));
            long r20 = r4 + 2;
            UnsafeUtil.putByte(r4 + r17, (byte) (((r16 >>> 6) & 63) | 128));
            r4 = r4 + 3;
            UnsafeUtil.putByte(r20, (byte) ((r16 & '?') | 128));
            goto L24
        L17:
            if (r4 >= r6) goto L19;
            UnsafeUtil.putByte(r4, (byte) r16);
            r3 = r3;
            r6 = r6;
            r5 = r14;
            r4 = r4 + r12;
            r17 = r12;
            goto L40
        L54:
            Java8Compatibility.position(r28, (int) (r4 - r3));
            return;
        L57:
            throw new ArrayIndexOutOfBoundsException("Failed writing " + r27.charAt(r8 - 1) + " at index " + r28.limit());
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int partialIsValidUtf8(int r11, byte[] r12, int r13, int r14) {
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
            if (UnsafeUtil.getByte(r12, r3) > (-65)) goto L17;
            r3 = r6;
        L17:
            return -1;
        L19:
            if (r4 >= (-16)) goto L39;
            byte r16 = (byte) (~(r11 >> 8));
            if (r16 != 0) goto L27;
            long r8 = r3 + 1;
            r16 = UnsafeUtil.getByte(r12, r3);
            if (r8 >= r15) goto L25;
            r3 = r8;
            goto L27
        L25:
            return Utf8.access$000(r4, r16);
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
            if (UnsafeUtil.getByte(r12, r3) > (-65)) goto L38;
        L37:
            r3 = r5;
            goto L61
        L39:
            byte r7 = (byte) (~(r11 >> 8));
            if (r7 != 0) goto L46;
            long r9 = r3 + 1;
            r7 = UnsafeUtil.getByte(r12, r3);
            if (r9 >= r15) goto L44;
            byte r17 = 0;
            r3 = r9;
        L47:
            if (r17 != 0) goto L53;
            long r10 = r3 + 1;
            r17 = UnsafeUtil.getByte(r12, r3);
            if (r10 >= r15) goto L51;
            r3 = r10;
            goto L53
        L51:
            return Utf8.access$100(r4, r7, r17);
        L53:
            if (r7 <= (-65)) goto L55;
        L59:
            return -1;
        L55:
            if ((((r4 << 28) + (r7 + 112)) >> 30) != 0) goto L59;
            if (r17 > (-65)) goto L59;
            r5 = r3 + 1;
            if (UnsafeUtil.getByte(r12, r3) <= (-65)) goto L37;
        L44:
            return Utf8.access$000(r4, r7);
        L46:
            r17 = (byte) (r11 >> 16);
        L61:
            return partialIsValidUtf8(r12, r3, (int) (r15 - r3));
        L63:
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r12.length), Integer.valueOf(r13), Integer.valueOf(r14)}));
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        int partialIsValidUtf8Direct(int r10, ByteBuffer r11, int r12, int r13) {
            if (((r12 | r13) | (r11.limit() - r13)) < 0) goto L61;
            long r3 = UnsafeUtil.addressOffset(r11) + ((long) r12);
            long r14 = ((long) (r13 - r12)) + r3;
            if (r10 == 0) goto L59;
            if (r3 < r14) goto L9;
            return r10;
        L9:
            byte r15 = (byte) r10;
            if (r15 >= (-32)) goto L19;
            if (r15 < (-62)) goto L17;
            long r5 = 1 + r3;
            if (UnsafeUtil.getByte(r3) > (-65)) goto L17;
        L16:
            r3 = r5;
        L17:
            return -1;
        L19:
            if (r15 >= (-16)) goto L37;
            byte r16 = (byte) (~(r10 >> 8));
            if (r16 != 0) goto L27;
            long r7 = r3 + 1;
            r16 = UnsafeUtil.getByte(r3);
            if (r7 >= r14) goto L25;
            r3 = r7;
            goto L27
        L25:
            return Utf8.access$000(r15, r16);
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
            if (UnsafeUtil.getByte(r3) <= (-65)) goto L16;
        L37:
            byte r4 = (byte) (~(r10 >> 8));
            if (r4 != 0) goto L44;
            long r8 = r3 + 1;
            r4 = UnsafeUtil.getByte(r3);
            if (r8 >= r14) goto L42;
            byte r17 = 0;
            r3 = r8;
        L45:
            if (r17 != 0) goto L51;
            long r9 = r3 + 1;
            r17 = UnsafeUtil.getByte(r3);
            if (r9 >= r14) goto L49;
            r3 = r9;
            goto L51
        L49:
            return Utf8.access$100(r15, r4, r17);
        L51:
            if (r4 <= (-65)) goto L53;
        L57:
            return -1;
        L53:
            if ((((r15 << 28) + (r4 + 112)) >> 30) != 0) goto L57;
            if (r17 > (-65)) goto L57;
            r5 = 1 + r3;
            if (UnsafeUtil.getByte(r3) <= (-65)) goto L16;
        L42:
            return Utf8.access$000(r15, r4);
        L44:
            r17 = (byte) (r10 >> 16);
        L59:
            return partialIsValidUtf8(r3, (int) (r14 - r3));
        L61:
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r11.limit()), Integer.valueOf(r12), Integer.valueOf(r13)}));
        }

        private static int unsafeEstimateConsecutiveAscii(long r5, int r7) {
            if (r7 >= 16) goto L6;
            return 0;
        L6:
            int r3 = (int) ((-r5) & 7);
            int r4 = r3;
        L7:
            if (r4 <= 0) goto L13;
            long r6 = 1 + r5;
            if (UnsafeUtil.getByte(r5) < 0) goto L11;
            r4 = r4 - 1;
            r5 = r6;
            goto L7
        L11:
            return r3 - r4;
        L13:
            int r8 = r7 - r3;
        L15:
            if (r8 < 8) goto L20;
            if ((UnsafeUtil.getLong(r5) & (-9187201950435737472L)) != 0) goto L20;
            r5 = r5 + 8;
            r8 = r8 - 8;
        L20:
            return r7 - r8;
        }

        private static int unsafeIncompleteStateFor(long r3, int r4, int r5) {
            if (r5 == 0) goto L14;
            if (r5 == 1) goto L12;
            if (r5 != 2) goto L10;
            return Utf8.access$100(r4, UnsafeUtil.getByte(r3), UnsafeUtil.getByte(r3 + 1));
        L10:
            throw new AssertionError();
        L12:
            return Utf8.access$000(r4, UnsafeUtil.getByte(r3));
        L14:
            return Utf8.access$1200(r4);
        }

        private static int partialIsValidUtf8(byte[] r10, long r11, int r13) {
            int r3 = unsafeEstimateConsecutiveAscii(r10, r11, r13);
            int r14 = r13 - r3;
            long r12 = r11 + ((long) r3);
        L3:
            byte r4 = 0;
        L5:
            if (r14 <= 0) goto L10;
            long r5 = r12 + 1;
            r4 = UnsafeUtil.getByte(r10, r12);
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
            byte r8 = UnsafeUtil.getByte(r10, r12);
            if (r8 > (-65)) goto L52;
            if ((((r4 << 28) + (r8 + 112)) >> 30) != 0) goto L52;
            long r9 = 2 + r12;
            if (UnsafeUtil.getByte(r10, r7) > (-65)) goto L52;
            r12 = r12 + 3;
            if (UnsafeUtil.getByte(r10, r9) <= (-65)) goto L3;
        L52:
            return -1;
        L43:
            return unsafeIncompleteStateFor(r10, r4, r12, r6);
        L26:
            if (r6 < 2) goto L28;
            r14 = r14 - 3;
            long r15 = 1 + r12;
            byte r16 = UnsafeUtil.getByte(r10, r12);
            if (r16 > (-65)) goto L39;
            if (r4 != (-32)) goto L35;
            if (r16 < (-96)) goto L39;
        L35:
            if (r4 != (-19)) goto L37;
            if (r16 >= (-96)) goto L39;
        L37:
            r12 = r12 + 2;
            if (UnsafeUtil.getByte(r10, r15) <= (-65)) goto L3;
        L39:
            return -1;
        L28:
            return unsafeIncompleteStateFor(r10, r4, r12, r6);
        L14:
            if (r6 == 0) goto L15;
            r14 = r14 - 2;
            if (r4 < (-62)) goto L22;
            long r17 = 1 + r12;
            if (UnsafeUtil.getByte(r10, r12) > (-65)) goto L22;
            r12 = r17;
        L22:
            return -1;
        L15:
            return r4;
        L11:
            return 0;
        }

        private static int partialIsValidUtf8(long r10, int r12) {
            int r3 = unsafeEstimateConsecutiveAscii(r10, r12);
            long r11 = r10 + ((long) r3);
            int r13 = r12 - r3;
        L3:
            byte r4 = 0;
        L5:
            if (r13 <= 0) goto L10;
            long r5 = r11 + 1;
            r4 = UnsafeUtil.getByte(r11);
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
            byte r8 = UnsafeUtil.getByte(r11);
            if (r8 > (-65)) goto L52;
            if ((((r4 << 28) + (r8 + 112)) >> 30) != 0) goto L52;
            long r9 = 2 + r11;
            if (UnsafeUtil.getByte(r7) > (-65)) goto L52;
            r11 = r11 + 3;
            if (UnsafeUtil.getByte(r9) <= (-65)) goto L3;
        L52:
            return -1;
        L43:
            return unsafeIncompleteStateFor(r11, r4, r6);
        L26:
            if (r6 < 2) goto L28;
            r13 = r13 - 3;
            long r14 = 1 + r11;
            byte r15 = UnsafeUtil.getByte(r11);
            if (r15 > (-65)) goto L39;
            if (r4 != (-32)) goto L35;
            if (r15 < (-96)) goto L39;
        L35:
            if (r4 != (-19)) goto L37;
            if (r15 >= (-96)) goto L39;
        L37:
            r11 = r11 + 2;
            if (UnsafeUtil.getByte(r14) <= (-65)) goto L3;
        L39:
            return -1;
        L28:
            return unsafeIncompleteStateFor(r11, r4, r6);
        L14:
            if (r6 == 0) goto L15;
            r13 = r13 - 2;
            if (r4 < (-62)) goto L22;
            long r16 = 1 + r11;
            if (UnsafeUtil.getByte(r11) > (-65)) goto L22;
            r11 = r16;
        L22:
            return -1;
        L15:
            return r4;
        L11:
            return 0;
        }
    }

    static {
        if (UnsafeProcessor.isAvailable() == true) goto L5;
    L7:
        Processor r3 = new SafeProcessor();
    L8:
        processor = r3;
        return;
    L5:
        if (Android.isOnAndroidDevice() == true) goto L7;
        r3 = new UnsafeProcessor();
        goto L8
    }

    private Utf8() {
    }

    static /* synthetic */ int access$000(int r3, int r4) {
        return incompleteStateFor(r3, r4);
    }

    static /* synthetic */ int access$100(int r3, int r4, int r5) {
        return incompleteStateFor(r3, r4, r5);
    }

    static /* synthetic */ int access$1100(byte[] r3, int r4, int r5) {
        return incompleteStateFor(r3, r4, r5);
    }

    static /* synthetic */ int access$1200(int r3) {
        return incompleteStateFor(r3);
    }

    static /* synthetic */ int access$200(ByteBuffer r3, int r4, int r5) {
        return estimateConsecutiveAscii(r3, r4, r5);
    }

    static /* synthetic */ int access$300(ByteBuffer r3, int r4, int r5, int r6) {
        return incompleteStateFor(r3, r4, r5, r6);
    }

    static String decodeUtf8(ByteBuffer r3, int r4, int r5) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(r3, r4, r5);
    }

    static int encode(String r3, byte[] r4, int r5, int r6) {
        return processor.encodeUtf8(r3, r4, r5, r6);
    }

    static void encodeUtf8(String r3, ByteBuffer r4) {
        processor.encodeUtf8(r3, r4);
    }

    static int encodedLength(String r5) {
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
        r6 = r6 + encodedLengthGeneral(r5, r4);
    L13:
        if (r6 < r3) goto L16;
        return r6;
    L16:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
    }

    private static int encodedLengthGeneral(String r4, int r5) {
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

    private static int estimateConsecutiveAscii(ByteBuffer r5, int r6, int r7) {
        int r8 = r7 - 7;
        int r3 = r6;
    L3:
        if (r3 >= r8) goto L8;
        if ((r5.getLong(r3) & (-9187201950435737472L)) != 0) goto L8;
        r3 = r3 + 8;
    L8:
        return r3 - r6;
    }

    private static int incompleteStateFor(int r3) {
        if (r3 <= (-12)) goto L6;
        return -1;
    L6:
        return r3;
    }

    static boolean isValidUtf8(byte[] r3) {
        return processor.isValidUtf8(r3, 0, r3.length);
    }

    static int partialIsValidUtf8(int r3, byte[] r4, int r5, int r6) {
        return processor.partialIsValidUtf8(r3, r4, r5, r6);
    }

    static String decodeUtf8(byte[] r3, int r4, int r5) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(r3, r4, r5);
    }

    private static int incompleteStateFor(int r3, int r4) {
        if (r3 <= (-12)) goto L5;
        return -1;
    L5:
        if (r4 <= (-65)) goto L8;
        return -1;
    L8:
        return r3 ^ (r4 << 8);
    }

    static boolean isValidUtf8(byte[] r3, int r4, int r5) {
        return processor.isValidUtf8(r3, r4, r5);
    }

    static int partialIsValidUtf8(int r3, ByteBuffer r4, int r5, int r6) {
        return processor.partialIsValidUtf8(r3, r4, r5, r6);
    }

    private static int incompleteStateFor(int r3, int r4, int r5) {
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

    static boolean isValidUtf8(ByteBuffer r3) {
        return processor.isValidUtf8(r3, r3.position(), r3.remaining());
    }

    private static int incompleteStateFor(byte[] r3, int r4, int r5) {
        byte r6 = r3[r4 - 1];
        int r7 = r5 - r4;
        if (r7 == 0) goto L15;
        if (r7 == 1) goto L13;
        if (r7 != 2) goto L11;
        return incompleteStateFor(r6, r3[r4], r3[r4 + 1]);
    L11:
        throw new AssertionError();
    L13:
        return incompleteStateFor(r6, r3[r4]);
    L15:
        return incompleteStateFor(r6);
    }

    private static int incompleteStateFor(ByteBuffer r3, int r4, int r5, int r6) {
        if (r6 == 0) goto L14;
        if (r6 == 1) goto L12;
        if (r6 != 2) goto L10;
        return incompleteStateFor(r4, r3.get(r5), r3.get(r5 + 1));
    L10:
        throw new AssertionError();
    L12:
        return incompleteStateFor(r4, r3.get(r5));
    L14:
        return incompleteStateFor(r4);
    }
}
