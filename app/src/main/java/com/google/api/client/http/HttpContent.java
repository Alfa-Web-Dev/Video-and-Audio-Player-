package com.google.api.client.http;

import com.google.api.client.util.StreamingContent;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface HttpContent extends StreamingContent {
    boolean a();

    long getLength();

    String getType();

    @Override // com.google.api.client.util.StreamingContent
    void writeTo(OutputStream r3);
}
