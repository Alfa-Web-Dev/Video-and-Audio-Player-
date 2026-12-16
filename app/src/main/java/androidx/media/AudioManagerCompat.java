package androidx.media;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
public final class AudioManagerCompat {
    public static final int AUDIOFOCUS_GAIN = 1;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;
    private static final String TAG = "AudioManCompat";

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static boolean isVolumeFixed(AudioManager r3) {
            return r3.isVolumeFixed();
        }
    }

    @RequiresApi(26)
    private static class Api26Impl {
        private Api26Impl() {
        }

        @DoNotInline
        static int abandonAudioFocusRequest(AudioManager r3, AudioFocusRequest r4) {
            return r3.abandonAudioFocusRequest(r4);
        }

        @DoNotInline
        static int requestAudioFocus(AudioManager r3, AudioFocusRequest r4) {
            return r3.requestAudioFocus(r4);
        }
    }

    @RequiresApi(28)
    private static class Api28Impl {
        private Api28Impl() {
        }

        @DoNotInline
        static int getStreamMinVolume(AudioManager r3, int r4) {
            return r3.getStreamMinVolume(r4);
        }
    }

    private AudioManagerCompat() {
    }

    public static int abandonAudioFocusRequest(@NonNull AudioManager r3, @NonNull AudioFocusRequestCompat r4) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (Build.VERSION.SDK_INT < 26) goto L9;
        return Api26Impl.abandonAudioFocusRequest(r3, r4.getAudioFocusRequest());
    L9:
        return r3.abandonAudioFocus(r4.getOnAudioFocusChangeListener());
    L11:
        throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
    L13:
        throw new IllegalArgumentException("AudioManager must not be null");
    }

    @IntRange(from = 0)
    public static int getStreamMaxVolume(@NonNull AudioManager r3, int r4) {
        return r3.getStreamMaxVolume(r4);
    }

    @IntRange(from = 0)
    public static int getStreamMinVolume(@NonNull AudioManager r3, int r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return Api28Impl.getStreamMinVolume(r3, r4);
    }

    public static boolean isVolumeFixed(@NonNull AudioManager r3) {
        return Api21Impl.isVolumeFixed(r3);
    }

    public static int requestAudioFocus(@NonNull AudioManager r3, @NonNull AudioFocusRequestCompat r4) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (Build.VERSION.SDK_INT < 26) goto L9;
        return Api26Impl.requestAudioFocus(r3, r4.getAudioFocusRequest());
    L9:
        return r3.requestAudioFocus(r4.getOnAudioFocusChangeListener(), r4.getAudioAttributesCompat().getLegacyStreamType(), r4.getFocusGain());
    L11:
        throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
    L13:
        throw new IllegalArgumentException("AudioManager must not be null");
    }
}
