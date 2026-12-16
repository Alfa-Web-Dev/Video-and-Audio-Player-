package kotlin.io.path;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class t {
    public static /* bridge */ /* synthetic */ BasicFileAttributes a(Path r3, Class r4, LinkOption[] r5) {
        return Files.readAttributes(r3, r4, r5);
    }
}
