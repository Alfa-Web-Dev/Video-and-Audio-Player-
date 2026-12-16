package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class InputStreamContent extends AbstractInputStreamContent {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f35254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InputStream f35256e;

    public InputStreamContent(String r3, InputStream r4) {
        super(r3);
        this.f35254c = -1;
        this.f35256e = (InputStream) Preconditions.d(r4);
    }

    @Override // com.google.api.client.http.HttpContent
    public boolean a() {
        return this.f35255d;
    }

    @Override // com.google.api.client.http.AbstractInputStreamContent
    public InputStream c() {
        return this.f35256e;
    }

    @Override // com.google.api.client.http.AbstractInputStreamContent
    public /* bridge */ /* synthetic */ AbstractInputStreamContent e(String r3) {
        return i(r3);
    }

    public InputStreamContent f(boolean r3) {
        return (InputStreamContent) super.d(r3);
    }

    public InputStreamContent g(long r3) {
        this.f35254c = r3;
        return this;
    }

    @Override // com.google.api.client.http.HttpContent
    public long getLength() {
        return this.f35254c;
    }

    public InputStreamContent h(boolean r3) {
        this.f35255d = r3;
        return this;
    }

    public InputStreamContent i(String r3) {
        return (InputStreamContent) super.e(r3);
    }
}
