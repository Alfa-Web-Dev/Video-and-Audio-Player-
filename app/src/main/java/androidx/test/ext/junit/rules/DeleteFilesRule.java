package androidx.test.ext.junit.rules;

import androidx.test.platform.io.PlatformTestStorageRegistry;
import java.io.File;
import java.util.Set;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes2.dex */
public final class DeleteFilesRule implements TestRule {
    public DeleteFilesRule() {
    }

    static /* synthetic */ void access$000(Set r3, File r4) {
        findFilesRecursively(r3, r4);
    }

    static /* synthetic */ void access$100(Set r3, File r4) {
        deleteFilesRecursively(r3, r4);
    }

    private static void deleteFilesRecursively(Set<File> r6, File r7) {
        File[] r8 = r7.listFiles();
        if (r8 == null) goto L35;
        int r3 = r8.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L49;
        File r5 = r8[r4];
        if (r5.isDirectory() == false) goto L26;
        if (PlatformTestStorageRegistry.getInstance().isTestStorageFilePath(r5.getPath()) == true) goto L34;
        deleteFilesRecursively(r6, r5);
        if (r6.contains(r5) == true) goto L34;
        if (r5.exists() == false) goto L34;
        File[] r9 = r5.listFiles();
        if (r9 != null) goto L21;
        if (r5.delete() == true) goto L21;
        System.err.println("DeleteRules failed to delete (not a directory or I/O error): " + r5);
    L21:
        if (r9.length != 0) goto L34;
        if (r5.delete() == true) goto L34;
        System.err.println("DeleteRules failed to delete: " + r5);
    L34:
        r4 = r4 + 1;
        goto L5
    L26:
        if (r6.contains(r5) == true) goto L34;
        if (r5.exists() == false) goto L34;
        if (isConstant(r5) == true) goto L34;
        if (r5.delete() == true) goto L34;
        System.err.println("DeleteRules failed to delete: " + r5);
        goto L34
    L49:
        return;
    }

    private static void findFilesRecursively(Set<File> r4, File r5) {
        File[] r6 = r5.listFiles();
        if (r6 == null) goto L10;
        int r3 = r6.length;
        int r7 = 0;
    L5:
        if (r7 >= r3) goto L14;
        File r8 = r6[r7];
        r4.add(r8);
        if (r8.isDirectory() == false) goto L9;
        findFilesRecursively(r4, r8);
    L9:
        r7 = r7 + 1;
        goto L5
    L14:
        return;
    }

    private static boolean isConstant(File r3) {
        return r3.getName().endsWith(".dex");
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(final Statement r3, Description r4) {
        return new AnonymousClass1(this, r3);
    }
}
