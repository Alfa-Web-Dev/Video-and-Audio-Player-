package androidx.javascriptengine;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class TerminationInfo {
    public static final int STATUS_MEMORY_LIMIT_EXCEEDED = 3;
    public static final int STATUS_SANDBOX_DEAD = 2;
    public static final int STATUS_UNKNOWN_ERROR = 1;
    private final String mMessage;
    private final int mStatus;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface Status {
    }

    TerminationInfo(int r3, String r4) {
        this.mStatus = r3;
        this.mMessage = r4;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public String getStatusString() {
        int r3 = this.mStatus;
        if (r3 != 1) goto L5;
        return "unknown error";
    L5:
        if (r3 != 2) goto L7;
        return "sandbox dead";
    L7:
        if (r3 != 3) goto L9;
        return "memory limit exceeded";
    L9:
        return "unknown error code " + this.mStatus;
    }

    IsolateTerminatedException toJavaScriptException() {
        int r3 = this.mStatus;
        if (r3 == 2) goto L11;
        if (r3 == 3) goto L9;
        return new IsolateTerminatedException(toString());
    L9:
        return new MemoryLimitExceededException(toString());
    L11:
        return new SandboxDeadException(toString());
    }

    public String toString() {
        return getStatusString() + ": " + getMessage();
    }
}
