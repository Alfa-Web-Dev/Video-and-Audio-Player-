package org.chromium.net.apihelpers;

import java.util.Objects;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public class CronetResponse<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UrlResponseInfo f97698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f97699b;

    CronetResponse(UrlResponseInfo r3, Object r4) {
        this.f97698a = r3;
        this.f97699b = r4;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CronetResponse) == true) goto L8;
        return false;
    L8:
        CronetResponse r6 = (CronetResponse) r5;
        if (Objects.equals(this.f97698a, r6.f97698a) == true) goto L11;
    L13:
        return false;
    L11:
        if (Objects.equals(this.f97699b, r6.f97699b) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f97698a, this.f97699b});
    }
}
