package androidx.media3.datasource;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class DataSourceException extends IOException {

    @UnstableApi
    @Deprecated
    public static final int POSITION_OUT_OF_RANGE = 2008;
    public final int reason;

    @UnstableApi
    public DataSourceException(int r3) {
        this.reason = r3;
    }

    @UnstableApi
    public static boolean isCausedByPositionOutOfRange(IOException r3) {
    L2:
        if (r2 == null) goto L10;
        if ((r2 instanceof DataSourceException) == false) goto L9;
        if (((DataSourceException) r2).reason != 2008) goto L9;
        return true;
    L9:
        Throwable r4 = r4.getCause();
        goto L2
    L10:
        return false;
    }

    @UnstableApi
    public DataSourceException(@Nullable Throwable r3, int r4) {
        super(r3);
        this.reason = r4;
    }

    @UnstableApi
    public DataSourceException(@Nullable String r3, int r4) {
        super(r3);
        this.reason = r4;
    }

    @UnstableApi
    public DataSourceException(@Nullable String r3, @Nullable Throwable r4, int r5) {
        super(r3, r4);
        this.reason = r5;
    }
}
