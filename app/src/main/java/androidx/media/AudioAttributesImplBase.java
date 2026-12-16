package androidx.media;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesImplBase implements AudioAttributesImpl {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int mContentType;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int mFlags;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int mLegacyStream;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int mUsage;

    static class Builder implements AudioAttributesImpl.Builder {
        private int mContentType;
        private int mFlags;
        private int mLegacyStream;
        private int mUsage;

        Builder() {
            this.mUsage = 0;
            this.mContentType = 0;
            this.mFlags = 0;
            this.mLegacyStream = -1;
        }

        private Builder setInternalLegacyStreamType(int r4) {
            switch(r4) {
                case 0: goto L15;
                case 1: goto L14;
                case 2: goto L13;
                case 3: goto L12;
                case 4: goto L11;
                case 5: goto L10;
                case 6: goto L9;
                case 7: goto L8;
                case 8: goto L7;
                case 9: goto L6;
                case 10: goto L5;
                default: goto L4;
            };
        L4:
            Log.e("AudioAttributesCompat", "Invalid stream type " + r4 + " for AudioAttributesCompat");
        L16:
            this.mUsage = AudioAttributesImplBase.usageForStreamType(r4);
            return this;
        L5:
            this.mContentType = 1;
            goto L16
        L6:
            this.mContentType = 4;
            goto L16
        L7:
            this.mContentType = 4;
            goto L16
        L8:
            this.mFlags = 1 | this.mFlags;
            goto L14
        L9:
            this.mContentType = 1;
            this.mFlags |= 4;
            goto L16
        L10:
            this.mContentType = 4;
            goto L16
        L11:
            this.mContentType = 4;
            goto L16
        L12:
            this.mContentType = 2;
            goto L16
        L13:
            this.mContentType = 4;
        L14:
            this.mContentType = 4;
            goto L16
        L15:
            this.mContentType = 1;
            goto L16
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public AudioAttributesImpl build() {
            return new AudioAttributesImplBase(this.mContentType, this.mFlags, this.mUsage, this.mLegacyStream);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder setContentType(int r3) {
            return setContentType(r3);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder setFlags(int r3) {
            return setFlags(r3);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder setLegacyStreamType(int r3) {
            return setLegacyStreamType(r3);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public /* bridge */ /* synthetic */ AudioAttributesImpl.Builder setUsage(int r3) {
            return setUsage(r3);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public Builder setContentType(int r3) {
            if (r3 != 0) goto L4;
        L13:
            this.mContentType = r3;
            return this;
        L4:
            if (r3 == 1) goto L13;
            if (r3 == 2) goto L13;
            if (r3 == 3) goto L13;
            if (r3 == 4) goto L13;
            this.mContentType = 0;
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public Builder setFlags(int r3) {
            this.mFlags = (r3 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) | this.mFlags;
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public Builder setLegacyStreamType(int r3) {
            if (r3 == 10) goto L7;
            this.mLegacyStream = r3;
            return setInternalLegacyStreamType(r3);
        L7:
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public Builder setUsage(int r3) {
            switch(r3) {
                case 0: goto L7;
                case 1: goto L7;
                case 2: goto L7;
                case 3: goto L7;
                case 4: goto L7;
                case 5: goto L7;
                case 6: goto L7;
                case 7: goto L7;
                case 8: goto L7;
                case 9: goto L7;
                case 10: goto L7;
                case 11: goto L7;
                case 12: goto L7;
                case 13: goto L7;
                case 14: goto L7;
                case 15: goto L7;
                case 16: goto L5;
                default: goto L3;
            };
        L3:
            this.mUsage = 0;
            return this;
        L5:
            this.mUsage = 12;
            return this;
        L7:
            this.mUsage = r3;
            return this;
        }

        Builder(AudioAttributesCompat r3) {
            this.mUsage = 0;
            this.mContentType = 0;
            this.mFlags = 0;
            this.mLegacyStream = -1;
            this.mUsage = r3.getUsage();
            this.mContentType = r3.getContentType();
            this.mFlags = r3.getFlags();
            this.mLegacyStream = r3.getRawLegacyStreamType();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AudioAttributesImplBase() {
        this.mUsage = 0;
        this.mContentType = 0;
        this.mFlags = 0;
        this.mLegacyStream = -1;
    }

    static int usageForStreamType(int r3) {
        switch(r3) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L19;
            case 8: goto L8;
            case 9: goto L4;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        return 11;
    L8:
        return 3;
    L10:
        return 2;
    L11:
        return 5;
    L13:
        return 4;
    L15:
        return 1;
    L17:
        return 6;
    L19:
        return 13;
    L21:
        return 2;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AudioAttributesImplBase) == true) goto L5;
        return false;
    L5:
        AudioAttributesImplBase r5 = (AudioAttributesImplBase) r4;
        if (this.mContentType == r5.getContentType()) goto L8;
    L15:
        return false;
    L8:
        if (this.mFlags != r5.getFlags()) goto L15;
        if (this.mUsage != r5.getUsage()) goto L15;
        if (this.mLegacyStream != r5.mLegacyStream) goto L15;
        return true;
    }

    @Override // androidx.media.AudioAttributesImpl
    @Nullable
    public Object getAudioAttributes() {
        return null;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.mContentType;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getFlags() {
        int r3 = this.mFlags;
        int r4 = getLegacyStreamType();
        if (r4 != 6) goto L6;
        r3 = r3 | 4;
    L9:
        return r3 & 273;
    L6:
        if (r4 != 7) goto L9;
        r3 = r3 | 1;
        goto L9
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getLegacyStreamType() {
        int r3 = this.mLegacyStream;
        if (r3 == (-1)) goto L6;
        return r3;
    L6:
        return AudioAttributesCompat.toVolumeStreamType(false, this.mFlags, this.mUsage);
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getRawLegacyStreamType() {
        return this.mLegacyStream;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getUsage() {
        return this.mUsage;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getVolumeControlStream() {
        return AudioAttributesCompat.toVolumeStreamType(true, this.mFlags, this.mUsage);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.mContentType), Integer.valueOf(this.mFlags), Integer.valueOf(this.mUsage), Integer.valueOf(this.mLegacyStream)});
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder("AudioAttributesCompat:");
        if (this.mLegacyStream == (-1)) goto L5;
        r3.append(" stream=");
        r3.append(this.mLegacyStream);
        r3.append(" derived");
    L5:
        r3.append(" usage=");
        r3.append(AudioAttributesCompat.usageToString(this.mUsage));
        r3.append(" content=");
        r3.append(this.mContentType);
        r3.append(" flags=0x");
        r3.append(Integer.toHexString(this.mFlags).toUpperCase());
        return r3.toString();
    }

    AudioAttributesImplBase(int r3, int r4, int r5, int r6) {
        this.mContentType = r3;
        this.mFlags = r4;
        this.mUsage = r5;
        this.mLegacyStream = r6;
    }
}
