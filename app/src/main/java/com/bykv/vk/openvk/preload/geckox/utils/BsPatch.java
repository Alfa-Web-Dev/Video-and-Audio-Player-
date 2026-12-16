package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public class BsPatch {
    static {
        System.loadLibrary("geckox_bspatch");
    }

    public static void a(File r3, File r4, File r5, String r6) throws Exception {
        if (r3.exists() == false) goto L14;
        if (r4.exists() == false) goto L12;
        r5.mkdirs();
        File r7 = new File(r5, r6);
        r7.delete();
        int r8 = patch(r3.getAbsolutePath(), r7.getAbsolutePath(), r4.getAbsolutePath());
        if (r8 != 0) goto L10;
        return;
    L10:
        throw new RuntimeException("patch merged failed, code：" + r8 + " full:" + r3.getAbsolutePath() + " patch:" + r4.getAbsolutePath() + " dest:" + r7.getAbsolutePath());
    L12:
        throw new FileNotFoundException("patch package not exist：" + r4.getAbsolutePath());
    L14:
        throw new FileNotFoundException("full package not exist：" + r3.getAbsolutePath());
    }

    private static native int patch(String r3, String r4, String r5) throws Exception;
}
