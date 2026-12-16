package ads_mobile_sdk;

import android.content.pm.PackageManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hg4 {
    public static /* bridge */ /* synthetic */ void a(PackageManager r3, String r4, boolean r5, int r6, List r7, PackageManager.OnChecksumsReadyListener r8) {
        r3.requestChecksums(r4, r5, r6, r7, r8);
    }
}
