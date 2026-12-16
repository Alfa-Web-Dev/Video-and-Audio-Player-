package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ByteArrayCronetCallback extends InMemoryTransformCronetCallback<byte[]> {
    @Override // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    protected final /* bridge */ /* synthetic */ Object g(UrlResponseInfo r3, byte[] r4) {
        return r4;
    }
}
