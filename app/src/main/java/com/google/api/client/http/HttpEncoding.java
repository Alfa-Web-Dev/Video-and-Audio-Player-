package com.google.api.client.http;

import com.google.api.client.util.StreamingContent;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface HttpEncoding {
    void a(StreamingContent r3, OutputStream r4);

    String getName();
}
