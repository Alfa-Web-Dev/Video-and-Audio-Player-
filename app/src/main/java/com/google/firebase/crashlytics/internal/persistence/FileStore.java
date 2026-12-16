package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import c0.e;
import com.facebook.internal.AnalyticsEvents;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FileStore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f42719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f42720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f42721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f42722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f42723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f42724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f42725g;

    public FileStore(Context r4) {
        String r3 = ProcessDetailsProvider.f41994a.e(r4).d();
        this.f42719a = r3;
        File r5 = r4.getFilesDir();
        this.f42720b = r5;
        if (x() == false) goto L5;
        String r6 = ".crashlytics.v3" + File.separator + w(r3);
    L6:
        File r7 = s(new File(r5, r6));
        this.f42721c = r7;
        this.f42722d = s(new File(r7, "open-sessions"));
        this.f42723e = s(new File(r7, "reports"));
        this.f42724f = s(new File(r7, "priority-reports"));
        this.f42725g = s(new File(r7, "native-reports"));
        return;
    L5:
        r6 = ".com.google.firebase.crashlytics.files.v1";
        goto L6
    }

    public static /* synthetic */ boolean a(String r3, File r4, String r5) {
        return r5.startsWith(r3);
    }

    private void b(String r4) {
        File r3 = new File(this.f42720b, r4);
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (u(r3) == false) goto L9;
        Logger.f().b("Deleted previous Crashlytics file system: " + r3.getPath());
        return;
    }

    private void c(final String r4) {
        if (this.f42720b.exists() == false) goto L9;
        String[] r5 = this.f42720b.list(new e(r4));
        if (r5 == null) goto L11;
        int r3 = r5.length;
        int r6 = 0;
    L7:
        if (r6 >= r3) goto L12;
        b(r5[r6]);
        r6 = r6 + 1;
        goto L7
    L12:
        return;
    L11:
        return;
    }

    private File p(String r3) {
        return t(new File(this.f42722d, r3));
    }

    private static synchronized File s(File r4) {
        monitor-enter(FileStore.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r4.exists() == false) goto L14;
        if (r4.isDirectory() == false) goto L10;
        monitor-exit(FileStore.class);
        return r4;
    L10:
        Logger.f().b("Unexpected non-directory file: " + r4 + "; deleting file and creating new directory.");     // Catch: Throwable -> L11
        r4.delete();     // Catch: Throwable -> L11
    L14:
        if (r4.mkdirs() == true) goto L16;
        Logger.f().d("Could not create Crashlytics-specific directory: " + r4);     // Catch: Throwable -> L11
    L16:
        monitor-exit(FileStore.class);
        return r4;
    }

    private static File t(File r3) {
        r3.mkdirs();
        return r3;
    }

    static boolean u(File r4) {
        File[] r3 = r4.listFiles();
        if (r3 == null) goto L8;
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L8;
        u(r3[r6]);
        r6 = r6 + 1;
    L8:
        return r4.delete();
    }

    private static List v(Object[] r3) {
        if (r3 != null) goto L6;
        return Collections.EMPTY_LIST;
    L6:
        return Arrays.asList(r3);
    }

    static String w(String r3) {
        if (r3.length() <= 40) goto L7;
        return CommonUtils.A(r3);
    L7:
        return r3.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    private boolean x() {
        return !this.f42719a.isEmpty();
    }

    public void d() {
        b(".com.google.firebase.crashlytics");
        b(".com.google.firebase.crashlytics-ndk");
        if (x() == false) goto L6;
        b(".com.google.firebase.crashlytics.files.v1");
        c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        return;
    }

    public boolean e(String r3) {
        return u(new File(this.f42722d, r3));
    }

    public List f() {
        return v(this.f42722d.list());
    }

    public File g(String r3) {
        return new File(this.f42721c, r3);
    }

    public List h(FilenameFilter r3) {
        return v(this.f42721c.listFiles(r3));
    }

    public File i(String r3) {
        return new File(this.f42725g, r3);
    }

    public List j() {
        return v(this.f42725g.listFiles());
    }

    public File k(String r3) {
        return t(new File(p(r3), AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE));
    }

    public File l(String r3) {
        return new File(this.f42724f, r3);
    }

    public List m() {
        return v(this.f42724f.listFiles());
    }

    public File n(String r3) {
        return new File(this.f42723e, r3);
    }

    public List o() {
        return v(this.f42723e.listFiles());
    }

    public File q(String r3, String r4) {
        return new File(p(r3), r4);
    }

    public List r(String r3, FilenameFilter r4) {
        return v(p(r3).listFiles(r4));
    }
}
