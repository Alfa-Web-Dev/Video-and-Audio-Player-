package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class AudioAttributesCompat implements VersionedParcelable {
    public static final int CONTENT_TYPE_MOVIE = 3;
    public static final int CONTENT_TYPE_MUSIC = 2;
    public static final int CONTENT_TYPE_SONIFICATION = 4;
    public static final int CONTENT_TYPE_SPEECH = 1;
    public static final int CONTENT_TYPE_UNKNOWN = 0;
    static final int FLAG_ALL = 1023;
    static final int FLAG_ALL_PUBLIC = 273;
    public static final int FLAG_AUDIBILITY_ENFORCED = 1;
    static final int FLAG_BEACON = 8;
    static final int FLAG_BYPASS_INTERRUPTION_POLICY = 64;
    static final int FLAG_BYPASS_MUTE = 128;
    static final int FLAG_DEEP_BUFFER = 512;
    public static final int FLAG_HW_AV_SYNC = 16;
    static final int FLAG_HW_HOTWORD = 32;
    static final int FLAG_LOW_LATENCY = 256;
    static final int FLAG_SCO = 4;
    static final int FLAG_SECURE = 2;
    static final int INVALID_STREAM_TYPE = -1;
    private static final int[] SDK_USAGES = null;
    private static final int SUPPRESSIBLE_CALL = 2;
    private static final int SUPPRESSIBLE_NOTIFICATION = 1;
    private static final SparseIntArray SUPPRESSIBLE_USAGES = null;
    static final String TAG = "AudioAttributesCompat";
    public static final int USAGE_ALARM = 4;
    public static final int USAGE_ASSISTANCE_ACCESSIBILITY = 11;
    public static final int USAGE_ASSISTANCE_NAVIGATION_GUIDANCE = 12;
    public static final int USAGE_ASSISTANCE_SONIFICATION = 13;
    public static final int USAGE_ASSISTANT = 16;
    public static final int USAGE_GAME = 14;
    public static final int USAGE_MEDIA = 1;
    public static final int USAGE_NOTIFICATION = 5;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_DELAYED = 9;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_INSTANT = 8;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_REQUEST = 7;
    public static final int USAGE_NOTIFICATION_EVENT = 10;
    public static final int USAGE_NOTIFICATION_RINGTONE = 6;
    public static final int USAGE_UNKNOWN = 0;
    static final int USAGE_VIRTUAL_SOURCE = 15;
    public static final int USAGE_VOICE_COMMUNICATION = 2;
    public static final int USAGE_VOICE_COMMUNICATION_SIGNALLING = 3;
    static boolean sForceLegacyBehavior;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AudioAttributesImpl mImpl;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface AttributeContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface AttributeUsage {
    }

    static abstract class AudioManagerHidden {
        public static final int STREAM_ACCESSIBILITY = 10;
        public static final int STREAM_BLUETOOTH_SCO = 6;
        public static final int STREAM_SYSTEM_ENFORCED = 7;
        public static final int STREAM_TTS = 9;

        private AudioManagerHidden() {
        }
    }

    public static class Builder {
        final AudioAttributesImpl.Builder mBuilderImpl;

        public Builder() {
            if (AudioAttributesCompat.sForceLegacyBehavior == false) goto L7;
            this.mBuilderImpl = new AudioAttributesImplBase.Builder();
            return;
        L7:
            if (Build.VERSION.SDK_INT < 26) goto L10;
            this.mBuilderImpl = new AudioAttributesImplApi26.Builder();
            return;
        L10:
            this.mBuilderImpl = new AudioAttributesImplApi21.Builder();
        }

        public AudioAttributesCompat build() {
            return new AudioAttributesCompat(this.mBuilderImpl.build());
        }

        public Builder setContentType(int r3) {
            this.mBuilderImpl.setContentType(r3);
            return this;
        }

        public Builder setFlags(int r3) {
            this.mBuilderImpl.setFlags(r3);
            return this;
        }

        public Builder setLegacyStreamType(int r3) {
            this.mBuilderImpl.setLegacyStreamType(r3);
            return this;
        }

        public Builder setUsage(int r3) {
            this.mBuilderImpl.setUsage(r3);
            return this;
        }

        public Builder(AudioAttributesCompat r3) {
            if (AudioAttributesCompat.sForceLegacyBehavior == false) goto L7;
            this.mBuilderImpl = new AudioAttributesImplBase.Builder(r3);
            return;
        L7:
            if (Build.VERSION.SDK_INT < 26) goto L10;
            this.mBuilderImpl = new AudioAttributesImplApi26.Builder(r3.unwrap());
            return;
        L10:
            this.mBuilderImpl = new AudioAttributesImplApi21.Builder(r3.unwrap());
        }
    }

    static {
        SparseIntArray r3 = new SparseIntArray();
        SUPPRESSIBLE_USAGES = r3;
        r3.put(5, 1);
        r3.put(6, 2);
        r3.put(7, 2);
        r3.put(8, 1);
        r3.put(9, 1);
        r3.put(10, 1);
        SDK_USAGES = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AudioAttributesCompat() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void setForceLegacyBehavior(boolean r3) {
        sForceLegacyBehavior = r3;
    }

    static int toVolumeStreamType(boolean r3, int r4, int r5) {
        if ((r4 & 1) != 1) goto L9;
        if (r3 == false) goto L6;
        return 1;
    L6:
        return 7;
    L9:
        if ((r4 & 4) != 4) goto L15;
        if (r3 == false) goto L12;
        return 0;
    L12:
        return 6;
    L15:
        switch(r5) {
            case 0: goto L33;
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L28;
            case 4: goto L27;
            case 5: goto L25;
            case 6: goto L23;
            case 7: goto L25;
            case 8: goto L25;
            case 9: goto L25;
            case 10: goto L25;
            case 11: goto L21;
            case 12: goto L33;
            case 13: goto L20;
            case 14: goto L33;
            case 15: goto L16;
            case 16: goto L33;
            default: goto L16;
        };
    L16:
        if (r3 == true) goto L19;
        return 3;
    L19:
        throw new IllegalArgumentException("Unknown usage value " + r5 + " in audio attributes");
    L20:
        return 1;
    L21:
        return 10;
    L23:
        return 2;
    L25:
        return 5;
    L27:
        return 4;
    L28:
        if (r3 == false) goto L30;
        return 0;
    L30:
        return 8;
    L32:
        return 0;
    L33:
        return 3;
    }

    static String usageToString(int r3) {
        switch(r3) {
            case 0: goto L35;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L27;
            case 5: goto L25;
            case 6: goto L23;
            case 7: goto L21;
            case 8: goto L19;
            case 9: goto L17;
            case 10: goto L15;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L9;
            case 14: goto L7;
            case 15: goto L4;
            case 16: goto L5;
            default: goto L4;
        };
    L5:
        return "USAGE_ASSISTANT";
    L7:
        return "USAGE_GAME";
    L9:
        return "USAGE_ASSISTANCE_SONIFICATION";
    L11:
        return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
    L13:
        return "USAGE_ASSISTANCE_ACCESSIBILITY";
    L15:
        return "USAGE_NOTIFICATION_EVENT";
    L17:
        return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
    L19:
        return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
    L21:
        return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
    L23:
        return "USAGE_NOTIFICATION_RINGTONE";
    L25:
        return "USAGE_NOTIFICATION";
    L27:
        return "USAGE_ALARM";
    L29:
        return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
    L31:
        return "USAGE_VOICE_COMMUNICATION";
    L33:
        return "USAGE_MEDIA";
    L35:
        return "USAGE_UNKNOWN";
    L4:
        return "unknown usage " + r3;
    }

    @Nullable
    public static AudioAttributesCompat wrap(@NonNull Object r3) {
        if (sForceLegacyBehavior == false) goto L7;
        return null;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L11;
        return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) r3));
    L11:
        return new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes) r3));
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof AudioAttributesCompat) == true) goto L5;
        return false;
    L5:
        AudioAttributesCompat r4 = (AudioAttributesCompat) r3;
        AudioAttributesImpl r5 = this.mImpl;
        if (r5 != null) goto L13;
        if (r4.mImpl != null) goto L11;
        return true;
    L11:
        return false;
    L13:
        return r5.equals(r4.mImpl);
    }

    public int getContentType() {
        return this.mImpl.getContentType();
    }

    public int getFlags() {
        return this.mImpl.getFlags();
    }

    public int getLegacyStreamType() {
        return this.mImpl.getLegacyStreamType();
    }

    int getRawLegacyStreamType() {
        return this.mImpl.getRawLegacyStreamType();
    }

    public int getUsage() {
        return this.mImpl.getUsage();
    }

    public int getVolumeControlStream() {
        return this.mImpl.getVolumeControlStream();
    }

    public int hashCode() {
        return this.mImpl.hashCode();
    }

    public String toString() {
        return this.mImpl.toString();
    }

    @Nullable
    public Object unwrap() {
        return this.mImpl.getAudioAttributes();
    }

    AudioAttributesCompat(AudioAttributesImpl r3) {
        this.mImpl = r3;
    }
}
