package cz.msebera.android.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectionClosedException extends IOException {
    private static final long serialVersionUID = 617550366255636674L;

    public ConnectionClosedException() {
        super("Connection is closed");
    }

    public ConnectionClosedException(String r3) {
        super(HttpException.clean(r3));
    }

    public ConnectionClosedException(String r3, Object... r4) {
        super(HttpException.clean(String.format(r3, r4)));
    }
}
