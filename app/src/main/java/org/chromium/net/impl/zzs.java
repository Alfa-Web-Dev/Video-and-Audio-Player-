package org.chromium.net.impl;

import android.net.http.UrlRequest$StatusListener;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzs implements UrlRequest$StatusListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UrlRequest.StatusListener f98314a;

    public zzs(UrlRequest.StatusListener r3) {
        this.f98314a = r3;
    }

    public final void onStatus(int r3) {
        this.f98314a.onStatus(r3);
    }
}
