package org.jaudiotagger.audio.generic;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.muxer.MuxerUtil;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.DataInput;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.utils.FileTypeUtil;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {
    public static int BITS_IN_BYTE_MULTIPLIER = 8;
    public static int KILOBYTE_MULTIPLIER = 1000;
    private static final int MAX_BASE_TEMP_FILENAME_LENGTH = 20;
    private static final Logger logger = null;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.generic.utils");
    }

    public Utils() {
    }

    public static boolean copy(File r3, File r4) {
        copyThrowsOnException(r3, r4);     // Catch: IOException -> L5
        return true;
    L5:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static void copyThrowsOnException(File r10, File r11) throws IOException {
        FileInputStream r3 = new FileInputStream(r10);
        FileOutputStream r12 = new FileOutputStream(r11);     // Catch: Throwable -> L14
        FileChannel r4 = r3.getChannel();     // Catch: Throwable -> L9
        FileChannel r7 = r12.getChannel();     // Catch: Throwable -> L9
        long r8 = r4.size();     // Catch: Throwable -> L9
        long r5 = 0;
    L6:
        if (r5 >= r8) goto L11;
        r5 = r5 + r4.transferTo(r5, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, r7);
        goto L6
    L11:
        r12.close();     // Catch: Throwable -> L14
        r3.close();
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r12.close();     // Catch: Throwable -> L21
    L45:
        throw th;     // Catch: Throwable -> L14
    L21:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L30
        throw th;
    L30:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    public static String getBaseFilenameForTempFile(File r3) {
        String r4 = getMinBaseFilenameAllowedForTempFile(r3);
        if (r4.length() > 20) goto L6;
        return r4;
    L6:
        return r4.substring(0, 20);
    }

    public static String getExtension(File r3) {
        String r4 = r3.getName().toLowerCase();
        int r5 = r4.lastIndexOf(".");
        if (r5 != (-1)) goto L7;
        return "";
    L7:
        return r4.substring(r5 + 1);
    }

    public static int getIntBE(ByteBuffer r3, int r4, int r5) {
        return (int) getLongBE(r3, r4, r5);
    }

    public static int getIntLE(byte[] r3) {
        return (int) getLongLE(ByteBuffer.wrap(r3), 0, r3.length - 1);
    }

    public static long getLongBE(ByteBuffer r6, int r7, int r8) {
        long r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= ((r8 - r7) + 1)) goto L6;
        r3 = r3 + (((long) (r6.get(r8 - r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << (r4 * 8));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    public static long getLongLE(ByteBuffer r5, int r6, int r7) {
        long r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= ((r7 - r6) + 1)) goto L6;
        r3 = r3 + ((long) ((r5.get(r6 + r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << (r4 * 8)));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    public static String getMagicExtension(File r3) throws IOException {
        return FileTypeUtil.getMagicExt(FileTypeUtil.getMagicFileType(r3));
    }

    public static String getMinBaseFilenameAllowedForTempFile(File r3) {
        String r4 = AudioFile.getBaseFilename(r3);
        if (r4.length() < 3) goto L6;
        return r4;
    L6:
        if (r4.length() != 1) goto L10;
        return r4 + "000";
    L10:
        if (r4.length() != 1) goto L14;
        return r4 + "00";
    L14:
        if (r4.length() == 2) goto L16;
        return r4;
    L16:
        return r4 + "0";
    }

    public static short getShortBE(ByteBuffer r3, int r4, int r5) {
        return (short) getIntBE(r3, r4, r5);
    }

    public static byte[] getSizeBEInt16(short r3) {
        return new byte[]{(byte) ((r3 >> 8) & 255), (byte) (r3 & 255)};
    }

    public static byte[] getSizeBEInt32(int r5) {
        return new byte[]{(byte) ((r5 >> 24) & 255), (byte) ((r5 >> 16) & 255), (byte) ((r5 >> 8) & 255), (byte) (r5 & 255)};
    }

    public static byte[] getSizeLEInt32(int r7) {
        return new byte[]{(byte) (r7 & 255), (byte) (((long) (r7 >>> 8)) & 255), (byte) (((long) (r7 >>> 16)) & 255), (byte) (255 & ((long) (r7 >>> 24)))};
    }

    public static String getString(ByteBuffer r3, int r4, int r5, Charset r6) {
        byte[] r7 = new byte[r5];
        r3.position(r3.position() + r4);
        r3.get(r7);
        return new String(r7, 0, r5, r6);
    }

    public static boolean isOddLength(long r3) {
        if ((r3 & 1) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static ByteBuffer readFileDataIntoBufferBE(FileChannel r3, int r4) throws IOException {
        ByteBuffer r5 = ByteBuffer.allocateDirect(r4);
        r3.read(r5);
        r5.position(0);
        r5.order(ByteOrder.BIG_ENDIAN);
        return r5;
    }

    public static ByteBuffer readFileDataIntoBufferLE(FileChannel r3, int r4) throws IOException {
        ByteBuffer r5 = ByteBuffer.allocateDirect(r4);
        r3.read(r5);
        r5.position(0);
        r5.order(ByteOrder.LITTLE_ENDIAN);
        return r5;
    }

    public static String readFourBytesAsChars(ByteBuffer r3) {
        byte[] r4 = new byte[4];
        r3.get(r4);
        return new String(r4, StandardCharsets.ISO_8859_1);
    }

    public static String readPascalString(ByteBuffer r4) throws IOException {
        int r3 = u(r4.get());
        byte[] r5 = new byte[r3];
        r4.get(r5);
        return new String(r5, 0, r3, StandardCharsets.ISO_8859_1);
    }

    public static String readString(DataInput r3, int r4) throws IOException {
        byte[] r5 = new byte[r4];
        r3.readFully(r5);
        return new String(r5, StandardCharsets.US_ASCII);
    }

    public static String readThreeBytesAsChars(ByteBuffer r3) {
        byte[] r4 = new byte[3];
        r3.get(r4);
        return new String(r4, StandardCharsets.ISO_8859_1);
    }

    public static int readUint16(DataInput r3) throws IOException {
        byte[] r4 = {0, 0, 0, 0};
        r3.readFully(r4, 2, 2);
        return ByteBuffer.wrap(r4).getInt();
    }

    public static long readUint32(DataInput r3) throws IOException {
        byte[] r4 = {0, 0, 0, 0, 0, 0, 0, 0};
        r3.readFully(r4, 4, 4);
        return ByteBuffer.wrap(r4).getLong();
    }

    public static boolean rename(File r5, File r6) {
        Logger r3 = logger;
        r3.log(Level.CONFIG, "Renaming From:" + r5.getAbsolutePath() + " to " + r6.getAbsolutePath());
        if (r6.exists() == false) goto L7;
        r3.log(Level.SEVERE, "Destination File:" + r6 + " already exists");
        return false;
    L7:
        if (r5.renameTo(r6) == false) goto L9;
        return true;
    L9:
        if (copy(r5, r6) == true) goto L11;
        return false;
    L11:
        if (r5.delete() == true) goto L14;
        r3.log(Level.SEVERE, "Unable to delete File:" + r5);
        r6.delete();
        return false;
    L14:
        return true;
    }

    public static int u(byte r3) {
        return r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public static int getIntLE(byte[] r3, int r4, int r5) {
        return (int) getLongLE(ByteBuffer.wrap(r3), r4, r5);
    }

    public static int u(short r3) {
        return r3 & 65535;
    }

    public static long u(int r4) {
        return ((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    public static String getString(ByteBuffer r3, Charset r4) {
        int r5 = r3.remaining();
        byte[] r6 = new byte[r5];
        r3.get(r6);
        return new String(r6, 0, r5, r4);
    }
}
