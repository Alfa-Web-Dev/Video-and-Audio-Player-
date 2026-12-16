package androidx.mediarouter.media;

import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class MediaRouterParams {
    public static final int DIALOG_TYPE_DEFAULT = 1;
    public static final int DIALOG_TYPE_DYNAMIC_GROUP = 2;
    public static final String ENABLE_GROUP_VOLUME_UX = "androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String EXTRAS_KEY_FIXED_CAST_ICON = "androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON";
    final int mDialogType;
    final Bundle mExtras;
    final boolean mMediaTransferReceiverEnabled;
    final boolean mOutputSwitcherEnabled;
    final boolean mTransferToLocalEnabled;

    public static final class Builder {
        int mDialogType;
        Bundle mExtras;
        boolean mMediaTransferEnabled;
        boolean mOutputSwitcherEnabled;
        boolean mTransferToLocalEnabled;

        public Builder() {
            boolean r3 = true;
            this.mDialogType = 1;
            if (Build.VERSION.SDK_INT >= 30) goto L6;
            r3 = false;
        L6:
            this.mMediaTransferEnabled = r3;
        }

        @NonNull
        public MediaRouterParams build() {
            return new MediaRouterParams(this);
        }

        @NonNull
        public Builder setDialogType(int r3) {
            this.mDialogType = r3;
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder setExtras(@Nullable Bundle r3) {
            if (r3 != null) goto L4;
            Bundle r4 = null;
        L5:
            this.mExtras = r4;
            return this;
        L4:
            r4 = new Bundle(r3);
            goto L5
        }

        @NonNull
        public Builder setMediaTransferReceiverEnabled(boolean r3) {
            if (Build.VERSION.SDK_INT < 30) goto L5;
            this.mMediaTransferEnabled = r3;
        L5:
            return this;
        }

        @NonNull
        public Builder setOutputSwitcherEnabled(boolean r3) {
            if (Build.VERSION.SDK_INT < 30) goto L5;
            this.mOutputSwitcherEnabled = r3;
        L5:
            return this;
        }

        @NonNull
        public Builder setTransferToLocalEnabled(boolean r3) {
            if (Build.VERSION.SDK_INT < 30) goto L5;
            this.mTransferToLocalEnabled = r3;
        L5:
            return this;
        }

        public Builder(@NonNull MediaRouterParams r4) {
            boolean r3 = true;
            this.mDialogType = 1;
            if (Build.VERSION.SDK_INT >= 30) goto L6;
            r3 = false;
        L6:
            this.mMediaTransferEnabled = r3;
            if (r4 == null) goto L15;
            this.mDialogType = r4.mDialogType;
            this.mOutputSwitcherEnabled = r4.mOutputSwitcherEnabled;
            this.mTransferToLocalEnabled = r4.mTransferToLocalEnabled;
            this.mMediaTransferEnabled = r4.mMediaTransferReceiverEnabled;
            if (r4.mExtras != null) goto L11;
            Bundle r5 = null;
        L12:
            this.mExtras = r5;
            return;
        L11:
            r5 = new Bundle(r4.mExtras);
            goto L12
        L15:
            throw new NullPointerException("params should not be null!");
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface DialogType {
    }

    MediaRouterParams(@NonNull Builder r3) {
        this.mDialogType = r3.mDialogType;
        this.mMediaTransferReceiverEnabled = r3.mMediaTransferEnabled;
        this.mOutputSwitcherEnabled = r3.mOutputSwitcherEnabled;
        this.mTransferToLocalEnabled = r3.mTransferToLocalEnabled;
        Bundle r4 = r3.mExtras;
        if (r4 != null) goto L5;
        Bundle r5 = Bundle.EMPTY;
    L6:
        this.mExtras = r5;
        return;
    L5:
        r5 = new Bundle(r4);
        goto L6
    }

    public int getDialogType() {
        return this.mDialogType;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Bundle getExtras() {
        return this.mExtras;
    }

    public boolean isMediaTransferReceiverEnabled() {
        return this.mMediaTransferReceiverEnabled;
    }

    public boolean isOutputSwitcherEnabled() {
        return this.mOutputSwitcherEnabled;
    }

    public boolean isTransferToLocalEnabled() {
        return this.mTransferToLocalEnabled;
    }
}
