package org.apache.http.client;

import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class HttpResponseException extends ClientProtocolException {
    private static final long serialVersionUID = -7186627969477257933L;
    private final int statusCode;

    public HttpResponseException(int r3, String r4) {
        super(r4);
        this.statusCode = r3;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
