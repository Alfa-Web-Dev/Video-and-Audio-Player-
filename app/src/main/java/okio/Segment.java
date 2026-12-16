package okio;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001#B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006$"}, d2 = {"Lokio/Segment;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", "d", "()Lokio/Segment;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "segment", "c", "(Lokio/Segment;)Lokio/Segment;", "byteCount", "e", "(I)Lokio/Segment;", "", "a", "sink", "g", "(Lokio/Segment;I)V", "[B", "I", "Z", "Lokio/Segment;", "next", "prev", CmcdData.STREAMING_FORMAT_HLS, "Companion", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public final class Segment {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f97370h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f97371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f97372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f97373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f97374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f97375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Segment f97376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Segment f97377g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lokio/Segment$Companion;", "", "()V", "SHARE_MINIMUM", "", "SIZE", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f97370h = new Companion(null);
    }

    public Segment() {
        this.f97371a = new byte[8192];
        this.f97375e = true;
        this.f97374d = false;
    }

    public final void a() {
        Segment r3 = this.f97377g;
        if (r3 == this) goto L17;
        Intrinsics.e(r3);
        if (r3.f97375e == false) goto L18;
        int r4 = this.f97373c - this.f97372b;
        Segment r5 = this.f97377g;
        Intrinsics.e(r5);
        int r6 = 8192 - r5.f97373c;
        Segment r7 = this.f97377g;
        Intrinsics.e(r7);
        if (r7.f97374d == false) goto L10;
        int r8 = 0;
    L12:
        if (r4 <= (r6 + r8)) goto L14;
        return;
    L14:
        Segment r9 = this.f97377g;
        Intrinsics.e(r9);
        g(r9, r4);
        b();
        SegmentPool.b(this);
        return;
    L10:
        Segment r10 = this.f97377g;
        Intrinsics.e(r10);
        r8 = r10.f97372b;
        goto L12
    L18:
        return;
    L17:
        throw new IllegalStateException("cannot compact");
    }

    public final Segment b() {
        Segment r3 = this.f97376f;
        if (r3 != this) goto L6;
        r3 = null;
    L6:
        Segment r4 = this.f97377g;
        Intrinsics.e(r4);
        r4.f97376f = this.f97376f;
        Segment r5 = this.f97376f;
        Intrinsics.e(r5);
        r5.f97377g = this.f97377g;
        this.f97376f = null;
        this.f97377g = null;
        return r3;
    }

    public final Segment c(Segment r3) {
        Intrinsics.h(r3, "segment");
        r3.f97377g = this;
        r3.f97376f = this.f97376f;
        Segment r4 = this.f97376f;
        Intrinsics.e(r4);
        r4.f97377g = r3;
        this.f97376f = r3;
        return r3;
    }

    public final Segment d() {
        this.f97374d = true;
        return new Segment(this.f97371a, this.f97372b, this.f97373c, true, false);
    }

    public final Segment e(int r9) {
        if (r9 <= 0) goto L12;
        if (r9 > (this.f97373c - this.f97372b)) goto L12;
        if (r9 < 1024) goto L8;
        Segment r3 = d();
    L9:
        r3.f97373c = r3.f97372b + r9;
        this.f97372b += r9;
        Segment r10 = this.f97377g;
        Intrinsics.e(r10);
        r10.c(r3);
        return r3;
    L8:
        r3 = SegmentPool.c();
        byte[] r4 = this.f97371a;
        byte[] r5 = r3.f97371a;
        int r6 = this.f97372b;
        ArraysKt.o(r4, r5, 0, r6, r6 + r9, 2, null);
    L12:
        throw new IllegalArgumentException("byteCount out of range");
    }

    public final Segment f() {
        byte[] r3 = this.f97371a;
        byte[] r4 = Arrays.copyOf(r3, r3.length);
        Intrinsics.g(r4, "copyOf(...)");
        return new Segment(r4, this.f97372b, this.f97373c, false, true);
    }

    public final void g(Segment r9, int r10) {
        Intrinsics.h(r9, "sink");
        if (r9.f97375e == false) goto L18;
        int r5 = r9.f97373c;
        if ((r5 + r10) > 8192) goto L7;
    L15:
        byte[] r3 = this.f97371a;
        byte[] r4 = r9.f97371a;
        int r6 = r9.f97373c;
        int r7 = this.f97372b;
        ArraysKt.i(r3, r4, r6, r7, r7 + r10);
        r9.f97373c += r10;
        this.f97372b += r10;
        return;
    L7:
        if (r9.f97374d == true) goto L14;
        int r8 = r9.f97372b;
        if (((r5 + r10) - r8) > 8192) goto L12;
        byte[] r11 = r9.f97371a;
        ArraysKt.o(r11, r11, 0, r8, r5, 2, null);
        r9.f97373c -= r9.f97372b;
        r9.f97372b = 0;
        goto L15
    L12:
        throw new IllegalArgumentException();
    L14:
        throw new IllegalArgumentException();
    L18:
        throw new IllegalStateException("only owner can write");
    }

    public Segment(byte[] r3, int r4, int r5, boolean r6, boolean r7) {
        Intrinsics.h(r3, "data");
        this.f97371a = r3;
        this.f97372b = r4;
        this.f97373c = r5;
        this.f97374d = r6;
        this.f97375e = r7;
    }
}
