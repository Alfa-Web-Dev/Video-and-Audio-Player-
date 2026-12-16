package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
class Aes128DataSource implements DataSource {

    @Nullable
    private CipherInputStream cipherInputStream;
    private final byte[] encryptionIv;
    private final byte[] encryptionKey;
    private final DataSource upstream;

    public Aes128DataSource(DataSource r3, byte[] r4, byte[] r5) {
        this.upstream = r3;
        this.encryptionKey = r4;
        this.encryptionIv = r5;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void addTransferListener(TransferListener r3) {
        Preconditions.t(r3);
        this.upstream.addTransferListener(r3);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() throws IOException {
        if (this.cipherInputStream == null) goto L6;
        this.cipherInputStream = null;
        this.upstream.close();
        return;
    }

    protected Cipher getCipherInstance() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> getResponseHeaders() {
        return this.upstream.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public final Uri getUri() {
        return this.upstream.getUri();
    }

    @Override // androidx.media3.datasource.DataSource
    public final long open(DataSpec r5) throws IOException {
        Cipher r3 = getCipherInstance();     // Catch: NoSuchPaddingException -> L12 Throwable -> L14
        r3.init(2, new SecretKeySpec(this.encryptionKey, "AES"), new IvParameterSpec(this.encryptionIv));     // Catch: Throwable -> L7 InvalidKeyException -> L9
        DataSourceInputStream r4 = new DataSourceInputStream(this.upstream, r5);
        this.cipherInputStream = new CipherInputStream(r4, r3);
        r4.open();
        return -1;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L14:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] r3, int r4, int r5) throws IOException {
        Preconditions.t(this.cipherInputStream);
        int r6 = this.cipherInputStream.read(r3, r4, r5);
        if (r6 >= 0) goto L6;
        return -1;
    L6:
        return r6;
    }
}
