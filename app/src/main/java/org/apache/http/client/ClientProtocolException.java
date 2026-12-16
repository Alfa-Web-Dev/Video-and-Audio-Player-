package org.apache.http.client;

import java.io.IOException;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class ClientProtocolException extends IOException {
    private static final long serialVersionUID = -5596590843227115865L;

    public ClientProtocolException() {
    }

    public ClientProtocolException(String r3) {
        super(r3);
    }

    public ClientProtocolException(Throwable r3) {
        initCause(r3);
    }

    public ClientProtocolException(String r3, Throwable r4) {
        super(r3);
        initCause(r4);
    }
}
