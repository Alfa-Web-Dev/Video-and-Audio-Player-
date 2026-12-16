package org.chromium.net.impl;

import android.net.http.HttpEngine;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class m1 {
    public static /* bridge */ /* synthetic */ URLConnection a(HttpEngine r3, URL r4) {
        return r3.openConnection(r4);
    }
}
