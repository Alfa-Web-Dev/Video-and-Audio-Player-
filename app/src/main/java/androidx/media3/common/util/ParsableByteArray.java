package androidx.media3.common.util;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedBytes;
import com.google.common.primitives.UnsignedInts;
import com.google.errorprone.annotations.CheckReturnValue;
import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.message.TokenParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
@UnstableApi
public final class ParsableByteArray {
    private static final char[] CR_AND_LF = null;
    public static final int INVALID_CODE_POINT = 1114112;
    private static final char[] LF = null;
    private static final ImmutableSet<Charset> SUPPORTED_CHARSETS_FOR_READLINE = null;
    private static final AtomicBoolean shouldEnforceLimitOnLegacyMethods = null;
    private byte[] data;
    private int limit;
    private int position;

    static {
        CR_AND_LF = new char[]{TokenParser.CR, '\n'};
        LF = new char[]{'\n'};
        SUPPORTED_CHARSETS_FOR_READLINE = ImmutableSet.J(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
        shouldEnforceLimitOnLegacyMethods = new AtomicBoolean();
    }

    public ParsableByteArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    private static int decodeUtf8CodeUnit(int r3, int r4, int r5, int r6) {
        byte r7 = (byte) r5;
        return Ints.i((byte) 0, UnsignedBytes.a(((r3 & 7) << 2) | ((r4 & 48) >> 4)), UnsignedBytes.a(((((byte) r4) & 15) << 4) | ((r7 & 60) >> 2)), UnsignedBytes.a(((r7 & 3) << 6) | (((byte) r6) & 63)));
    }

    private int findNextLineTerminator(Charset r5) {
        if (r5.equals(StandardCharsets.UTF_8) == false) goto L5;
    L17:
        int r3 = 1;
    L18:
        int r4 = this.position;
    L19:
        int r6 = this.limit;
        if (r4 >= (r6 - (r3 - 1))) goto L45;
        if (r5.equals(StandardCharsets.UTF_8) == true) goto L26;
        if (r5.equals(StandardCharsets.US_ASCII) == true) goto L26;
    L29:
        if (r5.equals(StandardCharsets.UTF_16) == false) goto L31;
    L32:
        byte[] r7 = this.data;
        if (r7[r4] == 0) goto L35;
    L38:
        if (r5.equals(StandardCharsets.UTF_16LE) == false) goto L44;
        byte[] r8 = this.data;
        if (r8[r4 + 1] != 0) goto L44;
        if (Util.isLinebreak(r8[r4]) == false) goto L44;
    L43:
        return r4;
    L44:
        r4 = r4 + r3;
        goto L19
    L35:
        if (Util.isLinebreak(r7[r4 + 1]) == false) goto L38;
    L31:
        if (r5.equals(StandardCharsets.UTF_16BE) == false) goto L38;
    L26:
        if (Util.isLinebreak(this.data[r4]) == false) goto L29;
    L45:
        return r6;
    L5:
        if (r5.equals(StandardCharsets.US_ASCII) == true) goto L17;
        if (r5.equals(StandardCharsets.UTF_16) == false) goto L10;
    L16:
        r3 = 2;
        goto L18
    L10:
        if (r5.equals(StandardCharsets.UTF_16LE) == true) goto L16;
        if (r5.equals(StandardCharsets.UTF_16BE) == true) goto L16;
        throw new IllegalArgumentException("Unsupported charset: " + r5);
    }

    private static int getSmallestCodeUnitSize(Charset r3) {
        Preconditions.l(SUPPORTED_CHARSETS_FOR_READLINE.contains(r3), "Unsupported charset: %s", r3);
        if (r3.equals(StandardCharsets.UTF_8) == false) goto L5;
        return 1;
    L5:
        if (r3.equals(StandardCharsets.US_ASCII) == true) goto L11;
        return 2;
    L11:
        return 1;
    }

    private static boolean isUtf8ContinuationByte(byte r3) {
        if ((r3 & 192) != 128) goto L6;
        return true;
    L6:
        return false;
    }

    private void maybeAssertAtLeastBytesLeftForLegacyMethod(int r4) {
        if (shouldEnforceLimitOnLegacyMethods.get() == true) goto L5;
        return;
    L5:
        if (bytesLeft() < r4) goto L8;
        return;
    L8:
        throw new IndexOutOfBoundsException("bytesNeeded= " + r4 + ", bytesLeft=" + bytesLeft());
    }

    private int peekCodePointAndSize(Charset r7) {
        Preconditions.l(SUPPORTED_CHARSETS_FOR_READLINE.contains(r7), "Unsupported charset: %s", r7);
        if (bytesLeft() < getSmallestCodeUnitSize(r7)) goto L37;
        byte r3 = 1;
        if (r7.equals(StandardCharsets.US_ASCII) == false) goto L11;
        byte r8 = this.data[this.position];
        if ((r8 & 128) == 0) goto L9;
        return 0;
    L9:
        int r9 = UnsignedBytes.d(r8);
    L35:
        return (r9 << 8) | r3;
    L11:
        if (r7.equals(StandardCharsets.UTF_8) == false) goto L25;
        byte r10 = peekUtf8CodeUnitSize();
        if (r10 == 1) goto L23;
        if (r10 != 2) goto L16;
        byte[] r4 = this.data;
        int r5 = this.position;
        int r6 = decodeUtf8CodeUnit(0, 0, r4[r5], r4[r5 + 1]);
    L20:
        r3 = r10;
        r9 = r6;
        goto L35
    L16:
        if (r10 == 3) goto L21;
        if (r10 == 4) goto L19;
        return 0;
    L19:
        byte[] r11 = this.data;
        int r12 = this.position;
        r6 = decodeUtf8CodeUnit(r11[r12], r11[r12 + 1], r11[r12 + 2], r11[r12 + 3]);
        goto L20
    L21:
        byte[] r13 = this.data;
        int r14 = this.position;
        r6 = decodeUtf8CodeUnit(0, r13[r14] & 15, r13[r14 + 1], r13[r14 + 2]);
        goto L20
    L23:
        r6 = UnsignedBytes.d(this.data[this.position]);
        goto L20
    L25:
        if (r7.equals(StandardCharsets.UTF_16LE) == false) goto L27;
        ByteOrder r15 = ByteOrder.LITTLE_ENDIAN;
    L28:
        char r16 = peekChar(r15, 0);
        if (Character.isHighSurrogate(r16) == true) goto L31;
    L33:
        r9 = r16;
        r3 = 2;
        goto L35
    L31:
        if (bytesLeft() < 4) goto L33;
        r9 = Character.toCodePoint(r16, peekChar(r15, 2));
        r3 = 4;
        goto L35
    L27:
        r15 = ByteOrder.BIG_ENDIAN;
        goto L28
    L37:
        throw new IndexOutOfBoundsException("position=" + this.position + ", limit=" + this.limit);
    }

    private byte peekUtf8CodeUnitSize() {
        byte r3 = this.data[this.position];
        if ((r3 & 128) != 0) goto L6;
        return 1;
    L6:
        if ((r3 & 224) != 192) goto L13;
        if (bytesLeft() < 2) goto L13;
        if (isUtf8ContinuationByte(this.data[this.position + 1]) == false) goto L13;
        return 2;
    L13:
        if ((this.data[this.position] & 240) != 224) goto L22;
        if (bytesLeft() < 3) goto L22;
        if (isUtf8ContinuationByte(this.data[this.position + 1]) == false) goto L22;
        if (isUtf8ContinuationByte(this.data[this.position + 2]) == false) goto L22;
        return 3;
    L22:
        if ((this.data[this.position] & 248) == 240) goto L24;
        return 0;
    L24:
        if (bytesLeft() >= 4) goto L26;
        return 0;
    L26:
        if (isUtf8ContinuationByte(this.data[this.position + 1]) == true) goto L28;
        return 0;
    L28:
        if (isUtf8ContinuationByte(this.data[this.position + 2]) == true) goto L30;
        return 0;
    L30:
        if (isUtf8ContinuationByte(this.data[this.position + 3]) == false) goto L37;
        return 4;
    L37:
        return 0;
    }

    private char readCharacterIfInList(Charset r4, char[] r5) {
        if (bytesLeft() >= getSmallestCodeUnitSize(r4)) goto L5;
        return 0;
    L5:
        int r6 = peekCodePointAndSize(r4);
        if (r6 != 0) goto L8;
        return 0;
    L8:
        int r3 = UnsignedInts.a(r6 >>> 8);
        if (Character.isSupplementaryCodePoint(r3) == false) goto L11;
        return 0;
    L11:
        char r7 = Chars.c(r3);
        if (Chars.e(r5, r7) == false) goto L15;
        this.position += Ints.d(r6 & 255);
        return r7;
    L15:
        return 0;
    }

    @VisibleForTesting
    public static void setShouldEnforceLimitOnLegacyMethods(boolean r3) {
        shouldEnforceLimitOnLegacyMethods.set(r3);
    }

    private void skipLineTerminator(Charset r3) {
        if (readCharacterIfInList(r3, CR_AND_LF) != '\r') goto L6;
        readCharacterIfInList(r3, LF);
        return;
    }

    public int bytesLeft() {
        return Math.max(this.limit - this.position, 0);
    }

    public int capacity() {
        return this.data.length;
    }

    public void ensureCapacity(int r3) {
        if (r3 <= capacity()) goto L6;
        this.data = Arrays.copyOf(this.data, r3);
        return;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public char peekChar() {
        return peekChar(ByteOrder.BIG_ENDIAN, 0);
    }

    public int peekCodePoint(Charset r3) {
        int r4 = peekCodePointAndSize(r3);
        if (r4 != 0) goto L5;
        return INVALID_CODE_POINT;
    L5:
        return Ints.d(r4 >>> 8);
    }

    public int peekInt() {
        if (bytesLeft() < 4) goto L7;
        int r3 = readInt();
        this.position -= 4;
        return r3;
    L7:
        throw new IndexOutOfBoundsException("position=" + this.position + ", limit=" + this.limit);
    }

    public int peekUnsignedByte() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(1);
        return this.data[this.position] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public int peekUnsignedInt24() {
        if (bytesLeft() < 3) goto L7;
        int r3 = readUnsignedInt24();
        this.position -= 3;
        return r3;
    L7:
        throw new IndexOutOfBoundsException("position=" + this.position + ", limit=" + this.limit);
    }

    public void readBytes(ParsableBitArray r3, int r4) {
        readBytes(r3.data, 0, r4);
        r3.setPosition(0);
    }

    @Nullable
    public String readDelimiterTerminatedString(char r4) {
        if (bytesLeft() != 0) goto L6;
        return null;
    L6:
        int r3 = this.position;
    L8:
        if (r3 >= this.limit) goto L12;
        if (this.data[r3] == r4) goto L12;
        r3 = r3 + 1;
    L12:
        byte[] r5 = this.data;
        int r6 = this.position;
        String r7 = Util.fromUtf8Bytes(r5, r6, r3 - r6);
        this.position = r3;
        if (r3 >= this.limit) goto L15;
        this.position = r3 + 1;
    L15:
        return r7;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        int r7 = r4 + 2;
        this.position = r7;
        int r8 = ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r6;
        int r9 = r4 + 3;
        this.position = r9;
        int r10 = r8 | ((r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.position = r4 + 4;
        return (r3[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r10;
    }

    public int readInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8;
        int r7 = r4 + 2;
        this.position = r7;
        int r8 = ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
        this.position = r4 + 3;
        return (r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r8;
    }

    @Nullable
    public String readLine() {
        return readLine(StandardCharsets.UTF_8);
    }

    public int readLittleEndianInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r4 + 2;
        this.position = r7;
        int r8 = ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
        int r9 = r4 + 3;
        this.position = r9;
        int r10 = r8 | ((r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        this.position = r4 + 4;
        return ((r3[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r10;
    }

    public int readLittleEndianInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r4 + 2;
        this.position = r7;
        int r8 = ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
        this.position = r4 + 3;
        return ((r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r8;
    }

    public long readLittleEndianLong() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(8);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        long r6 = ((long) r3[r4]) & 255;
        int r8 = r4 + 2;
        this.position = r8;
        long r7 = r6 | ((((long) r3[r5]) & 255) << 8);
        int r9 = r4 + 3;
        this.position = r9;
        long r10 = r7 | ((((long) r3[r8]) & 255) << 16);
        int r11 = r4 + 4;
        this.position = r11;
        long r12 = r10 | ((((long) r3[r9]) & 255) << 24);
        int r13 = r4 + 5;
        this.position = r13;
        long r14 = r12 | ((((long) r3[r11]) & 255) << 32);
        int r15 = r4 + 6;
        this.position = r15;
        long r16 = r14 | ((((long) r3[r13]) & 255) << 40);
        int r17 = r4 + 7;
        this.position = r17;
        long r18 = r16 | ((((long) r3[r15]) & 255) << 48);
        this.position = r4 + 8;
        return ((((long) r3[r17]) & 255) << 56) | r18;
    }

    public short readLittleEndianShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = r4 + 2;
        return (short) (((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6);
    }

    public long readLittleEndianUnsignedInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        long r6 = ((long) r3[r4]) & 255;
        int r8 = r4 + 2;
        this.position = r8;
        long r7 = r6 | ((((long) r3[r5]) & 255) << 8);
        int r9 = r4 + 3;
        this.position = r9;
        long r10 = r7 | ((((long) r3[r8]) & 255) << 16);
        this.position = r4 + 4;
        return ((((long) r3[r9]) & 255) << 24) | r10;
    }

    public int readLittleEndianUnsignedInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r4 + 2;
        this.position = r7;
        int r8 = ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
        this.position = r4 + 3;
        return ((r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | r8;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int r3 = readLittleEndianInt();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r3);
    }

    public int readLittleEndianUnsignedShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = r4 + 2;
        return ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
    }

    public long readLong() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(8);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        long r6 = (((long) r3[r4]) & 255) << 56;
        int r8 = r4 + 2;
        this.position = r8;
        long r7 = r6 | ((((long) r3[r5]) & 255) << 48);
        int r9 = r4 + 3;
        this.position = r9;
        long r10 = r7 | ((((long) r3[r8]) & 255) << 40);
        int r11 = r4 + 4;
        this.position = r11;
        long r12 = r10 | ((((long) r3[r9]) & 255) << 32);
        int r13 = r4 + 5;
        this.position = r13;
        long r14 = r12 | ((((long) r3[r11]) & 255) << 24);
        int r15 = r4 + 6;
        this.position = r15;
        long r16 = r14 | ((((long) r3[r13]) & 255) << 16);
        int r17 = r4 + 7;
        this.position = r17;
        long r18 = r16 | ((((long) r3[r15]) & 255) << 8);
        this.position = r4 + 8;
        return (((long) r3[r17]) & 255) | r18;
    }

    public String readNullTerminatedString(int r4) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(r4);
        if (r4 != 0) goto L6;
        return "";
    L6:
        int r3 = this.position;
        int r5 = (r3 + r4) - 1;
        if (r5 < this.limit) goto L9;
    L11:
        int r6 = r4;
    L12:
        String r7 = Util.fromUtf8Bytes(this.data, r3, r6);
        this.position += r4;
        return r7;
    L9:
        if (this.data[r5] != 0) goto L11;
        r6 = r4 - 1;
        goto L12
    }

    public short readShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = r4 + 2;
        return (short) ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6);
    }

    public String readString(int r3) {
        return readString(r3, StandardCharsets.UTF_8);
    }

    public int readSynchSafeInt() {
        int r3 = readUnsignedByte();
        int r4 = readUnsignedByte();
        int r5 = readUnsignedByte();
        int r6 = ((r3 << 21) | (r4 << 14)) | (r5 << 7);
        return r6 | readUnsignedByte();
    }

    public int readUnsignedByte() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(1);
        byte[] r3 = this.data;
        int r4 = this.position;
        this.position = r4 + 1;
        return r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public int readUnsignedFixedPoint1616() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = r4 + 2;
        int r7 = (r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6;
        this.position = r4 + 4;
        return r7;
    }

    public long readUnsignedInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        long r6 = (((long) r3[r4]) & 255) << 24;
        int r8 = r4 + 2;
        this.position = r8;
        long r7 = r6 | ((((long) r3[r5]) & 255) << 16);
        int r9 = r4 + 3;
        this.position = r9;
        long r10 = r7 | ((((long) r3[r8]) & 255) << 8);
        this.position = r4 + 4;
        return (((long) r3[r9]) & 255) | r10;
    }

    public int readUnsignedInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r7 = r4 + 2;
        this.position = r7;
        int r8 = ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r6;
        this.position = r4 + 3;
        return (r3[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r8;
    }

    public int readUnsignedIntToInt() {
        int r3 = readInt();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r3);
    }

    public int readUnsignedLeb128ToInt() {
        return Ints.d(readUnsignedLeb128ToLong());
    }

    public long readUnsignedLeb128ToLong() {
        int r3 = 0;
        long r4 = 0;
    L4:
        if (r3 >= 9) goto L13;
        if (this.position == this.limit) goto L12;
        long r5 = readUnsignedByte();
        r4 = r4 | ((127 & r5) << (r3 * 7));
        if ((r5 & 128) == 0) goto L9;
        r3 = r3 + 1;
        goto L4
    L9:
        return r4;
    L12:
        throw new IllegalStateException("Attempting to read a byte over the limit.");
    L13:
        return r4;
    }

    public long readUnsignedLongToLong() {
        long r3 = readLong();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r3);
    }

    public int readUnsignedShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] r3 = this.data;
        int r4 = this.position;
        int r5 = r4 + 1;
        this.position = r5;
        int r6 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = r4 + 2;
        return (r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6;
    }

    public long readUtf8EncodedLong() {
        int r3 = 1;
        maybeAssertAtLeastBytesLeftForLegacyMethod(1);
        long r4 = this.data[this.position];
        int r5 = 7;
    L4:
        if (r5 < 0) goto L12;
        int r6 = 1 << r5;
        if ((((long) r6) & r4) == 0) goto L7;
        r5 = r5 - 1;
        goto L4
    L7:
        if (r5 >= 6) goto L9;
        r4 = r4 & ((long) (r6 - 1));
        int r7 = 7 - r5;
    L13:
        if (r7 == 0) goto L24;
        maybeAssertAtLeastBytesLeftForLegacyMethod(r7);
    L15:
        if (r3 >= r7) goto L21;
        byte r8 = this.data[this.position + r3];
        if ((r8 & 192) != 128) goto L20;
        r4 = (r4 << 6) | ((long) (r8 & 63));
        r3 = r3 + 1;
        goto L15
    L20:
        throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + r4);
    L21:
        this.position += r7;
        return r4;
    L24:
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + r4);
    L9:
        if (r5 != 7) goto L12;
        r7 = 1;
    L12:
        r7 = 0;
        goto L13
    }

    @Nullable
    public Charset readUtfCharsetFromBom() {
        if (bytesLeft() < 3) goto L13;
        byte[] r3 = this.data;
        int r4 = this.position;
        if (r3[r4] != (-17)) goto L13;
        if (r3[r4 + 1] != (-69)) goto L13;
        if (r3[r4 + 2] != (-65)) goto L13;
        this.position = r4 + 3;
        return StandardCharsets.UTF_8;
    L13:
        if (bytesLeft() < 2) goto L25;
        byte[] r5 = this.data;
        int r6 = this.position;
        byte r7 = r5[r6];
        if (r7 == (-2)) goto L17;
    L20:
        if (r7 == (-1)) goto L22;
        return null;
    L22:
        if (r5[r6 + 1] != (-2)) goto L28;
        this.position = r6 + 2;
        return StandardCharsets.UTF_16LE;
    L28:
        return null;
    L17:
        if (r5[r6 + 1] != (-1)) goto L20;
        this.position = r6 + 2;
        return StandardCharsets.UTF_16BE;
    L25:
        return null;
    }

    public void reset(int r3) {
        if (capacity() >= r3) goto L5;
        byte[] r4 = new byte[r3];
    L6:
        reset(r4, r3);
        return;
    L5:
        r4 = this.data;
        goto L6
    }

    public void setLimit(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        boolean r4 = false;
    L7:
        Preconditions.d(r4);
        this.limit = r3;
        return;
    L4:
        if (r3 > this.data.length) goto L6;
        r4 = true;
        goto L7
    }

    public void setPosition(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        boolean r4 = false;
    L7:
        Preconditions.d(r4);
        this.position = r3;
        return;
    L4:
        if (r3 > this.limit) goto L6;
        r4 = true;
        goto L7
    }

    public void skipBytes(int r3) {
        setPosition(this.position + r3);
    }

    public void skipLeb128() {
    L3:
        if ((readUnsignedByte() & 128) != 0) goto L3;
    }

    @Deprecated
    public char peekChar(Charset r4) {
        Preconditions.l(SUPPORTED_CHARSETS_FOR_READLINE.contains(r4), "Unsupported charset: %s", r4);
        if (bytesLeft() != 0) goto L6;
        return 0;
    L6:
        if (r4.equals(StandardCharsets.US_ASCII) == false) goto L11;
        int r5 = peekUnsignedByte();
    L9:
        return (char) r5;
    L11:
        if (r4.equals(StandardCharsets.UTF_8) == false) goto L17;
        if ((this.data[this.position] & 128) != 0) goto L15;
        r5 = peekUnsignedByte();
        goto L9
    L15:
        return 0;
    L17:
        if (bytesLeft() >= 2) goto L20;
        return 0;
    L20:
        if (r4.equals(StandardCharsets.UTF_16LE) == false) goto L22;
        ByteOrder r6 = ByteOrder.LITTLE_ENDIAN;
    L24:
        return peekChar(r6, 0);
    L22:
        r6 = ByteOrder.BIG_ENDIAN;
        goto L24
    }

    @Nullable
    public String readLine(Charset r4) {
        Preconditions.l(SUPPORTED_CHARSETS_FOR_READLINE.contains(r4), "Unsupported charset: %s", r4);
        if (bytesLeft() != 0) goto L7;
        return null;
    L7:
        if (r4.equals(StandardCharsets.US_ASCII) == true) goto L9;
        readUtfCharsetFromBom();
    L9:
        String r3 = readString(findNextLineTerminator(r4) - this.position, r4);
        if (this.position != this.limit) goto L12;
        return r3;
    L12:
        skipLineTerminator(r4);
        return r3;
    }

    public String readString(int r4, Charset r5) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(r4);
        String r3 = new String(this.data, this.position, r4, r5);
        this.position += r4;
        return r3;
    }

    public void reset(byte[] r3) {
        reset(r3, r3.length);
    }

    public ParsableByteArray(int r3) {
        this.data = new byte[r3];
        this.limit = r3;
    }

    public void readBytes(byte[] r3, int r4, int r5) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(r5);
        System.arraycopy(this.data, this.position, r3, r4, r5);
        this.position += r5;
    }

    public void reset(byte[] r3, int r4) {
        this.data = r3;
        this.limit = r4;
        this.position = 0;
    }

    public ParsableByteArray(byte[] r3) {
        this.data = r3;
        this.limit = r3.length;
    }

    public void readBytes(ByteBuffer r3, int r4) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(r4);
        r3.put(this.data, this.position, r4);
        this.position += r4;
    }

    @Nullable
    public String readNullTerminatedString() {
        return readDelimiterTerminatedString(0);
    }

    public ParsableByteArray(byte[] r3, int r4) {
        this.data = r3;
        this.limit = r4;
    }

    private char peekChar(ByteOrder r3, int r4) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        if (r3 != ByteOrder.BIG_ENDIAN) goto L6;
        byte[] r5 = this.data;
        int r6 = this.position;
        return Chars.f(r5[r6 + r4], r5[(r6 + r4) + 1]);
    L6:
        byte[] r7 = this.data;
        int r8 = this.position;
        return Chars.f(r7[(r8 + r4) + 1], r7[r8 + r4]);
    }
}
