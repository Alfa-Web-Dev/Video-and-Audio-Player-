package okhttp3.internal.http2;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/http2/Header;", "", "Lokio/ByteString;", "name", "value", "<init>", "(Lokio/ByteString;Lokio/ByteString;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "(Lokio/ByteString;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "()Lokio/ByteString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lokio/ByteString;", "c", "I", "hpackSize", "d", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Header {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f96897d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f96898e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteString f96899f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteString f96900g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f96901h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteString f96902i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ByteString f96903j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f96904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f96905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f96906c;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http2/Header$Companion;", "", "()V", "PSEUDO_PREFIX", "Lokio/ByteString;", "RESPONSE_STATUS", "RESPONSE_STATUS_UTF8", "", "TARGET_AUTHORITY", "TARGET_AUTHORITY_UTF8", "TARGET_METHOD", "TARGET_METHOD_UTF8", "TARGET_PATH", "TARGET_PATH_UTF8", "TARGET_SCHEME", "TARGET_SCHEME_UTF8", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f96897d = new Companion(null);
        ByteString.Companion r3 = ByteString.f97265d;
        f96898e = r3.d(":");
        f96899f = r3.d(":status");
        f96900g = r3.d(":method");
        f96901h = r3.d(":path");
        f96902i = r3.d(":scheme");
        f96903j = r3.d(":authority");
    }

    public Header(ByteString r3, ByteString r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        this.f96904a = r3;
        this.f96905b = r4;
        this.f96906c = (r3.Q() + 32) + r4.Q();
    }

    public final ByteString a() {
        return this.f96904a;
    }

    public final ByteString b() {
        return this.f96905b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Header) == true) goto L8;
        return false;
    L8:
        Header r6 = (Header) r5;
        if (Intrinsics.c(this.f96904a, r6.f96904a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f96905b, r6.f96905b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f96904a.hashCode() * 31) + this.f96905b.hashCode();
    }

    public String toString() {
        return this.f96904a.Y() + ": " + this.f96905b.Y();
    }

    public Header(String r3, String r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        ByteString.Companion r5 = ByteString.f97265d;
        this(r5.d(r3), r5.d(r4));
    }

    public Header(ByteString r3, String r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        this(r3, ByteString.f97265d.d(r4));
    }
}
