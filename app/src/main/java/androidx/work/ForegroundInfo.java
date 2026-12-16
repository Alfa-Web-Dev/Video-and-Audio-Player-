package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ForegroundInfo {
    private final int mForegroundServiceType;
    private final Notification mNotification;
    private final int mNotificationId;

    public ForegroundInfo(int r3, @NonNull Notification r4) {
        this(r3, r4, 0);
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (ForegroundInfo.class != r4.getClass()) goto L18;
        ForegroundInfo r5 = (ForegroundInfo) r4;
        if (this.mNotificationId == r5.mNotificationId) goto L14;
        return false;
    L14:
        if (this.mForegroundServiceType == r5.mForegroundServiceType) goto L17;
        return false;
    L17:
        return this.mNotification.equals(r5.mNotification);
    }

    public int getForegroundServiceType() {
        return this.mForegroundServiceType;
    }

    @NonNull
    public Notification getNotification() {
        return this.mNotification;
    }

    public int getNotificationId() {
        return this.mNotificationId;
    }

    public int hashCode() {
        return (((this.mNotificationId * 31) + this.mForegroundServiceType) * 31) + this.mNotification.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.mNotificationId + ", mForegroundServiceType=" + this.mForegroundServiceType + ", mNotification=" + this.mNotification + '}';
    }

    public ForegroundInfo(int r3, @NonNull Notification r4, int r5) {
        this.mNotificationId = r3;
        this.mNotification = r4;
        this.mForegroundServiceType = r5;
    }
}
