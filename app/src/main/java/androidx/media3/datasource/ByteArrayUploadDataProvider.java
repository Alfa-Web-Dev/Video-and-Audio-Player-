package androidx.media3.datasource;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import androidx.annotation.RequiresExtension;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@RequiresExtension(extension = 31, version = 7)
final class ByteArrayUploadDataProvider extends UploadDataProvider {
    private final byte[] data;
    private int position;

    public ByteArrayUploadDataProvider(byte[] r3) {
        this.data = r3;
    }

    public long getLength() {
        return this.data.length;
    }

    public void read(UploadDataSink r4, ByteBuffer r5) throws IOException {
        int r3 = Math.min(r5.remaining(), this.data.length - this.position);
        r5.put(this.data, this.position, r3);
        this.position += r3;
        c.a(r4, false);
    }

    public void rewind(UploadDataSink r3) throws IOException {
        this.position = 0;
        d.a(r3);
    }
}
