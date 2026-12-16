package marabillas.loremar.lmvideodownloader.download_feature.lists;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DownloadQueues implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f95250a;

    public DownloadQueues() {
        this.f95250a = new ArrayList();
    }

    public static DownloadQueues f(Context r3) {
        File r4 = new File(r3.getFilesDir(), "downloads.dat");
        DownloadQueues r5 = new DownloadQueues();
        if (r4.exists() == true) goto L18;
        return r5;
    L18:
        FileInputStream r6 = new FileInputStream(r4);     // Catch: IOException -> L11 Throwable -> L13
        ObjectInputStream r7 = new ObjectInputStream(r6);     // Catch: IOException -> L11 Throwable -> L13
        DownloadQueues r8 = (DownloadQueues) r7.readObject();     // Catch: IOException -> L11 Throwable -> L13
        r7.close();     // Catch: IOException -> L7 ClassNotFoundException -> L9
        r6.close();     // Catch: IOException -> L7 ClassNotFoundException -> L9
        return r8;
    L7:
        Throwable e3 = e;
    L15:
        e3.printStackTrace();
        return r8;
    L9:
        e3 = e;
    L13:
        e = move-exception;
        r8 = r5;
        e3 = e;
        goto L15
    }

    public List d() {
        return this.f95250a;
    }
}
