package kotlin.io.path;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d0 {
    public static /* bridge */ /* synthetic */ DirectoryStream a(Path r3, String r4) {
        return Files.newDirectoryStream(r3, r4);
    }
}
