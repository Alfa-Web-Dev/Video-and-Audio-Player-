package org.jaudiotagger.audio.asf.util;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.GregorianCalendar;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final long DIFF_BETWEEN_ASF_DATE_AND_JAVA_DATE = 11644470000000L;
    public static final String LINE_SEPARATOR = null;
    private static final int MAXIMUM_STRING_LENGTH_ALLOWED = 32766;

    static {
        LINE_SEPARATOR = System.getProperty("line.separator");
    }

    public Utils() {
    }

    public static void checkStringLengthNullSafe(String r3) throws IllegalArgumentException {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() > MAXIMUM_STRING_LENGTH_ALLOWED) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_STRING_IS_TOO_LARGE.getMsg(new Object[]{Integer.valueOf(r3.length() * 2)}));
    }

    public static void copy(InputStream r9, OutputStream r10, long r11) throws IOException {
        byte[] r3 = new byte[8192];
        long r4 = 0;
    L4:
        if (r4 >= r11) goto L14;
        long r5 = r11 - r4;
        if (r5 >= 8192) goto L8;
        int r6 = (int) r5;
    L9:
        int r7 = r9.read(r3, 0, r6);
        if (r7 == (-1)) goto L13;
        r10.write(r3, 0, r7);
        r4 = r4 + ((long) r7);
        goto L4
    L13:
        throw new IOException("Inputstream has to continue for another " + r5 + " bytes.");
    L8:
        r6 = 8192;
        goto L9
    }

    public static void flush(InputStream r3, OutputStream r4) throws IOException {
        byte[] r5 = new byte[8192];
    L3:
        int r6 = r3.read(r5);
        if (r6 == (-1)) goto L6;
        r4.write(r5, 0, r6);
        goto L3
    }

    public static byte[] getBytes(long r6, int r8) {
        byte[] r3 = new byte[r8];
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L5;
        r3[r4] = (byte) ((r6 >>> (r4 * 8)) & 255);
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    public static GregorianCalendar getDateOf(BigInteger r6) {
        GregorianCalendar r3 = new GregorianCalendar();
        r3.setTime(new Date(r6.divide(new BigInteger("10")).longValue() - DIFF_BETWEEN_ASF_DATE_AND_JAVA_DATE));
        return r3;
    }

    public static boolean isBlank(String r4) {
        if (r4 != null) goto L5;
        return true;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r4.length()) goto L12;
        if (Character.isWhitespace(r4.charAt(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static boolean isStringLengthValidNullSafe(String r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.length() <= MAXIMUM_STRING_LENGTH_ALLOWED) goto L9;
        return false;
    L9:
        return true;
    }

    public static BigInteger readBig64(InputStream r5) throws IOException {
        byte[] r3 = new byte[8];
        byte[] r4 = new byte[8];
        if (r5.read(r3) != 8) goto L10;
        int r6 = 0;
    L5:
        if (r6 >= 8) goto L8;
        r4[7 - r6] = r3[r6];
        r6 = r6 + 1;
        goto L5
    L8:
        return new BigInteger(r4);
    L10:
        throw new EOFException();
    }

    public static byte[] readBinary(InputStream r3, long r4) throws IOException {
        byte[] r5 = new byte[(int) r4];
        r3.read(r5);
        return r5;
    }

    public static String readCharacterSizedString(InputStream r4) throws IOException {
        StringBuilder r3 = new StringBuilder();
        int r5 = readUINT16(r4);
        int r6 = r4.read() | (r4.read() << 8);
    L3:
        if (r6 == 0) goto L5;
        r3.append((char) r6);
        r6 = r4.read() | (r4.read() << 8);
    L5:
        if (r6 != 0) goto L3;
        if ((r3.length() + 1) > r5) goto L3;
        if (r5 != (r3.length() + 1)) goto L13;
        return r3.toString();
    L13:
        throw new IllegalStateException("Invalid Data for current interpretation");
    }

    public static String readFixedSizeUTF16Str(InputStream r3, int r4) throws IOException {
        byte[] r5 = new byte[r4];
        if (r3.read(r5) != r4) goto L14;
        if (r4 < 2) goto L12;
        if (r5[r4 - 1] != 0) goto L12;
        int r6 = r4 - 2;
        if (r5[r6] != 0) goto L12;
        byte[] r7 = new byte[r6];
        System.arraycopy(r5, 0, r7, 0, r6);
        r5 = r7;
    L12:
        return new String(r5, "UTF-16LE");
    L14:
        throw new IllegalStateException("Couldn't read the necessary amount of bytes.");
    }

    public static GUID readGUID(InputStream r4) throws IOException {
        if (r4 == null) goto L9;
        int[] r3 = new int[16];
        int r5 = 0;
    L4:
        if (r5 >= 16) goto L7;
        r3[r5] = r4.read();
        r5 = r5 + 1;
        goto L4
    L7:
        return new GUID(r3);
    L9:
        throw new IllegalArgumentException("Argument must not be null");
    }

    public static int readUINT16(InputStream r3) throws IOException {
        int r4 = r3.read();
        return (r3.read() << 8) | r4;
    }

    public static long readUINT32(InputStream r5) throws IOException {
        long r3 = 0;
        int r4 = 0;
    L4:
        if (r4 > 24) goto L6;
        r3 = r3 | (((long) r5.read()) << r4);
        r4 = r4 + 8;
        goto L4
    L6:
        return r3;
    }

    public static long readUINT64(InputStream r5) throws IOException {
        long r3 = 0;
        int r4 = 0;
    L4:
        if (r4 > 56) goto L6;
        r3 = r3 | (((long) r5.read()) << r4);
        r4 = r4 + 8;
        goto L4
    L6:
        return r3;
    }

    public static String readUTF16LEStr(InputStream r3) throws IOException {
        int r4 = readUINT16(r3);
        byte[] r5 = new byte[r4];
        int r6 = r3.read(r5);
        if (r6 == r4) goto L11;
        if (r4 != 0) goto L9;
        if (r6 == (-1)) goto L11;
    L9:
        throw new IllegalStateException("Invalid Data for current interpretation");
    L11:
        if (r4 < 2) goto L18;
        if (r5[r4 - 1] != 0) goto L18;
        int r7 = r4 - 2;
        if (r5[r7] != 0) goto L18;
        byte[] r8 = new byte[r7];
        System.arraycopy(r5, 0, r8, 0, r7);
        r5 = r8;
    L18:
        return new String(r5, AsfHeader.ASF_CHARSET.name());
    }

    public static void writeUINT16(int r4, OutputStream r5) throws IOException {
        if (r4 < 0) goto L10;
        byte[] r3 = new byte[2];
        int r6 = 0;
    L5:
        if (r6 > 8) goto L7;
        r3[r6 / 8] = (byte) ((r4 >> r6) & 255);
        r6 = r6 + 8;
        goto L5
    L7:
        r5.write(r3);
        return;
    L10:
        throw new IllegalArgumentException("positive value expected.");
    }

    public static void writeUINT32(long r7, OutputStream r9) throws IOException {
        if (r7 < 0) goto L11;
        byte[] r3 = new byte[4];
        int r4 = 0;
    L6:
        if (r4 > 24) goto L8;
        r3[r4 / 8] = (byte) ((r7 >> r4) & 255);
        r4 = r4 + 8;
        goto L6
    L8:
        r9.write(r3);
        return;
    L11:
        throw new IllegalArgumentException("positive value expected.");
    }

    public static void writeUINT64(long r7, OutputStream r9) throws IOException {
        if (r7 < 0) goto L11;
        byte[] r3 = new byte[8];
        int r4 = 0;
    L6:
        if (r4 > 56) goto L8;
        r3[r4 / 8] = (byte) ((r7 >> r4) & 255);
        r4 = r4 + 8;
        goto L6
    L8:
        r9.write(r3);
        return;
    L11:
        throw new IllegalArgumentException("positive value expected.");
    }

    public static byte[] getBytes(String r3, Charset r4) {
        ByteBuffer r5 = r4.encode(r3);
        byte[] r6 = new byte[r5.limit()];
        r5.rewind();
        r5.get(r6);
        return r6;
    }
}
