package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ByteArrayContent extends AbstractInputStreamContent {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f35171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35173e;

    public ByteArrayContent(String r3, byte[] r4, int r5, int r6) {
        super(r3);
        this.f35171c = (byte[]) Preconditions.d(r4);
        if (r5 < 0) goto L8;
        if (r6 < 0) goto L8;
        if ((r5 + r6) > r4.length) goto L8;
        boolean r7 = true;
    L9:
        Preconditions.c(r7, "offset %s, length %s, array length %s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r4.length)});
        this.f35172d = r5;
        this.f35173e = r6;
        return;
    L8:
        r7 = false;
        goto L9
    }

    @Override // com.google.api.client.http.HttpContent
    public boolean a() {
        return true;
    }

    @Override // com.google.api.client.http.AbstractInputStreamContent
    public InputStream c() {
        return new ByteArrayInputStream(this.f35171c, this.f35172d, this.f35173e);
    }

    @Override // com.google.api.client.http.AbstractInputStreamContent
    public /* bridge */ /* synthetic */ AbstractInputStreamContent e(String r3) {
        return f(r3);
    }

    public ByteArrayContent f(String r3) {
        return (ByteArrayContent) super.e(r3);
    }

    @Override // com.google.api.client.http.HttpContent
    public long getLength() {
        return this.f35173e;
    }
}
