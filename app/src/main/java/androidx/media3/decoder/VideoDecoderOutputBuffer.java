package androidx.media3.decoder;

import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class VideoDecoderOutputBuffer extends DecoderOutputBuffer {
    public static final int COLORSPACE_BT2020 = 3;
    public static final int COLORSPACE_BT601 = 1;
    public static final int COLORSPACE_BT709 = 2;
    public static final int COLORSPACE_UNKNOWN = 0;
    public int colorspace;

    @Nullable
    public ByteBuffer data;
    public long decoderPrivate;

    @Nullable
    public Format format;
    public int height;
    public int mode;
    private final DecoderOutputBuffer.Owner<VideoDecoderOutputBuffer> owner;

    @Nullable
    public ByteBuffer supplementalData;
    public int uvStride;
    public int width;
    public int yStride;

    @Nullable
    public ByteBuffer[] yuvPlanes;

    @Nullable
    public int[] yuvStrides;

    public VideoDecoderOutputBuffer(DecoderOutputBuffer.Owner<VideoDecoderOutputBuffer> r3) {
        this.owner = r3;
    }

    private static boolean isSafeToMultiply(int r3, int r4) {
        if (r3 < 0) goto L9;
        if (r4 < 0) goto L12;
        if (r4 > 0) goto L6;
        return true;
    L6:
        if (r3 >= (Integer.MAX_VALUE / r4)) goto L13;
        return true;
    L13:
        return false;
    L12:
        return false;
    L9:
        return false;
    }

    public void init(long r3, int r4, @Nullable ByteBuffer r5) {
        this.timeUs = r3;
        this.mode = r4;
        if (r5 != null) goto L5;
    L15:
        this.supplementalData = null;
        return;
    L5:
        if (r5.hasRemaining() == false) goto L15;
        addFlag(268435456);
        int r6 = r5.limit();
        ByteBuffer r7 = this.supplementalData;
        if (r7 != null) goto L9;
    L12:
        this.supplementalData = ByteBuffer.allocate(r6);
    L13:
        this.supplementalData.put(r5);
        this.supplementalData.flip();
        r5.position(0);
        return;
    L9:
        if (r7.capacity() < r6) goto L12;
        this.supplementalData.clear();
        goto L13
    }

    public boolean initForOffsetFrames(int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        if (this.yuvPlanes != null) goto L5;
        this.yuvPlanes = new ByteBuffer[3];
    L5:
        ByteBuffer r3 = this.data;
        if (r3 != null) goto L8;
        return false;
    L8:
        this.width = r8;
        this.height = r9;
        this.colorspace = r12;
        ByteBuffer[] r14 = this.yuvPlanes;
        int r15 = r10 * r9;
        int r16 = (r9 >> 1) * r11;
        int r4 = r10 * r13;
        r3.position(r7);
        ByteBuffer r5 = r3.slice();
        r14[0] = r5;
        r5.limit(r15);
        r3.position(r4 + r7);
        ByteBuffer r17 = r3.slice();
        r14[1] = r17;
        r17.limit(r16);
        r3.position((r4 + ((r13 >> 1) * r11)) + r7);
        ByteBuffer r18 = r3.slice();
        r14[2] = r18;
        r18.limit(r16);
        if (this.yuvStrides != null) goto L11;
        this.yuvStrides = new int[3];
    L11:
        int[] r19 = this.yuvStrides;
        r19[0] = r10;
        r19[1] = r11;
        r19[2] = r11;
        return true;
    }

    public void initForPrivateFrame(int r3, int r4) {
        this.width = r3;
        this.height = r4;
    }

    public boolean initForYuvFrame(int r7, int r8, int r9, int r10, int r11) {
        this.width = r7;
        this.height = r8;
        this.colorspace = r11;
        this.yStride = r9;
        this.uvStride = r10;
        int r12 = (int) ((((long) r8) + 1) / 2);
        if (isSafeToMultiply(r9, r8) == true) goto L5;
    L26:
        return false;
    L5:
        if (isSafeToMultiply(r10, r12) == false) goto L26;
        int r13 = r8 * r9;
        int r14 = r12 * r10;
        int r15 = (r14 * 2) + r13;
        if (isSafeToMultiply(r14, 2) == false) goto L26;
        if (r15 < r13) goto L26;
        ByteBuffer r3 = this.data;
        if (r3 != null) goto L14;
    L17:
        this.data = ByteBuffer.allocateDirect(r15);
    L19:
        if (this.yuvPlanes != null) goto L21;
        this.yuvPlanes = new ByteBuffer[3];
    L21:
        ByteBuffer r16 = this.data;
        ByteBuffer[] r4 = this.yuvPlanes;
        ByteBuffer r5 = r16.slice();
        r4[0] = r5;
        r5.limit(r13);
        r16.position(r13);
        ByteBuffer r6 = r16.slice();
        r4[1] = r6;
        r6.limit(r14);
        r16.position(r13 + r14);
        ByteBuffer r17 = r16.slice();
        r4[2] = r17;
        r17.limit(r14);
        if (this.yuvStrides != null) goto L24;
        this.yuvStrides = new int[3];
    L24:
        int[] r18 = this.yuvStrides;
        r18[0] = r9;
        r18[1] = r10;
        r18[2] = r10;
        return true;
    L14:
        if (r3.capacity() < r15) goto L17;
        this.data.position(0);
        this.data.limit(r15);
        goto L19
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer
    public void release() {
        this.owner.releaseOutputBuffer(this);
    }
}
