package com.google.api.client.util;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ByteArrayStreamingContent implements StreamingContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f35519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35521c;

    @Override // com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r4) {
        r4.write(this.f35519a, this.f35520b, this.f35521c);
        r4.flush();
    }
}
