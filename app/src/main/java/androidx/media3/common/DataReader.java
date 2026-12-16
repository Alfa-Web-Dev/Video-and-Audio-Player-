package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface DataReader {
    int read(byte[] r3, int r4, int r5) throws IOException;
}
