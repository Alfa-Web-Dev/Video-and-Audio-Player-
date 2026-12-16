package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.qam.qam.nf.qam.qam.qam;
import com.bykv.vk.openvk.qam.qam.qam.qam.nf;
import com.bytedance.sdk.component.utils.no;
import com.bytedance.sdk.openadsdk.core.xp;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class CacheDirFactory {
    public static volatile nf MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String qam;

    static {
    }

    public CacheDirFactory() {
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String r3) {
        return getRootDir() + File.separator + r3;
    }

    public static nf getICacheDir() {
        return qam();
    }

    public static String getImageCacheDir(String r3) {
        if (qam != null) goto L6;
        qam = getDiskCacheDirPath(r3);
    L6:
        return qam;
    }

    public static String getRootDir() {
        if (TextUtils.isEmpty(ROOT_DIR) == false) goto L5;
        File r3 = no.qam(xp.qam(), "tt_ad");
        if (r3.isFile() == false) goto L10;
        r3.delete();
    L10:
        if (r3.exists() == true) goto L12;
        r3.mkdirs();
    L12:
        String r4 = r3.getAbsolutePath();
        ROOT_DIR = r4;
        return r4;
    L5:
        return ROOT_DIR;
    }

    private static nf qam() {
        if (MEDIA_CACHE_DIR != null) goto L16;
        monitor-enter(CacheDirFactory.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (MEDIA_CACHE_DIR != null) goto L11;
        qam r3 = new qam();     // Catch: Throwable -> L9
        MEDIA_CACHE_DIR = r3;     // Catch: Throwable -> L9
        r3.qam(getRootDir());     // Catch: Throwable -> L9
        MEDIA_CACHE_DIR.sh();     // Catch: Throwable -> L9
    L11:
        monitor-exit(CacheDirFactory.class);     // Catch: Throwable -> L9
    L16:
        return MEDIA_CACHE_DIR;
    }
}
