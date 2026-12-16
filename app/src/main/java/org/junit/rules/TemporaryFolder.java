package org.junit.rules;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import org.junit.Assert;

/* JADX INFO: loaded from: classes7.dex */
public class TemporaryFolder extends ExternalResource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f99420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f99421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f99422c;

    public static class Builder {
    }

    private static File c(File r4) {
        return e(r4);
    L8:
        e = move-exception;
        Throwable r3 = e.getCause();
        if ((r3 instanceof IOException) == true) goto L18;
        if ((r3 instanceof RuntimeException) == true) goto L14;
        IOException r5 = new IOException("Failed to create temporary folder in " + r4);
        r5.initCause(r3);
        throw r5;
    L14:
        throw ((RuntimeException) r3);
    L18:
        throw ((IOException) r3);
    L5:
        e = move-exception;
        throw new RuntimeException("Failed to create temporary folder in " + r4, e);
    L20:
        return d(r4);
    }

    private static File d(File r5) {
        File r3 = null;
        int r4 = 0;
    L4:
        if (r4 >= 10000) goto L11;
        File r6 = File.createTempFile("junit", ".tmp", r5);
        String r7 = r6.toString();
        File r8 = new File(r7.substring(0, r7.length() - 4));
        if (r8.mkdir() == true) goto L7;
        r6.delete();
        r4 = r4 + 1;
        r3 = r8;
        goto L4
    L7:
        r6.delete();
        return r8;
    L11:
        throw new IOException("Unable to create temporary directory in: " + r5.toString() + ". Tried 10000 times. Last attempted to create: " + r3.toString());
    }

    private static File e(File r8) {
        Class<?> r3 = Class.forName("java.nio.file.Files");
        Object r4 = Array.newInstance(Class.forName("java.nio.file.attribute.FileAttribute"), 0);
        Class<?> r5 = Class.forName("java.nio.file.Path");
        if (r8 == null) goto L5;
        Object r9 = r3.getDeclaredMethod("createTempDirectory", new Class[]{r5, String.class, r4.getClass()}).invoke(null, new Object[]{File.class.getDeclaredMethod("toPath", null).invoke(r8, null), "junit", r4});
    L7:
        return (File) r5.getDeclaredMethod("toFile", null).invoke(r9, null);
    L5:
        r9 = r3.getDeclaredMethod("createTempDirectory", new Class[]{String.class, r4.getClass()}).invoke(null, new Object[]{"junit", r4});
        goto L7
    }

    private boolean g(File r6) {
        if (r6.delete() == false) goto L6;
        return true;
    L6:
        File[] r3 = r6.listFiles();
        if (r3 == null) goto L15;
        int r4 = r3.length;
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L15;
        if (g(r3[r5]) == false) goto L12;
        r5 = r5 + 1;
        goto L9
    L12:
        return false;
    L15:
        return r6.delete();
    }

    private boolean h() {
        File r3 = this.f99422c;
        if (r3 != null) goto L7;
        return true;
    L7:
        return g(r3);
    }

    @Override // org.junit.rules.ExternalResource
    protected void after() {
        f();
    }

    public void b() {
        this.f99422c = c(this.f99420a);
    }

    @Override // org.junit.rules.ExternalResource
    protected void before() {
        b();
    }

    public void f() {
        if (h() == false) goto L5;
        return;
    L5:
        if (this.f99421b == false) goto L9;
        Assert.f("Unable to clean up temporary folder " + this.f99422c);
        return;
    }
}
