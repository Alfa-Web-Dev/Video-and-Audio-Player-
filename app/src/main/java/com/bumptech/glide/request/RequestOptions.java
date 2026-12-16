package com.bumptech.glide.request;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

/* JADX INFO: loaded from: classes2.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    private static RequestOptions A;
    private static RequestOptions B;

    public RequestOptions() {
    }

    public static RequestOptions H0(Class r3) {
        return (RequestOptions) new RequestOptions().j(r3);
    }

    public static RequestOptions I0(DiskCacheStrategy r3) {
        return (RequestOptions) new RequestOptions().l(r3);
    }

    public static RequestOptions J0(Key r3) {
        return (RequestOptions) new RequestOptions().v0(r3);
    }

    public static RequestOptions K0(boolean r3) {
        if (r3 == false) goto L9;
        if (A != null) goto L7;
        A = (RequestOptions) ((RequestOptions) new RequestOptions().x0(true)).c();
    L7:
        return A;
    L9:
        if (B != null) goto L12;
        B = (RequestOptions) ((RequestOptions) new RequestOptions().x0(false)).c();
    L12:
        return B;
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    public boolean equals(Object r3) {
        if ((r3 instanceof RequestOptions) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    public int hashCode() {
        return super.hashCode();
    }
}
