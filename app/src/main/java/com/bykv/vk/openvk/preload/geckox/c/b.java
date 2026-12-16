package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.j;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b extends j<UpdatePackage, UpdatePackage> {
    public b() {
    }

    @Override // com.bykv.vk.openvk.preload.a.j
    protected final /* synthetic */ String a(UpdatePackage r5) {
        UpdatePackage r6 = r5;
        UpdatePackage.Package r3 = r6.getPatch();
        if (r3 != null) goto L6;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r6.getChannel()});
        return "full";
    L6:
        List<String> r4 = r3.getUrlList();
        if (r4 != null) goto L9;
    L13:
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r6.getChannel()});
        return "full";
    L9:
        if (r4.isEmpty() == true) goto L13;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r6.getChannel()});
        return "patch";
    }

    @Override // com.bykv.vk.openvk.preload.a.j
    protected final /* synthetic */ String a(UpdatePackage r3, Throwable r4, String r5) {
        UpdatePackage r6 = r3;
        if ("patch".equals(r5) == false) goto L7;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", r6.getChannel()});
        return "full";
    L7:
        throw new RuntimeException("full update failed, caused by:" + r4.getMessage(), r4);
    }
}
