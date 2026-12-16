package androidx.media;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes2.dex */
public class AudioFocusRequestCompat {
    static final AudioAttributesCompat FOCUS_DEFAULT_ATTR = null;
    private final AudioAttributesCompat mAudioAttributesCompat;
    private final Handler mFocusChangeHandler;
    private final int mFocusGain;
    private final Object mFrameworkAudioFocusRequest;
    private final AudioManager.OnAudioFocusChangeListener mOnAudioFocusChangeListener;
    private final boolean mPauseOnDuck;

    @RequiresApi(26)
    private static class Api26Impl {
        private Api26Impl() {
        }

        @DoNotInline
        static AudioFocusRequest createInstance(int r3, AudioAttributes r4, boolean r5, AudioManager.OnAudioFocusChangeListener r6, Handler r7) {
            return new AudioFocusRequest.Builder(r3).setAudioAttributes(r4).setWillPauseWhenDucked(r5).setOnAudioFocusChangeListener(r6, r7).build();
        }
    }

    public static final class Builder {
        private AudioAttributesCompat mAudioAttributesCompat;
        private Handler mFocusChangeHandler;
        private int mFocusGain;
        private AudioManager.OnAudioFocusChangeListener mOnAudioFocusChangeListener;
        private boolean mPauseOnDuck;

        public Builder(int r3) {
            this.mAudioAttributesCompat = AudioFocusRequestCompat.FOCUS_DEFAULT_ATTR;
            setFocusGain(r3);
        }

        private static boolean isValidFocusGain(int r3) {
            if (r3 != 1) goto L5;
        L12:
            return true;
        L5:
            if (r3 == 2) goto L12;
            if (r3 == 3) goto L12;
            if (r3 == 4) goto L12;
            return false;
        }

        public AudioFocusRequestCompat build() {
            if (this.mOnAudioFocusChangeListener == null) goto L7;
            return new AudioFocusRequestCompat(this.mFocusGain, this.mOnAudioFocusChangeListener, this.mFocusChangeHandler, this.mAudioAttributesCompat, this.mPauseOnDuck);
        L7:
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        @NonNull
        public Builder setAudioAttributes(@NonNull AudioAttributesCompat r3) {
            if (r3 == null) goto L6;
            this.mAudioAttributesCompat = r3;
            return this;
        L6:
            throw new NullPointerException("Illegal null AudioAttributes");
        }

        @NonNull
        public Builder setFocusGain(int r4) {
            if (isValidFocusGain(r4) == false) goto L7;
            this.mFocusGain = r4;
            return this;
        L7:
            throw new IllegalArgumentException("Illegal audio focus gain type " + r4);
        }

        @NonNull
        public Builder setOnAudioFocusChangeListener(@NonNull AudioManager.OnAudioFocusChangeListener r3) {
            return setOnAudioFocusChangeListener(r3, new Handler(Looper.getMainLooper()));
        }

        @NonNull
        public Builder setWillPauseWhenDucked(boolean r3) {
            this.mPauseOnDuck = r3;
            return this;
        }

        @NonNull
        public Builder setOnAudioFocusChangeListener(@NonNull AudioManager.OnAudioFocusChangeListener r3, @NonNull Handler r4) {
            if (r3 == null) goto L9;
            if (r4 == null) goto L7;
            this.mOnAudioFocusChangeListener = r3;
            this.mFocusChangeHandler = r4;
            return this;
        L7:
            throw new IllegalArgumentException("Handler must not be null");
        L9:
            throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
        }

        public Builder(@NonNull AudioFocusRequestCompat r3) {
            this.mAudioAttributesCompat = AudioFocusRequestCompat.FOCUS_DEFAULT_ATTR;
            if (r3 == null) goto L7;
            this.mFocusGain = r3.getFocusGain();
            this.mOnAudioFocusChangeListener = r3.getOnAudioFocusChangeListener();
            this.mFocusChangeHandler = r3.getFocusChangeHandler();
            this.mAudioAttributesCompat = r3.getAudioAttributesCompat();
            this.mPauseOnDuck = r3.willPauseWhenDucked();
            return;
        L7:
            throw new IllegalArgumentException("AudioFocusRequestCompat to copy must not be null");
        }
    }

    private static class OnAudioFocusChangeListenerHandlerCompat implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {
        private static final int FOCUS_CHANGE = 2782386;
        private final Handler mHandler;
        private final AudioManager.OnAudioFocusChangeListener mListener;

        OnAudioFocusChangeListenerHandlerCompat(@NonNull AudioManager.OnAudioFocusChangeListener r3, @NonNull Handler r4) {
            this.mListener = r3;
            this.mHandler = new Handler(r4.getLooper(), this);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3.what != FOCUS_CHANGE) goto L6;
            this.mListener.onAudioFocusChange(r3.arg1);
            return true;
        L6:
            return false;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int r4) {
            Handler r3 = this.mHandler;
            r3.sendMessage(Message.obtain(r3, FOCUS_CHANGE, r4, 0));
        }
    }

    static {
        FOCUS_DEFAULT_ATTR = new AudioAttributesCompat.Builder().setUsage(1).build();
    }

    AudioFocusRequestCompat(int r4, AudioManager.OnAudioFocusChangeListener r5, Handler r6, AudioAttributesCompat r7, boolean r8) {
        this.mFocusGain = r4;
        this.mFocusChangeHandler = r6;
        this.mAudioAttributesCompat = r7;
        this.mPauseOnDuck = r8;
        int r9 = Build.VERSION.SDK_INT;
        if (r9 < 26) goto L5;
    L7:
        this.mOnAudioFocusChangeListener = r5;
    L8:
        if (r9 < 26) goto L11;
        this.mFrameworkAudioFocusRequest = Api26Impl.createInstance(r4, getAudioAttributes(), r8, this.mOnAudioFocusChangeListener, r6);
        return;
    L11:
        this.mFrameworkAudioFocusRequest = null;
        return;
    L5:
        if (r6.getLooper() == Looper.getMainLooper()) goto L7;
        this.mOnAudioFocusChangeListener = new OnAudioFocusChangeListenerHandlerCompat(r5, r6);
        goto L8
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AudioFocusRequestCompat) == true) goto L8;
        return false;
    L8:
        AudioFocusRequestCompat r6 = (AudioFocusRequestCompat) r5;
        if (this.mFocusGain == r6.mFocusGain) goto L11;
    L19:
        return false;
    L11:
        if (this.mPauseOnDuck != r6.mPauseOnDuck) goto L19;
        if (ObjectsCompat.equals(this.mOnAudioFocusChangeListener, r6.mOnAudioFocusChangeListener) == false) goto L19;
        if (ObjectsCompat.equals(this.mFocusChangeHandler, r6.mFocusChangeHandler) == false) goto L19;
        if (ObjectsCompat.equals(this.mAudioAttributesCompat, r6.mAudioAttributesCompat) == false) goto L19;
        return true;
    }

    @RequiresApi(21)
    AudioAttributes getAudioAttributes() {
        AudioAttributesCompat r3 = this.mAudioAttributesCompat;
        if (r3 != null) goto L5;
        return null;
    L5:
        return (AudioAttributes) r3.unwrap();
    }

    @NonNull
    public AudioAttributesCompat getAudioAttributesCompat() {
        return this.mAudioAttributesCompat;
    }

    @RequiresApi(26)
    AudioFocusRequest getAudioFocusRequest() {
        return b.a(this.mFrameworkAudioFocusRequest);
    }

    @NonNull
    public Handler getFocusChangeHandler() {
        return this.mFocusChangeHandler;
    }

    public int getFocusGain() {
        return this.mFocusGain;
    }

    @NonNull
    public AudioManager.OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
        return this.mOnAudioFocusChangeListener;
    }

    public int hashCode() {
        return ObjectsCompat.hash(new Object[]{Integer.valueOf(this.mFocusGain), this.mOnAudioFocusChangeListener, this.mFocusChangeHandler, this.mAudioAttributesCompat, Boolean.valueOf(this.mPauseOnDuck)});
    }

    public boolean willPauseWhenDucked() {
        return this.mPauseOnDuck;
    }
}
