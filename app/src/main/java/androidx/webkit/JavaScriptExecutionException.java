package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
public class JavaScriptExecutionException extends Exception {
    public static final int ERROR_FRAME_DESTROYED = 1;
    public static final int ERROR_GENERIC = 0;
    private final int mErrorType;

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ErrorType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public JavaScriptExecutionException(int r3, String r4) {
        if (r4 != null) goto L4;
        r4 = "";
    L4:
        super(r4);
        this.mErrorType = r3;
    }

    public int getErrorType() {
        return this.mErrorType;
    }
}
