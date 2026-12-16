package com.bykv.vk.openvk.preload.geckox.c;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.bykv.vk.openvk.preload.a.d<String, Map<String, List<Pair<String, Long>>>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f25759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f25760e;

    public e() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Map<String, List<Pair<String, Long>>>> r11, String r12) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"get local channel version:", r12});
        HashMap r13 = new HashMap();
        Iterator<String> r3 = this.f25760e.iterator();
    L4:
        if (r3.hasNext() == false) goto L19;
        String r4 = r3.next();
        File r5 = new File(this.f25759d, r4);
        String[] r6 = r5.list();
        ArrayList r7 = new ArrayList();
        if (r6 == null) goto L17;
        if (r6.length <= 0) goto L17;
        int r8 = r6.length;
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L17;
        String r10 = r6[r9];
        File r14 = new File(r5, r10);
        if (r14.isDirectory() == false) goto L16;
        Long r15 = com.bykv.vk.openvk.preload.geckox.utils.g.a(r14);
        if (r15 == null) goto L16;
        r7.add(new Pair(r10, r15));
    L16:
        r9 = r9 + 1;
    L17:
        r13.put(r4, r7);
        goto L4
    L19:
        return r11.a(r13);
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        this.f25759d = (File) r3[0];
        this.f25760e = (List) r3[1];
    }
}
