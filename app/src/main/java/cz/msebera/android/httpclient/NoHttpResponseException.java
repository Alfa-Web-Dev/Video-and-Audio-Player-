package cz.msebera.android.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class NoHttpResponseException extends IOException {
    private static final long serialVersionUID = -7658940387386078766L;

    public NoHttpResponseException(String r3) {
        super(HttpException.clean(r3));
    }
}
