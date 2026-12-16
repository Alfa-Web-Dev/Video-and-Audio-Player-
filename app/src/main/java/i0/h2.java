package i0;

import android.os.storage.StorageManager;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h2 {
    public static /* bridge */ /* synthetic */ long a(StorageManager r3, UUID r4) {
        return r3.getCacheQuotaBytes(r4);
    }
}
