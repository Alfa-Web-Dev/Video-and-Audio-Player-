package androidx.webkit;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
public class PrefetchNetworkException extends PrefetchException {
    public static final int NO_HTTP_RESPONSE_STATUS_CODE = 0;
    public final int httpResponseStatusCode;

    public PrefetchNetworkException(String r3) {
        this(r3, 0);
    }

    public PrefetchNetworkException(String r3, int r4) {
        super(r3);
        this.httpResponseStatusCode = r4;
    }

    public PrefetchNetworkException(int r3) {
        this.httpResponseStatusCode = r3;
    }

    public PrefetchNetworkException() {
        this(0);
    }
}
