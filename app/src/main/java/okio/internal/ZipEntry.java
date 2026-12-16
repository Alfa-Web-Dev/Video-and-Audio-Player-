package okio.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0019\u0010 R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b!\u0010'R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b\"\u0010 R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0015\u0010,¨\u0006."}, d2 = {"Lokio/internal/ZipEntry;", "", "Lokio/Path;", "canonicalPath", "", "isDirectory", "", "comment", "", "crc", "compressedSize", "size", "", "compressionMethod", "lastModifiedAtMillis", "offset", "<init>", "(Lokio/Path;ZLjava/lang/String;JJJILjava/lang/Long;J)V", "a", "Lokio/Path;", "()Lokio/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "c", "Ljava/lang/String;", "getComment", "()Ljava/lang/String;", "d", "J", "getCrc", "()J", "e", "f", "g", "I", "()I", "Ljava/lang/Long;", "()Ljava/lang/Long;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "j", "Ljava/util/List;", "()Ljava/util/List;", "children", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ZipEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f97444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f97445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f97446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f97447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f97448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f97449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f97450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Long f97451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f97452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f97453j;

    public ZipEntry(Path r3, boolean r4, String r5, long r6, long r7, long r9, int r11, Long r12, long r13) {
        Intrinsics.h(r3, "canonicalPath");
        Intrinsics.h(r5, "comment");
        this.f97444a = r3;
        this.f97445b = r4;
        this.f97446c = r5;
        this.f97447d = r6;
        this.f97448e = r7;
        this.f97449f = r9;
        this.f97450g = r11;
        this.f97451h = r12;
        this.f97452i = r13;
        this.f97453j = new ArrayList();
    }

    public final Path a() {
        return this.f97444a;
    }

    public final List b() {
        return this.f97453j;
    }

    public final long c() {
        return this.f97448e;
    }

    public final int d() {
        return this.f97450g;
    }

    public final Long e() {
        return this.f97451h;
    }

    public final long f() {
        return this.f97452i;
    }

    public final long g() {
        return this.f97449f;
    }

    public final boolean h() {
        return this.f97445b;
    }

    public /* synthetic */ ZipEntry(Path r14, boolean r15, String r16, long r17, long r19, long r21, int r23, Long r24, long r25, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 2) == 0) goto L5;
        boolean r3 = false;
    L7:
        if ((r27 & 4) == 0) goto L9;
        String r4 = "";
    L11:
        if ((r27 & 8) == 0) goto L13;
        long r6 = -1;
    L15:
        if ((r27 & 16) == 0) goto L17;
        long r8 = -1;
    L19:
        if ((r27 & 32) == 0) goto L21;
        long r10 = -1;
    L23:
        if ((r27 & 64) == 0) goto L25;
        int r5 = -1;
    L27:
        if ((r27 & 128) == 0) goto L29;
        Long r12 = null;
    L31:
        if ((r27 & 256) == 0) goto L34;
        long r29 = -1;
    L35:
        this(r14, r3, r4, r6, r8, r10, r5, r12, r29);
        return;
    L34:
        r29 = r25;
        goto L35
    L29:
        r12 = r24;
        goto L31
    L25:
        r5 = r23;
        goto L27
    L21:
        r10 = r21;
        goto L23
    L17:
        r8 = r19;
        goto L19
    L13:
        r6 = r17;
        goto L15
    L9:
        r4 = r16;
        goto L11
    L5:
        r3 = r15;
        goto L7
    }
}
