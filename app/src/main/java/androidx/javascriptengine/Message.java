package androidx.javascriptengine;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Message {
    public static final int TYPE_ARRAY_BUFFER = 1;
    public static final int TYPE_STRING = 0;
    private final byte[] mArrayBuffer;
    private final String mString;
    private final int mType;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface Type {
    }

    private Message(String r3) {
        Objects.requireNonNull(r3);
        this.mString = r3;
        this.mArrayBuffer = null;
        this.mType = 0;
    }

    public static Message createArrayBufferMessage(byte[] r3) {
        return new Message(r3);
    }

    public static Message createStringMessage(String r3) {
        return new Message(r3);
    }

    public byte[] getArrayBuffer() {
        if (this.mType != 1) goto L7;
        byte[] r3 = this.mArrayBuffer;
        Objects.requireNonNull(r3);
        return r3;
    L7:
        throw new MessageTypeMismatchException("Message type is not an array buffer");
    }

    public String getString() {
        if (this.mType != 0) goto L7;
        String r3 = this.mString;
        Objects.requireNonNull(r3);
        return r3;
    L7:
        throw new MessageTypeMismatchException("Message type is not a string");
    }

    public int getType() {
        return this.mType;
    }

    public String toString() {
        int r3 = this.mType;
        if (r3 == 0) goto L11;
        if (r3 != 1) goto L9;
        return super.toString() + "(arrayBuffer=" + t.a(s.a(), this.mArrayBuffer) + ")";
    L9:
        throw new UnsupportedOperationException("Unsupported message type: " + getType());
    L11:
        return super.toString() + "(string=" + this.mString + ")";
    }

    private Message(byte[] r3) {
        Objects.requireNonNull(r3);
        this.mString = null;
        this.mArrayBuffer = r3;
        this.mType = 1;
    }
}
