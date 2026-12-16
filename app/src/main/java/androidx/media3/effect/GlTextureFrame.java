package androidx.media3.effect;

import androidx.media3.common.Format;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ExperimentalApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalApi
public class GlTextureFrame implements Frame {
    public final Format format;
    public final GlTextureInfo glTextureInfo;
    private final Frame.Metadata metadata;
    public final long presentationTimeUs;
    public final Consumer<GlTextureInfo> releaseTextureCallback;
    public final Executor releaseTextureExecutor;
    public final long releaseTimeNs;

    /* JADX INFO: renamed from: androidx.media3.effect.GlTextureFrame$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Format format;
        private final GlTextureInfo glTextureInfo;
        private Frame.Metadata metadata;
        private long presentationTimeUs;
        private final Consumer<GlTextureInfo> releaseTextureCallback;
        private final Executor releaseTextureExecutor;
        private long releaseTimeNs;

        public Builder(GlTextureInfo r3, Executor r4, Consumer<GlTextureInfo> r5) {
            this.glTextureInfo = r3;
            this.releaseTextureExecutor = r4;
            this.releaseTextureCallback = r5;
            this.metadata = new AnonymousClass1(this);
            this.presentationTimeUs = -9223372036854775807L;
            this.format = new Format.Builder().build();
            this.releaseTimeNs = -9223372036854775807L;
        }

        static /* synthetic */ GlTextureInfo access$100(Builder r3) {
            return r3.glTextureInfo;
        }

        static /* synthetic */ long access$200(Builder r3) {
            return r3.presentationTimeUs;
        }

        static /* synthetic */ long access$300(Builder r3) {
            return r3.releaseTimeNs;
        }

        static /* synthetic */ Format access$400(Builder r3) {
            return r3.format;
        }

        static /* synthetic */ Frame.Metadata access$500(Builder r3) {
            return r3.metadata;
        }

        static /* synthetic */ Executor access$600(Builder r3) {
            return r3.releaseTextureExecutor;
        }

        static /* synthetic */ Consumer access$700(Builder r3) {
            return r3.releaseTextureCallback;
        }

        public GlTextureFrame build() {
            return new GlTextureFrame(this, null);
        }

        @CanIgnoreReturnValue
        public Builder setFormat(Format r3) {
            this.format = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMetadata(Frame.Metadata r3) {
            this.metadata = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPresentationTimeUs(long r3) {
            this.presentationTimeUs = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setReleaseTimeNs(long r3) {
            this.releaseTimeNs = r3;
            return this;
        }
    }

    /* synthetic */ GlTextureFrame(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public static /* synthetic */ void a(GlTextureFrame r3) {
        r3.releaseTextureCallback.accept(r3.glTextureInfo);
    }

    @Override // androidx.media3.effect.Frame
    public Frame.Metadata getMetadata() {
        return this.metadata;
    }

    @Override // androidx.media3.effect.Frame
    public void release() {
        this.releaseTextureExecutor.execute(new w2(this));
    }

    private GlTextureFrame(Builder r3) {
        this.glTextureInfo = Builder.access$100(r3);
        this.presentationTimeUs = Builder.access$200(r3);
        this.releaseTimeNs = Builder.access$300(r3);
        this.format = Builder.access$400(r3);
        this.metadata = Builder.access$500(r3);
        this.releaseTextureExecutor = Builder.access$600(r3);
        this.releaseTextureCallback = Builder.access$700(r3);
    }
}
