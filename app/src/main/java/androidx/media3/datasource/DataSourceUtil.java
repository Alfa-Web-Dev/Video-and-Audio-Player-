package androidx.media3.datasource;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DataSourceUtil {
    private DataSourceUtil() {
    }

    public static void closeQuietly(@Nullable DataSource r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static byte[] readExactly(DataSource r4, int r5) throws IOException {
        byte[] r3 = new byte[r5];
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        int r7 = r4.read(r3, r6, r5 - r6);
        if (r7 == (-1)) goto L8;
        r6 = r6 + r7;
        goto L3
    L8:
        throw new IllegalStateException("Not enough data could be read: " + r6 + " < " + r5);
    L9:
        return r3;
    }

    public static byte[] readToEnd(DataSource r4) throws IOException {
        byte[] r3 = new byte[1024];
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 == (-1)) goto L12;
        if (r6 != r3.length) goto L8;
        r3 = Arrays.copyOf(r3, r3.length * 2);
    L8:
        r5 = r4.read(r3, r6, r3.length - r6);
        if (r5 == (-1)) goto L4;
        r6 = r6 + r5;
        goto L4
    L12:
        return Arrays.copyOf(r3, r6);
    }
}
