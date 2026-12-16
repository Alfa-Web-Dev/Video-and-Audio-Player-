package com.bykv.vk.openvk.preload.geckox.c;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class g extends k<UpdatePackage, Pair<Uri, UpdatePackage>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25761d;

    public g() {
        this.f25761d = 0;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    protected final boolean a(Throwable r4) {
        GeckoLogger.w("gecko-debug-tag", "full update failed and retry", r4);
        List<String> r3 = g().getFullPackage().getUrlList();
        if (this.f25761d < r3.size()) goto L6;
        return false;
    L6:
        if ((r4 instanceof com.bykv.vk.openvk.preload.geckox.b.a) == false) goto L8;
        return true;
    L8:
        if ((r4 instanceof com.bykv.vk.openvk.preload.geckox.b.b) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    protected final /* synthetic */ Pair<Uri, UpdatePackage> a() {
        UpdatePackage r3 = g();
        List<String> r4 = r3.getFullPackage().getUrlList();
        int r5 = this.f25761d;
        this.f25761d = r5 + 1;
        return new Pair(Uri.parse(r4.get(r5)), r3);
    }
}
