package marabillas.loremar.lmvideodownloader;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DownloadLinks implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DownloadLinks f93672b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f93673a;

    private DownloadLinks() {
        this.f93673a = new ArrayList();
    }

    public static DownloadLinks g(Context r3) {
        if (f93672b != null) goto L12;
        if (r3 == null) goto L12;
        File r4 = new File(r3.getFilesDir(), "downloadlinks.dat");
        if (r4.exists() == false) goto L12;
        FileInputStream r5 = new FileInputStream(r4);     // Catch: Throwable -> L9
        ObjectInputStream r6 = new ObjectInputStream(r5);     // Catch: Throwable -> L9
        f93672b = (DownloadLinks) r6.readObject();     // Catch: Throwable -> L9
        r6.close();     // Catch: Throwable -> L9
        r5.close();     // Catch: Throwable -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
    L12:
        if (f93672b != null) goto L15;
        f93672b = new DownloadLinks();
    L15:
        return f93672b;
    }

    public List d() {
        return this.f93673a;
    }

    public void f(String r3) {
        this.f93673a.add(r3);
    }

    public void h(Context r3) {
        FileOutputStream r4 = new FileOutputStream(new File(r3.getFilesDir(), "downloadlinks.dat"));     // Catch: IOException -> L4
        ObjectOutputStream r5 = new ObjectOutputStream(r4);     // Catch: IOException -> L4
        r5.writeObject(this);     // Catch: IOException -> L4
        r5.close();     // Catch: IOException -> L4
        r4.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
