package kotlin.io.path;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class o {
    public static /* bridge */ /* synthetic */ boolean a(Path r3, LinkOption[] r4) {
        return Files.isDirectory(r3, r4);
    }
}
