package com.rocks.video.downloader.extractKit.network;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/video/downloader/extractKit/network/ProxyException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProxyException extends IllegalStateException {
    /* JADX WARN: Multi-variable type inference failed */
    public ProxyException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ProxyException(Exception r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = null;
    L5:
        this(r3);
    }

    public ProxyException(Exception r3) {
        super("Unable to process request because of connection problem", r3);
    }
}
