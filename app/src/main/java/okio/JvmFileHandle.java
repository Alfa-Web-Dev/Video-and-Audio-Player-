package okio;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lokio/JvmFileHandle;", "Lokio/FileHandle;", "", "readWrite", "Ljava/io/RandomAccessFile;", "randomAccessFile", "<init>", "(ZLjava/io/RandomAccessFile;)V", "", "n", "()J", "fileOffset", "", "array", "", "arrayOffset", "byteCount", CmcdData.OBJECT_TYPE_MANIFEST, "(J[BII)I", "", "p", "(J[BII)V", CmcdData.STREAM_TYPE_LIVE, "()V", CampaignEx.JSON_KEY_AD_K, "e", "Ljava/io/RandomAccessFile;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JvmFileHandle extends FileHandle {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RandomAccessFile f97331e;

    public JvmFileHandle(boolean r3, RandomAccessFile r4) {
        Intrinsics.h(r4, "randomAccessFile");
        super(r3);
        this.f97331e = r4;
    }

    @Override // okio.FileHandle
    protected synchronized void k() {
        monitor-enter(this);
        this.f97331e.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized void l() {
        monitor-enter(this);
        this.f97331e.getFD().sync();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized int m(long r3, byte[] r4, int r5, int r6) {
        monitor-enter(this);
        Intrinsics.h(r4, "array");     // Catch: Throwable -> L12
        this.f97331e.seek(r3);     // Catch: Throwable -> L12
        int r7 = 0;
    L4:
        if (r7 >= r6) goto L14;
        int r8 = this.f97331e.read(r4, r5, r6 - r7);     // Catch: Throwable -> L12
        if (r8 == (-1)) goto L8;
        r7 = r7 + r8;
        goto L4
    L8:
        if (r7 != 0) goto L14;
        monitor-exit(this);
        return -1;
    L14:
        monitor-exit(this);
        return r7;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized long n() {
        monitor-enter(this);
        long r3 = this.f97331e.length();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized void p(long r3, byte[] r4, int r5, int r6) {
        monitor-enter(this);
        Intrinsics.h(r4, "array");     // Catch: Throwable -> L6
        this.f97331e.seek(r3);     // Catch: Throwable -> L6
        this.f97331e.write(r4, r5, r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
