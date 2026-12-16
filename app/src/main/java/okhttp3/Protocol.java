package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/Protocol;", "", "", "protocol", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum Protocol extends Enum<Protocol> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f96517b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Protocol f96518c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Protocol f96519d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Protocol f96520e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Protocol f96521f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Protocol f96522g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Protocol f96523h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ Protocol[] f96524i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96525a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/Protocol$Companion;", "", "<init>", "()V", "", "protocol", "Lokhttp3/Protocol;", "a", "(Ljava/lang/String;)Lokhttp3/Protocol;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Protocol a(String r4) {
            Intrinsics.h(r4, "protocol");
            Protocol r3 = Protocol.f96518c;
            if (Intrinsics.c(r4, Protocol.f(r3)) == false) goto L5;
            return r3;
        L5:
            Protocol r5 = Protocol.f96519d;
            if (Intrinsics.c(r4, Protocol.f(r5)) == false) goto L8;
            return r5;
        L8:
            Protocol r6 = Protocol.f96522g;
            if (Intrinsics.c(r4, Protocol.f(r6)) == false) goto L11;
            return r6;
        L11:
            Protocol r7 = Protocol.f96521f;
            if (Intrinsics.c(r4, Protocol.f(r7)) == false) goto L14;
            return r7;
        L14:
            Protocol r8 = Protocol.f96520e;
            if (Intrinsics.c(r4, Protocol.f(r8)) == false) goto L17;
            return r8;
        L17:
            Protocol r9 = Protocol.f96523h;
            if (Intrinsics.c(r4, Protocol.f(r9)) == false) goto L21;
            return r9;
        L21:
            throw new IOException("Unexpected protocol: " + r4);
        }

        private Companion() {
        }
    }

    static {
        f96518c = new Protocol("HTTP_1_0", 0, "http/1.0");
        f96519d = new Protocol("HTTP_1_1", 1, "http/1.1");
        f96520e = new Protocol("SPDY_3", 2, "spdy/3.1");
        f96521f = new Protocol("HTTP_2", 3, "h2");
        f96522g = new Protocol("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        f96523h = new Protocol("QUIC", 5, "quic");
        f96524i = d();
        f96517b = new Companion(null);
    }

    private Protocol(String r3, int r4, String r5) {
        super(r3, r4);
        this.f96525a = r5;
    }

    private static final /* synthetic */ Protocol[] d() {
        return new Protocol[]{f96518c, f96519d, f96520e, f96521f, f96522g, f96523h};
    }

    public static final /* synthetic */ String f(Protocol r3) {
        return r3.f96525a;
    }

    public static Protocol valueOf(String r3) {
        return (Protocol) Enum.valueOf(Protocol.class, r3);
    }

    public static Protocol[] values() {
        return (Protocol[]) f96524i.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f96525a;
    }
}
