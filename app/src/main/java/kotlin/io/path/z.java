package kotlin.io.path;

import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class z {
    public static /* bridge */ /* synthetic */ boolean a(Path r3) {
        return Files.isSymbolicLink(r3);
    }
}
