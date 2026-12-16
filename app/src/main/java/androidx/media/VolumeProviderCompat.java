package androidx.media;

import android.media.VolumeProvider;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VolumeProviderCompat {
    public static final int VOLUME_CONTROL_ABSOLUTE = 2;
    public static final int VOLUME_CONTROL_FIXED = 0;
    public static final int VOLUME_CONTROL_RELATIVE = 1;
    private Callback mCallback;
    private final String mControlId;
    private final int mControlType;
    private int mCurrentVolume;
    private final int mMaxVolume;
    private VolumeProvider mVolumeProviderFwk;

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static void setCurrentVolume(VolumeProvider r3, int r4) {
            r3.setCurrentVolume(r4);
        }
    }

    public static abstract class Callback {
        public Callback() {
        }

        public abstract void onVolumeChanged(VolumeProviderCompat r3);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ControlType {
    }

    public VolumeProviderCompat(int r3, int r4, int r5) {
        this(r3, r4, r5, null);
    }

    public final int getCurrentVolume() {
        return this.mCurrentVolume;
    }

    public final int getMaxVolume() {
        return this.mMaxVolume;
    }

    public final int getVolumeControl() {
        return this.mControlType;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final String getVolumeControlId() {
        return this.mControlId;
    }

    public Object getVolumeProvider() {
        if (this.mVolumeProviderFwk == null) goto L5;
        final VolumeProviderCompat r3 = this;
    L10:
        return r3.mVolumeProviderFwk;
    L5:
        if (Build.VERSION.SDK_INT < 30) goto L7;
        final int r4 = this.mControlType;
        final int r5 = this.mMaxVolume;
        final int r6 = this.mCurrentVolume;
        final String r7 = this.mControlId;
        r3 = this;
        r3.mVolumeProviderFwk = new AnonymousClass1(r3, r4, r5, r6, r7);
        goto L10
    L7:
        r3 = this;
        final int r8 = r3.mControlType;
        final int r9 = r3.mMaxVolume;
        final int r10 = r3.mCurrentVolume;
        r3.mVolumeProviderFwk = new AnonymousClass2(this, r8, r9, r10);
        goto L10
    }

    public void onAdjustVolume(int r3) {
    }

    public void onSetVolumeTo(int r3) {
    }

    public void setCallback(Callback r3) {
        this.mCallback = r3;
    }

    public final void setCurrentVolume(int r3) {
        this.mCurrentVolume = r3;
        Api21Impl.setCurrentVolume((VolumeProvider) getVolumeProvider(), r3);
        Callback r4 = this.mCallback;
        if (r4 == null) goto L6;
        r4.onVolumeChanged(this);
        return;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public VolumeProviderCompat(int r3, int r4, int r5, @Nullable String r6) {
        this.mControlType = r3;
        this.mMaxVolume = r4;
        this.mCurrentVolume = r5;
        this.mControlId = r6;
    }
}
