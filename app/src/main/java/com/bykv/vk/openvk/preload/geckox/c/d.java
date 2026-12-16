package com.bykv.vk.openvk.preload.geckox.c;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.bykv.vk.openvk.preload.a.d<List<String>, List<Pair<String, Long>>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f25757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25758e;

    public d() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<List<Pair<String, Long>>> r8, List<String> r9) throws Throwable {
        List<String> r10 = r9;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"get local channel version:", r10});
        File r3 = new File(this.f25757d, this.f25758e);
        ArrayList r4 = new ArrayList();
        Iterator<String> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L11;
        String r5 = r11.next();
        Long r6 = com.bykv.vk.openvk.preload.geckox.utils.g.a(new File(r3, r5));
        if (r6 != null) goto L8;
        long r7 = 0;
    L9:
        r4.add(new Pair(r5, Long.valueOf(r7)));
        goto L4
    L8:
        r7 = r6.longValue();
        goto L9
    L11:
        return r8.a(r4);
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        this.f25757d = (File) r3[0];
        this.f25758e = (String) r3[1];
    }
}
