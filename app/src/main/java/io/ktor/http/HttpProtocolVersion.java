package io.ktor.http;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\f¨\u0006\u001b"}, d2 = {"Lio/ktor/http/HttpProtocolVersion;", "", "", "name", "", "major", "minor", "<init>", "(Ljava/lang/String;II)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getMajor", "c", "getMinor", "d", "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpProtocolVersion {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f83582d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HttpProtocolVersion f83583e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HttpProtocolVersion f83584f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HttpProtocolVersion f83585g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HttpProtocolVersion f83586h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HttpProtocolVersion f83587i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83590c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/http/HttpProtocolVersion$Companion;", "", "<init>", "()V", "Lio/ktor/http/HttpProtocolVersion;", "HTTP_1_1", "Lio/ktor/http/HttpProtocolVersion;", "a", "()Lio/ktor/http/HttpProtocolVersion;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final HttpProtocolVersion a() {
            return HttpProtocolVersion.a();
        }

        private Companion() {
        }
    }

    static {
        f83582d = new Companion(null);
        f83583e = new HttpProtocolVersion("HTTP", 2, 0);
        f83584f = new HttpProtocolVersion("HTTP", 1, 1);
        f83585g = new HttpProtocolVersion("HTTP", 1, 0);
        f83586h = new HttpProtocolVersion("SPDY", 3, 0);
        f83587i = new HttpProtocolVersion("QUIC", 1, 0);
    }

    public HttpProtocolVersion(String r3, int r4, int r5) {
        Intrinsics.h(r3, "name");
        this.f83588a = r3;
        this.f83589b = r4;
        this.f83590c = r5;
    }

    public static final /* synthetic */ HttpProtocolVersion a() {
        return f83584f;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpProtocolVersion) == true) goto L8;
        return false;
    L8:
        HttpProtocolVersion r6 = (HttpProtocolVersion) r5;
        if (Intrinsics.c(this.f83588a, r6.f83588a) == true) goto L12;
        return false;
    L12:
        if (this.f83589b == r6.f83589b) goto L15;
        return false;
    L15:
        if (this.f83590c == r6.f83590c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f83588a.hashCode() * 31) + Integer.hashCode(this.f83589b)) * 31) + Integer.hashCode(this.f83590c);
    }

    public String toString() {
        return this.f83588a + '/' + this.f83589b + '.' + this.f83590c;
    }
}
