package org.apache.http;

import org.apache.http.util.ExceptionUtils;

/* JADX INFO: loaded from: classes7.dex */
public class HttpException extends Exception {
    private static final long serialVersionUID = -5437299376222011036L;

    public HttpException() {
    }

    public HttpException(String r3) {
        super(r3);
    }

    public HttpException(String r3, Throwable r4) {
        super(r3);
        ExceptionUtils.initCause(this, r4);
    }
}
