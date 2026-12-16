package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalCustomContentAction
public final class CustomContentAction {
    static final String KEY_ID = "androidx.browser.customtabs.customcontentaction.ID";
    static final String KEY_LABEL = "androidx.browser.customtabs.customcontentaction.LABEL";
    static final String KEY_PENDING_INTENT = "androidx.browser.customtabs.customcontentaction.PENDING_INTENT";
    static final String KEY_TARGET_TYPE = "androidx.browser.customtabs.customcontentaction.TARGET_TYPE";
    private final int mId;
    private final String mLabel;
    private final PendingIntent mPendingIntent;
    private final int mTargetType;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomContentAction$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final int mId;
        private final String mLabel;
        private final PendingIntent mPendingIntent;
        private final int mTargetType;

        public Builder(@IntRange(from = 0) int r3, String r4, PendingIntent r5, int r6) {
            if (r4.isEmpty() == true) goto L17;
            if (r3 < 0) goto L15;
            if (r6 != 1) goto L8;
        L12:
            this.mId = r3;
            this.mLabel = r4;
            this.mPendingIntent = r5;
            this.mTargetType = r6;
            return;
        L8:
            if (r6 == 2) goto L12;
            throw new IllegalArgumentException("Invalid target type: " + r6);
        L15:
            throw new IllegalArgumentException("Id cannot be set to negative numbers.");
        L17:
            throw new IllegalArgumentException("Label cannot be empty.");
        }

        public CustomContentAction build() {
            return new CustomContentAction(this.mId, this.mLabel, this.mPendingIntent, this.mTargetType, null);
        }
    }

    /* synthetic */ CustomContentAction(int r3, String r4, PendingIntent r5, int r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    static CustomContentAction fromBundle(Bundle r6) {
        if (r6.containsKey(KEY_ID) == true) goto L5;
        return null;
    L5:
        int r3 = r6.getInt(KEY_ID);
        String r4 = r6.getString(KEY_LABEL);
        if (TextUtils.isEmpty(r4) == false) goto L9;
        return null;
    L9:
        if (Build.VERSION.SDK_INT < 33) goto L11;
        PendingIntent r5 = (PendingIntent) b.a(r6, KEY_PENDING_INTENT, PendingIntent.class);
    L12:
        if (r5 != null) goto L14;
        return null;
    L14:
        int r7 = r6.getInt(KEY_TARGET_TYPE, 0);
        if (r7 == 1) goto L20;
        if (r7 == 2) goto L20;
        return null;
    L20:
        return new CustomContentAction(r3, r4, r5, r7);
    L11:
        r5 = (PendingIntent) r6.getParcelable(KEY_PENDING_INTENT);
        goto L12
    }

    public int getId() {
        return this.mId;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    public int getTargetType() {
        return this.mTargetType;
    }

    Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putInt(KEY_ID, this.mId);
        r3.putString(KEY_LABEL, this.mLabel);
        r3.putParcelable(KEY_PENDING_INTENT, this.mPendingIntent);
        r3.putInt(KEY_TARGET_TYPE, this.mTargetType);
        return r3;
    }

    private CustomContentAction(int r3, String r4, PendingIntent r5, int r6) {
        this.mId = r3;
        this.mLabel = r4;
        this.mPendingIntent = r5;
        this.mTargetType = r6;
    }
}
