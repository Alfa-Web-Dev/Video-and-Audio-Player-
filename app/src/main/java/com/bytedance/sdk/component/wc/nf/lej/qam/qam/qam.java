package com.bytedance.sdk.component.wc.nf.lej.qam.qam;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.nih;
import com.bytedance.sdk.component.utils.no;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private File nf;
    private int qam;

    private qam(int r3, File r4) {
        this.qam = r3;
        this.nf = r4;
    }

    private void lej(File r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        no.nf(r5);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "Tv4plBe5T86MT/tcnwWNJ1/nK5wGuA==", 205);
    }

    private List<File> nf(File r6) {
        List<File> r7 = qam(r6);
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r7.isEmpty() == true) goto L16;
        final HashMap r3 = new HashMap();
        Iterator<File> r4 = r7.iterator();
    L9:
        if (r4.hasNext() == false) goto L11;
        File r5 = r4.next();
        r3.put(r5, Long.valueOf(r5.lastModified()));
        goto L9
    L11:
        Collections.sort(r7, new AnonymousClass1(this, r3));
        return r7;
    L16:
        return null;
    }

    public static qam qam(int r3, File r4) {
        qam r5 = new qam(r3, r4);     // Catch: Throwable -> L6
        if (r4 == null) goto L5;
        r4.mkdirs();     // Catch: Throwable -> L6
    L5:
        return r5;
    L6:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "VP4omw==", 39);
        return null;
    }

    private static void sh(File r3) throws IOException {
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (r3.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private File lej(String r4) {
        return new File(this.nf, r4 + ".temp");
    }

    public synchronized InputStream qam(String r7) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (this.qam > 0) goto L8;
        monitor-exit(this);
        return null;
    L8:
        File r8 = nf(r7);     // Catch: Throwable -> L25
        if (r8.exists() == true) goto L35;
        monitor-exit(this);
        return null;
    L35:
        FileInputStream r3 = new FileInputStream(r8);     // Catch: Throwable -> L16 FileNotFoundException -> L20
        lej(r8);     // Catch: Throwable -> L16 FileNotFoundException -> L18
        monitor-exit(this);
        return r3;
    L18:
        e = e;
    L27:
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "XOs5", 58);     // Catch: Throwable -> L25
        nih.qam(r3);     // Catch: Throwable -> L25
        monitor-exit(this);
        return null;
    L20:
        e = e;
        r3 = null;
    L16:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "XOs5", 61);     // Catch: Throwable -> L25
        return null;
    }

    private File nf(String r3) {
        return new File(this.nf, r3);
    }

    public synchronized boolean qam(String r8, byte[] r9) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.qam <= 0) goto L59;
        if (r8 == null) goto L59;
        if (r9 == null) goto L59;
        File r3 = lej(r8);     // Catch: Throwable -> L25
        FileOutputStream r4 = null;
        FileOutputStream r5 = new FileOutputStream(r3);     // Catch: Throwable -> L29 FileNotFoundException -> L31
        r5.write(r9);     // Catch: Throwable -> L15 FileNotFoundException -> L17
        if (r3.exists() == false) goto L19;
        qam(r3, nf(r8), true);     // Catch: Throwable -> L15 FileNotFoundException -> L17
    L19:
        nih.qam(r5);     // Catch: Throwable -> L25
        List<File> r10 = qam(this.nf);     // Catch: Throwable -> L25
        if (r10 == null) goto L27;
        int r11 = r10.size();     // Catch: Throwable -> L25
        int r12 = this.qam;     // Catch: Throwable -> L25
        if (r11 <= r12) goto L27;
        qam((int) (((double) r12) * 0.7d));     // Catch: Throwable -> L25
    L27:
        monitor-exit(this);
        return true;
    L17:
        e = e;
        r4 = r5;
    L43:
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "WO8unQY=", 108);     // Catch: Throwable -> L41
        File r13 = this.nf;     // Catch: Throwable -> L41
        if (r13 == null) goto L46;
        r13.mkdirs();     // Catch: Throwable -> L41
    L46:
        nih.qam(r4);     // Catch: Throwable -> L25
        List<File> r14 = qam(this.nf);     // Catch: Throwable -> L25
        if (r14 == null) goto L51;
        int r15 = r14.size();     // Catch: Throwable -> L25
        int r16 = this.qam;     // Catch: Throwable -> L25
        if (r15 <= r16) goto L51;
        qam((int) (((double) r16) * 0.7d));     // Catch: Throwable -> L25
    L51:
        monitor-exit(this);
        return false;
    L15:
        th = th;
        r4 = r5;
    L33:
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "WO8unQY=", Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);     // Catch: Throwable -> L41
        nih.qam(r4);     // Catch: Throwable -> L25
        List<File> r17 = qam(this.nf);     // Catch: Throwable -> L25
        if (r17 == null) goto L39;
        int r18 = r17.size();     // Catch: Throwable -> L25
        int r19 = this.qam;     // Catch: Throwable -> L25
        if (r18 <= r19) goto L39;
        qam((int) (((double) r19) * 0.7d));     // Catch: Throwable -> L25
    L39:
        monitor-exit(this);
        return false;
    L41:
        th = move-exception;
        nih.qam(null);     // Catch: Throwable -> L25
        List<File> r20 = qam(this.nf);     // Catch: Throwable -> L25
        if (r20 == null) goto L58;
        int r21 = r20.size();     // Catch: Throwable -> L25
        int r6 = this.qam;     // Catch: Throwable -> L25
        if (r21 <= r6) goto L58;
        qam((int) (((double) r6) * 0.7d));     // Catch: Throwable -> L25
    L58:
        throw th;     // Catch: Throwable -> L25
    L31:
        e = e;
    L29:
        th = th;
    L59:
        monitor-exit(this);
        return false;
    }

    private List<File> qam(File r6) {
        if (r6 != null) goto L33;
    L32:
        return null;
    L33:
    L27:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "XOs5pwa9ZeuJWcN7hR2lOw==", 141);
        goto L32
    L5:
        if (r6.exists() == false) goto L32;
        if (r6.isDirectory() == false) goto L32;
        File[] r7 = r6.listFiles();     // Catch: Throwable -> L27
        if (r7 != null) goto L12;
    L30:
        return null;
    L12:
        if (r7.length == 0) goto L30;
        List r8 = Arrays.asList(r7);     // Catch: Throwable -> L27
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L27
        Iterator r9 = r8.iterator();     // Catch: Throwable -> L27
    L16:
        if (r9.hasNext() == false) goto L29;
        File r4 = (File) r9.next();     // Catch: Throwable -> L27
        if (r4 == null) goto L16;
        if (r4.isFile() == false) goto L16;
        if (TextUtils.isEmpty(r4.getName()) == true) goto L16;
        if (r4.getName().endsWith(".temp") == true) goto L16;
        r3.add(r4);     // Catch: Throwable -> L27
        goto L16
    L29:
        return r3;
    }

    public synchronized void qam(int r5) {
        monitor-enter(this);
    L19:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "T/wkmDezWs6aTw==", 162);     // Catch: Throwable -> L27
        return;
    L27:
        th = move-exception;
        throw th;
    L4:
        if (r5 <= this.qam) goto L7;
        monitor-exit(this);
        return;
    L7:
        List<File> r3 = nf(this.nf);     // Catch: Throwable -> L19
        if (r3 != null) goto L10;
    L22:
        monitor-exit(this);
        return;
    L10:
        if (r3.size() <= r5) goto L22;
    L12:
        if (r5 >= r3.size()) goto L22;
        File r4 = r3.get(r5);     // Catch: Throwable -> L19
        if (r4 == null) goto L21;
        if (r4.exists() == false) goto L21;
        r4.delete();     // Catch: Throwable -> L19
    L21:
        r5 = r5 + 1;
        goto L12
    }

    private void qam(File r3, File r4, boolean r5) throws IOException {
        if (r5 == false) goto L5;
        sh(r4);
    L5:
        if (r3.renameTo(r4) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }
}
