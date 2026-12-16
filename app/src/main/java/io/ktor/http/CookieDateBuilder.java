package io.ktor.http;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u0015\u0010\fR$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\f¨\u0006!"}, d2 = {"Lio/ktor/http/CookieDateBuilder;", "", "<init>", "()V", "Lio/ktor/util/date/GMTDate;", "a", "()Lio/ktor/util/date/GMTDate;", "", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Integer;)V", "seconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "j", "minutes", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "hours", CmcdData.STREAMING_FORMAT_HLS, "dayOfMonth", "Lio/ktor/util/date/Month;", "e", "Lio/ktor/util/date/Month;", "()Lio/ktor/util/date/Month;", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/util/date/Month;)V", "month", "g", CmcdData.OBJECT_TYPE_MANIFEST, "year", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CookieDateBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f83451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f83452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f83453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f83454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Month f83455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f83456f;

    public CookieDateBuilder() {
    }

    public final GMTDate a() {
        Integer r3 = this.f83451a;
        Intrinsics.e(r3);
        int r4 = r3.intValue();
        Integer r5 = this.f83452b;
        Intrinsics.e(r5);
        int r6 = r5.intValue();
        Integer r7 = this.f83453c;
        Intrinsics.e(r7);
        int r8 = r7.intValue();
        Integer r9 = this.f83454d;
        Intrinsics.e(r9);
        int r10 = r9.intValue();
        Month r11 = this.f83455e;
        Intrinsics.e(r11);
        Integer r12 = this.f83456f;
        Intrinsics.e(r12);
        return DateJvmKt.a(r4, r6, r8, r10, r11, r12.intValue());
    }

    public final Integer b() {
        return this.f83454d;
    }

    public final Integer c() {
        return this.f83453c;
    }

    public final Integer d() {
        return this.f83452b;
    }

    public final Month e() {
        return this.f83455e;
    }

    public final Integer f() {
        return this.f83451a;
    }

    public final Integer g() {
        return this.f83456f;
    }

    public final void h(Integer r3) {
        this.f83454d = r3;
    }

    public final void i(Integer r3) {
        this.f83453c = r3;
    }

    public final void j(Integer r3) {
        this.f83452b = r3;
    }

    public final void k(Month r3) {
        this.f83455e = r3;
    }

    public final void l(Integer r3) {
        this.f83451a = r3;
    }

    public final void m(Integer r3) {
        this.f83456f = r3;
    }
}
