package kotlin.io.encoding;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@ExperimentalEncodingApi
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010 ¨\u0006("}, d2 = {"Lkotlin/io/encoding/EncodeOutputStream;", "Ljava/io/OutputStream;", "", "source", "", "startIndex", "endIndex", "e", "([BII)I", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "j", "d", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "write", "(I)V", "offset", "length", "([BII)V", "flush", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "a", "Ljava/io/OutputStream;", "output", "Lkotlin/io/encoding/Base64;", "Lkotlin/io/encoding/Base64;", "base64", "", "c", "Z", "isClosed", "I", "lineLength", "[B", "symbolBuffer", "f", "byteBuffer", "g", "byteBufferLength", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class EncodeOutputStream extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f86517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Base64 f86518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f86521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f86522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f86523g;

    private final void d() {
        if (this.f86519c == true) goto L6;
        return;
    L6:
        throw new IOException("The output stream is closed.");
    }

    private final int e(byte[] r5, int r6, int r7) {
        int r8 = Math.min(3 - this.f86523g, r7 - r6);
        ArraysKt.i(r5, this.f86522f, this.f86523g, r6, r6 + r8);
        int r9 = this.f86523g + r8;
        this.f86523g = r9;
        if (r9 != 3) goto L5;
        h();
    L5:
        return r8;
    }

    private final void h() {
        if (j(this.f86522f, 0, this.f86523g) != 4) goto L7;
        this.f86523g = 0;
        return;
    L7:
        throw new IllegalStateException("Check failed.");
    }

    private final int j(byte[] r7, int r8, int r9) {
        int r10 = this.f86518b.h(r7, this.f86521e, 0, r8, r9);
        if (this.f86520d != 0) goto L9;
        this.f86517a.write(Base64.f86488f.p());
        this.f86520d = this.f86518b.k();
        if (r10 <= this.f86518b.k()) goto L9;
        throw new IllegalStateException("Check failed.");
    L9:
        this.f86517a.write(this.f86521e, 0, r10);
        this.f86520d -= r10;
        return r10;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f86519c == true) goto L9;
        this.f86519c = true;
        if (this.f86523g == 0) goto L7;
        h();
    L7:
        this.f86517a.close();
        return;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        d();
        this.f86517a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int r4) {
        d();
        byte[] r3 = this.f86522f;
        int r5 = this.f86523g;
        int r6 = r5 + 1;
        this.f86523g = r6;
        r3[r5] = (byte) r4;
        if (r6 != 3) goto L6;
        h();
        return;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r5, int r6, int r7) {
        Intrinsics.h(r5, "source");
        d();
        if (r6 < 0) goto L31;
        if (r7 < 0) goto L31;
        int r3 = r6 + r7;
        if (r3 > r5.length) goto L31;
        if (r7 == 0) goto L35;
        int r8 = this.f86523g;
        if (r8 >= 3) goto L29;
        if (r8 == 0) goto L16;
        r6 = r6 + e(r5, r6, r3);
        if (this.f86523g == 0) goto L16;
        return;
    L16:
        if ((r6 + 3) > r3) goto L26;
        if (this.f86518b.m() == false) goto L20;
        int r9 = this.f86520d;
    L21:
        int r10 = Math.min(r9 / 4, (r3 - r6) / 3);
        int r4 = (r10 * 3) + r6;
        if (j(r5, r6, r4) != (r10 * 4)) goto L25;
        r6 = r4;
        goto L16
    L25:
        throw new IllegalStateException("Check failed.");
    L20:
        r9 = this.f86521e.length;
        goto L21
    L26:
        ArraysKt.i(r5, this.f86522f, 0, r6, r3);
        this.f86523g = r3 - r6;
        return;
    L29:
        throw new IllegalStateException("Check failed.");
    L35:
        return;
    L31:
        throw new IndexOutOfBoundsException("offset: " + r6 + ", length: " + r7 + ", source size: " + r5.length);
    }
}
