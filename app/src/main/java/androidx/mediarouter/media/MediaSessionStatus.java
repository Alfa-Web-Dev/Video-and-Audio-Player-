package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.TimeUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaSessionStatus {
    static final String KEY_EXTRAS = "extras";
    static final String KEY_QUEUE_PAUSED = "queuePaused";
    static final String KEY_SESSION_STATE = "sessionState";
    static final String KEY_TIMESTAMP = "timestamp";
    public static final int SESSION_STATE_ACTIVE = 0;
    public static final int SESSION_STATE_ENDED = 1;
    public static final int SESSION_STATE_INVALIDATED = 2;
    final Bundle mBundle;

    public static final class Builder {
        private final Bundle mBundle;

        public Builder(int r3) {
            this.mBundle = new Bundle();
            setTimestamp(SystemClock.elapsedRealtime());
            setSessionState(r3);
        }

        @NonNull
        public MediaSessionStatus build() {
            return new MediaSessionStatus(this.mBundle);
        }

        @NonNull
        public Builder setExtras(@Nullable Bundle r4) {
            if (r4 != null) goto L6;
            this.mBundle.putBundle("extras", null);
            return this;
        L6:
            this.mBundle.putBundle("extras", new Bundle(r4));
            return this;
        }

        @NonNull
        public Builder setQueuePaused(boolean r3) {
            this.mBundle.putBoolean(MediaSessionStatus.KEY_QUEUE_PAUSED, r3);
            return this;
        }

        @NonNull
        public Builder setSessionState(int r3) {
            this.mBundle.putInt(MediaSessionStatus.KEY_SESSION_STATE, r3);
            return this;
        }

        @NonNull
        public Builder setTimestamp(long r3) {
            this.mBundle.putLong("timestamp", r3);
            return this;
        }

        public Builder(@NonNull MediaSessionStatus r3) {
            if (r3 == null) goto L7;
            this.mBundle = new Bundle(r3.mBundle);
            return;
        L7:
            throw new IllegalArgumentException("status must not be null");
        }
    }

    MediaSessionStatus(Bundle r3) {
        this.mBundle = r3;
    }

    @Nullable
    public static MediaSessionStatus fromBundle(@Nullable Bundle r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new MediaSessionStatus(r3);
    }

    private static String sessionStateToString(int r3) {
        if (r3 != 0) goto L4;
        return AppMeasurementSdk.ConditionalUserProperty.ACTIVE;
    L4:
        if (r3 != 1) goto L6;
        return "ended";
    L6:
        if (r3 != 2) goto L8;
        return "invalidated";
    L8:
        return Integer.toString(r3);
    }

    @NonNull
    public Bundle asBundle() {
        return this.mBundle;
    }

    @Nullable
    public Bundle getExtras() {
        return this.mBundle.getBundle("extras");
    }

    public int getSessionState() {
        return this.mBundle.getInt(KEY_SESSION_STATE, 2);
    }

    public long getTimestamp() {
        return this.mBundle.getLong("timestamp");
    }

    public boolean isQueuePaused() {
        return this.mBundle.getBoolean(KEY_QUEUE_PAUSED);
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("MediaSessionStatus{ ");
        r3.append("timestamp=");
        TimeUtils.formatDuration(SystemClock.elapsedRealtime() - getTimestamp(), r3);
        r3.append(" ms ago");
        r3.append(", sessionState=");
        r3.append(sessionStateToString(getSessionState()));
        r3.append(", queuePaused=");
        r3.append(isQueuePaused());
        r3.append(", extras=");
        r3.append(getExtras());
        r3.append(" }");
        return r3.toString();
    }
}
