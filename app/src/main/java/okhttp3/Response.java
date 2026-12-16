package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.HttpHeaders;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\\B}\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b5\u0010\u001f\u001a\u0004\b6\u00107R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b5\u0010BR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\bH\u0010FR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010FR\u0017\u0010\u0014\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\bH\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0015\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b#\u0010J\u001a\u0004\bM\u0010LR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0001X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010N\u001a\u0004\bO\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010RR\u0011\u0010W\u001a\u00020T8F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0011\u0010Y\u001a\u00020T8F¢\u0006\u0006\u001a\u0004\bX\u0010VR\u0011\u0010[\u001a\u00020Q8G¢\u0006\u0006\u001a\u0004\bC\u0010Z¨\u0006]"}, d2 = {"Lokhttp3/Response;", "Ljava/io/Closeable;", "Lokhttp3/Request;", "request", "Lokhttp3/Protocol;", "protocol", "", PglCryptUtils.KEY_MESSAGE, "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "Lokhttp3/Handshake;", "handshake", "Lokhttp3/Headers;", "headers", "Lokhttp3/ResponseBody;", "body", "networkResponse", "cacheResponse", "priorResponse", "", "sentRequestAtMillis", "receivedResponseAtMillis", "Lokhttp3/internal/connection/Exchange;", "exchange", "<init>", "(Lokhttp3/Request;Lokhttp3/Protocol;Ljava/lang/String;ILokhttp3/Handshake;Lokhttp3/Headers;Lokhttp3/ResponseBody;Lokhttp3/Response;Lokhttp3/Response;Lokhttp3/Response;JJLokhttp3/internal/connection/Exchange;)V", "name", "defaultValue", "r", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/Response$Builder;", "I", "()Lokhttp3/Response$Builder;", "", "Lokhttp3/Challenge;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/util/List;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Lokhttp3/Request;", "O", "()Lokhttp3/Request;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lokhttp3/Protocol;", "K", "()Lokhttp3/Protocol;", "c", "Ljava/lang/String;", "D", "d", CmcdData.OBJECT_TYPE_MANIFEST, "()I", "e", "Lokhttp3/Handshake;", "p", "()Lokhttp3/Handshake;", "f", "Lokhttp3/Headers;", "y", "()Lokhttp3/Headers;", "g", "Lokhttp3/ResponseBody;", "()Lokhttp3/ResponseBody;", CmcdData.STREAMING_FORMAT_HLS, "Lokhttp3/Response;", "H", "()Lokhttp3/Response;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CampaignEx.JSON_KEY_AD_K, "j", "J", "U", "()J", "M", "Lokhttp3/internal/connection/Exchange;", "n", "()Lokhttp3/internal/connection/Exchange;", "Lokhttp3/CacheControl;", "Lokhttp3/CacheControl;", "lazyCacheControl", "", "v0", "()Z", "isSuccessful", "B", "isRedirect", "()Lokhttp3/CacheControl;", "cacheControl", "Builder", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class Response implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Request f96545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Protocol f96546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f96547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f96548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handshake f96549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Headers f96550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ResponseBody f96551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Response f96552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Response f96553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Response f96554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f96555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f96556l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Exchange f96557m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CacheControl f96558n;

    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b0\u0010.J\u0019\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b2\u0010.J\u0017\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000203H\u0016¢\u0006\u0004\b8\u00106J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010>R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010%\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010)\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010,\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010c\u001a\u0004\bd\u0010>\"\u0004\be\u0010\u0006R$\u0010/\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010c\u001a\u0004\bf\u0010>\"\u0004\bg\u0010\u0006R$\u00101\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010c\u001a\u0004\bh\u0010>\"\u0004\bi\u0010\u0006R\"\u00104\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u00107\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010j\u001a\u0004\bo\u0010l\"\u0004\bp\u0010nR$\u0010u\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010<¨\u0006v"}, d2 = {"Lokhttp3/Response$Builder;", "", "<init>", "()V", "Lokhttp3/Response;", "response", "(Lokhttp3/Response;)V", "", "name", "", "f", "(Ljava/lang/String;Lokhttp3/Response;)V", "e", "Lokhttp3/Request;", "request", "r", "(Lokhttp3/Request;)Lokhttp3/Response$Builder;", "Lokhttp3/Protocol;", "protocol", "p", "(Lokhttp3/Protocol;)Lokhttp3/Response$Builder;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "g", "(I)Lokhttp3/Response$Builder;", PglCryptUtils.KEY_MESSAGE, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Lokhttp3/Response$Builder;", "Lokhttp3/Handshake;", "handshake", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lokhttp3/Handshake;)Lokhttp3/Response$Builder;", "value", "j", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Response$Builder;", "a", "Lokhttp3/Headers;", "headers", CampaignEx.JSON_KEY_AD_K, "(Lokhttp3/Headers;)Lokhttp3/Response$Builder;", "Lokhttp3/ResponseBody;", "body", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;", "networkResponse", "n", "(Lokhttp3/Response;)Lokhttp3/Response$Builder;", "cacheResponse", "d", "priorResponse", "o", "", "sentRequestAtMillis", CmcdData.STREAMING_FORMAT_SS, "(J)Lokhttp3/Response$Builder;", "receivedResponseAtMillis", CampaignEx.JSON_KEY_AD_Q, "Lokhttp3/internal/connection/Exchange;", "deferredTrailers", CmcdData.STREAM_TYPE_LIVE, "(Lokhttp3/internal/connection/Exchange;)V", "c", "()Lokhttp3/Response;", "Lokhttp3/Request;", "getRequest$okhttp", "()Lokhttp3/Request;", "setRequest$okhttp", "(Lokhttp3/Request;)V", "Lokhttp3/Protocol;", "getProtocol$okhttp", "()Lokhttp3/Protocol;", "setProtocol$okhttp", "(Lokhttp3/Protocol;)V", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "setCode$okhttp", "(I)V", "Ljava/lang/String;", "getMessage$okhttp", "()Ljava/lang/String;", "setMessage$okhttp", "(Ljava/lang/String;)V", "Lokhttp3/Handshake;", "getHandshake$okhttp", "()Lokhttp3/Handshake;", "setHandshake$okhttp", "(Lokhttp3/Handshake;)V", "Lokhttp3/Headers$Builder;", "Lokhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp", "(Lokhttp3/Headers$Builder;)V", "Lokhttp3/ResponseBody;", "getBody$okhttp", "()Lokhttp3/ResponseBody;", "setBody$okhttp", "(Lokhttp3/ResponseBody;)V", "Lokhttp3/Response;", "getNetworkResponse$okhttp", "setNetworkResponse$okhttp", "getCacheResponse$okhttp", "setCacheResponse$okhttp", "getPriorResponse$okhttp", "setPriorResponse$okhttp", "J", "getSentRequestAtMillis$okhttp", "()J", "setSentRequestAtMillis$okhttp", "(J)V", "getReceivedResponseAtMillis$okhttp", "setReceivedResponseAtMillis$okhttp", "Lokhttp3/internal/connection/Exchange;", "getExchange$okhttp", "()Lokhttp3/internal/connection/Exchange;", "setExchange$okhttp", "exchange", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Request f96559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Protocol f96560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f96561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f96562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handshake f96563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Headers.Builder f96564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ResponseBody f96565g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Response f96566h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Response f96567i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Response f96568j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f96569k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f96570l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Exchange f96571m;

        public Builder() {
            this.f96561c = -1;
            this.f96564f = new Headers.Builder();
        }

        private final void e(Response r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.d() != null) goto L7;
            return;
        L7:
            throw new IllegalArgumentException("priorResponse.body != null");
        }

        private final void f(String r3, Response r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.d() != null) goto L19;
            if (r4.H() != null) goto L17;
            if (r4.k() != null) goto L15;
            if (r4.J() != null) goto L13;
            return;
        L13:
            throw new IllegalArgumentException((r3 + ".priorResponse != null").toString());
        L15:
            throw new IllegalArgumentException((r3 + ".cacheResponse != null").toString());
        L17:
            throw new IllegalArgumentException((r3 + ".networkResponse != null").toString());
        L19:
            throw new IllegalArgumentException((r3 + ".body != null").toString());
        }

        public Builder a(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            this.f96564f.a(r3, r4);
            return this;
        }

        public Builder b(ResponseBody r3) {
            this.f96565g = r3;
            return this;
        }

        public Response c() {
            int r5 = this.f96561c;
            if (r5 < 0) goto L19;
            Request r3 = this.f96559a;
            if (r3 == null) goto L17;
            Protocol r4 = this.f96560b;
            if (r4 == null) goto L15;
            String r6 = this.f96562d;
            if (r6 == null) goto L13;
            return new Response(r3, r4, r6, r5, this.f96563e, this.f96564f.e(), this.f96565g, this.f96566h, this.f96567i, this.f96568j, this.f96569k, this.f96570l, this.f96571m);
        L13:
            throw new IllegalStateException("message == null");
        L15:
            throw new IllegalStateException("protocol == null");
        L17:
            throw new IllegalStateException("request == null");
        L19:
            throw new IllegalStateException(("code < 0: " + this.f96561c).toString());
        }

        public Builder d(Response r3) {
            f("cacheResponse", r3);
            this.f96567i = r3;
            return this;
        }

        public Builder g(int r3) {
            this.f96561c = r3;
            return this;
        }

        public final int h() {
            return this.f96561c;
        }

        public Builder i(Handshake r3) {
            this.f96563e = r3;
            return this;
        }

        public Builder j(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            this.f96564f.i(r3, r4);
            return this;
        }

        public Builder k(Headers r3) {
            Intrinsics.h(r3, "headers");
            this.f96564f = r3.e();
            return this;
        }

        public final void l(Exchange r3) {
            Intrinsics.h(r3, "deferredTrailers");
            this.f96571m = r3;
        }

        public Builder m(String r3) {
            Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
            this.f96562d = r3;
            return this;
        }

        public Builder n(Response r3) {
            f("networkResponse", r3);
            this.f96566h = r3;
            return this;
        }

        public Builder o(Response r3) {
            e(r3);
            this.f96568j = r3;
            return this;
        }

        public Builder p(Protocol r3) {
            Intrinsics.h(r3, "protocol");
            this.f96560b = r3;
            return this;
        }

        public Builder q(long r3) {
            this.f96570l = r3;
            return this;
        }

        public Builder r(Request r3) {
            Intrinsics.h(r3, "request");
            this.f96559a = r3;
            return this;
        }

        public Builder s(long r3) {
            this.f96569k = r3;
            return this;
        }

        public Builder(Response r3) {
            Intrinsics.h(r3, "response");
            this.f96561c = -1;
            this.f96559a = r3.O();
            this.f96560b = r3.K();
            this.f96561c = r3.m();
            this.f96562d = r3.D();
            this.f96563e = r3.p();
            this.f96564f = r3.y().e();
            this.f96565g = r3.d();
            this.f96566h = r3.H();
            this.f96567i = r3.k();
            this.f96568j = r3.J();
            this.f96569k = r3.U();
            this.f96570l = r3.M();
            this.f96571m = r3.n();
        }
    }

    public Response(Request r3, Protocol r4, String r5, int r6, Handshake r7, Headers r8, ResponseBody r9, Response r10, Response r11, Response r12, long r13, long r14, Exchange r16) {
        Intrinsics.h(r3, "request");
        Intrinsics.h(r4, "protocol");
        Intrinsics.h(r5, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r8, "headers");
        this.f96545a = r3;
        this.f96546b = r4;
        this.f96547c = r5;
        this.f96548d = r6;
        this.f96549e = r7;
        this.f96550f = r8;
        this.f96551g = r9;
        this.f96552h = r10;
        this.f96553i = r11;
        this.f96554j = r12;
        this.f96555k = r13;
        this.f96556l = r14;
        this.f96557m = r16;
    }

    public static /* synthetic */ String t(Response r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = null;
    L6:
        return r3.r(r4, r5);
    }

    public final boolean B() {
        int r3 = this.f96548d;
        if (r3 != 307) goto L5;
        return true;
    L5:
        if (r3 == 308) goto L11;
        switch(r3) {
            case 300: goto L12;
            case 301: goto L12;
            case 302: goto L12;
            case 303: goto L12;
            default: goto L7;
        };
    L7:
        return false;
    L12:
        return true;
    L11:
        return true;
    }

    public final String D() {
        return this.f96547c;
    }

    public final Response H() {
        return this.f96552h;
    }

    public final Builder I() {
        return new Builder(this);
    }

    public final Response J() {
        return this.f96554j;
    }

    public final Protocol K() {
        return this.f96546b;
    }

    public final long M() {
        return this.f96556l;
    }

    public final Request O() {
        return this.f96545a;
    }

    public final long U() {
        return this.f96555k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody r3 = this.f96551g;
        if (r3 == null) goto L7;
        r3.close();
        return;
    L7:
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public final ResponseBody d() {
        return this.f96551g;
    }

    public final CacheControl h() {
        CacheControl r3 = this.f96558n;
        if (r3 != null) goto L6;
        CacheControl r4 = CacheControl.f96231n.b(this.f96550f);
        this.f96558n = r4;
        return r4;
    L6:
        return r3;
    }

    public final Response k() {
        return this.f96553i;
    }

    public final List l() {
        Headers r3 = this.f96550f;
        int r4 = this.f96548d;
        if (r4 != 401) goto L5;
        String r5 = "WWW-Authenticate";
    L11:
        return HttpHeaders.a(r3, r5);
    L5:
        if (r4 != 407) goto L7;
        r5 = "Proxy-Authenticate";
        goto L11
    L7:
        return CollectionsKt.n();
    }

    public final int m() {
        return this.f96548d;
    }

    public final Exchange n() {
        return this.f96557m;
    }

    public final Handshake p() {
        return this.f96549e;
    }

    public final String q(String r3) {
        Intrinsics.h(r3, "name");
        return t(this, r3, null, 2, null);
    }

    public final String r(String r3, String r4) {
        Intrinsics.h(r3, "name");
        String r5 = this.f96550f.a(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return r5;
    }

    public String toString() {
        return "Response{protocol=" + this.f96546b + ", code=" + this.f96548d + ", message=" + this.f96547c + ", url=" + this.f96545a.l() + '}';
    }

    public final boolean v0() {
        int r3 = this.f96548d;
        if (200 <= r3) goto L5;
    L8:
        return false;
    L5:
        if (r3 >= 300) goto L8;
        return true;
    }

    public final Headers y() {
        return this.f96550f;
    }
}
