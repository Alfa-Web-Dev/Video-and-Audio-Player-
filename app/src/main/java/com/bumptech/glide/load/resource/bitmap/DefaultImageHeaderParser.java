package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f25140a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f25141b = null;

    private static final class ByteBufferReader implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f25142a;

        ByteBufferReader(ByteBuffer r3) {
            this.f25142a = r3;
            r3.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int getUInt16() {
            return (getUInt8() << 8) | getUInt8();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short getUInt8() {
            if (this.f25142a.remaining() < 1) goto L7;
            return (short) (this.f25142a.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        L7:
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] r3, int r4) {
            int r5 = Math.min(r4, this.f25142a.remaining());
            if (r5 != 0) goto L6;
            return -1;
        L6:
            this.f25142a.get(r3, 0, r5);
            return r5;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long r3) {
            int r4 = (int) Math.min(this.f25142a.remaining(), r3);
            ByteBuffer r5 = this.f25142a;
            r5.position(r5.position() + r4);
            return r4;
        }
    }

    private static final class RandomAccessReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f25143a;

        RandomAccessReader(byte[] r3, int r4) {
            this.f25143a = (ByteBuffer) ByteBuffer.wrap(r3).order(ByteOrder.BIG_ENDIAN).limit(r4);
        }

        private boolean c(int r3, int r4) {
            if ((this.f25143a.remaining() - r3) < r4) goto L6;
            return true;
        L6:
            return false;
        }

        short a(int r3) {
            if (c(r3, 2) == true) goto L5;
            return -1;
        L5:
            return this.f25143a.getShort(r3);
        }

        int b(int r3) {
            if (c(r3, 4) == true) goto L5;
            return -1;
        L5:
            return this.f25143a.getInt(r3);
        }

        int d() {
            return this.f25143a.remaining();
        }

        void e(ByteOrder r3) {
            this.f25143a.order(r3);
        }
    }

    private interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int getUInt16();

        short getUInt8();

        int read(byte[] r3, int r4);

        long skip(long r3);
    }

    private static final class StreamReader implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f25144a;

        StreamReader(InputStream r3) {
            this.f25144a = r3;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int getUInt16() {
            return (getUInt8() << 8) | getUInt8();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short getUInt8() {
            int r3 = this.f25144a.read();
            if (r3 == (-1)) goto L7;
            return (short) r3;
        L7:
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] r5, int r6) {
            int r3 = 0;
            int r4 = 0;
        L4:
            if (r3 >= r6) goto L8;
            r4 = this.f25144a.read(r5, r3, r6 - r3);
            if (r4 == (-1)) goto L8;
            r3 = r3 + r4;
        L8:
            if (r3 != 0) goto L13;
            if (r4 != (-1)) goto L13;
            throw new Reader.EndOfFileException();
        L13:
            return r3;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long r8) {
            if (r8 >= 0) goto L5;
            return 0;
        L5:
            long r3 = r8;
        L7:
            if (r3 <= 0) goto L16;
            long r4 = this.f25144a.skip(r3);
            if (r4 > 0) goto L10;
            if (this.f25144a.read() == (-1)) goto L16;
            r4 = 1;
        L10:
            r3 = r3 - r4;
        L16:
            return r8 - r3;
        }
    }

    static {
        f25140a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
        f25141b = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    }

    public DefaultImageHeaderParser() {
    }

    private static int e(int r3, int r4) {
        return (r3 + 2) + (r4 * 12);
    }

    private int f(Reader r6, ArrayPool r7) {
        int r3 = r6.getUInt16();     // Catch: Reader.EndOfFileException -> L23
        if (h(r3) == false) goto L7;
        int r4 = j(r6);     // Catch: Reader.EndOfFileException -> L23
        if (r4 == (-1)) goto L13;
        byte[] r5 = (byte[]) r7.c(r4, byte[].class);     // Catch: Reader.EndOfFileException -> L23
        int r8 = l(r6, r5, r4);     // Catch: Throwable -> L20
        r7.put(r5);     // Catch: Reader.EndOfFileException -> L23
        return r8;
    L20:
        th = move-exception;
        r7.put(r5);     // Catch: Reader.EndOfFileException -> L23
        throw th;     // Catch: Reader.EndOfFileException -> L23
    L13:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L15;
        Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");     // Catch: Reader.EndOfFileException -> L23
    L15:
        return -1;
    L7:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L9;
        Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + r3);     // Catch: Reader.EndOfFileException -> L23
    L9:
        return -1;
    L23:
        return -1;
    }

    private ImageHeaderParser.ImageType g(Reader r6) {
        int r3 = r6.getUInt16();     // Catch: Reader.EndOfFileException -> L55
        if (r3 == 65496) goto L5;
        int r4 = (r3 << 8) | r6.getUInt8();     // Catch: Reader.EndOfFileException -> L55
        if (r4 == 4671814) goto L9;
        int r5 = (r4 << 8) | r6.getUInt8();     // Catch: Reader.EndOfFileException -> L55
        if (r5 != (-1991225785)) goto L22;
        r6.skip(21);     // Catch: Reader.EndOfFileException -> L55
        if (r6.getUInt8() < 3) goto L18;
        return ImageHeaderParser.ImageType.PNG_A;
    L18:
        return ImageHeaderParser.ImageType.PNG;
    L20:
        return ImageHeaderParser.ImageType.PNG;
    L22:
        if (r5 != 1380533830) goto L24;
        r6.skip(4);     // Catch: Reader.EndOfFileException -> L55
        if (((r6.getUInt16() << 16) | r6.getUInt16()) != 1464156752) goto L28;
        int r7 = (r6.getUInt16() << 16) | r6.getUInt16();     // Catch: Reader.EndOfFileException -> L55
        if ((r7 & (-256)) != 1448097792) goto L32;
        int r8 = r7 & 255;     // Catch: Reader.EndOfFileException -> L55
        if (r8 != 88) goto L46;
        r6.skip(4);     // Catch: Reader.EndOfFileException -> L55
        short r9 = r6.getUInt8();     // Catch: Reader.EndOfFileException -> L55
        if ((r9 & 2) == 0) goto L40;
        return ImageHeaderParser.ImageType.ANIMATED_WEBP;
    L40:
        if ((r9 & 16) == 0) goto L44;
        return ImageHeaderParser.ImageType.WEBP_A;
    L44:
        return ImageHeaderParser.ImageType.WEBP;
    L46:
        if (r8 != 76) goto L54;
        r6.skip(4);     // Catch: Reader.EndOfFileException -> L55
        if ((r6.getUInt8() & 8) == 0) goto L52;
        return ImageHeaderParser.ImageType.WEBP_A;
    L52:
        return ImageHeaderParser.ImageType.WEBP;
    L54:
        return ImageHeaderParser.ImageType.WEBP;
    L32:
        return ImageHeaderParser.ImageType.UNKNOWN;
    L28:
        return ImageHeaderParser.ImageType.UNKNOWN;
    L24:
        return m(r6, r5);
    L9:
        return ImageHeaderParser.ImageType.GIF;
    L5:
        return ImageHeaderParser.ImageType.JPEG;
    L56:
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    private static boolean h(int r3) {
        if ((r3 & 65496) != 65496) goto L5;
        return true;
    L5:
        if (r3 != 19789) goto L7;
        return true;
    L7:
        if (r3 == 18761) goto L14;
        return false;
    L14:
        return true;
    }

    private boolean i(byte[] r5, int r6) {
        if (r5 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == false) goto L16;
        int r3 = 0;
    L10:
        byte[] r4 = f25140a;
        if (r3 >= r4.length) goto L16;
        if (r5[r3] != r4[r3]) goto L14;
        r3 = r3 + 1;
        goto L10
    L14:
        return false;
    L16:
        return r7;
    L5:
        if (r6 <= f25140a.length) goto L7;
        r7 = true;
        goto L8
    }

    private int j(Reader r10) {
    L2:
        short r3 = r10.getUInt8();
        if (r3 != 255) goto L5;
        short r4 = r10.getUInt8();
        if (r4 == 218) goto L10;
        if (r4 == 217) goto L14;
        int r5 = r10.getUInt16() - 2;
        if (r4 == 225) goto L25;
        long r6 = r5;
        long r7 = r10.skip(r6);
        if (r7 == r6) goto L2;
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L24;
        Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + r4 + ", wanted to skip: " + r5 + ", but actually skipped: " + r7);
    L24:
        return -1;
    L25:
        return r5;
    L14:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L16;
        Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
    L16:
        return -1;
    L10:
        return -1;
    L5:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L7;
        Log.d("DfltImageHeaderParser", "Unknown segmentId=" + r3);
    L7:
        return -1;
    }

    private static int k(RandomAccessReader r12) {
        short r3 = r12.a(6);
        if (r3 != 18761) goto L5;
        ByteOrder r4 = ByteOrder.LITTLE_ENDIAN;
    L12:
        r12.e(r4);
        int r5 = r12.b(10) + 6;
        short r6 = r12.a(r5);
        int r7 = 0;
    L13:
        if (r7 >= r6) goto L56;
        int r8 = e(r5, r7);
        short r9 = r12.a(r8);
        if (r9 != 274) goto L55;
        short r10 = r12.a(r8 + 2);
        if (r10 < 1) goto L53;
        if (r10 > 12) goto L53;
        int r11 = r12.b(r8 + 4);
        if (r11 >= 0) goto L28;
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L55;
        Log.d("DfltImageHeaderParser", "Negative tiff component count");
        goto L55
    L28:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L30;
        Log.d("DfltImageHeaderParser", "Got tagIndex=" + r7 + " tagType=" + r9 + " formatCode=" + r10 + " componentCount=" + r11);
    L30:
        int r13 = r11 + f25141b[r10];
        if (r13 > 4) goto L33;
        int r14 = r8 + 8;
        if (r14 < 0) goto L50;
        if (r14 > r12.d()) goto L50;
        if (r13 < 0) goto L47;
        if ((r13 + r14) > r12.d()) goto L47;
        return r12.a(r14);
    L47:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L55;
        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + r9);
    L50:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L55;
        Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + r14 + " tagType=" + r9);
        goto L55
    L33:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L55;
        Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + r10);
    L53:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L55;
        Log.d("DfltImageHeaderParser", "Got invalid format code = " + r10);
    L55:
        r7 = r7 + 1;
        goto L13
    L56:
        return -1;
    L5:
        if (r3 != 19789) goto L7;
        r4 = ByteOrder.BIG_ENDIAN;
        goto L12
    L7:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L9;
        Log.d("DfltImageHeaderParser", "Unknown endianness = " + r3);
    L9:
        r4 = ByteOrder.BIG_ENDIAN;
        goto L12
    }

    private int l(Reader r4, byte[] r5, int r6) {
        int r7 = r4.read(r5, r6);
        if (r7 == r6) goto L9;
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L7;
        Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + r6 + ", actually read: " + r7);
    L7:
        return -1;
    L9:
        if (i(r5, r6) == false) goto L13;
        return k(new RandomAccessReader(r5, r6));
    L13:
        if (Log.isLoggable("DfltImageHeaderParser", 3) == false) goto L15;
        Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
    L15:
        return -1;
    }

    private ImageHeaderParser.ImageType m(Reader r8, int r9) {
        if (((r8.getUInt16() << 16) | r8.getUInt16()) != 1718909296) goto L5;
        int r3 = (r8.getUInt16() << 16) | r8.getUInt16();
        if (r3 == 1635150195) goto L9;
        int r4 = 0;
        if (r3 != 1635150182) goto L13;
        boolean r5 = true;
    L14:
        r8.skip(4);
        int r10 = r9 - 16;
        if ((r10 % 4) == 0) goto L17;
    L26:
        if (r5 == false) goto L30;
        return ImageHeaderParser.ImageType.AVIF;
    L30:
        return ImageHeaderParser.ImageType.UNKNOWN;
    L17:
        if (r4 >= 5) goto L26;
        if (r10 <= 0) goto L26;
        int r6 = (r8.getUInt16() << 16) | r8.getUInt16();
        if (r6 == 1635150195) goto L22;
        if (r6 != 1635150182) goto L25;
        r5 = true;
    L25:
        r4 = r4 + 1;
        r10 = r10 - 4;
        goto L17
    L22:
        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
    L13:
        r5 = false;
        goto L14
    L9:
        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
    L5:
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(ByteBuffer r3, ArrayPool r4) {
        return f(new ByteBufferReader((ByteBuffer) Preconditions.d(r3)), (ArrayPool) Preconditions.d(r4));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType b(InputStream r3) {
        return g(new StreamReader((InputStream) Preconditions.d(r3)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int c(InputStream r3, ArrayPool r4) {
        return f(new StreamReader((InputStream) Preconditions.d(r3)), (ArrayPool) Preconditions.d(r4));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType d(ByteBuffer r3) {
        return g(new ByteBufferReader((ByteBuffer) Preconditions.d(r3)));
    }
}
