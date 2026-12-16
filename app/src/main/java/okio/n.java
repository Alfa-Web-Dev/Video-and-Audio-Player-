package okio;

import java.nio.file.Files;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class n {
    public static /* bridge */ /* synthetic */ java.nio.file.Path a(java.nio.file.Path r3) {
        return Files.readSymbolicLink(r3);
    }
}
