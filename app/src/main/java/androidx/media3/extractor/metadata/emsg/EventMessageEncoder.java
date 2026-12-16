package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.util.UnstableApi;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class EventMessageEncoder {
    private final ByteArrayOutputStream byteArrayOutputStream;
    private final DataOutputStream dataOutputStream;

    public EventMessageEncoder() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream(512);
        this.byteArrayOutputStream = r3;
        this.dataOutputStream = new DataOutputStream(r3);
    }

    private static void writeNullTerminatedString(DataOutputStream r3, String r4) throws IOException {
        r3.writeBytes(r4);
        r3.writeByte(0);
    }

    public byte[] encode(EventMessage r4) {
        this.byteArrayOutputStream.reset();
        writeNullTerminatedString(this.dataOutputStream, r4.schemeIdUri);     // Catch: IOException -> L9
        String r3 = r4.value;     // Catch: IOException -> L9
        if (r3 != null) goto L7;
        r3 = "";
    L7:
        writeNullTerminatedString(this.dataOutputStream, r3);     // Catch: IOException -> L9
        this.dataOutputStream.writeLong(r4.durationMs);     // Catch: IOException -> L9
        this.dataOutputStream.writeLong(r4.id);     // Catch: IOException -> L9
        this.dataOutputStream.write(r4.messageData);     // Catch: IOException -> L9
        this.dataOutputStream.flush();     // Catch: IOException -> L9
        return this.byteArrayOutputStream.toByteArray();
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
