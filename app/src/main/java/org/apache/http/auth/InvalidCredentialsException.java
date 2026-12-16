package org.apache.http.auth;

import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class InvalidCredentialsException extends AuthenticationException {
    private static final long serialVersionUID = -4834003835215460648L;

    public InvalidCredentialsException() {
    }

    public InvalidCredentialsException(String r3) {
        super(r3);
    }

    public InvalidCredentialsException(String r3, Throwable r4) {
        super(r3, r4);
    }
}
