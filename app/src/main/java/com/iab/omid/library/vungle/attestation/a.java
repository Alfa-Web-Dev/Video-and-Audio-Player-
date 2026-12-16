package com.iab.omid.library.vungle.attestation;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f46027a;

    public a(Map<String, String> r3) {
        if (r3 != null) goto L7;
        Map<String, String> r4 = Collections.EMPTY_MAP;
    L5:
        this.f46027a = r4;
        return;
    L7:
        r4 = Collections.unmodifiableMap(new HashMap(r3));
        goto L5
    }

    public Map<String, String> a() {
        return this.f46027a;
    }
}
