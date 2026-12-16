package org.chromium.net.impl;

import android.net.http.HeaderBlock;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzd extends UrlResponseInfo.HeaderBlock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HeaderBlock f98131a;

    zzd(HeaderBlock r3) {
        this.f98131a = r3;
    }

    @Override // org.chromium.net.UrlResponseInfo.HeaderBlock
    public final List getAsList() {
        return androidx.media3.datasource.t.a(this.f98131a);
    }

    @Override // org.chromium.net.UrlResponseInfo.HeaderBlock
    public final Map getAsMap() {
        return androidx.media3.datasource.n.a(this.f98131a);
    }
}
