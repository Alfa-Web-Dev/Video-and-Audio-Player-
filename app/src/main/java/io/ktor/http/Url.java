package io.ktor.http;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b1\u0018\u0000 >2\u00020\u0001:\u0001?Bc\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b0\u0010\u0015R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b+\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010 R\u001b\u00105\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u00104\u001a\u0004\b%\u0010\u0015R\u001b\u00107\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b)\u0010\u0015R\u001b\u00109\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\b8\u0010\u0015R\u001d\u0010:\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b-\u0010\u0015R\u001d\u0010;\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b\"\u0010\u0015R\u001b\u0010<\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010=\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b6\u0010\u001a¨\u0006@"}, d2 = {"Lio/ktor/http/Url;", "", "Lio/ktor/http/URLProtocol;", "protocol", "", "host", "", "specifiedPort", "", "pathSegments", "Lio/ktor/http/Parameters;", "parameters", "fragment", "user", "password", "", "trailingQuery", "urlString", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/util/List;Lio/ktor/http/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Lio/ktor/http/URLProtocol;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lio/ktor/http/URLProtocol;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "c", "I", "n", "d", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "e", "Lio/ktor/http/Parameters;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lio/ktor/http/Parameters;", "f", "g", "p", "j", "Z", "o", "()Z", "Lkotlin/Lazy;", "encodedPath", CmcdData.STREAM_TYPE_LIVE, "encodedQuery", "getEncodedPathAndQuery", "encodedPathAndQuery", "encodedUser", "encodedPassword", "encodedFragment", "port", CampaignEx.JSON_KEY_AD_Q, "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Url {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Companion f83672q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URLProtocol f83673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f83674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f83676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parameters f83677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f83678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f83679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f83680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f83681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f83682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Lazy f83683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Lazy f83684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Lazy f83685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f83686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Lazy f83687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Lazy f83688p;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/Url$Companion;", "", "()V", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f83672q = new Companion(null);
    }

    public Url(URLProtocol r3, String r4, int r5, List r6, Parameters r7, String r8, String r9, String r10, boolean r11, String r12) {
        Intrinsics.h(r3, "protocol");
        Intrinsics.h(r4, "host");
        Intrinsics.h(r6, "pathSegments");
        Intrinsics.h(r7, "parameters");
        Intrinsics.h(r8, "fragment");
        Intrinsics.h(r12, "urlString");
        this.f83673a = r3;
        this.f83674b = r4;
        this.f83675c = r5;
        this.f83676d = r6;
        this.f83677e = r7;
        this.f83678f = r8;
        this.f83679g = r9;
        this.f83680h = r10;
        this.f83681i = r11;
        this.f83682j = r12;
        if (r5 >= 0) goto L5;
    L7:
        if (r5 != 0) goto L11;
    L8:
        this.f83683k = LazyKt.b(new Url$encodedPath$2(this));
        this.f83684l = LazyKt.b(new Url$encodedQuery$2(this));
        this.f83685m = LazyKt.b(new Url$encodedPathAndQuery$2(this));
        this.f83686n = LazyKt.b(new Url$encodedUser$2(this));
        this.f83687o = LazyKt.b(new Url$encodedPassword$2(this));
        this.f83688p = LazyKt.b(new Url$encodedFragment$2(this));
        return;
    L11:
        throw new IllegalArgumentException("port must be between 0 and 65535, or 0 if not set");
    L5:
        if (r5 >= 65536) goto L7;
        goto L7
    }

    public static final /* synthetic */ String a(Url r3) {
        return r3.f83682j;
    }

    public final String b() {
        return (String) this.f83688p.getValue();
    }

    public final String c() {
        return (String) this.f83687o.getValue();
    }

    public final String d() {
        return (String) this.f83683k.getValue();
    }

    public final String e() {
        return (String) this.f83684l.getValue();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L14:
        return false;
    L8:
        if (Intrinsics.c(Reflection.b(Url.class), Reflection.b(r5.getClass())) == false) goto L14;
        if (Intrinsics.c(this.f83682j, ((Url) r5).f83682j) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public final String f() {
        return (String) this.f83686n.getValue();
    }

    public final String g() {
        return this.f83678f;
    }

    public final String h() {
        return this.f83674b;
    }

    public int hashCode() {
        return this.f83682j.hashCode();
    }

    public final Parameters i() {
        return this.f83677e;
    }

    public final String j() {
        return this.f83680h;
    }

    public final List k() {
        return this.f83676d;
    }

    public final int l() {
        Integer r3 = Integer.valueOf(this.f83675c);
        if (r3.intValue() != 0) goto L5;
        r3 = null;
    L5:
        if (r3 == null) goto L9;
        return r3.intValue();
    L9:
        return this.f83673a.e();
    }

    public final URLProtocol m() {
        return this.f83673a;
    }

    public final int n() {
        return this.f83675c;
    }

    public final boolean o() {
        return this.f83681i;
    }

    public final String p() {
        return this.f83679g;
    }

    public String toString() {
        return this.f83682j;
    }
}
