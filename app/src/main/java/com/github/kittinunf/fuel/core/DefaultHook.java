package com.github.kittinunf.fuel.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/github/kittinunf/fuel/core/DefaultHook;", "Lcom/github/kittinunf/fuel/core/Client$Hook;", "<init>", "()V", "Ljava/net/HttpURLConnection;", "connection", "Lcom/github/kittinunf/fuel/core/Request;", "request", "", "d", "(Ljava/net/HttpURLConnection;Lcom/github/kittinunf/fuel/core/Request;)V", "Ljava/io/InputStream;", "inputStream", "a", "(Lcom/github/kittinunf/fuel/core/Request;Ljava/io/InputStream;)Ljava/io/InputStream;", "c", "(Lcom/github/kittinunf/fuel/core/Request;)V", "Ljava/io/IOException;", "exception", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/github/kittinunf/fuel/core/Request;Ljava/io/IOException;)V", "fuel"}, k = 1, mv = {1, 4, 0})
public final class DefaultHook implements Client.Hook {
    public DefaultHook() {
    }

    @Override // com.github.kittinunf.fuel.core.Client.Hook
    public InputStream a(Request r3, InputStream r4) {
        Intrinsics.h(r3, "request");
        return r4;
    }

    @Override // com.github.kittinunf.fuel.core.Client.Hook
    public void b(Request r3, IOException r4) {
        Intrinsics.h(r3, "request");
        Intrinsics.h(r4, "exception");
    }

    @Override // com.github.kittinunf.fuel.core.Client.Hook
    public void c(Request r3) {
        Intrinsics.h(r3, "request");
    }

    @Override // com.github.kittinunf.fuel.core.Client.Hook
    public void d(HttpURLConnection r3, Request r4) {
        Intrinsics.h(r3, "connection");
        Intrinsics.h(r4, "request");
    }
}
