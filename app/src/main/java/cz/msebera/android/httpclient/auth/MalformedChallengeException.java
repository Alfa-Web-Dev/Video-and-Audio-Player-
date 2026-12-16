package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.ProtocolException;

/* JADX INFO: loaded from: classes6.dex */
public class MalformedChallengeException extends ProtocolException {
    private static final long serialVersionUID = 814586927989932284L;

    public MalformedChallengeException() {
    }

    public MalformedChallengeException(String r3) {
        super(r3);
    }

    public MalformedChallengeException(String r3, Throwable r4) {
        super(r3, r4);
    }
}
