package com.yalantis.ucrop.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class ImageHeaderParser {
    private static final int[] BYTES_PER_FORMAT = null;
    private static final int EXIF_MAGIC_NUMBER = 65496;
    private static final int EXIF_SEGMENT_TYPE = 225;
    private static final int INTEL_TIFF_MAGIC_NUMBER = 18761;
    private static final String JPEG_EXIF_SEGMENT_PREAMBLE = "Exif\u0000\u0000";
    private static final byte[] JPEG_EXIF_SEGMENT_PREAMBLE_BYTES = null;
    private static final int MARKER_EOI = 217;
    private static final int MOTOROLA_TIFF_MAGIC_NUMBER = 19789;
    private static final int ORIENTATION_TAG_TYPE = 274;
    private static final int SEGMENT_SOS = 218;
    private static final int SEGMENT_START_ID = 255;
    private static final String TAG = "ImageHeaderParser";
    public static final int UNKNOWN_ORIENTATION = -1;
    private final Reader reader;

    private static class RandomAccessReader {
        private final ByteBuffer data;

        public RandomAccessReader(byte[] r3, int r4) {
            this.data = (ByteBuffer) ByteBuffer.wrap(r3).order(ByteOrder.BIG_ENDIAN).limit(r4);
        }

        public short getInt16(int r3) {
            return this.data.getShort(r3);
        }

        public int getInt32(int r3) {
            return this.data.getInt(r3);
        }

        public int length() {
            return this.data.remaining();
        }

        public void order(ByteOrder r3) {
            this.data.order(r3);
        }
    }

    private interface Reader {
        int getUInt16() throws IOException;

        short getUInt8() throws IOException;

        int read(byte[] r3, int r4) throws IOException;

        long skip(long r3) throws IOException;
    }

    private static class StreamReader implements Reader {
        private final InputStream is;

        public StreamReader(InputStream r3) {
            this.is = r3;
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public int getUInt16() throws IOException {
            return ((this.is.read() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (this.is.read() & 255);
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public short getUInt8() throws IOException {
            return (short) (this.is.read() & 255);
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public int read(byte[] r4, int r5) throws IOException {
            int r3 = r5;
        L3:
            if (r3 <= 0) goto L8;
            int r6 = this.is.read(r4, r5 - r3, r3);
            if (r6 == (-1)) goto L8;
            r3 = r3 - r6;
        L8:
            return r5 - r3;
        }

        @Override // com.yalantis.ucrop.util.ImageHeaderParser.Reader
        public long skip(long r8) throws IOException {
            if (r8 >= 0) goto L5;
            return 0;
        L5:
            long r3 = r8;
        L7:
            if (r3 <= 0) goto L16;
            long r4 = this.is.skip(r3);
            if (r4 > 0) goto L10;
            if (this.is.read() == (-1)) goto L16;
            r4 = 1;
        L10:
            r3 = r3 - r4;
        L16:
            return r8 - r3;
        }
    }

    static {
        JPEG_EXIF_SEGMENT_PREAMBLE_BYTES = JPEG_EXIF_SEGMENT_PREAMBLE.getBytes(Charset.forName("UTF-8"));
        BYTES_PER_FORMAT = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    }

    public ImageHeaderParser(InputStream r3) {
        this.reader = new StreamReader(r3);
    }

    private static int calcTagOffset(int r3, int r4) {
        return (r3 + 2) + (r4 * 12);
    }

    public static void copyExif(ExifInterface r24, int r25, int r26, String r27) {
        String[] r3 = {ExifInterface.TAG_F_NUMBER, "DateTime", ExifInterface.TAG_DATETIME_DIGITIZED, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_FLASH, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, ExifInterface.TAG_SUBSEC_TIME, ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, ExifInterface.TAG_WHITE_BALANCE};
        ExifInterface r4 = new ExifInterface(r27);     // Catch: IOException -> L12
        int r5 = 0;
    L5:
        if (r5 >= 22) goto L10;
        String r6 = r3[r5];     // Catch: IOException -> L12
        String r7 = r24.getAttribute(r6);     // Catch: IOException -> L12
        if (TextUtils.isEmpty(r7) == true) goto L9;
        r4.setAttribute(r6, r7);     // Catch: IOException -> L12
    L9:
        r5 = r5 + 1;     // Catch: IOException -> L12
        goto L5
    L10:
        r4.setAttribute(ExifInterface.TAG_IMAGE_WIDTH, String.valueOf(r25));     // Catch: IOException -> L12
        r4.setAttribute(ExifInterface.TAG_IMAGE_LENGTH, String.valueOf(r26));     // Catch: IOException -> L12
        r4.setAttribute(ExifInterface.TAG_ORIENTATION, "0");     // Catch: IOException -> L12
        r4.saveAttributes();     // Catch: IOException -> L12
        return;
    L12:
        e = move-exception;
        Log.d(TAG, e.getMessage());
    }

    private static boolean handles(int r3) {
        if ((r3 & EXIF_MAGIC_NUMBER) != EXIF_MAGIC_NUMBER) goto L5;
        return true;
    L5:
        if (r3 != MOTOROLA_TIFF_MAGIC_NUMBER) goto L7;
        return true;
    L7:
        if (r3 == INTEL_TIFF_MAGIC_NUMBER) goto L14;
        return false;
    L14:
        return true;
    }

    private boolean hasJpegExifPreamble(byte[] r5, int r6) {
        if (r5 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == false) goto L16;
        int r3 = 0;
    L10:
        byte[] r4 = JPEG_EXIF_SEGMENT_PREAMBLE_BYTES;
        if (r3 >= r4.length) goto L16;
        if (r5[r3] != r4[r3]) goto L14;
        r3 = r3 + 1;
        goto L10
    L14:
        return false;
    L16:
        return r7;
    L5:
        if (r6 <= JPEG_EXIF_SEGMENT_PREAMBLE_BYTES.length) goto L7;
        r7 = true;
        goto L8
    }

    private int moveToExifSegmentAndGetLength() throws IOException {
    L2:
        short r3 = this.reader.getUInt8();
        if (r3 != 255) goto L5;
        short r4 = this.reader.getUInt8();
        if (r4 == 218) goto L10;
        if (r4 == 217) goto L14;
        int r5 = this.reader.getUInt16() - 2;
        if (r4 == 225) goto L25;
        long r6 = r5;
        long r8 = this.reader.skip(r6);
        if (r8 == r6) goto L2;
        if (Log.isLoggable(TAG, 3) == false) goto L24;
        Log.d(TAG, "Unable to skip enough data, type: " + r4 + ", wanted to skip: " + r5 + ", but actually skipped: " + r8);
    L24:
        return -1;
    L25:
        return r5;
    L14:
        if (Log.isLoggable(TAG, 3) == false) goto L16;
        Log.d(TAG, "Found MARKER_EOI in exif segment");
    L16:
        return -1;
    L10:
        return -1;
    L5:
        if (Log.isLoggable(TAG, 3) == false) goto L7;
        Log.d(TAG, "Unknown segmentId=" + r3);
    L7:
        return -1;
    }

    private int parseExifSegment(byte[] r5, int r6) throws IOException {
        int r3 = this.reader.read(r5, r6);
        if (r3 == r6) goto L9;
        if (Log.isLoggable(TAG, 3) == false) goto L7;
        Log.d(TAG, "Unable to read exif segment data, length: " + r6 + ", actually read: " + r3);
    L7:
        return -1;
    L9:
        if (hasJpegExifPreamble(r5, r6) == false) goto L13;
        return parseExifSegment(new RandomAccessReader(r5, r6));
    L13:
        if (Log.isLoggable(TAG, 3) == false) goto L15;
        Log.d(TAG, "Missing jpeg exif preamble");
    L15:
        return -1;
    }

    public int getOrientation() throws IOException {
        int r3 = this.reader.getUInt16();
        if (handles(r3) == false) goto L5;
        int r4 = moveToExifSegmentAndGetLength();
        if (r4 != (-1)) goto L15;
        if (Log.isLoggable(TAG, 3) == false) goto L13;
        Log.d(TAG, "Failed to parse exif segment length, or exif segment not found");
    L13:
        return -1;
    L15:
        return parseExifSegment(new byte[r4], r4);
    L5:
        if (Log.isLoggable(TAG, 3) == false) goto L7;
        Log.d(TAG, "Parser doesn't handle magic number: " + r3);
    L7:
        return -1;
    }

    private static int parseExifSegment(RandomAccessReader r12) {
        short r3 = r12.getInt16(6);
        if (r3 != MOTOROLA_TIFF_MAGIC_NUMBER) goto L6;
        ByteOrder r4 = ByteOrder.BIG_ENDIAN;
    L12:
        r12.order(r4);
        int r5 = r12.getInt32(10) + 6;
        short r6 = r12.getInt16(r5);
        int r7 = 0;
    L13:
        if (r7 >= r6) goto L56;
        int r8 = calcTagOffset(r5, r7);
        short r9 = r12.getInt16(r8);
        if (r9 != ORIENTATION_TAG_TYPE) goto L55;
        short r10 = r12.getInt16(r8 + 2);
        if (r10 < 1) goto L53;
        if (r10 > 12) goto L53;
        int r11 = r12.getInt32(r8 + 4);
        if (r11 >= 0) goto L28;
        if (Log.isLoggable(TAG, 3) == false) goto L55;
        Log.d(TAG, "Negative tiff component count");
        goto L55
    L28:
        if (Log.isLoggable(TAG, 3) == false) goto L30;
        Log.d(TAG, "Got tagIndex=" + r7 + " tagType=" + r9 + " formatCode=" + r10 + " componentCount=" + r11);
    L30:
        int r13 = r11 + BYTES_PER_FORMAT[r10];
        if (r13 > 4) goto L33;
        int r14 = r8 + 8;
        if (r14 < 0) goto L50;
        if (r14 > r12.length()) goto L50;
        if (r13 < 0) goto L47;
        if ((r13 + r14) > r12.length()) goto L47;
        return r12.getInt16(r14);
    L47:
        if (Log.isLoggable(TAG, 3) == false) goto L55;
        Log.d(TAG, "Illegal number of bytes for TI tag data tagType=" + r9);
    L50:
        if (Log.isLoggable(TAG, 3) == false) goto L55;
        Log.d(TAG, "Illegal tagValueOffset=" + r14 + " tagType=" + r9);
        goto L55
    L33:
        if (Log.isLoggable(TAG, 3) == false) goto L55;
        Log.d(TAG, "Got byte count > 4, not orientation, continuing, formatCode=" + r10);
    L53:
        if (Log.isLoggable(TAG, 3) == false) goto L55;
        Log.d(TAG, "Got invalid format code = " + r10);
    L55:
        r7 = r7 + 1;
        goto L13
    L56:
        return -1;
    L6:
        if (r3 != INTEL_TIFF_MAGIC_NUMBER) goto L9;
        r4 = ByteOrder.LITTLE_ENDIAN;
        goto L12
    L9:
        if (Log.isLoggable(TAG, 3) == false) goto L11;
        Log.d(TAG, "Unknown endianness = " + r3);
    L11:
        r4 = ByteOrder.BIG_ENDIAN;
        goto L12
    }
}
