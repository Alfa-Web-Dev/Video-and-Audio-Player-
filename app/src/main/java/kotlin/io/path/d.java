package kotlin.io.path;

import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ Path a(Path r3, Set r4, int r5, FileVisitor r6) {
        return Files.walkFileTree(r3, r4, r5, r6);
    }
}
