package org.apache.http.protocol;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpContext {
    public static final String RESERVED_PREFIX = "http.";

    Object getAttribute(String r3);

    Object removeAttribute(String r3);

    void setAttribute(String r3, Object r4);
}
