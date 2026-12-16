package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JsonCronetCallback extends InMemoryTransformCronetCallback<JSONObject> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final StringCronetCallback f97703n = null;

    static {
        f97703n = new zzc();
    }

    @Override // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    protected final /* bridge */ /* synthetic */ Object g(UrlResponseInfo r3, byte[] r4) {
        return h(r3, r4);
    }

    protected JSONObject h(UrlResponseInfo r3, byte[] r4) {
        return new JSONObject(f97703n.h(r3, r4));
    L5:
        e = move-exception;
        throw new IllegalArgumentException("Cannot parse the string as JSON!", e);
    }
}
