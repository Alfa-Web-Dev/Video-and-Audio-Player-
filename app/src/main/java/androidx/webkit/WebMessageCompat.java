package androidx.webkit;

import androidx.annotation.RestrictTo;
import com.facebook.internal.AnalyticsEvents;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessageCompat {
    public static final int TYPE_ARRAY_BUFFER = 1;
    public static final int TYPE_STRING = 0;
    private final byte[] mArrayBuffer;
    private final WebMessagePortCompat[] mPorts;
    private final String mString;
    private final int mType;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface Type {
    }

    public WebMessageCompat(String r3) {
        this(r3, null);
    }

    private void checkType(int r4) {
        if (r4 != this.mType) goto L6;
        return;
    L6:
        throw new IllegalStateException("Wrong data accessor type detected. " + typeToString(this.mType) + " expected, but got " + typeToString(r4));
    }

    private String typeToString(int r3) {
        if (r3 != 0) goto L4;
        return "String";
    L4:
        if (r3 == 1) goto L7;
        return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    L7:
        return "ArrayBuffer";
    }

    public byte[] getArrayBuffer() {
        checkType(1);
        Objects.requireNonNull(this.mArrayBuffer);
        return this.mArrayBuffer;
    }

    public String getData() {
        checkType(0);
        return this.mString;
    }

    public WebMessagePortCompat[] getPorts() {
        return this.mPorts;
    }

    public int getType() {
        return this.mType;
    }

    public WebMessageCompat(String r3, WebMessagePortCompat[] r4) {
        this.mString = r3;
        this.mArrayBuffer = null;
        this.mPorts = r4;
        this.mType = 0;
    }

    public WebMessageCompat(byte[] r3) {
        this(r3, null);
    }

    public WebMessageCompat(byte[] r3, WebMessagePortCompat[] r4) {
        Objects.requireNonNull(r3);
        this.mArrayBuffer = r3;
        this.mString = null;
        this.mPorts = r4;
        this.mType = 1;
    }
}
