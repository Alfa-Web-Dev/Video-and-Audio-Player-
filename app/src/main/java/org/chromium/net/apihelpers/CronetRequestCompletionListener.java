package org.chromium.net.apihelpers;

import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public interface CronetRequestCompletionListener<T> {
    void a(UrlResponseInfo r3, Object r4);

    void b(UrlResponseInfo r3);

    void c(UrlResponseInfo r3, CronetException r4);
}
