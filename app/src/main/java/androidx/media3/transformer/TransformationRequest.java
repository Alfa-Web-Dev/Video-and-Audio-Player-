package androidx.media3.transformer;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TransformationRequest {

    @Nullable
    public final String audioMimeType;
    public final int hdrMode;
    public final int outputHeight;

    @Nullable
    public final String videoMimeType;

    /* JADX INFO: renamed from: androidx.media3.transformer.TransformationRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        @Nullable
        private String audioMimeType;
        private int hdrMode;
        private int outputHeight;

        @Nullable
        private String videoMimeType;

        /* synthetic */ Builder(TransformationRequest r3, AnonymousClass1 r4) {
            this(r3);
        }

        public TransformationRequest build() {
            return new TransformationRequest(this.outputHeight, this.audioMimeType, this.videoMimeType, this.hdrMode, null);
        }

        @CanIgnoreReturnValue
        public Builder setAudioMimeType(@Nullable String r3) {
            String r4 = MimeTypes.normalizeMimeType(r3);
            if (r4 != null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            Preconditions.l(r5, "Not an audio MIME type: %s", r4);
            this.audioMimeType = r4;
            return this;
        L5:
            if (MimeTypes.isAudio(r4) == true) goto L8;
            r5 = false;
            goto L9
        }

        @CanIgnoreReturnValue
        public Builder setHdrMode(int r3) {
            this.hdrMode = r3;
            return this;
        }

        @CanIgnoreReturnValue
        Builder setResolution(int r3) {
            this.outputHeight = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setVideoMimeType(@Nullable String r3) {
            String r4 = MimeTypes.normalizeMimeType(r3);
            if (r4 != null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            Preconditions.l(r5, "Not a video MIME type: %s", r4);
            this.videoMimeType = r4;
            return this;
        L5:
            if (MimeTypes.isVideo(r4) == true) goto L8;
            r5 = false;
            goto L9
        }

        public Builder() {
            this.outputHeight = -1;
        }

        private Builder(TransformationRequest r3) {
            this.outputHeight = r3.outputHeight;
            this.audioMimeType = r3.audioMimeType;
            this.videoMimeType = r3.videoMimeType;
            this.hdrMode = r3.hdrMode;
        }
    }

    /* synthetic */ TransformationRequest(int r3, String r4, String r5, int r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TransformationRequest) == true) goto L8;
        return false;
    L8:
        TransformationRequest r6 = (TransformationRequest) r5;
        if (this.outputHeight == r6.outputHeight) goto L11;
    L17:
        return false;
    L11:
        if (Objects.equals(this.audioMimeType, r6.audioMimeType) == false) goto L17;
        if (Objects.equals(this.videoMimeType, r6.videoMimeType) == false) goto L17;
        if (this.hdrMode != r6.hdrMode) goto L17;
        return true;
    }

    public int hashCode() {
        int r3 = this.outputHeight * 31;
        String r4 = this.audioMimeType;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.videoMimeType;
        if (r8 == null) goto L10;
        r5 = r8.hashCode();
    L10:
        return ((r7 + r5) * 31) + this.hdrMode;
    L5:
        r6 = 0;
        goto L6
    }

    public String toString() {
        return "TransformationRequest{outputHeight=" + this.outputHeight + ", audioMimeType='" + this.audioMimeType + "', videoMimeType='" + this.videoMimeType + "', hdrMode=" + this.hdrMode + '}';
    }

    private TransformationRequest(int r3, @Nullable String r4, @Nullable String r5, int r6) {
        this.outputHeight = r3;
        this.audioMimeType = r4;
        this.videoMimeType = r5;
        this.hdrMode = r6;
    }
}
