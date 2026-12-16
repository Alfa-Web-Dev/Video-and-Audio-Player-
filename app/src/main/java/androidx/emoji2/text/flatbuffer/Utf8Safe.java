package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public final class Utf8Safe extends Utf8 {

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    public Utf8Safe() {
    }

    private static int computeEncodedLength(CharSequence r5) {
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

    public static String decodeUtf8Array(byte[] r7, int r8, int r9) {
        if (((r8 | r9) | ((r7.length - r8) - r9)) < 0) goto L42;
        int r3 = r8 + r9;
        char[] r5 = new char[r9];
        int r4 = 0;
    L5:
        if (r8 >= r3) goto L10;
        byte r6 = r7[r8];
        if (Utf8.DecodeUtil.isOneByte(r6) == false) goto L10;
        r8 = r8 + 1;
        Utf8.DecodeUtil.handleOneByte(r6, r5, r4);
        r4 = r4 + 1;
    L10:
        int r10 = r4;
    L11:
        if (r8 >= r3) goto L40;
        int r11 = r8 + 1;
        byte r12 = r7[r8];
        if (Utf8.DecodeUtil.isOneByte(r12) == true) goto L14;
        if (Utf8.DecodeUtil.isTwoBytes(r12) == true) goto L23;
        if (Utf8.DecodeUtil.isThreeBytes(r12) == true) goto L30;
        if (r11 >= (r3 - 2)) goto L38;
        byte r13 = r7[r11];
        int r14 = r8 + 3;
        byte r15 = r7[r8 + 2];
        r8 = r8 + 4;
        Utf8.DecodeUtil.handleFourBytes(r12, r13, r15, r7[r14], r5, r10);
        r10 = r10 + 2;
        goto L11
    L38:
        throw new IllegalArgumentException("Invalid UTF-8");
    L30:
        if (r11 >= (r3 - 1)) goto L33;
        int r16 = r8 + 2;
        r8 = r8 + 3;
        Utf8.DecodeUtil.handleThreeBytes(r12, r7[r11], r7[r16], r5, r10);
        r10 = r10 + 1;
        goto L11
    L33:
        throw new IllegalArgumentException("Invalid UTF-8");
    L23:
        if (r11 >= r3) goto L26;
        r8 = r8 + 2;
        Utf8.DecodeUtil.handleTwoBytes(r12, r7[r11], r5, r10);
        r10 = r10 + 1;
        goto L11
    L26:
        throw new IllegalArgumentException("Invalid UTF-8");
    L14:
        int r17 = r10 + 1;
        Utf8.DecodeUtil.handleOneByte(r12, r5, r10);
        int r18 = r11;
    L15:
        if (r18 >= r3) goto L20;
        byte r19 = r7[r18];
        if (Utf8.DecodeUtil.isOneByte(r19) == false) goto L20;
        r18 = r18 + 1;
        Utf8.DecodeUtil.handleOneByte(r19, r5, r17);
        r17 = r17 + 1;
    L20:
        r10 = r17;
        r8 = r18;
        goto L11
    L40:
        return new String(r5, 0, r10);
    L42:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r7.length), Integer.valueOf(r8), Integer.valueOf(r9)}));
    }

    public static String decodeUtf8Buffer(ByteBuffer r7, int r8, int r9) {
        if (((r8 | r9) | ((r7.limit() - r8) - r9)) < 0) goto L42;
        int r3 = r8 + r9;
        char[] r5 = new char[r9];
        int r4 = 0;
    L5:
        if (r8 >= r3) goto L10;
        byte r6 = r7.get(r8);
        if (Utf8.DecodeUtil.isOneByte(r6) == false) goto L10;
        r8 = r8 + 1;
        Utf8.DecodeUtil.handleOneByte(r6, r5, r4);
        r4 = r4 + 1;
    L10:
        int r10 = r4;
    L11:
        if (r8 >= r3) goto L40;
        int r11 = r8 + 1;
        byte r12 = r7.get(r8);
        if (Utf8.DecodeUtil.isOneByte(r12) == true) goto L14;
        if (Utf8.DecodeUtil.isTwoBytes(r12) == true) goto L23;
        if (Utf8.DecodeUtil.isThreeBytes(r12) == true) goto L30;
        if (r11 >= (r3 - 2)) goto L38;
        byte r13 = r7.get(r11);
        int r14 = r8 + 3;
        byte r15 = r7.get(r8 + 2);
        r8 = r8 + 4;
        Utf8.DecodeUtil.handleFourBytes(r12, r13, r15, r7.get(r14), r5, r10);
        r10 = r10 + 2;
        goto L11
    L38:
        throw new IllegalArgumentException("Invalid UTF-8");
    L30:
        if (r11 >= (r3 - 1)) goto L33;
        int r16 = r8 + 2;
        r8 = r8 + 3;
        Utf8.DecodeUtil.handleThreeBytes(r12, r7.get(r11), r7.get(r16), r5, r10);
        r10 = r10 + 1;
        goto L11
    L33:
        throw new IllegalArgumentException("Invalid UTF-8");
    L23:
        if (r11 >= r3) goto L26;
        r8 = r8 + 2;
        Utf8.DecodeUtil.handleTwoBytes(r12, r7.get(r11), r5, r10);
        r10 = r10 + 1;
        goto L11
    L26:
        throw new IllegalArgumentException("Invalid UTF-8");
    L14:
        int r17 = r10 + 1;
        Utf8.DecodeUtil.handleOneByte(r12, r5, r10);
        int r18 = r11;
    L15:
        if (r18 >= r3) goto L20;
        byte r19 = r7.get(r18);
        if (Utf8.DecodeUtil.isOneByte(r19) == false) goto L20;
        r18 = r18 + 1;
        Utf8.DecodeUtil.handleOneByte(r19, r5, r17);
        r17 = r17 + 1;
    L20:
        r10 = r17;
        r8 = r18;
        goto L11
    L40:
        return new String(r5, 0, r10);
    L42:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r7.limit()), Integer.valueOf(r8), Integer.valueOf(r9)}));
    }

    private static int encodeUtf8Array(CharSequence r7, byte[] r8, int r9, int r10) {
        int r3 = r7.length();
        int r11 = r10 + r9;
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L10;
        int r5 = r4 + r9;
        if (r5 >= r11) goto L10;
        char r6 = r7.charAt(r4);
        if (r6 >= 128) goto L10;
        r8[r5] = (byte) r6;
        r4 = r4 + 1;
    L10:
        if (r4 == r3) goto L12;
        int r12 = r9 + r4;
    L14:
        if (r4 >= r3) goto L51;
        char r13 = r7.charAt(r4);
        if (r13 >= 128) goto L20;
        if (r12 >= r11) goto L20;
        r8[r12] = (byte) r13;
        r12 = r12 + 1;
    L37:
        r4 = r4 + 1;
    L20:
        if (r13 >= 2048) goto L25;
        if (r12 > (r11 - 2)) goto L25;
        int r14 = r12 + 1;
        r8[r12] = (byte) ((r13 >>> 6) | 960);
        r12 = r12 + 2;
        r8[r14] = (byte) ((r13 & '?') | 128);
    L25:
        if (r13 < 55296) goto L28;
        if (57343 < r13) goto L28;
    L31:
        if (r12 > (r11 - 4)) goto L41;
        int r15 = r4 + 1;
        if (r15 == r7.length()) goto L40;
        char r16 = r7.charAt(r15);
        if (Character.isSurrogatePair(r13, r16) == false) goto L38;
        int r17 = Character.toCodePoint(r13, r16);
        r8[r12] = (byte) ((r17 >>> 18) | 240);
        r8[r12 + 1] = (byte) (((r17 >>> 12) & 63) | 128);
        int r18 = r12 + 3;
        r8[r12 + 2] = (byte) (((r17 >>> 6) & 63) | 128);
        r12 = r12 + 4;
        r8[r18] = (byte) ((r17 & 63) | 128);
        r4 = r15;
        goto L37
    L38:
        r4 = r15;
    L40:
        throw new UnpairedSurrogateException(r4 - 1, r3);
    L41:
        if (55296 > r13) goto L50;
        if (r13 > 57343) goto L50;
        int r19 = r4 + 1;
        if (r19 == r7.length()) goto L48;
        if (Character.isSurrogatePair(r13, r7.charAt(r19)) == true) goto L50;
    L48:
        throw new UnpairedSurrogateException(r4, r3);
    L50:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r13 + " at index " + r12);
    L28:
        if (r12 > (r11 - 3)) goto L31;
        r8[r12] = (byte) ((r13 >>> '\f') | 480);
        int r20 = r12 + 2;
        r8[r12 + 1] = (byte) (((r13 >>> 6) & 63) | 128);
        r12 = r12 + 3;
        r8[r20] = (byte) ((r13 & '?') | 128);
        goto L37
    L51:
        return r12;
    L12:
        return r9 + r3;
    }

    private static void encodeUtf8Buffer(CharSequence r8, ByteBuffer r9) {
        int r3 = r8.length();
        int r4 = r9.position();
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L8;
        char r6 = r8.charAt(r5);     // Catch: IndexOutOfBoundsException -> L56
        if (r6 >= 128) goto L8;
        r9.put(r4 + r5, (byte) r6);     // Catch: IndexOutOfBoundsException -> L56
        r5 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L56
    L54:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r8.charAt(r5) + " at index " + (r9.position() + Math.max(r5, (r4 - r9.position()) + 1)));
    L8:
        if (r5 != r3) goto L11;
        r9.position(r4 + r5);     // Catch: IndexOutOfBoundsException -> L56
        return;
    L11:
        r4 = r4 + r5;     // Catch: IndexOutOfBoundsException -> L56
    L12:
        if (r5 >= r3) goto L51;
        char r7 = r8.charAt(r5);     // Catch: IndexOutOfBoundsException -> L56
        if (r7 >= 128) goto L18;
        r9.put(r4, (byte) r7);     // Catch: IndexOutOfBoundsException -> L56
    L50:
        r5 = r5 + 1;     // Catch: IndexOutOfBoundsException -> L56
        r4 = r4 + 1;     // Catch: IndexOutOfBoundsException -> L56
        goto L12
    L18:
        if (r7 >= 2048) goto L24;
        int r10 = r4 + 1;
        r9.put(r4, (byte) ((r7 >>> 6) | 192));     // Catch: IndexOutOfBoundsException -> L22
        r9.put(r10, (byte) ((r7 & '?') | 128));     // Catch: IndexOutOfBoundsException -> L22
        r4 = r10;
    L22:
        r4 = r10;
        goto L54
    L24:
        if (r7 >= 55296) goto L26;
    L46:
        int r11 = r4 + 1;
        r9.put(r4, (byte) ((r7 >>> '\f') | 224));     // Catch: IndexOutOfBoundsException -> L22
        r4 = r4 + 2;
        r9.put(r11, (byte) (((r7 >>> 6) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L56
        r9.put(r4, (byte) ((r7 & '?') | 128));     // Catch: IndexOutOfBoundsException -> L56
        goto L50
    L26:
        if (57343 < r7) goto L46;
        int r12 = r5 + 1;
        if (r12 == r3) goto L45;
        char r13 = r8.charAt(r12);     // Catch: IndexOutOfBoundsException -> L55
        if (Character.isSurrogatePair(r7, r13) == false) goto L43;
        int r14 = Character.toCodePoint(r7, r13);     // Catch: IndexOutOfBoundsException -> L55
        int r15 = r4 + 1;
        r9.put(r4, (byte) ((r14 >>> 18) | 240));     // Catch: IndexOutOfBoundsException -> L42
        int r16 = r4 + 2;
        r9.put(r15, (byte) (((r14 >>> 12) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L41
        r4 = r4 + 3;
        r9.put(r16, (byte) (((r14 >>> 6) & 63) | 128));     // Catch: IndexOutOfBoundsException -> L55
        r9.put(r4, (byte) ((r14 & 63) | 128));     // Catch: IndexOutOfBoundsException -> L55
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
        r9.position(r4);     // Catch: IndexOutOfBoundsException -> L56
    }

    private static int encodedLengthGeneral(CharSequence r4, int r5) {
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

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public String decodeUtf8(ByteBuffer r3, int r4, int r5) throws IllegalArgumentException {
        if (r3.hasArray() == false) goto L7;
        return decodeUtf8Array(r3.array(), r3.arrayOffset() + r4, r5);
    L7:
        return decodeUtf8Buffer(r3, r4, r5);
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public void encodeUtf8(CharSequence r5, ByteBuffer r6) {
        if (r6.hasArray() == false) goto L6;
        int r3 = r6.arrayOffset();
        r6.position(encodeUtf8Array(r5, r6.array(), r6.position() + r3, r6.remaining()) - r3);
        return;
    L6:
        encodeUtf8Buffer(r5, r6);
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public int encodedLength(CharSequence r3) {
        return computeEncodedLength(r3);
    }
}
