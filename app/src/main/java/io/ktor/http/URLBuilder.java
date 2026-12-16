package io.ktor.http;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 G2\u00020\u0001:\u0001OBk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00102\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010#R$\u00105\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010 \u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010#R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b)\u0010\u0017\"\u0004\b7\u0010#R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b6\u0010:\"\u0004\b;\u0010<R*\u0010E\u001a\u00020>2\u0006\u0010?\u001a\u00020>8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b/\u0010B\"\u0004\bC\u0010DR$\u0010\r\u001a\u00020>2\u0006\u0010F\u001a\u00020>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\bG\u0010BR(\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0017\"\u0004\bI\u0010#R(\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u0017\"\u0004\bK\u0010#R$\u0010\u000e\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010\u0017\"\u0004\bL\u0010#R0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010:\"\u0004\bN\u0010<¨\u0006P"}, d2 = {"Lio/ktor/http/URLBuilder;", "", "Lio/ktor/http/URLProtocol;", "protocol", "", "host", "", "port", "user", "password", "", "pathSegments", "Lio/ktor/http/Parameters;", "parameters", "fragment", "", "trailingQuery", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lio/ktor/http/Parameters;Ljava/lang/String;Z)V", "", "a", "()V", "c", "()Ljava/lang/String;", "Lio/ktor/http/Url;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/http/Url;", "Lio/ktor/http/URLProtocol;", "o", "()Lio/ktor/http/URLProtocol;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lio/ktor/http/URLProtocol;)V", "Ljava/lang/String;", "j", "x", "(Ljava/lang/String;)V", "I", "n", "()I", "z", "(I)V", "d", "Z", "p", "()Z", "B", "(Z)V", "e", CmcdData.STREAMING_FORMAT_HLS, "v", "encodedUser", "f", "t", "encodedPassword", "g", "r", "encodedFragment", "Ljava/util/List;", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "encodedPathSegments", "Lio/ktor/http/ParametersBuilder;", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lio/ktor/http/ParametersBuilder;", "()Lio/ktor/http/ParametersBuilder;", CmcdData.STREAMING_FORMAT_SS, "(Lio/ktor/http/ParametersBuilder;)V", "encodedParameters", "<set-?>", CampaignEx.JSON_KEY_AD_K, CampaignEx.JSON_KEY_AD_Q, "C", CmcdData.STREAM_TYPE_LIVE, "y", "w", CmcdData.OBJECT_TYPE_MANIFEST, "setPathSegments", "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class URLBuilder {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Companion f83647k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Url f83648l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private URLProtocol f83649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f83650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f83653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f83654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f83655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f83656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ParametersBuilder f83657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ParametersBuilder f83658j;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lio/ktor/http/URLBuilder$Companion;", "", "()V", "originUrl", "Lio/ktor/http/Url;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion r3 = new Companion(null);
        f83647k = r3;
        f83648l = URLUtilsKt.d(URLBuilderJvmKt.a(r3));
    }

    public URLBuilder(URLProtocol r7, String r8, int r9, String r10, String r11, List r12, Parameters r13, String r14, boolean r15) {
        Intrinsics.h(r7, "protocol");
        Intrinsics.h(r8, "host");
        Intrinsics.h(r12, "pathSegments");
        Intrinsics.h(r13, "parameters");
        Intrinsics.h(r14, "fragment");
        this.f83649a = r7;
        this.f83650b = r8;
        this.f83651c = r9;
        this.f83652d = r15;
        String r16 = null;
        if (r10 == null) goto L5;
        String r17 = CodecsKt.m(r10, false, 1, null);
    L6:
        this.f83653e = r17;
        if (r11 == null) goto L9;
        r16 = CodecsKt.m(r11, false, 1, null);
    L9:
        this.f83654f = r16;
        this.f83655g = CodecsKt.q(r14, false, false, null, 7, null);
        List r18 = r12;
        ArrayList r19 = new ArrayList(CollectionsKt.y(r18, 10));
        Iterator r20 = r18.iterator();
    L11:
        if (r20.hasNext() == false) goto L13;
        r19.add(CodecsKt.o((String) r20.next()));
        goto L11
    L13:
        this.f83656h = r19;
        ParametersBuilder r21 = UrlDecodedParametersBuilderKt.e(r13);
        this.f83657i = r21;
        this.f83658j = new UrlDecodedParametersBuilder(r21);
        return;
    L5:
        r17 = null;
        goto L6
    }

    private final void a() {
        if (this.f83650b.length() <= 0) goto L6;
        return;
    L6:
        if (Intrinsics.c(this.f83649a.f(), "file") == true) goto L16;
        Url r3 = f83648l;
        this.f83650b = r3.h();
        if (Intrinsics.c(this.f83649a, URLProtocol.f83662c.c()) == false) goto L12;
        this.f83649a = r3.m();
    L12:
        if (this.f83651c != 0) goto L15;
        this.f83651c = r3.n();
        return;
    L15:
        return;
    }

    public final void A(URLProtocol r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f83649a = r3;
    }

    public final void B(boolean r3) {
        this.f83652d = r3;
    }

    public final void C(String r4) {
        String r3 = null;
        if (r4 == null) goto L5;
        r3 = CodecsKt.m(r4, false, 1, null);
    L5:
        this.f83653e = r3;
    }

    public final Url b() {
        a();
        return new Url(this.f83649a, this.f83650b, this.f83651c, m(), this.f83658j.build(), i(), q(), l(), this.f83652d, c());
    }

    public final String c() {
        a();
        String r3 = ((StringBuilder) URLBuilderKt.a(this, new StringBuilder(256))).toString();
        Intrinsics.g(r3, "appendTo(StringBuilder(256)).toString()");
        return r3;
    }

    public final String d() {
        return this.f83655g;
    }

    public final ParametersBuilder e() {
        return this.f83657i;
    }

    public final String f() {
        return this.f83654f;
    }

    public final List g() {
        return this.f83656h;
    }

    public final String h() {
        return this.f83653e;
    }

    public final String i() {
        return CodecsKt.k(this.f83655g, 0, 0, false, null, 15, null);
    }

    public final String j() {
        return this.f83650b;
    }

    public final ParametersBuilder k() {
        return this.f83658j;
    }

    public final String l() {
        String r3 = this.f83654f;
        if (r3 != null) goto L5;
        return null;
    L5:
        return CodecsKt.i(r3, 0, 0, null, 7, null);
    }

    public final List m() {
        List r3 = this.f83656h;
        ArrayList r4 = new ArrayList(CollectionsKt.y(r3, 10));
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(CodecsKt.i((String) r5.next(), 0, 0, null, 7, null));
        goto L4
    L6:
        return r4;
    }

    public final int n() {
        return this.f83651c;
    }

    public final URLProtocol o() {
        return this.f83649a;
    }

    public final boolean p() {
        return this.f83652d;
    }

    public final String q() {
        String r3 = this.f83653e;
        if (r3 != null) goto L5;
        return null;
    L5:
        return CodecsKt.i(r3, 0, 0, null, 7, null);
    }

    public final void r(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f83655g = r3;
    }

    public final void s(ParametersBuilder r3) {
        Intrinsics.h(r3, "value");
        this.f83657i = r3;
        this.f83658j = new UrlDecodedParametersBuilder(r3);
    }

    public final void t(String r3) {
        this.f83654f = r3;
    }

    public final void u(List r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f83656h = r3;
    }

    public final void v(String r3) {
        this.f83653e = r3;
    }

    public final void w(String r8) {
        Intrinsics.h(r8, "value");
        this.f83655g = CodecsKt.q(r8, false, false, null, 7, null);
    }

    public final void x(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f83650b = r3;
    }

    public final void y(String r4) {
        String r3 = null;
        if (r4 == null) goto L5;
        r3 = CodecsKt.m(r4, false, 1, null);
    L5:
        this.f83654f = r3;
    }

    public final void z(int r3) {
        this.f83651c = r3;
    }

    public /* synthetic */ URLBuilder(URLProtocol r4, String r5, int r6, String r7, String r8, List r9, Parameters r10, String r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L6;
        r4 = URLProtocol.f83662c.c();
    L6:
        if ((r13 & 2) == 0) goto L9;
        r5 = "";
    L9:
        if ((r13 & 4) == 0) goto L12;
        r6 = 0;
    L12:
        if ((r13 & 8) == 0) goto L15;
        r7 = null;
    L15:
        if ((r13 & 16) == 0) goto L18;
        r8 = null;
    L18:
        if ((r13 & 32) == 0) goto L21;
        r9 = CollectionsKt.n();
    L21:
        if ((r13 & 64) == 0) goto L24;
        r10 = Parameters.f83635b.a();
    L24:
        if ((r13 & 128) == 0) goto L27;
        r11 = "";
    L27:
        if ((r13 & 256) == 0) goto L29;
        boolean r15 = false;
    L30:
        this(r4, r5, r6, r7, r8, r9, r10, r11, r15);
        return;
    L29:
        r15 = r12;
        goto L30
    }
}
