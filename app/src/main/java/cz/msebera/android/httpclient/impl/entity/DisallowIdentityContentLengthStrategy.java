package cz.msebera.android.httpclient.impl.entity;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.entity.ContentLengthStrategy;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class DisallowIdentityContentLengthStrategy implements ContentLengthStrategy {
    public static final DisallowIdentityContentLengthStrategy INSTANCE = null;
    private final ContentLengthStrategy contentLengthStrategy;

    static {
        INSTANCE = new DisallowIdentityContentLengthStrategy(new LaxContentLengthStrategy(0));
    }

    public DisallowIdentityContentLengthStrategy(ContentLengthStrategy r3) {
        this.contentLengthStrategy = r3;
    }

    @Override // cz.msebera.android.httpclient.entity.ContentLengthStrategy
    public long determineLength(HttpMessage r5) throws HttpException {
        long r3 = this.contentLengthStrategy.determineLength(r5);
        if (r3 == (-1)) goto L6;
        return r3;
    L6:
        throw new ProtocolException("Identity transfer encoding cannot be used");
    }
}
