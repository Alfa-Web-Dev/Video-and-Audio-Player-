package com.malmstein.fenster.model;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Vector;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class FileUtils {
    public FileUtils() {
    }

    public Collection<File> listFiles(File r11, FilenameFilter[] r12, int r13) {
        Vector r3 = new Vector();
        File[] r4 = r11.listFiles();
        if (r4 == null) goto L19;
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L19;
        File r7 = r4[r6];
        int r8 = r12.length;
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L13;
        if (r12[r9].accept(r11, r7.getName()) == false) goto L11;
        r3.add(r7);
        Log.v("ImageViewFlipper", "Added: " + r7.getName());
    L11:
        r9 = r9 + 1;
        goto L7
    L13:
        if (r13 <= (-1)) goto L17;
        if (r13 <= 0) goto L18;
        if (r7.isDirectory() == true) goto L17;
    L18:
        r6 = r6 + 1;
    L17:
        r3.addAll(listFiles(r7, r12, r13 - 1));
    L19:
        return r3;
    }

    public File[] listFilesAsArray(File r3, FilenameFilter[] r4, int r5) {
        Collection<File> r6 = listFiles(r3, r4, r5);
        return (File[]) r6.toArray(new File[r6.size()]);
    }

    public List<String> loadArray(String r3) {
        ObjectInputStream r4 = new ObjectInputStream(new GZIPInputStream(new FileInputStream(r3)));     // Catch: Exception -> L4
        List<String> r5 = (List) r4.readObject();     // Catch: Exception -> L4
        r4.close();     // Catch: Exception -> L4
        return r5;
    L4:
        e = move-exception;
        e.getStackTrace();
        return null;
    }

    public void saveArray(String r3, List<String> r4) {
        ObjectOutputStream r5 = new ObjectOutputStream(new GZIPOutputStream(new FileOutputStream(r3)));     // Catch: IOException -> L4
        r5.writeObject(r4);     // Catch: IOException -> L4
        r5.flush();     // Catch: IOException -> L4
        r5.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        e.getStackTrace();
    }
}
