package org.apache.http.client;

import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class CircularRedirectException extends RedirectException {
    private static final long serialVersionUID = 6830063487001091803L;

    public CircularRedirectException() {
    }

    public CircularRedirectException(String r3) {
        super(r3);
    }

    public CircularRedirectException(String r3, Throwable r4) {
        super(r3, r4);
    }
}
