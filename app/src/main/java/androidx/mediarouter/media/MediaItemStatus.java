package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.TimeUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaItemStatus {
    public static final String EXTRA_HTTP_RESPONSE_HEADERS = "android.media.status.extra.HTTP_RESPONSE_HEADERS";
    public static final String EXTRA_HTTP_STATUS_CODE = "android.media.status.extra.HTTP_STATUS_CODE";
    static final String KEY_CONTENT_DURATION = "contentDuration";
    static final String KEY_CONTENT_POSITION = "contentPosition";
    static final String KEY_EXTRAS = "extras";
    static final String KEY_PLAYBACK_STATE = "playbackState";
    static final String KEY_TIMESTAMP = "timestamp";
    public static final int PLAYBACK_STATE_BUFFERING = 3;
    public static final int PLAYBACK_STATE_CANCELED = 5;
    public static final int PLAYBACK_STATE_ERROR = 7;
    public static final int PLAYBACK_STATE_FINISHED = 4;
    public static final int PLAYBACK_STATE_INVALIDATED = 6;
    public static final int PLAYBACK_STATE_PAUSED = 2;
    public static final int PLAYBACK_STATE_PENDING = 0;
    public static final int PLAYBACK_STATE_PLAYING = 1;
    final Bundle mBundle;

    public static final class Builder {
        private final Bundle mBundle;

        public Builder(int r3) {
            this.mBundle = new Bundle();
            setTimestamp(SystemClock.elapsedRealtime());
            setPlaybackState(r3);
        }

        @NonNull
        public MediaItemStatus build() {
            return new MediaItemStatus(this.mBundle);
        }

        @NonNull
        public Builder setContentDuration(long r3) {
            this.mBundle.putLong(MediaItemStatus.KEY_CONTENT_DURATION, r3);
            return this;
        }

        @NonNull
        public Builder setContentPosition(long r3) {
            this.mBundle.putLong(MediaItemStatus.KEY_CONTENT_POSITION, r3);
            return this;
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
        public Builder setPlaybackState(int r3) {
            this.mBundle.putInt(MediaItemStatus.KEY_PLAYBACK_STATE, r3);
            return this;
        }

        @NonNull
        public Builder setTimestamp(long r3) {
            this.mBundle.putLong("timestamp", r3);
            return this;
        }

        public Builder(@NonNull MediaItemStatus r3) {
            if (r3 == null) goto L7;
            this.mBundle = new Bundle(r3.mBundle);
            return;
        L7:
            throw new IllegalArgumentException("status must not be null");
        }
    }

    MediaItemStatus(Bundle r3) {
        this.mBundle = r3;
    }

    @Nullable
    public static MediaItemStatus fromBundle(@Nullable Bundle r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new MediaItemStatus(r3);
    }

    private static String playbackStateToString(int r3) {
        switch(r3) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L4;
        };
    L5:
        return "error";
    L7:
        return "invalidated";
    L9:
        return "canceled";
    L11:
        return "finished";
    L13:
        return "buffering";
    L15:
        return "paused";
    L17:
        return "playing";
    L19:
        return "pending";
    L4:
        return Integer.toString(r3);
    }

    @NonNull
    public Bundle asBundle() {
        return this.mBundle;
    }

    public long getContentDuration() {
        return this.mBundle.getLong(KEY_CONTENT_DURATION, -1);
    }

    public long getContentPosition() {
        return this.mBundle.getLong(KEY_CONTENT_POSITION, -1);
    }

    @Nullable
    public Bundle getExtras() {
        return this.mBundle.getBundle("extras");
    }

    public int getPlaybackState() {
        return this.mBundle.getInt(KEY_PLAYBACK_STATE, 7);
    }

    public long getTimestamp() {
        return this.mBundle.getLong("timestamp");
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("MediaItemStatus{ ");
        r3.append("timestamp=");
        TimeUtils.formatDuration(SystemClock.elapsedRealtime() - getTimestamp(), r3);
        r3.append(" ms ago");
        r3.append(", playbackState=");
        r3.append(playbackStateToString(getPlaybackState()));
        r3.append(", contentPosition=");
        r3.append(getContentPosition());
        r3.append(", contentDuration=");
        r3.append(getContentDuration());
        r3.append(", extras=");
        r3.append(getExtras());
        r3.append(" }");
        return r3.toString();
    }
}
