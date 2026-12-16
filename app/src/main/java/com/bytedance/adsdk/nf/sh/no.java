package com.bytedance.adsdk.nf.sh;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private final jdl qam;

    public no(jdl r3) {
        this.qam = r3;
    }

    private File nf(String r5) throws FileNotFoundException {
        File r3 = new File(qam(), qam(r5, lej.qam, false));
        if (r3.exists() == false) goto L5;
        return r3;
    L5:
        File r4 = new File(qam(), qam(r5, lej.nf, false));
        if (r4.exists() == false) goto L8;
        return r4;
    L8:
        return null;
    }

    Pair<lej, InputStream> qam(String r4) {
        File r5 = nf(r4);     // Catch: FileNotFoundException -> L13
        if (r5 != null) goto L6;
        return null;
    L6:
        FileInputStream r3 = new FileInputStream(r5);     // Catch: FileNotFoundException -> L13
        if (r5.getAbsolutePath().endsWith(".zip") == false) goto L10;
        lej r6 = lej.nf;
    L11:
        r5.getAbsolutePath();
        return new Pair(r6, r3);
    L10:
        r6 = lej.qam;
    L13:
        return null;
    }

    File qam(String r4, InputStream r5, lej r6) throws IOException {
        String r7 = qam(r4, r6, true);
        File r8 = new File(qam(), r7);
        FileOutputStream r9 = new FileOutputStream(r8);     // Catch: Throwable -> L15
        byte[] r3 = new byte[1024];     // Catch: Throwable -> L9
    L6:
        int r10 = r5.read(r3);     // Catch: Throwable -> L9
        if (r10 == (-1)) goto L11;
        r9.write(r3, 0, r10);     // Catch: Throwable -> L9
        goto L6
    L11:
        r9.flush();     // Catch: Throwable -> L9
        r9.close();     // Catch: Throwable -> L15
        r5.close();
        return r8;
    L9:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r5.close();
        throw th;
    }

    void qam(String r3, lej r4) {
        String r5 = qam(r3, r4, true);
        File r6 = new File(qam(), r5);
        File r7 = new File(r6.getAbsolutePath().replace(".temp", ""));
        boolean r8 = r6.renameTo(r7);
        r7.toString();
        if (r8 == true) goto L6;
        r6.getAbsolutePath();
        r7.getAbsolutePath();
        return;
    }

    private File qam() {
        File r3 = this.qam.qam();
        if (r3.isFile() == false) goto L6;
        r3.delete();
    L6:
        if (r3.exists() == true) goto L8;
        r3.mkdirs();
    L8:
        return r3;
    }

    private static String qam(String r3, lej r4, boolean r5) {
        StringBuilder r6 = new StringBuilder("lottie_cache_");
        r6.append(r3.replaceAll("\\W+", ""));
        if (r5 == false) goto L5;
        String r7 = r4.qam();
    L6:
        r6.append(r7);
        return r6.toString();
    L5:
        r7 = r4.lej;
        goto L6
    }
}
