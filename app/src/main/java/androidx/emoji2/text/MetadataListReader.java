package androidx.emoji2.text;

import android.content.res.AssetManager;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.media3.muxer.MuxerUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
class MetadataListReader {
    private static final int EMJI_TAG = 1164798569;
    private static final int EMJI_TAG_DEPRECATED = 1701669481;
    private static final int META_TABLE_NAME = 1835365473;

    private static class ByteBufferReader implements OpenTypeReader {

        @NonNull
        private final ByteBuffer mByteBuffer;

        ByteBufferReader(@NonNull ByteBuffer r3) {
            this.mByteBuffer = r3;
            r3.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.mByteBuffer.position();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readTag() throws IOException {
            return this.mByteBuffer.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long readUnsignedInt() throws IOException {
            return MetadataListReader.toUnsignedInt(this.mByteBuffer.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() throws IOException {
            return MetadataListReader.toUnsignedShort(this.mByteBuffer.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void skip(int r3) throws IOException {
            ByteBuffer r4 = this.mByteBuffer;
            r4.position(r4.position() + r3);
        }
    }

    private static class InputStreamOpenTypeReader implements OpenTypeReader {

        @NonNull
        private final byte[] mByteArray;

        @NonNull
        private final ByteBuffer mByteBuffer;

        @NonNull
        private final InputStream mInputStream;
        private long mPosition;

        InputStreamOpenTypeReader(@NonNull InputStream r3) {
            this.mPosition = 0;
            this.mInputStream = r3;
            byte[] r4 = new byte[4];
            this.mByteArray = r4;
            ByteBuffer r5 = ByteBuffer.wrap(r4);
            this.mByteBuffer = r5;
            r5.order(ByteOrder.BIG_ENDIAN);
        }

        private void read(@IntRange(from = 0, to = 4) int r5) throws IOException {
            if (this.mInputStream.read(this.mByteArray, 0, r5) != r5) goto L7;
            this.mPosition += (long) r5;
            return;
        L7:
            throw new IOException("read failed");
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.mPosition;
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readTag() throws IOException {
            this.mByteBuffer.position(0);
            read(4);
            return this.mByteBuffer.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long readUnsignedInt() throws IOException {
            this.mByteBuffer.position(0);
            read(4);
            return MetadataListReader.toUnsignedInt(this.mByteBuffer.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() throws IOException {
            this.mByteBuffer.position(0);
            read(2);
            return MetadataListReader.toUnsignedShort(this.mByteBuffer.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void skip(int r6) throws IOException {
        L2:
            if (r6 <= 0) goto L8;
            int r3 = (int) this.mInputStream.skip(r6);
            if (r3 < 1) goto L7;
            r6 = r6 - r3;
            this.mPosition += (long) r3;
            goto L2
        L7:
            throw new IOException("Skip didn't move at least 1 byte forward");
        }
    }

    private static class OffsetInfo {
        private final long mLength;
        private final long mStartOffset;

        OffsetInfo(long r3, long r4) {
            this.mStartOffset = r3;
            this.mLength = r4;
        }

        long getLength() {
            return this.mLength;
        }

        long getStartOffset() {
            return this.mStartOffset;
        }
    }

    private interface OpenTypeReader {
        public static final int UINT16_BYTE_COUNT = 2;
        public static final int UINT32_BYTE_COUNT = 4;

        long getPosition();

        int readTag() throws IOException;

        long readUnsignedInt() throws IOException;

        int readUnsignedShort() throws IOException;

        void skip(int r3) throws IOException;
    }

    private MetadataListReader() {
    }

    private static OffsetInfo findOffsetInfo(OpenTypeReader r12) throws IOException {
        r12.skip(4);
        int r3 = r12.readUnsignedShort();
        if (r3 > 100) goto L28;
        r12.skip(6);
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L11;
        int r7 = r12.readTag();
        r12.skip(4);
        long r8 = r12.readUnsignedInt();
        r12.skip(4);
        if (1835365473 == r7) goto L13;
        r5 = r5 + 1;
    L13:
        if (r8 == (-1)) goto L26;
        r12.skip((int) (r8 - r12.getPosition()));
        r12.skip(12);
        long r6 = r12.readUnsignedInt();
    L16:
        if (r4 >= r6) goto L26;
        int r9 = r12.readTag();
        long r10 = r12.readUnsignedInt();
        long r11 = r12.readUnsignedInt();
        if (EMJI_TAG == r9) goto L24;
        if (EMJI_TAG_DEPRECATED == r9) goto L24;
        r4 = r4 + 1;
    L24:
        return new OffsetInfo(r10 + r8, r11);
    L26:
        throw new IOException("Cannot read metadata.");
    L11:
        r8 = -1;
        goto L13
    L28:
        throw new IOException("Cannot read metadata.");
    }

    static MetadataList read(InputStream r6) throws IOException {
        InputStreamOpenTypeReader r3 = new InputStreamOpenTypeReader(r6);
        OffsetInfo r4 = findOffsetInfo(r3);
        r3.skip((int) (r4.getStartOffset() - r3.getPosition()));
        ByteBuffer r5 = ByteBuffer.allocate((int) r4.getLength());
        int r7 = r6.read(r5.array());
        if (r7 != r4.getLength()) goto L7;
        return MetadataList.getRootAsMetadataList(r5);
    L7:
        throw new IOException("Needed " + r4.getLength() + " bytes, got " + r7);
    }

    static long toUnsignedInt(int r4) {
        return ((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    static int toUnsignedShort(short r3) {
        return r3 & 65535;
    }

    static MetadataList read(ByteBuffer r3) throws IOException {
        ByteBuffer r4 = r3.duplicate();
        r4.position((int) findOffsetInfo(new ByteBufferReader(r4)).getStartOffset());
        return MetadataList.getRootAsMetadataList(r4);
    }

    static MetadataList read(AssetManager r3, String r4) throws IOException {
        InputStream r5 = r3.open(r4);
        MetadataList r6 = read(r5);     // Catch: Throwable -> L7
        if (r5 == null) goto L6;
        r5.close();
    L6:
        return r6;
    L7:
        th = move-exception;
        if (r5 != null) goto L14;
    L13:
        throw th;
    L14:
        r5.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }
}
