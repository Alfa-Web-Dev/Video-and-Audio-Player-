package io.ktor.http;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.cast.MediaError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0018"}, d2 = {"Lio/ktor/http/HttpStatusCode;", "", "", "value", "", "description", "<init>", "(ILjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "b0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDescription", "c", "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpStatusCode {
    private static final HttpStatusCode A = null;
    private static final HttpStatusCode B = null;
    private static final HttpStatusCode C = null;
    private static final HttpStatusCode D = null;
    private static final HttpStatusCode E = null;
    private static final HttpStatusCode F = null;
    private static final HttpStatusCode G = null;
    private static final HttpStatusCode H = null;
    private static final HttpStatusCode I = null;
    private static final HttpStatusCode J = null;
    private static final HttpStatusCode K = null;
    private static final HttpStatusCode L = null;
    private static final HttpStatusCode M = null;
    private static final HttpStatusCode N = null;
    private static final HttpStatusCode O = null;
    private static final HttpStatusCode P = null;
    private static final HttpStatusCode Q = null;
    private static final HttpStatusCode R = null;
    private static final HttpStatusCode S = null;
    private static final HttpStatusCode T = null;
    private static final HttpStatusCode U = null;
    private static final HttpStatusCode V = null;
    private static final HttpStatusCode W = null;
    private static final HttpStatusCode X = null;
    private static final HttpStatusCode Y = null;
    private static final HttpStatusCode Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final HttpStatusCode f83591a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final HttpStatusCode f83592b0 = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f83593c = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final HttpStatusCode f83594c0 = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HttpStatusCode f83595d = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final List f83596d0 = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HttpStatusCode f83597e = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final HttpStatusCode[] f83598e0 = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HttpStatusCode f83599f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HttpStatusCode f83600g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HttpStatusCode f83601h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HttpStatusCode f83602i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final HttpStatusCode f83603j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HttpStatusCode f83604k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HttpStatusCode f83605l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HttpStatusCode f83606m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HttpStatusCode f83607n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HttpStatusCode f83608o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HttpStatusCode f83609p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final HttpStatusCode f83610q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final HttpStatusCode f83611r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final HttpStatusCode f83612s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final HttpStatusCode f83613t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final HttpStatusCode f83614u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final HttpStatusCode f83615v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final HttpStatusCode f83616w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final HttpStatusCode f83617x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final HttpStatusCode f83618y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final HttpStatusCode f83619z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f83620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f83621b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\bl\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u001f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b \u0010\fR\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\fR\u0017\u0010#\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b$\u0010\fR\u0017\u0010%\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b&\u0010\fR\u0017\u0010'\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b(\u0010\fR\u0017\u0010)\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\n\u001a\u0004\b*\u0010\fR\u0017\u0010+\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b,\u0010\fR\u0017\u0010-\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b.\u0010\fR\u0017\u0010/\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010\n\u001a\u0004\b0\u0010\fR\u0017\u00101\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b2\u0010\fR\u0017\u00103\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010\n\u001a\u0004\b4\u0010\fR\u0017\u00105\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b6\u0010\fR\u0017\u00107\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u0010\n\u001a\u0004\b8\u0010\fR\u0017\u00109\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010\n\u001a\u0004\b:\u0010\fR\u0017\u0010;\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b;\u0010\n\u001a\u0004\b<\u0010\fR\u0017\u0010=\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b=\u0010\n\u001a\u0004\b>\u0010\fR\u0017\u0010?\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010\n\u001a\u0004\b@\u0010\fR\u0017\u0010A\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bA\u0010\n\u001a\u0004\bB\u0010\fR\u0017\u0010C\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bC\u0010\n\u001a\u0004\bD\u0010\fR\u0017\u0010E\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bE\u0010\n\u001a\u0004\bF\u0010\fR\u0017\u0010G\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bG\u0010\n\u001a\u0004\bH\u0010\fR\u0017\u0010I\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bI\u0010\n\u001a\u0004\bJ\u0010\fR\u0017\u0010K\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bK\u0010\n\u001a\u0004\bL\u0010\fR\u0017\u0010M\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bM\u0010\n\u001a\u0004\bN\u0010\fR\u0017\u0010O\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bO\u0010\n\u001a\u0004\bP\u0010\fR\u0017\u0010Q\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bQ\u0010\n\u001a\u0004\bR\u0010\fR\u0017\u0010S\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bS\u0010\n\u001a\u0004\bT\u0010\fR\u0017\u0010U\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bU\u0010\n\u001a\u0004\bV\u0010\fR\u0017\u0010W\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bW\u0010\n\u001a\u0004\bX\u0010\fR\u0017\u0010Y\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bY\u0010\n\u001a\u0004\bZ\u0010\fR\u0017\u0010[\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b[\u0010\n\u001a\u0004\b\\\u0010\fR\u0017\u0010]\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b]\u0010\n\u001a\u0004\b^\u0010\fR\u0017\u0010_\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b_\u0010\n\u001a\u0004\b`\u0010\fR\u0017\u0010a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\ba\u0010\n\u001a\u0004\bb\u0010\fR\u0017\u0010c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bc\u0010\n\u001a\u0004\bd\u0010\fR\u0017\u0010e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\be\u0010\n\u001a\u0004\bf\u0010\fR\u0017\u0010g\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bg\u0010\n\u001a\u0004\bh\u0010\fR\u0017\u0010i\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bi\u0010\n\u001a\u0004\bj\u0010\fR\u0017\u0010k\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bk\u0010\n\u001a\u0004\bl\u0010\fR\u0017\u0010m\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bm\u0010\n\u001a\u0004\bn\u0010\fR\u0017\u0010o\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bo\u0010\n\u001a\u0004\bp\u0010\fR\u0017\u0010q\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bq\u0010\n\u001a\u0004\br\u0010\fR\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006v"}, d2 = {"Lio/ktor/http/HttpStatusCode$Companion;", "", "<init>", "()V", "", "value", "Lio/ktor/http/HttpStatusCode;", "a", "(I)Lio/ktor/http/HttpStatusCode;", "Continue", "Lio/ktor/http/HttpStatusCode;", "f", "()Lio/ktor/http/HttpStatusCode;", "SwitchingProtocols", "R", "Processing", "H", "OK", "B", "Created", "g", "Accepted", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "NonAuthoritativeInformation", "w", "NoContent", "v", "ResetContent", "N", "PartialContent", "C", "MultiStatus", "t", "MultipleChoices", "u", "MovedPermanently", CmcdData.STREAMING_FORMAT_SS, "Found", CampaignEx.JSON_KEY_AD_K, "SeeOther", "O", "NotModified", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "UseProxy", "Y", "SwitchProxy", "Q", "TemporaryRedirect", ExifInterface.LATITUDE_SOUTH, "PermanentRedirect", "F", "BadRequest", "d", "Unauthorized", "U", "PaymentRequired", ExifInterface.LONGITUDE_EAST, "Forbidden", "j", "NotFound", "y", "MethodNotAllowed", "r", "NotAcceptable", "x", "ProxyAuthenticationRequired", "I", "RequestTimeout", "K", "Conflict", "e", "Gone", CmcdData.OBJECT_TYPE_MANIFEST, "LengthRequired", "p", "PreconditionFailed", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "PayloadTooLarge", "D", "RequestURITooLong", "L", "UnsupportedMediaType", ExifInterface.LONGITUDE_WEST, "RequestedRangeNotSatisfiable", "M", "ExpectationFailed", CmcdData.STREAMING_FORMAT_HLS, "UnprocessableEntity", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Locked", CampaignEx.JSON_KEY_AD_Q, "FailedDependency", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "UpgradeRequired", "X", "TooManyRequests", "T", "RequestHeaderFieldTooLarge", "J", "InternalServerError", "o", "NotImplemented", "z", "BadGateway", "c", "ServiceUnavailable", "P", "GatewayTimeout", CmcdData.STREAM_TYPE_LIVE, "VersionNotSupported", "a0", "VariantAlsoNegotiates", "Z", "InsufficientStorage", "n", "", "byValue", "[Lio/ktor/http/HttpStatusCode;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final HttpStatusCode A() {
            return HttpStatusCode.A();
        }

        public final HttpStatusCode B() {
            return HttpStatusCode.B();
        }

        public final HttpStatusCode C() {
            return HttpStatusCode.C();
        }

        public final HttpStatusCode D() {
            return HttpStatusCode.D();
        }

        public final HttpStatusCode E() {
            return HttpStatusCode.E();
        }

        public final HttpStatusCode F() {
            return HttpStatusCode.F();
        }

        public final HttpStatusCode G() {
            return HttpStatusCode.G();
        }

        public final HttpStatusCode H() {
            return HttpStatusCode.H();
        }

        public final HttpStatusCode I() {
            return HttpStatusCode.I();
        }

        public final HttpStatusCode J() {
            return HttpStatusCode.J();
        }

        public final HttpStatusCode K() {
            return HttpStatusCode.K();
        }

        public final HttpStatusCode L() {
            return HttpStatusCode.L();
        }

        public final HttpStatusCode M() {
            return HttpStatusCode.M();
        }

        public final HttpStatusCode N() {
            return HttpStatusCode.N();
        }

        public final HttpStatusCode O() {
            return HttpStatusCode.O();
        }

        public final HttpStatusCode P() {
            return HttpStatusCode.P();
        }

        public final HttpStatusCode Q() {
            return HttpStatusCode.Q();
        }

        public final HttpStatusCode R() {
            return HttpStatusCode.R();
        }

        public final HttpStatusCode S() {
            return HttpStatusCode.S();
        }

        public final HttpStatusCode T() {
            return HttpStatusCode.T();
        }

        public final HttpStatusCode U() {
            return HttpStatusCode.U();
        }

        public final HttpStatusCode V() {
            return HttpStatusCode.V();
        }

        public final HttpStatusCode W() {
            return HttpStatusCode.W();
        }

        public final HttpStatusCode X() {
            return HttpStatusCode.X();
        }

        public final HttpStatusCode Y() {
            return HttpStatusCode.Y();
        }

        public final HttpStatusCode Z() {
            return HttpStatusCode.Z();
        }

        public final HttpStatusCode a(int r3) {
            if (1 <= r3) goto L5;
        L7:
            HttpStatusCode r4 = null;
        L8:
            if (r4 == null) goto L10;
            return r4;
        L10:
            return new HttpStatusCode(r3, "Unknown Status Code");
        L5:
            if (r3 >= 1000) goto L7;
            r4 = HttpStatusCode.d()[r3];
            goto L8
        }

        public final HttpStatusCode a0() {
            return HttpStatusCode.a0();
        }

        public final HttpStatusCode b() {
            return HttpStatusCode.a();
        }

        public final HttpStatusCode c() {
            return HttpStatusCode.b();
        }

        public final HttpStatusCode d() {
            return HttpStatusCode.c();
        }

        public final HttpStatusCode e() {
            return HttpStatusCode.e();
        }

        public final HttpStatusCode f() {
            return HttpStatusCode.f();
        }

        public final HttpStatusCode g() {
            return HttpStatusCode.g();
        }

        public final HttpStatusCode h() {
            return HttpStatusCode.h();
        }

        public final HttpStatusCode i() {
            return HttpStatusCode.i();
        }

        public final HttpStatusCode j() {
            return HttpStatusCode.j();
        }

        public final HttpStatusCode k() {
            return HttpStatusCode.k();
        }

        public final HttpStatusCode l() {
            return HttpStatusCode.l();
        }

        public final HttpStatusCode m() {
            return HttpStatusCode.m();
        }

        public final HttpStatusCode n() {
            return HttpStatusCode.n();
        }

        public final HttpStatusCode o() {
            return HttpStatusCode.o();
        }

        public final HttpStatusCode p() {
            return HttpStatusCode.p();
        }

        public final HttpStatusCode q() {
            return HttpStatusCode.q();
        }

        public final HttpStatusCode r() {
            return HttpStatusCode.r();
        }

        public final HttpStatusCode s() {
            return HttpStatusCode.s();
        }

        public final HttpStatusCode t() {
            return HttpStatusCode.t();
        }

        public final HttpStatusCode u() {
            return HttpStatusCode.u();
        }

        public final HttpStatusCode v() {
            return HttpStatusCode.v();
        }

        public final HttpStatusCode w() {
            return HttpStatusCode.w();
        }

        public final HttpStatusCode x() {
            return HttpStatusCode.x();
        }

        public final HttpStatusCode y() {
            return HttpStatusCode.y();
        }

        public final HttpStatusCode z() {
            return HttpStatusCode.z();
        }

        private Companion() {
        }
    }

    static {
        f83593c = new Companion(null);
        f83595d = new HttpStatusCode(100, "Continue");
        f83597e = new HttpStatusCode(101, "Switching Protocols");
        f83599f = new HttpStatusCode(102, "Processing");
        f83600g = new HttpStatusCode(200, "OK");
        f83601h = new HttpStatusCode(201, "Created");
        f83602i = new HttpStatusCode(202, "Accepted");
        f83603j = new HttpStatusCode(203, "Non-Authoritative Information");
        f83604k = new HttpStatusCode(204, "No Content");
        f83605l = new HttpStatusCode(205, "Reset Content");
        f83606m = new HttpStatusCode(206, "Partial Content");
        f83607n = new HttpStatusCode(207, "Multi-Status");
        f83608o = new HttpStatusCode(300, "Multiple Choices");
        f83609p = new HttpStatusCode(301, "Moved Permanently");
        f83610q = new HttpStatusCode(302, "Found");
        f83611r = new HttpStatusCode(303, "See Other");
        f83612s = new HttpStatusCode(304, "Not Modified");
        f83613t = new HttpStatusCode(305, "Use Proxy");
        f83614u = new HttpStatusCode(306, "Switch Proxy");
        f83615v = new HttpStatusCode(307, "Temporary Redirect");
        f83616w = new HttpStatusCode(308, "Permanent Redirect");
        f83617x = new HttpStatusCode(400, "Bad Request");
        f83618y = new HttpStatusCode(401, "Unauthorized");
        f83619z = new HttpStatusCode(402, "Payment Required");
        A = new HttpStatusCode(403, "Forbidden");
        B = new HttpStatusCode(404, "Not Found");
        C = new HttpStatusCode(405, "Method Not Allowed");
        D = new HttpStatusCode(406, "Not Acceptable");
        E = new HttpStatusCode(407, "Proxy Authentication Required");
        F = new HttpStatusCode(408, "Request Timeout");
        G = new HttpStatusCode(409, "Conflict");
        H = new HttpStatusCode(410, "Gone");
        I = new HttpStatusCode(411, "Length Required");
        J = new HttpStatusCode(412, "Precondition Failed");
        K = new HttpStatusCode(413, "Payload Too Large");
        L = new HttpStatusCode(414, "Request-URI Too Long");
        M = new HttpStatusCode(415, "Unsupported Media Type");
        N = new HttpStatusCode(416, "Requested Range Not Satisfiable");
        O = new HttpStatusCode(417, "Expectation Failed");
        P = new HttpStatusCode(422, "Unprocessable Entity");
        Q = new HttpStatusCode(423, "Locked");
        R = new HttpStatusCode(424, "Failed Dependency");
        S = new HttpStatusCode(426, "Upgrade Required");
        T = new HttpStatusCode(CommonGatewayClient.CODE_TOO_MANY_REQUESTS, "Too Many Requests");
        U = new HttpStatusCode(MediaError.DetailedErrorCode.SMOOTH_MANIFEST, "Request Header Fields Too Large");
        V = new HttpStatusCode(500, "Internal Server Error");
        W = new HttpStatusCode(501, "Not Implemented");
        X = new HttpStatusCode(502, "Bad Gateway");
        Y = new HttpStatusCode(503, "Service Unavailable");
        Z = new HttpStatusCode(504, "Gateway Timeout");
        f83591a0 = new HttpStatusCode(505, "HTTP Version Not Supported");
        f83592b0 = new HttpStatusCode(506, "Variant Also Negotiates");
        f83594c0 = new HttpStatusCode(507, "Insufficient Storage");
        f83596d0 = HttpStatusCodeKt.a();
        HttpStatusCode[] r3 = new HttpStatusCode[1000];
        int r4 = 0;
    L3:
        if (r4 >= 1000) goto L12;
        Iterator r5 = f83596d0.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        Object r6 = r5.next();
        if (((HttpStatusCode) r6).f83620a != r4) goto L6;
    L11:
        r3[r4] = (HttpStatusCode) r6;
        r4 = r4 + 1;
        goto L3
    L10:
        r6 = null;
        goto L11
    L12:
        f83598e0 = r3;
    }

    public HttpStatusCode(int r3, String r4) {
        Intrinsics.h(r4, "description");
        this.f83620a = r3;
        this.f83621b = r4;
    }

    public static final /* synthetic */ HttpStatusCode A() {
        return f83612s;
    }

    public static final /* synthetic */ HttpStatusCode B() {
        return f83600g;
    }

    public static final /* synthetic */ HttpStatusCode C() {
        return f83606m;
    }

    public static final /* synthetic */ HttpStatusCode D() {
        return K;
    }

    public static final /* synthetic */ HttpStatusCode E() {
        return f83619z;
    }

    public static final /* synthetic */ HttpStatusCode F() {
        return f83616w;
    }

    public static final /* synthetic */ HttpStatusCode G() {
        return J;
    }

    public static final /* synthetic */ HttpStatusCode H() {
        return f83599f;
    }

    public static final /* synthetic */ HttpStatusCode I() {
        return E;
    }

    public static final /* synthetic */ HttpStatusCode J() {
        return U;
    }

    public static final /* synthetic */ HttpStatusCode K() {
        return F;
    }

    public static final /* synthetic */ HttpStatusCode L() {
        return L;
    }

    public static final /* synthetic */ HttpStatusCode M() {
        return N;
    }

    public static final /* synthetic */ HttpStatusCode N() {
        return f83605l;
    }

    public static final /* synthetic */ HttpStatusCode O() {
        return f83611r;
    }

    public static final /* synthetic */ HttpStatusCode P() {
        return Y;
    }

    public static final /* synthetic */ HttpStatusCode Q() {
        return f83614u;
    }

    public static final /* synthetic */ HttpStatusCode R() {
        return f83597e;
    }

    public static final /* synthetic */ HttpStatusCode S() {
        return f83615v;
    }

    public static final /* synthetic */ HttpStatusCode T() {
        return T;
    }

    public static final /* synthetic */ HttpStatusCode U() {
        return f83618y;
    }

    public static final /* synthetic */ HttpStatusCode V() {
        return P;
    }

    public static final /* synthetic */ HttpStatusCode W() {
        return M;
    }

    public static final /* synthetic */ HttpStatusCode X() {
        return S;
    }

    public static final /* synthetic */ HttpStatusCode Y() {
        return f83613t;
    }

    public static final /* synthetic */ HttpStatusCode Z() {
        return f83592b0;
    }

    public static final /* synthetic */ HttpStatusCode a() {
        return f83602i;
    }

    public static final /* synthetic */ HttpStatusCode a0() {
        return f83591a0;
    }

    public static final /* synthetic */ HttpStatusCode b() {
        return X;
    }

    public static final /* synthetic */ HttpStatusCode c() {
        return f83617x;
    }

    public static final /* synthetic */ HttpStatusCode[] d() {
        return f83598e0;
    }

    public static final /* synthetic */ HttpStatusCode e() {
        return G;
    }

    public static final /* synthetic */ HttpStatusCode f() {
        return f83595d;
    }

    public static final /* synthetic */ HttpStatusCode g() {
        return f83601h;
    }

    public static final /* synthetic */ HttpStatusCode h() {
        return O;
    }

    public static final /* synthetic */ HttpStatusCode i() {
        return R;
    }

    public static final /* synthetic */ HttpStatusCode j() {
        return A;
    }

    public static final /* synthetic */ HttpStatusCode k() {
        return f83610q;
    }

    public static final /* synthetic */ HttpStatusCode l() {
        return Z;
    }

    public static final /* synthetic */ HttpStatusCode m() {
        return H;
    }

    public static final /* synthetic */ HttpStatusCode n() {
        return f83594c0;
    }

    public static final /* synthetic */ HttpStatusCode o() {
        return V;
    }

    public static final /* synthetic */ HttpStatusCode p() {
        return I;
    }

    public static final /* synthetic */ HttpStatusCode q() {
        return Q;
    }

    public static final /* synthetic */ HttpStatusCode r() {
        return C;
    }

    public static final /* synthetic */ HttpStatusCode s() {
        return f83609p;
    }

    public static final /* synthetic */ HttpStatusCode t() {
        return f83607n;
    }

    public static final /* synthetic */ HttpStatusCode u() {
        return f83608o;
    }

    public static final /* synthetic */ HttpStatusCode v() {
        return f83604k;
    }

    public static final /* synthetic */ HttpStatusCode w() {
        return f83603j;
    }

    public static final /* synthetic */ HttpStatusCode x() {
        return D;
    }

    public static final /* synthetic */ HttpStatusCode y() {
        return B;
    }

    public static final /* synthetic */ HttpStatusCode z() {
        return W;
    }

    public final int b0() {
        return this.f83620a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof HttpStatusCode) == true) goto L5;
        return false;
    L5:
        if (((HttpStatusCode) r3).f83620a != this.f83620a) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f83620a);
    }

    public String toString() {
        return this.f83620a + TokenParser.SP + this.f83621b;
    }
}
