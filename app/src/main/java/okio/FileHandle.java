package okio;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u000289B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0015J/\u0010!\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\u001fH$¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\u001fH$¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000fH$¢\u0006\u0004\b%\u0010\u0015J\u000f\u0010&\u001a\u00020\u0007H$¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010'\u001a\u00020\u000fH$¢\u0006\u0004\b'\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010)R\u0016\u00100\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00107\u001a\u000601j\u0002`28\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lokio/FileHandle;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "readWrite", "<init>", "(Z)V", "", "fileOffset", "Lokio/Buffer;", "sink", "byteCount", CampaignEx.JSON_KEY_AD_Q, "(JLokio/Buffer;J)J", "source", "", "B", "(JLokio/Buffer;J)V", "size", "()J", "flush", "()V", "Lokio/Source;", "y", "(J)Lokio/Source;", "Lokio/Sink;", "r", "(J)Lokio/Sink;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "array", "", "arrayOffset", CmcdData.OBJECT_TYPE_MANIFEST, "(J[BII)I", "p", "(J[BII)V", CmcdData.STREAM_TYPE_LIVE, "n", CampaignEx.JSON_KEY_AD_K, "a", "Z", "getReadWrite", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "closed", "c", "I", "openStreamCount", "Ljava/util/concurrent/locks/ReentrantLock;", "Lokio/Lock;", "d", "Ljava/util/concurrent/locks/ReentrantLock;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "FileHandleSink", "FileHandleSource", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public abstract class FileHandle implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f97283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f97284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f97285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReentrantLock f97286d;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lokio/FileHandle$FileHandleSink;", "Lokio/Sink;", "Lokio/FileHandle;", "fileHandle", "", "position", "<init>", "(Lokio/FileHandle;J)V", "Lokio/Buffer;", "source", "byteCount", "", "p0", "(Lokio/Buffer;J)V", "flush", "()V", "Lokio/Timeout;", "timeout", "()Lokio/Timeout;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "a", "Lokio/FileHandle;", "getFileHandle", "()Lokio/FileHandle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getPosition", "()J", "setPosition", "(J)V", "", "c", "Z", "getClosed", "()Z", "setClosed", "(Z)V", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension
    private static final class FileHandleSink implements Sink {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileHandle f97287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f97288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f97289c;

        public FileHandleSink(FileHandle r3, long r4) {
            Intrinsics.h(r3, "fileHandle");
            this.f97287a = r3;
            this.f97288b = r4;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f97289c == false) goto L5;
            return;
        L5:
            this.f97289c = true;
            ReentrantLock r3 = this.f97287a.h();
            r3.lock();
            FileHandle r4 = this.f97287a;     // Catch: Throwable -> L14
            FileHandle.d(r4, FileHandle.b(r4) - 1);     // Catch: Throwable -> L14
            if (FileHandle.b(this.f97287a) == 0) goto L9;
        L16:
            r3.unlock();
            return;
        L9:
            if (FileHandle.a(this.f97287a) == false) goto L16;
            Unit r5 = Unit.f86163a;     // Catch: Throwable -> L14
            r3.unlock();
            this.f97287a.k();
            return;
        L14:
            th = move-exception;
            r3.unlock();
            throw th;
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            if (this.f97289c == true) goto L7;
            this.f97287a.l();
            return;
        L7:
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink
        public void p0(Buffer r8, long r9) {
            Intrinsics.h(r8, "source");
            if (this.f97289c == true) goto L7;
            FileHandle.e(this.f97287a, this.f97288b, r8, r9);
            this.f97288b += r9;
            return;
        L7:
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return Timeout.f97395f;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lokio/FileHandle$FileHandleSource;", "Lokio/Source;", "Lokio/FileHandle;", "fileHandle", "", "position", "<init>", "(Lokio/FileHandle;J)V", "Lokio/Buffer;", "sink", "byteCount", "read", "(Lokio/Buffer;J)J", "Lokio/Timeout;", "timeout", "()Lokio/Timeout;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "a", "Lokio/FileHandle;", "getFileHandle", "()Lokio/FileHandle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getPosition", "()J", "setPosition", "(J)V", "", "c", "Z", "getClosed", "()Z", "setClosed", "(Z)V", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension
    private static final class FileHandleSource implements Source {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileHandle f97290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f97291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f97292c;

        public FileHandleSource(FileHandle r3, long r4) {
            Intrinsics.h(r3, "fileHandle");
            this.f97290a = r3;
            this.f97291b = r4;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f97292c == false) goto L5;
            return;
        L5:
            this.f97292c = true;
            ReentrantLock r3 = this.f97290a.h();
            r3.lock();
            FileHandle r4 = this.f97290a;     // Catch: Throwable -> L14
            FileHandle.d(r4, FileHandle.b(r4) - 1);     // Catch: Throwable -> L14
            if (FileHandle.b(this.f97290a) == 0) goto L9;
        L16:
            r3.unlock();
            return;
        L9:
            if (FileHandle.a(this.f97290a) == false) goto L16;
            Unit r5 = Unit.f86163a;     // Catch: Throwable -> L14
            r3.unlock();
            this.f97290a.k();
            return;
        L14:
            th = move-exception;
            r3.unlock();
            throw th;
        }

        @Override // okio.Source
        public long read(Buffer r8, long r9) {
            Intrinsics.h(r8, "sink");
            if (this.f97292c == true) goto L9;
            long r10 = FileHandle.c(this.f97290a, this.f97291b, r8, r9);
            if (r10 == (-1)) goto L7;
            this.f97291b += r10;
        L7:
            return r10;
        L9:
            throw new IllegalStateException("closed");
        }

        @Override // okio.Source
        public Timeout timeout() {
            return Timeout.f97395f;
        }
    }

    public FileHandle(boolean r3) {
        this.f97283a = r3;
        this.f97286d = _JvmPlatformKt.b();
    }

    private final void B(long r8, Buffer r10, long r11) {
        SegmentedByteString.b(r10.size(), 0, r11);
        long r12 = r8 + r11;
        long r3 = r8;
    L4:
        if (r3 >= r12) goto L8;
        Segment r9 = r10.f97254a;
        Intrinsics.e(r9);
        int r5 = (int) Math.min(r12 - r3, r9.f97373c - r9.f97372b);
        p(r3, r9.f97371a, r9.f97372b, r5);
        r9.f97372b += r5;
        long r4 = r5;
        r3 = r3 + r4;
        r10.w0(r10.size() - r4);
        if (r9.f97372b != r9.f97373c) goto L4;
        r10.f97254a = r9.b();
        SegmentPool.b(r9);
        goto L4
    }

    public static final /* synthetic */ boolean a(FileHandle r3) {
        return r3.f97284b;
    }

    public static final /* synthetic */ int b(FileHandle r3) {
        return r3.f97285c;
    }

    public static final /* synthetic */ long c(FileHandle r3, long r4, Buffer r5, long r6) {
        return r3.q(r4, r5, r6);
    }

    public static final /* synthetic */ void d(FileHandle r3, int r4) {
        r3.f97285c = r4;
    }

    public static final /* synthetic */ void e(FileHandle r3, long r4, Buffer r5, long r6) {
        r3.B(r4, r5, r6);
    }

    private final long q(long r15, Buffer r17, long r18) {
        if (r18 < 0) goto L20;
        long r3 = r18 + r15;
        long r4 = r15;
    L6:
        if (r4 >= r3) goto L18;
        Segment r9 = r17.D0(1);
        byte[] r6 = r9.f97371a;
        int r7 = r9.f97373c;
        int r8 = m(r4, r6, r7, (int) Math.min(r3 - r4, 8192 - r7));
        if (r8 == (-1)) goto L10;
        r9.f97373c += r8;
        long r10 = r8;
        r4 = r4 + r10;
        r17.w0(r17.size() + r10);
        goto L6
    L10:
        if (r9.f97372b != r9.f97373c) goto L13;
        r17.f97254a = r9.b();
        SegmentPool.b(r9);
    L13:
        if (r15 != r4) goto L18;
        return -1;
    L18:
        return r4 - r15;
    L20:
        throw new IllegalArgumentException(("byteCount < 0: " + r18).toString());
    }

    public static /* synthetic */ Sink t(FileHandle r3, long r4, int r5, Object r6) {
        if (r6 != null) goto L9;
        if ((r5 & 1) == 0) goto L7;
        r4 = 0;
    L7:
        return r3.r(r4);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock r3 = this.f97286d;
        r3.lock();
    L15:
        th = move-exception;
        r3.unlock();
        throw th;
    L4:
        if (this.f97284b == false) goto L8;
        r3.unlock();
        return;
    L8:
        this.f97284b = true;     // Catch: Throwable -> L15
        if (this.f97285c == 0) goto L12;
        r3.unlock();
        return;
    L12:
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L15
        r3.unlock();
        k();
    }

    public final void flush() {
        if (this.f97283a == false) goto L17;
        ReentrantLock r3 = this.f97286d;
        r3.lock();
    L10:
        th = move-exception;
        r3.unlock();
        throw th;
    L6:
        if (this.f97284b == true) goto L13;
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L10
        r3.unlock();
        l();
        return;
    L13:
        throw new IllegalStateException("closed");     // Catch: Throwable -> L10
    L17:
        throw new IllegalStateException("file handle is read-only");
    }

    public final ReentrantLock h() {
        return this.f97286d;
    }

    protected abstract void k();

    protected abstract void l();

    protected abstract int m(long r3, byte[] r4, int r5, int r6);

    protected abstract long n();

    protected abstract void p(long r3, byte[] r4, int r5, int r6);

    public final Sink r(long r3) {
        if (this.f97283a == false) goto L17;
        ReentrantLock r4 = this.f97286d;
        r4.lock();
    L10:
        th = move-exception;
        r4.unlock();
        throw th;
    L6:
        if (this.f97284b == true) goto L13;
        this.f97285c++;     // Catch: Throwable -> L10
        r4.unlock();
        return new FileHandleSink(this, r3);
    L13:
        throw new IllegalStateException("closed");     // Catch: Throwable -> L10
    L17:
        throw new IllegalStateException("file handle is read-only");
    }

    public final long size() {
        ReentrantLock r3 = this.f97286d;
        r3.lock();
    L8:
        th = move-exception;
        r3.unlock();
        throw th;
    L4:
        if (this.f97284b == true) goto L11;
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L8
        r3.unlock();
        return n();
    L11:
        throw new IllegalStateException("closed");     // Catch: Throwable -> L8
    }

    public final Source y(long r3) {
        ReentrantLock r4 = this.f97286d;
        r4.lock();
    L8:
        th = move-exception;
        r4.unlock();
        throw th;
    L4:
        if (this.f97284b == true) goto L11;
        this.f97285c++;     // Catch: Throwable -> L8
        r4.unlock();
        return new FileHandleSource(this, r3);
    L11:
        throw new IllegalStateException("closed");     // Catch: Throwable -> L8
    }
}
