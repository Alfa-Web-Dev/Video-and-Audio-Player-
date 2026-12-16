package androidx.javascriptengine;

import androidx.annotation.VisibleForTesting;
import androidx.javascriptengine.common.MessagePortInternal;
import java.util.Objects;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class MessagePort implements AutoCloseable {
    private final MessagePortInternal mMessagePortInternal;

    MessagePort(MessagePortInternal r3) {
        this.mMessagePortInternal = r3;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mMessagePortInternal.close();
    }

    @VisibleForTesting
    MessagePortInternal getMessagePortInternalForTest() {
        return this.mMessagePortInternal;
    }

    public void postMessage(Message r4) {
        Objects.requireNonNull(r4);
        int r3 = r4.getType();
        if (r3 != 0) goto L5;
        this.mMessagePortInternal.postString(r4.getString());
        return;
    L5:
        if (r3 != 1) goto L9;
        this.mMessagePortInternal.postArrayBuffer(r4.getArrayBuffer());
        return;
    L9:
        throw new UnsupportedOperationException("Unsupported message type: " + r4.getType());
    }

    MessagePort() {
        this.mMessagePortInternal = new MessagePortInternal();
    }
}
