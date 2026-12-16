package org.apache.http.impl.entity;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.io.ChunkedOutputStream;
import org.apache.http.impl.io.ContentLengthOutputStream;
import org.apache.http.impl.io.IdentityOutputStream;
import org.apache.http.io.SessionOutputBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class EntitySerializer {
    private final ContentLengthStrategy lenStrategy;

    public EntitySerializer(ContentLengthStrategy r3) {
        if (r3 == null) goto L7;
        this.lenStrategy = r3;
        return;
    L7:
        throw new IllegalArgumentException("Content length strategy may not be null");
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
        if (r3 == null) goto L12;
        if (r4 == null) goto L10;
        if (r5 == null) goto L8;
        OutputStream r6 = doSerialize(r3, r4);
        r5.writeTo(r6);
        r6.close();
        return;
    L8:
        throw new IllegalArgumentException("HTTP entity may not be null");
    L10:
        throw new IllegalArgumentException("HTTP message may not be null");
    L12:
        throw new IllegalArgumentException("Session output buffer may not be null");
    }
}
