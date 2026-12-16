package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f34659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f34660c;

    public zze(Context r3) {
        this.f34659b = r3;
        this.f34658a = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;
    }

    public static void l(File r3) {
        if (r3.isDirectory() == false) goto L11;
        File[] r4 = r3.listFiles();
        if (r4 == null) goto L11;
        int r5 = 0;
    L8:
        if (r5 >= r4.length) goto L11;
        l(r4[r5]);
        r5 = r5 + 1;
    L11:
        if (r3.exists() == true) goto L13;
        return;
    L13:
        if (r3.delete() == false) goto L16;
        return;
    L16:
        throw new IOException(String.format("Failed to delete '%s'", new Object[]{r3.getAbsolutePath()}));
    }

    public static void m(File r3) {
        r3.setWritable(false, true);
        r3.setWritable(false, false);
    }

    public static boolean p(File r3) {
        if (r3.canWrite() == true) goto L6;
        return true;
    L6:
        return false;
    }

    private static File q(File r3, String r4) {
        File r5 = new File(r3, r4);
        if (r5.getCanonicalPath().startsWith(r3.getCanonicalPath()) == false) goto L6;
        return r5;
    L6:
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    private final File r() {
        File r3 = new File(w(), "native-libraries");
        u(r3);
        return r3;
    }

    private final File s(String r3) {
        File r4 = q(r(), r3);
        u(r4);
        return r4;
    }

    private final File t() {
        File r3 = new File(w(), "verified-splits");
        u(r3);
        return r3;
    }

    private static File u(File r3) {
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
        if (r3.isDirectory() == false) goto L13;
    L11:
        return r3;
    L13:
        throw new IOException("Unable to create directory: ".concat(String.valueOf(r3.getAbsolutePath())));
    L5:
        if (r3.isDirectory() == true) goto L11;
        throw new IllegalArgumentException("File input must be directory when it exists.");
    }

    private final File v() {
        if (this.f34660c != null) goto L9;
        Context r3 = this.f34659b;
        if (r3 == null) goto L8;
        this.f34660c = r3.getFilesDir();
        goto L9
    L8:
        throw new IllegalStateException("context must be non-null to populate null filesDir");
    L9:
        File r4 = new File(this.f34660c, "splitcompat");
        u(r4);
        return r4;
    }

    private final File w() {
        File r3 = new File(v(), Long.toString(this.f34658a));
        u(r3);
        return r3;
    }

    private static String x(String r3) {
        return String.valueOf(r3).concat(".apk");
    }

    public final File a(String r4) {
        File r3 = new File(w(), "dex");
        u(r3);
        File r5 = q(r3, r4);
        u(r5);
        return r5;
    }

    public final File b() {
        File r3 = new File(w(), "unverified-splits");
        u(r3);
        return r3;
    }

    public final File c(String r3, String r4) {
        return q(s(r3), r4);
    }

    public final File d() {
        return new File(w(), "lock.tmp");
    }

    public final File e(String r3) {
        return q(b(), x(r3));
    }

    public final File f(File r3) {
        return q(t(), r3.getName());
    }

    public final File g(String r3) {
        return q(t(), x(r3));
    }

    final List h() {
        ArrayList r3 = new ArrayList();
        File[] r4 = r().listFiles();
        if (r4 == null) goto L11;
        int r5 = 0;
    L6:
        if (r5 >= r4.length) goto L11;
        File r6 = r4[r5];
        if (r6.isDirectory() == false) goto L10;
        r3.add(r6.getName());
    L10:
        r5 = r5 + 1;
    L11:
        return r3;
    }

    final Set i(String r5) {
        HashSet r3 = new HashSet();
        File[] r6 = s(r5).listFiles();
        if (r6 == null) goto L11;
        int r4 = 0;
    L6:
        if (r4 >= r6.length) goto L11;
        File r7 = r6[r4];
        if (r7.isFile() == false) goto L10;
        r3.add(r7);
    L10:
        r4 = r4 + 1;
    L11:
        return r3;
    }

    final Set j() {
        File r3 = t();
        HashSet r4 = new HashSet();
        File[] r5 = r3.listFiles();
        if (r5 == null) goto L15;
        int r6 = 0;
    L6:
        if (r6 >= r5.length) goto L15;
        File r7 = r5[r6];
        if (r7.isFile() == false) goto L14;
        if (r7.getName().endsWith(".apk") == false) goto L14;
        if (p(r7) == false) goto L14;
        String r8 = r7.getName();
        r4.add(new zzb(r7, r8.substring(0, r8.length() - 4)));
    L14:
        r6 = r6 + 1;
    L15:
        return r4;
    }

    public final void k() {
        File r3 = v();
        String[] r4 = r3.list();
        if (r4 == null) goto L11;
        int r5 = 0;
    L6:
        if (r5 >= r4.length) goto L15;
        String r6 = r4[r5];
        if (r6.equals(Long.toString(this.f34658a)) == true) goto L10;
        File r7 = new File(r3, r6);
        Log.d("SplitCompat", "FileStorage: removing directory for different version code (directory = " + r7.toString() + ", current version code = " + this.f34658a + ")");
        l(r7);
    L10:
        r5 = r5 + 1;
        goto L6
    L15:
        return;
    }

    final void n(String r3) {
        l(s(r3));
    }

    final void o(File r3) {
        if (r3.getParentFile().getParentFile().equals(r()) == false) goto L7;
        l(r3);
        return;
    L7:
        throw new IllegalStateException("File to remove is not a native library");
    }
}
