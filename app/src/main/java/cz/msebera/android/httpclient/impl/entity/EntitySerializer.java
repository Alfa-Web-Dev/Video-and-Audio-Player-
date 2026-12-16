package cz.msebera.android.httpclient.impl.entity;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.entity.ContentLengthStrategy;
import cz.msebera.android.httpclient.impl.io.ChunkedOutputStream;
import cz.msebera.android.httpclient.impl.io.ContentLengthOutputStream;
import cz.msebera.android.httpclient.impl.io.IdentityOutputStream;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
@Deprecated
public class EntitySerializer {
    private final ContentLengthStrategy lenStrategy;

    public EntitySerializer(ContentLengthStrategy r3) {
        this.lenStrategy = (ContentLengthStrategy) Args.notNull(r3, "Content length strategy");
    }

    protected OutputStream doSerialize(SessionOutputBuffer r5, HttpMessage r6) throws HttpException, IOException {
        long r3 = this.lenStrategy.determineLength(r6);
        if (r3 != (-2)) goto L7;
        return new ChunkedOutputStream(r5);
    L7:
        if (r3 != (-1)) goto L11;
        return new IdentityOutputStream(r5);
    L11:
        return new ContentLengthOutputStream(r5, r3);
    }

    public void serialize(SessionOutputBuffer r3, HttpMessage r4, HttpEntity r5) throws HttpException, IOException {
        Args.notNull(r3, "Session output buffer");
        Args.notNull(r4, "HTTP message");
        Args.notNull(r5, "HTTP entity");
        OutputStream r6 = doSerialize(r3, r4);
        r5.writeTo(r6);
        r6.close();
    }
}
