package com.mbridge.msdk.foundation.download.resource;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.core.ExecutorManager;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.download.resource.stream.FileDownloadRandomAccessDownloadFile;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.UnzipUtility;
import com.mbridge.msdk.foundation.same.d;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URL;
import java.security.MessageDigest;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public class MBResourceManager {
    private static volatile MBResourceManager MBResourceManager;

    private MBResourceManager() {
    }

    static /* synthetic */ MBResourceManager access$000() {
        return MBResourceManager;
    }

    public static MBResourceManager getInstance() {
        if (MBResourceManager != null) goto L16;
        monitor-enter(MBResourceManager.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (MBResourceManager != null) goto L11;
        MBResourceManager = new MBResourceManager();     // Catch: Throwable -> L9
    L11:
        monitor-exit(MBResourceManager.class);     // Catch: Throwable -> L9
    L16:
        return MBResourceManager;
    }

    public void deleteFile(File r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.exists() == true) goto L7;
        return;
    L7:
        if (r6.isFile() == false) goto L10;
        r6.delete();
        return;
    L10:
        File[] r3 = r6.listFiles();
        if (r3 == null) goto L15;
        int r4 = r3.length;
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L15;
        deleteFile(new File(r3[r5].getAbsolutePath()));
        r5 = r5 + 1;
    L15:
        r6.delete();
    }

    public void executeResourceStrategy(final ResourceConfig r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getResourceStrategyQueue() != null) goto L6;
        return;
    L6:
        if (r5.getResourceStrategyQueue().isEmpty() == true) goto L16;
        final Queue<ResourceStrategy> r3 = r5.getResourceStrategyQueue();
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.isEmpty() == true) goto L18;
        GlobalComponent.getInstance().getLogger().log("ResourceStrategy", "配置的资源管理策略数量： " + r3.size());
        ExecutorManager.getInstance().getExecutorSupplier().getLruCacheThreadTasks().execute(new AnonymousClass1(this, r3, r5));
        return;
    L18:
        return;
    }

    public DownloadFileOutputStream getDownloadFileOutputStream(File r3) throws IOException {
        if (r3 == null) goto L9;
        if (r3.getParentFile().exists() == true) goto L6;
        r3.getParentFile().mkdirs();
    L6:
        r3.createNewFile();
        return new FileDownloadRandomAccessDownloadFile(r3);
    L9:
        throw new IOException("file is null");
    }

    public String getDownloadId(String r4) {
        URL r3 = new URL(r4);     // Catch: Exception -> L4
        String r5 = r3.getProtocol() + "://" + r3.getHost() + r3.getPath();     // Catch: Exception -> L4
        MessageDigest r6 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L4
        r6.update(r5.getBytes("UTF-8"));     // Catch: Exception -> L4
        return new BigInteger(1, r6.digest()).toString(16);
    L7:
        return r4;
    }

    public long getFileSize(File r3, String r4, String r5) {
        if (Objects.exists(r3, r4, r5) == true) goto L8;
    L6:
        return 0;
    L8:
        return r3.length();
    }

    public String getUnZipResourcePath(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r4;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L31;
        List<String> r3 = Uri.parse(r5).getQueryParameters(ResourceManager.KEY_INDEX_HTML);
        if (r3 != null) goto L10;
        return r4;
    L10:
        if (r3.isEmpty() == true) goto L28;
        String r6 = r3.get(0);
        if (TextUtils.isEmpty(r6) == true) goto L29;
        String r7 = r4 + "/" + r6 + "/" + r6 + ".html";
        if (o0.e(r7) == false) goto L30;
        g r8 = h.b().d(c.n().b());
        if (r8 != null) goto L18;
    L20:
        String r9 = r5.substring(r5.indexOf("?") + 1);
        if (TextUtils.isEmpty(r9) == true) goto L23;
        String r10 = "?" + r9;
    L25:
        return "file://" + r7 + r10;
    L23:
        r10 = "";
        goto L25
    L18:
        if (TextUtils.isEmpty(r8.U()) == true) goto L20;
        d.a(r5, new File(r7));
        goto L20
    L30:
        return r4;
    L29:
        return r4;
    L28:
        return r4;
    L31:
        return r4;
    }

    public void unZip(String r3, String r4) throws IOException {
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (TextUtils.isEmpty(r4) == true) goto L13;
    L10:
        o0.b(r3, r4);     // Catch: Exception -> L14
        return;
    L7:
        if (new UnzipUtility().unzip(r3, r4) == 0) goto L18;
        o0.b(r3, r4);     // Catch: Exception -> L10
        return;
    L18:
        return;
    L20:
        return;
    L13:
        throw new IOException("zipFilePath or destDirectory is null");
    }

    public void deleteFile(String r3) {
        deleteFile(new File(r3));
    }
}
