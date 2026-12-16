package okio;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ InputStream a(java.nio.file.Path r3, OpenOption[] r4) {
        return Files.newInputStream(r3, r4);
    }
}
