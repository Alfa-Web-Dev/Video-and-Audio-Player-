package org.chromium.net.impl;

import android.net.http.HttpEngine;
import java.time.Instant;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a1 {
    public static /* bridge */ /* synthetic */ HttpEngine.Builder a(HttpEngine.Builder r3, String r4, Set r5, boolean r6, Instant r7) {
        return r3.addPublicKeyPins(r4, r5, r6, r7);
    }
}
