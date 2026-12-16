package com.bykv.vk.openvk.preload.geckox.c;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.bykv.vk.openvk.preload.a.d<Pair<String, Long>, Pair<String, Long>> {
    public i() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<String, Long>> r3, Pair<String, Long> r4) throws Throwable {
        Pair<String, Long> r5 = r4;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"update success:", r5});
        return r3.a(r5);
    }
}
