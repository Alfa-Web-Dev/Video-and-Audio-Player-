package io.ktor.util.date;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0012\u0010\fR\"\u0010\u001d\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u000e\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\f¨\u0006!"}, d2 = {"Lio/ktor/util/date/GMTDateBuilder;", "", "<init>", "()V", "Lio/ktor/util/date/GMTDate;", "a", "()Lio/ktor/util/date/GMTDate;", "", "Ljava/lang/Integer;", "getSeconds", "()Ljava/lang/Integer;", "g", "(Ljava/lang/Integer;)V", "seconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMinutes", "e", "minutes", "c", "getHours", "d", "hours", "getDayOfMonth", "dayOfMonth", "Lio/ktor/util/date/Month;", "Lio/ktor/util/date/Month;", "()Lio/ktor/util/date/Month;", "f", "(Lio/ktor/util/date/Month;)V", "month", "getYear", CmcdData.STREAMING_FORMAT_HLS, "year", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GMTDateBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f83998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f83999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f84000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f84001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Month f84002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f84003f;

    public GMTDateBuilder() {
    }

    public final GMTDate a() {
        Integer r3 = this.f83998a;
        Intrinsics.e(r3);
        int r4 = r3.intValue();
        Integer r5 = this.f83999b;
        Intrinsics.e(r5);
        int r6 = r5.intValue();
        Integer r7 = this.f84000c;
        Intrinsics.e(r7);
        int r8 = r7.intValue();
        Integer r9 = this.f84001d;
        Intrinsics.e(r9);
        int r10 = r9.intValue();
        Month r11 = b();
        Integer r12 = this.f84003f;
        Intrinsics.e(r12);
        return DateJvmKt.a(r4, r6, r8, r10, r11, r12.intValue());
    }

    public final Month b() {
        Month r3 = this.f84002e;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Intrinsics.y("month");
        return null;
    }

    public final void c(Integer r3) {
        this.f84001d = r3;
    }

    public final void d(Integer r3) {
        this.f84000c = r3;
    }

    public final void e(Integer r3) {
        this.f83999b = r3;
    }

    public final void f(Month r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f84002e = r3;
    }

    public final void g(Integer r3) {
        this.f83998a = r3;
    }

    public final void h(Integer r3) {
        this.f84003f = r3;
    }
}
