package i0;

import android.os.storage.StorageManager;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g2 {
    public static /* bridge */ /* synthetic */ UUID a(StorageManager r3, File r4) {
        return r3.getUuidForPath(r4);
    }
}
