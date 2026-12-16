package com.mbridge.msdk.playercommon.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;

/* JADX INFO: loaded from: classes5.dex */
public interface ExoPlayer extends Player {

    @Deprecated
    public static final int REPEAT_MODE_ALL = 2;

    @Deprecated
    public static final int REPEAT_MODE_OFF = 0;

    @Deprecated
    public static final int REPEAT_MODE_ONE = 1;

    @Deprecated
    public static final int STATE_BUFFERING = 2;

    @Deprecated
    public static final int STATE_ENDED = 4;

    @Deprecated
    public static final int STATE_IDLE = 1;

    @Deprecated
    public static final int STATE_READY = 3;

    @Deprecated
    public interface EventListener extends Player.EventListener {
    }

    @Deprecated
    public interface ExoPlayerComponent extends PlayerMessage.Target {
    }

    @Deprecated
    public static final class ExoPlayerMessage {
        public final Object message;
        public final int messageType;
        public final PlayerMessage.Target target;

        @Deprecated
        public ExoPlayerMessage(PlayerMessage.Target r3, int r4, Object r5) {
            this.target = r3;
            this.messageType = r4;
            this.message = r5;
        }
    }

    @Deprecated
    void blockingSendMessages(ExoPlayerMessage... r3);

    PlayerMessage createMessage(PlayerMessage.Target r3);

    Looper getPlaybackLooper();

    void prepare(MediaSource r3);

    void prepare(MediaSource r3, boolean r4, boolean r5);

    @Deprecated
    void sendMessages(ExoPlayerMessage... r3);

    void setSeekParameters(@Nullable SeekParameters r3);
}
