package io.ktor.util.date;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00015BQ\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b*\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b0\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b#\u00103¨\u00066"}, d2 = {"Lio/ktor/util/date/GMTDate;", "", "", "seconds", "minutes", "hours", "Lio/ktor/util/date/WeekDay;", "dayOfWeek", "dayOfMonth", "dayOfYear", "Lio/ktor/util/date/Month;", "month", "year", "", CampaignEx.JSON_KEY_TIMESTAMP, "<init>", "(IIILio/ktor/util/date/WeekDay;IILio/ktor/util/date/Month;IJ)V", "other", "a", "(Lio/ktor/util/date/GMTDate;)I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "I", "getSeconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMinutes", "c", "getHours", "d", "Lio/ktor/util/date/WeekDay;", "getDayOfWeek", "()Lio/ktor/util/date/WeekDay;", "e", "getDayOfMonth", "f", "getDayOfYear", "g", "Lio/ktor/util/date/Month;", "getMonth", "()Lio/ktor/util/date/Month;", CmcdData.STREAMING_FORMAT_HLS, "getYear", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "()J", "j", "Companion", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GMTDate implements Comparable<GMTDate> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Companion f83987j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final GMTDate f83988k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f83989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeekDay f83992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f83993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f83994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Month f83995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f83996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f83997i;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/date/GMTDate$Companion;", "", "<init>", "()V", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f83987j = new Companion(null);
        f83988k = DateJvmKt.b(0L);
    }

    public GMTDate(int r3, int r4, int r5, WeekDay r6, int r7, int r8, Month r9, int r10, long r11) {
        Intrinsics.h(r6, "dayOfWeek");
        Intrinsics.h(r9, "month");
        this.f83989a = r3;
        this.f83990b = r4;
        this.f83991c = r5;
        this.f83992d = r6;
        this.f83993e = r7;
        this.f83994f = r8;
        this.f83995g = r9;
        this.f83996h = r10;
        this.f83997i = r11;
    }

    public int a(GMTDate r5) {
        Intrinsics.h(r5, "other");
        return Intrinsics.k(this.f83997i, r5.f83997i);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(GMTDate r3) {
        return a(r3);
    }

    public final long d() {
        return this.f83997i;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof GMTDate) == true) goto L8;
        return false;
    L8:
        GMTDate r9 = (GMTDate) r8;
        if (this.f83989a == r9.f83989a) goto L12;
        return false;
    L12:
        if (this.f83990b == r9.f83990b) goto L15;
        return false;
    L15:
        if (this.f83991c == r9.f83991c) goto L18;
        return false;
    L18:
        if (this.f83992d == r9.f83992d) goto L21;
        return false;
    L21:
        if (this.f83993e == r9.f83993e) goto L24;
        return false;
    L24:
        if (this.f83994f == r9.f83994f) goto L27;
        return false;
    L27:
        if (this.f83995g == r9.f83995g) goto L30;
        return false;
    L30:
        if (this.f83996h == r9.f83996h) goto L33;
        return false;
    L33:
        if (this.f83997i == r9.f83997i) goto L35;
        return false;
    L35:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.f83989a) * 31) + Integer.hashCode(this.f83990b)) * 31) + Integer.hashCode(this.f83991c)) * 31) + this.f83992d.hashCode()) * 31) + Integer.hashCode(this.f83993e)) * 31) + Integer.hashCode(this.f83994f)) * 31) + this.f83995g.hashCode()) * 31) + Integer.hashCode(this.f83996h)) * 31) + Long.hashCode(this.f83997i);
    }

    public String toString() {
        return "GMTDate(seconds=" + this.f83989a + ", minutes=" + this.f83990b + ", hours=" + this.f83991c + ", dayOfWeek=" + this.f83992d + ", dayOfMonth=" + this.f83993e + ", dayOfYear=" + this.f83994f + ", month=" + this.f83995g + ", year=" + this.f83996h + ", timestamp=" + this.f83997i + ')';
    }
}
