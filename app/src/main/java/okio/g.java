package okio;

import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ java.nio.file.Path a(java.nio.file.Path r3, FileAttribute[] r4) {
        return Files.createDirectory(r3, r4);
    }
}
