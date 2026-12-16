package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JK\u0010\u000b\u001a\u00020\u00002:\u0010\n\u001a6\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002j\u0002`\tH&¢\u0006\u0004\b\u000b\u0010\fJK\u0010\r\u001a\u00020\u00002:\u0010\n\u001a6\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002j\u0002`\tH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u000e0\u0012j\u0002`\u00132\u0006\u0010\u0011\u001a\u00020\u000eH¦\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00002\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001e\u001a\u00020\u00002*\u0010\u001d\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170\u001c0\u001b\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0017H&¢\u0006\u0004\b!\u0010\"J7\u0010)\u001a*\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%0#j\b\u0012\u0004\u0012\u00020&`(H&¢\u0006\u0004\b)\u0010*JO\u0010.\u001a*\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'0%0#j\b\u0012\u0004\u0012\u00028\u0000`(\"\b\b\u0000\u0010+*\u00020\u00172\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H&¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u000201H&¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00002\u0006\u00100\u001a\u000205H&¢\u0006\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001c\u0010A\u001a\u00020<8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR4\u0010L\u001a\u001a\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001c0Fj\u0002`G8&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010R\u001a\u00020M8&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u00100\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR$\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00000Uj\u0002`V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/github/kittinunf/fuel/core/Request;", "Lcom/github/kittinunf/fuel/core/RequestFactory$RequestConvertible;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "readBytes", "totalBytes", "", "Lcom/github/kittinunf/fuel/core/ProgressCallback;", "handler", "f", "(Lkotlin/jvm/functions/Function2;)Lcom/github/kittinunf/fuel/core/Request;", CmcdData.OBJECT_TYPE_MANIFEST, "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "header", "", "Lcom/github/kittinunf/fuel/core/HeaderValues;", "get", "(Ljava/lang/String;)Ljava/util/Collection;", "", "", "map", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Map;)Lcom/github/kittinunf/fuel/core/Request;", "", "Lkotlin/Pair;", "pairs", CampaignEx.JSON_KEY_AD_K, "([Lkotlin/Pair;)Lcom/github/kittinunf/fuel/core/Request;", "value", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/Object;)Lcom/github/kittinunf/fuel/core/Request;", "Lkotlin/Triple;", "Lcom/github/kittinunf/fuel/core/Response;", "Lcom/github/kittinunf/result/Result;", "", "Lcom/github/kittinunf/fuel/core/FuelError;", "Lcom/github/kittinunf/fuel/core/ResponseResultOf;", "j", "()Lkotlin/Triple;", "T", "Lcom/github/kittinunf/fuel/core/ResponseDeserializable;", "deserializer", "g", "(Lcom/github/kittinunf/fuel/core/ResponseDeserializable;)Lkotlin/Triple;", "body", "Ljava/nio/charset/Charset;", "charset", "e", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/github/kittinunf/fuel/core/Request;", "Lcom/github/kittinunf/fuel/core/Body;", "p", "(Lcom/github/kittinunf/fuel/core/Body;)Lcom/github/kittinunf/fuel/core/Request;", "Lcom/github/kittinunf/fuel/core/Method;", "getMethod", "()Lcom/github/kittinunf/fuel/core/Method;", "method", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "c", "(Ljava/net/URL;)V", "url", "Lcom/github/kittinunf/fuel/core/Headers;", "a", "()Lcom/github/kittinunf/fuel/core/Headers;", "headers", "", "Lcom/github/kittinunf/fuel/core/Parameters;", "getParameters", "()Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "parameters", "Lcom/github/kittinunf/fuel/core/RequestExecutionOptions;", "d", "()Lcom/github/kittinunf/fuel/core/RequestExecutionOptions;", "o", "(Lcom/github/kittinunf/fuel/core/RequestExecutionOptions;)V", "executionOptions", "getBody", "()Lcom/github/kittinunf/fuel/core/Body;", "", "Lcom/github/kittinunf/fuel/core/RequestFeatures;", "n", "()Ljava/util/Map;", "enabledFeatures", "fuel"}, k = 1, mv = {1, 4, 0})
public interface Request extends RequestFactory.RequestConvertible {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static final class DefaultImpls {
        public static /* synthetic */ Request a(Request r3, String r4, Charset r5, int r6, Object r7) {
            if (r7 != null) goto L9;
            if ((r6 & 2) == 0) goto L7;
            r5 = Charsets.f90872b;
        L7:
            return r3.e(r4, r5);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: body");
        }
    }

    Headers a();

    void c(URL r3);

    RequestExecutionOptions d();

    Request e(String r3, Charset r4);

    Request f(Function2 r3);

    Triple g(ResponseDeserializable r3);

    Collection get(String r3);

    Body getBody();

    Method getMethod();

    List getParameters();

    URL getUrl();

    void h(List r3);

    Request i(Map r3);

    Triple j();

    Request k(Pair... r3);

    Request l(String r3, Object r4);

    Request m(Function2 r3);

    Map n();

    void o(RequestExecutionOptions r3);

    Request p(Body r3);

    String toString();
}
