package androidx.media3.exoplayer.analytics;

import android.media.metrics.LogSessionId;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class PlayerId {
    public static final PlayerId PRELOAD = null;
    public static final PlayerId UNSET = null;

    @Nullable
    private final LogSessionIdApi31 logSessionIdApi31;
    public final String name;

    @RequiresApi(31)
    private static final class LogSessionIdApi31 {
        public LogSessionId logSessionId;

        public LogSessionIdApi31() {
            this.logSessionId = androidx.media3.exoplayer.e3.a();
        }

        public void setLogSessionId(LogSessionId r3) {
            Preconditions.z(androidx.media3.exoplayer.f3.a(this.logSessionId, androidx.media3.exoplayer.e3.a()));
            this.logSessionId = r3;
        }
    }

    static {
        UNSET = new PlayerId("");
        PRELOAD = new PlayerId("preload");
    }

    public PlayerId(String r3) {
        this.name = r3;
        if (Build.VERSION.SDK_INT < 31) goto L5;
        LogSessionIdApi31 r4 = new LogSessionIdApi31();
    L6:
        this.logSessionIdApi31 = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }

    @RequiresApi(31)
    public synchronized LogSessionId getLogSessionId() {
        monitor-enter(this);
        LogSessionId r3 = ((LogSessionIdApi31) Preconditions.t(this.logSessionIdApi31)).logSessionId;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @RequiresApi(31)
    public synchronized void setLogSessionId(LogSessionId r3) {
        monitor-enter(this);
        ((LogSessionIdApi31) Preconditions.t(this.logSessionIdApi31)).setLogSessionId(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
