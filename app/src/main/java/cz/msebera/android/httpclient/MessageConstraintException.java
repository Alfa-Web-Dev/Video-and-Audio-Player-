package cz.msebera.android.httpclient;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: loaded from: classes6.dex */
public class MessageConstraintException extends CharacterCodingException {
    private static final long serialVersionUID = 6077207720446368695L;
    private final String message;

    public MessageConstraintException(String r3) {
        this.message = r3;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
