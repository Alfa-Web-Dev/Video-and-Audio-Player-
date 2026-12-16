package androidx.media3.effect;

import android.graphics.Bitmap;
import androidx.media3.common.Format;

/* JADX INFO: loaded from: classes2.dex */
final class BitmapFrame implements Frame {
    private final Bitmap bitmap;
    private final Metadata metadata;

    public static final class Metadata implements Frame.Metadata {
        private final Format format;
        private final long presentationTimeUs;

        public Metadata(long r3, Format r4) {
            this.presentationTimeUs = r3;
            this.format = r4;
        }

        public Format getFormat() {
            return this.format;
        }

        public long getPresentationTimeUs() {
            return this.presentationTimeUs;
        }
    }

    public BitmapFrame(Bitmap r3, Metadata r4) {
        this.bitmap = r3;
        this.metadata = r4;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    @Override // androidx.media3.effect.Frame
    public /* bridge */ /* synthetic */ Frame.Metadata getMetadata() {
        return getMetadata();
    }

    @Override // androidx.media3.effect.Frame
    public void release() {
        this.bitmap.recycle();
    }

    @Override // androidx.media3.effect.Frame
    public Metadata getMetadata() {
        return this.metadata;
    }
}
