package okio;

import java.nio.file.CopyOption;
import java.nio.file.Files;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ java.nio.file.Path a(java.nio.file.Path r3, java.nio.file.Path r4, CopyOption[] r5) {
        return Files.move(r3, r4, r5);
    }
}
