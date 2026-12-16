package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpEncodingStreamingContent implements StreamingContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StreamingContent f35189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpEncoding f35190b;

    public HttpEncodingStreamingContent(StreamingContent r3, HttpEncoding r4) {
        this.f35189a = (StreamingContent) Preconditions.d(r3);
        this.f35190b = (HttpEncoding) Preconditions.d(r4);
    }

    @Override // com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r3) {
        this.f35190b.a(this.f35189a, r3);
    }
}
