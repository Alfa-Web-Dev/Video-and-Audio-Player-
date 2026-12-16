package androidx.media3.decoder;

import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class DecoderInputBuffer extends Buffer {
    public static final int BUFFER_REPLACEMENT_MODE_DIRECT = 2;
    public static final int BUFFER_REPLACEMENT_MODE_DISABLED = 0;
    public static final int BUFFER_REPLACEMENT_MODE_NORMAL = 1;
    private final int bufferReplacementMode;
    public final CryptoInfo cryptoInfo;

    @Nullable
    public ByteBuffer data;

    @Nullable
    public Format format;
    private final int paddingSize;

    @Nullable
    public ByteBuffer supplementalData;
    public long timeUs;
    public boolean waitingForKeys;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface BufferReplacementMode {
    }

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int r3, int r4) {
            super("Buffer too small (" + r3 + " < " + r4 + ")");
            this.currentCapacity = r3;
            this.requiredCapacity = r4;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.decoder");
    }

    public DecoderInputBuffer(int r3) {
        this(r3, 0);
    }

    private ByteBuffer createReplacementByteBuffer(int r3) {
        int r4 = this.bufferReplacementMode;
        if (r4 != 1) goto L7;
        return ByteBuffer.allocate(r3);
    L7:
        if (r4 == 2) goto L9;
        ByteBuffer r5 = this.data;
        if (r5 != null) goto L13;
        int r6 = 0;
    L15:
        throw new InsufficientCapacityException(r6, r3);
    L13:
        r6 = r5.capacity();
        goto L15
    L9:
        return ByteBuffer.allocateDirect(r3);
    }

    public static DecoderInputBuffer newNoDataInstance() {
        return new DecoderInputBuffer(0);
    }

    @Override // androidx.media3.decoder.Buffer
    public void clear() {
        super.clear();
        ByteBuffer r3 = this.data;
        if (r3 == null) goto L5;
        r3.clear();
    L5:
        ByteBuffer r4 = this.supplementalData;
        if (r4 == null) goto L8;
        r4.clear();
    L8:
        this.waitingForKeys = false;
    }

    @EnsuresNonNull
    public void ensureSpaceForWrite(int r4) {
        int r5 = r4 + this.paddingSize;
        ByteBuffer r3 = this.data;
        if (r3 != null) goto L6;
        this.data = createReplacementByteBuffer(r5);
        return;
    L6:
        int r6 = r3.capacity();
        int r7 = r3.position();
        int r8 = r5 + r7;
        if (r6 < r8) goto L10;
        this.data = r3;
        return;
    L10:
        ByteBuffer r9 = createReplacementByteBuffer(r8);
        r9.order(r3.order());
        if (r7 <= 0) goto L13;
        r3.flip();
        r9.put(r3);
    L13:
        this.data = r9;
    }

    public final void flip() {
        ByteBuffer r3 = this.data;
        if (r3 == null) goto L5;
        r3.flip();
    L5:
        ByteBuffer r4 = this.supplementalData;
        if (r4 == null) goto L9;
        r4.flip();
        return;
    }

    public final boolean isEncrypted() {
        return getFlag(1073741824);
    }

    @EnsuresNonNull
    public void resetSupplementalData(int r3) {
        ByteBuffer r4 = this.supplementalData;
        if (r4 != null) goto L5;
    L9:
        this.supplementalData = ByteBuffer.allocate(r3);
        return;
    L5:
        if (r4.capacity() < r3) goto L9;
        this.supplementalData.clear();
    }

    public DecoderInputBuffer(int r3, int r4) {
        this.cryptoInfo = new CryptoInfo();
        this.bufferReplacementMode = r3;
        this.paddingSize = r4;
    }
}
