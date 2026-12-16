package kotlin.io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedInputStream;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ByteIterator;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\t\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\u0016¨\u0006\u001b"}, d2 = {"kotlin/io/ByteStreamsKt$iterator$1", "Lkotlin/collections/ByteIterator;", "", "c", "()V", "", "hasNext", "()Z", "", "nextByte", "()B", "", "a", "I", "getNextByte", "()I", "setNextByte", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getNextPrepared", "setNextPrepared", "(Z)V", "nextPrepared", "getFinished", "setFinished", "finished", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ByteStreamsKt$iterator$1 extends ByteIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BufferedInputStream f86441d;

    private final void c() {
        if (this.f86439b == false) goto L5;
        return;
    L5:
        if (this.f86440c == true) goto L13;
        int r3 = this.f86441d.read();
        this.f86438a = r3;
        boolean r4 = true;
        this.f86439b = true;
        if (r3 == (-1)) goto L10;
        r4 = false;
    L10:
        this.f86440c = r4;
        return;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        c();
        return !this.f86440c;
    }

    @Override // kotlin.collections.ByteIterator
    public byte nextByte() {
        c();
        if (this.f86440c == true) goto L7;
        byte r3 = (byte) this.f86438a;
        this.f86439b = false;
        return r3;
    L7:
        throw new NoSuchElementException("Input stream is over.");
    }
}
