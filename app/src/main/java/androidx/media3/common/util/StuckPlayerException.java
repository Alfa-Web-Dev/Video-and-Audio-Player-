package androidx.media3.common.util;

import androidx.annotation.Nullable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class StuckPlayerException extends IllegalStateException {
    public static final int STUCK_BUFFERING_NOT_LOADING = 0;
    public static final int STUCK_BUFFERING_NO_PROGRESS = 1;
    public static final int STUCK_PLAYING_NOT_ENDING = 3;
    public static final int STUCK_PLAYING_NO_PROGRESS = 2;
    public static final int STUCK_SUPPRESSED = 4;
    public final int stuckType;
    public final int timeoutMs;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StuckType {
    }

    public StuckPlayerException(int r3, int r4) {
        super(getMessage(r3, r4));
        this.stuckType = r3;
        this.timeoutMs = r4;
    }

    private static String getMessage(int r3, int r4) {
        if (r3 == 0) goto L23;
        if (r3 == 1) goto L21;
        if (r3 == 2) goto L19;
        if (r3 == 3) goto L17;
        if (r3 != 4) goto L15;
        return "Player stuck suppressed for " + r4 + " ms";
    L15:
        throw new IllegalStateException();
    L17:
        return "Player stuck playing without ending for " + r4 + " ms";
    L19:
        return "Player stuck playing with no progress for " + r4 + " ms";
    L21:
        return "Player stuck buffering with no progress for " + r4 + " ms";
    L23:
        return "Player stuck buffering and not loading for " + r4 + " ms";
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (StuckPlayerException.class != r5.getClass()) goto L15;
        StuckPlayerException r6 = (StuckPlayerException) r5;
        if (this.stuckType != r6.stuckType) goto L15;
        if (this.timeoutMs != r6.timeoutMs) goto L15;
        return true;
    }

    public int hashCode() {
        return ((527 + this.stuckType) * 31) + this.timeoutMs;
    }
}
