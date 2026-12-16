package okhttp3.internal.cache2;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/cache2/FileOperator;", "", "Ljava/nio/channels/FileChannel;", "fileChannel", "<init>", "(Ljava/nio/channels/FileChannel;)V", "", "pos", "Lokio/Buffer;", "source", "byteCount", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLokio/Buffer;J)V", "sink", "a", "Ljava/nio/channels/FileChannel;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileChannel f96680a;

    public FileOperator(FileChannel r3) {
        Intrinsics.h(r3, "fileChannel");
        this.f96680a = r3;
    }

    public final void a(long r10, Buffer r12, long r13) {
        Intrinsics.h(r12, "sink");
        if (r13 < 0) goto L10;
        long r4 = r10;
        long r6 = r13;
    L6:
        if (r6 <= 0) goto L8;
        long r11 = this.f96680a.transferTo(r4, r6, r12);
        r4 = r4 + r11;
        r6 = r6 - r11;
        goto L6
    L8:
        return;
    L10:
        throw new IndexOutOfBoundsException();
    }

    public final void b(long r10, Buffer r12, long r13) {
        Intrinsics.h(r12, "source");
        if (r13 < 0) goto L12;
        if (r13 > r12.size()) goto L12;
        long r5 = r10;
        long r7 = r13;
    L8:
        if (r7 <= 0) goto L10;
        long r11 = this.f96680a.transferFrom(r12, r5, r7);
        r5 = r5 + r11;
        r7 = r7 - r11;
        goto L8
    L10:
        return;
    L12:
        throw new IndexOutOfBoundsException();
    }
}
