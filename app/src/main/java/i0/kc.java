package i0;

import android.app.usage.StorageStatsManager;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class kc {
    public static /* bridge */ /* synthetic */ long a(StorageStatsManager r3, UUID r4) {
        return r3.getFreeBytes(r4);
    }
}
