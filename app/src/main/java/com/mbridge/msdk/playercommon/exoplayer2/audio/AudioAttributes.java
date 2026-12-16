package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.annotation.TargetApi;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioAttributes {
    public static final AudioAttributes DEFAULT = null;
    private android.media.AudioAttributes audioAttributesV21;
    public final int contentType;
    public final int flags;
    public final int usage;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.audio.AudioAttributes$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int contentType;
        private int flags;
        private int usage;

        public Builder() {
            this.contentType = 0;
            this.flags = 0;
            this.usage = 1;
        }

        public AudioAttributes build() {
            return new AudioAttributes(this.contentType, this.flags, this.usage, null);
        }

        public Builder setContentType(int r3) {
            this.contentType = r3;
            return this;
        }

        public Builder setFlags(int r3) {
            this.flags = r3;
            return this;
        }

        public Builder setUsage(int r3) {
            this.usage = r3;
            return this;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    /* synthetic */ AudioAttributes(int r3, int r4, int r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (AudioAttributes.class != r5.getClass()) goto L17;
        AudioAttributes r6 = (AudioAttributes) r5;
        if (this.contentType != r6.contentType) goto L17;
        if (this.flags != r6.flags) goto L17;
        if (this.usage != r6.usage) goto L17;
        return true;
    }

    @TargetApi(21)
    android.media.AudioAttributes getAudioAttributesV21() {
        if (this.audioAttributesV21 != null) goto L6;
        this.audioAttributesV21 = new android.media.AudioAttributes.Builder().setContentType(this.contentType).setFlags(this.flags).setUsage(this.usage).build();
    L6:
        return this.audioAttributesV21;
    }

    public int hashCode() {
        return ((((this.contentType + 527) * 31) + this.flags) * 31) + this.usage;
    }

    private AudioAttributes(int r3, int r4, int r5) {
        this.contentType = r3;
        this.flags = r4;
        this.usage = r5;
    }
}
