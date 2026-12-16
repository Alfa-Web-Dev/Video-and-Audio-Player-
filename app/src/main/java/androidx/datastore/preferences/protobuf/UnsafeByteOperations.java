package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class UnsafeByteOperations {
    private UnsafeByteOperations() {
    }

    public static ByteString unsafeWrap(byte[] r3) {
        return ByteString.wrap(r3);
    }

    public static void unsafeWriteTo(ByteString r3, ByteOutput r4) throws IOException {
        r3.writeTo(r4);
    }

    public static ByteString unsafeWrap(byte[] r3, int r4, int r5) {
        return ByteString.wrap(r3, r4, r5);
    }

    public static ByteString unsafeWrap(ByteBuffer r3) {
        return ByteString.wrap(r3);
    }
}
