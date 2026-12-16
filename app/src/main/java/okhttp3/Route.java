package okhttp3;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.integrity.IntegrityManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lokhttp3/Route;", "", "Lokhttp3/Address;", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "Ljava/net/Proxy;", "proxy", "Ljava/net/InetSocketAddress;", "socketAddress", "<init>", "(Lokhttp3/Address;Ljava/net/Proxy;Ljava/net/InetSocketAddress;)V", "", "c", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Lokhttp3/Address;", "()Lokhttp3/Address;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/net/Proxy;", "()Ljava/net/Proxy;", "Ljava/net/InetSocketAddress;", "d", "()Ljava/net/InetSocketAddress;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Route {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Address f96579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f96580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f96581c;

    public Route(Address r3, Proxy r4, InetSocketAddress r5) {
        Intrinsics.h(r3, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        Intrinsics.h(r4, "proxy");
        Intrinsics.h(r5, "socketAddress");
        this.f96579a = r3;
        this.f96580b = r4;
        this.f96581c = r5;
    }

    public final Address a() {
        return this.f96579a;
    }

    public final Proxy b() {
        return this.f96580b;
    }

    public final boolean c() {
        if (this.f96579a.k() != null) goto L5;
        return false;
    L5:
        if (this.f96580b.type() != Proxy.Type.HTTP) goto L10;
        return true;
    L10:
        return false;
    }

    public final InetSocketAddress d() {
        return this.f96581c;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Route) == false) goto L12;
        Route r4 = (Route) r3;
        if (Intrinsics.c(r4.f96579a, this.f96579a) == true) goto L7;
        return false;
    L7:
        if (Intrinsics.c(r4.f96580b, this.f96580b) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(r4.f96581c, this.f96581c) == false) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f96579a.hashCode()) * 31) + this.f96580b.hashCode()) * 31) + this.f96581c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f96581c + '}';
    }
}
