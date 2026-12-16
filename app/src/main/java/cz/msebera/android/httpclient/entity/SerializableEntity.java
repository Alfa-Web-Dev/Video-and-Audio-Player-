package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class SerializableEntity extends AbstractHttpEntity {
    private Serializable objRef;
    private byte[] objSer;

    public SerializableEntity(Serializable r3, boolean r4) throws IOException {
        Args.notNull(r3, "Source object");
        if (r4 == false) goto L6;
        createBytes(r3);
        return;
    L6:
        this.objRef = r3;
    }

    private void createBytes(Serializable r3) throws IOException {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        ObjectOutputStream r5 = new ObjectOutputStream(r4);
        r5.writeObject(r3);
        r5.flush();
        this.objSer = r4.toByteArray();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException, IllegalStateException {
        if (this.objSer != null) goto L6;
        createBytes(this.objRef);
    L6:
        return new ByteArrayInputStream(this.objSer);
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        byte[] r3 = this.objSer;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.length;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isStreaming() {
        if (this.objSer != null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        Args.notNull(r3, "Output stream");
        byte[] r4 = this.objSer;
        if (r4 != null) goto L6;
        ObjectOutputStream r5 = new ObjectOutputStream(r3);
        r5.writeObject(this.objRef);
        r5.flush();
        return;
    L6:
        r3.write(r4);
        r3.flush();
    }

    public SerializableEntity(Serializable r3) {
        Args.notNull(r3, "Source object");
        this.objRef = r3;
    }
}
