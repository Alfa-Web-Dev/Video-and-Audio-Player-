package androidx.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ByteArrayDataSource extends BaseDataSource {
    private int bytesRemaining;

    @Nullable
    private byte[] data;
    private boolean opened;
    private int readPosition;

    @Nullable
    private Uri uri;
    private final UriResolver uriResolver;

    public interface UriResolver {
        byte[] resolve(Uri r3) throws IOException;
    }

    public ByteArrayDataSource(final byte[] r3) {
        this(new b(r3));
        if (r3.length <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    public static /* synthetic */ byte[] b(byte[] r3, Uri r4) {
        return r3;
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.opened == false) goto L5;
        this.opened = false;
        transferEnded();
    L5:
        this.uri = null;
        this.data = null;
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public Uri getUri() {
        return this.uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec r8) throws IOException {
        transferInitializing(r8);
        Uri r3 = r8.uri;
        this.uri = r3;
        byte[] r4 = this.uriResolver.resolve(r3);
        this.data = r4;
        long r5 = r8.position;
        if (r5 > r4.length) goto L13;
        this.readPosition = (int) r5;
        int r6 = r4.length - ((int) r5);
        this.bytesRemaining = r6;
        long r7 = r8.length;
        if (r7 == (-1)) goto L7;
        this.bytesRemaining = (int) Math.min(r6, r7);
    L7:
        this.opened = true;
        transferStarted(r8);
        long r9 = r8.length;
        if (r9 == (-1)) goto L11;
        return r9;
    L11:
        return this.bytesRemaining;
    L13:
        throw new DataSourceException(2008);
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] r3, int r4, int r5) {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r6 = this.bytesRemaining;
        if (r6 != 0) goto L9;
        return -1;
    L9:
        int r7 = Math.min(r5, r6);
        System.arraycopy(Preconditions.t(this.data), this.readPosition, r3, r4, r7);
        this.readPosition += r7;
        this.bytesRemaining -= r7;
        bytesTransferred(r7);
        return r7;
    }

    public ByteArrayDataSource(UriResolver r3) {
        super(false);
        this.uriResolver = (UriResolver) Preconditions.t(r3);
    }
}
