package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class ByteOutput {
    public ByteOutput() {
    }

    public abstract void write(byte r3) throws IOException;

    public abstract void write(ByteBuffer r3) throws IOException;

    public abstract void write(byte[] r3, int r4, int r5) throws IOException;

    public abstract void writeLazy(ByteBuffer r3) throws IOException;

    public abstract void writeLazy(byte[] r3, int r4, int r5) throws IOException;
}
