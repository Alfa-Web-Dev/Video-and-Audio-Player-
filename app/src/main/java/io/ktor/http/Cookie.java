package io.ktor.http;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0088\u0001\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b!\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b*\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b.\u0010-R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lio/ktor/http/Cookie;", "", "", "name", "value", "Lio/ktor/http/CookieEncoding;", "encoding", "", "maxAge", "Lio/ktor/util/date/GMTDate;", "expires", "domain", "path", "", "secure", "httpOnly", "", "extensions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/CookieEncoding;ILio/ktor/util/date/GMTDate;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/CookieEncoding;ILio/ktor/util/date/GMTDate;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;)Lio/ktor/http/Cookie;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "Lio/ktor/http/CookieEncoding;", "d", "()Lio/ktor/http/CookieEncoding;", "I", "getMaxAgeInt", "e", "Lio/ktor/util/date/GMTDate;", "()Lio/ktor/util/date/GMTDate;", "g", CmcdData.STREAMING_FORMAT_HLS, "Z", "()Z", "getHttpOnly", "j", "Ljava/util/Map;", "getExtensions", "()Ljava/util/Map;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Cookie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f83442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CookieEncoding f83443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f83444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GMTDate f83445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f83446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f83447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f83448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f83449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f83450j;

    public Cookie(String r3, String r4, CookieEncoding r5, int r6, GMTDate r7, String r8, String r9, boolean r10, boolean r11, Map r12) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        Intrinsics.h(r5, "encoding");
        Intrinsics.h(r12, "extensions");
        this.f83441a = r3;
        this.f83442b = r4;
        this.f83443c = r5;
        this.f83444d = r6;
        this.f83445e = r7;
        this.f83446f = r8;
        this.f83447g = r9;
        this.f83448h = r10;
        this.f83449i = r11;
        this.f83450j = r12;
    }

    public static /* synthetic */ Cookie b(Cookie r3, String r4, String r5, CookieEncoding r6, int r7, GMTDate r8, String r9, String r10, boolean r11, boolean r12, Map r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L6;
        r4 = r3.f83441a;
    L6:
        if ((r14 & 2) == 0) goto L9;
        r5 = r3.f83442b;
    L9:
        if ((r14 & 4) == 0) goto L12;
        r6 = r3.f83443c;
    L12:
        if ((r14 & 8) == 0) goto L15;
        r7 = r3.f83444d;
    L15:
        if ((r14 & 16) == 0) goto L18;
        r8 = r3.f83445e;
    L18:
        if ((r14 & 32) == 0) goto L21;
        r9 = r3.f83446f;
    L21:
        if ((r14 & 64) == 0) goto L24;
        r10 = r3.f83447g;
    L24:
        if ((r14 & 128) == 0) goto L27;
        r11 = r3.f83448h;
    L27:
        if ((r14 & 256) == 0) goto L30;
        r12 = r3.f83449i;
    L30:
        if ((r14 & 512) == 0) goto L32;
        r13 = r3.f83450j;
    L32:
        boolean r16 = r12;
        Map r17 = r13;
        String r18 = r10;
        boolean r19 = r11;
        GMTDate r20 = r8;
        String r21 = r9;
        CookieEncoding r22 = r6;
        int r23 = r7;
        return r3.a(r4, r5, r22, r23, r20, r21, r18, r19, r16, r17);
    }

    public final Cookie a(String r13, String r14, CookieEncoding r15, int r16, GMTDate r17, String r18, String r19, boolean r20, boolean r21, Map r22) {
        Intrinsics.h(r13, "name");
        Intrinsics.h(r14, "value");
        Intrinsics.h(r15, "encoding");
        Intrinsics.h(r22, "extensions");
        return new Cookie(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    }

    public final String c() {
        return this.f83446f;
    }

    public final CookieEncoding d() {
        return this.f83443c;
    }

    public final GMTDate e() {
        return this.f83445e;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Cookie) == true) goto L8;
        return false;
    L8:
        Cookie r6 = (Cookie) r5;
        if (Intrinsics.c(this.f83441a, r6.f83441a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f83442b, r6.f83442b) == true) goto L15;
        return false;
    L15:
        if (this.f83443c == r6.f83443c) goto L18;
        return false;
    L18:
        if (this.f83444d == r6.f83444d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f83445e, r6.f83445e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f83446f, r6.f83446f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f83447g, r6.f83447g) == true) goto L30;
        return false;
    L30:
        if (this.f83448h == r6.f83448h) goto L33;
        return false;
    L33:
        if (this.f83449i == r6.f83449i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f83450j, r6.f83450j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final String f() {
        return this.f83441a;
    }

    public final String g() {
        return this.f83447g;
    }

    public final boolean h() {
        return this.f83448h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int r3 = ((((((this.f83441a.hashCode() * 31) + this.f83442b.hashCode()) * 31) + this.f83443c.hashCode()) * 31) + Integer.hashCode(this.f83444d)) * 31;
        GMTDate r4 = this.f83445e;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f83446f;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f83447g;
        if (r11 == null) goto L14;
        r5 = r11.hashCode();
    L14:
        int r12 = (r10 + r5) * 31;
        boolean r13 = this.f83448h;
        ?? r14 = 1;
        ?? r15 = r13;
        if (r13 == false) goto L17;
        r15 = 1;
    L17:
        int r16 = (r12 + r15) * 31;
        boolean r17 = this.f83449i;
        if (r17 == true) goto L22;
        r14 = r17;
    L22:
        return ((r16 + r14) * 31) + this.f83450j.hashCode();
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String i() {
        return this.f83442b;
    }

    public String toString() {
        return "Cookie(name=" + this.f83441a + ", value=" + this.f83442b + ", encoding=" + this.f83443c + ", maxAge=" + this.f83444d + ", expires=" + this.f83445e + ", domain=" + this.f83446f + ", path=" + this.f83447g + ", secure=" + this.f83448h + ", httpOnly=" + this.f83449i + ", extensions=" + this.f83450j + ')';
    }

    public /* synthetic */ Cookie(String r14, String r15, CookieEncoding r16, int r17, GMTDate r18, String r19, String r20, boolean r21, boolean r22, Map r23, int r24, DefaultConstructorMarker r25) {
        if ((r24 & 4) == 0) goto L5;
        CookieEncoding r5 = CookieEncoding.f83468c;
    L7:
        if ((r24 & 8) == 0) goto L9;
        int r6 = 0;
    L11:
        if ((r24 & 16) == 0) goto L13;
        GMTDate r7 = null;
    L15:
        if ((r24 & 32) == 0) goto L17;
        String r8 = null;
    L19:
        if ((r24 & 64) == 0) goto L21;
        String r9 = null;
    L23:
        if ((r24 & 128) == 0) goto L25;
        boolean r10 = false;
    L27:
        if ((r24 & 256) == 0) goto L29;
        boolean r11 = false;
    L31:
        if ((r24 & 512) == 0) goto L34;
        Map r12 = MapsKt.j();
    L35:
        this(r14, r15, r5, r6, r7, r8, r9, r10, r11, r12);
        return;
    L34:
        r12 = r23;
        goto L35
    L29:
        r11 = r22;
        goto L31
    L25:
        r10 = r21;
        goto L27
    L21:
        r9 = r20;
        goto L23
    L17:
        r8 = r19;
        goto L19
    L13:
        r7 = r18;
        goto L15
    L9:
        r6 = r17;
        goto L11
    L5:
        r5 = r16;
        goto L7
    }
}
