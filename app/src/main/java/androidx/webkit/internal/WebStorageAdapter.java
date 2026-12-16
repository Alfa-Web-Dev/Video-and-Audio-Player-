package androidx.webkit.internal;

import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebStorageBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class WebStorageAdapter implements WebStorageBoundaryInterface {
    final WebStorageBoundaryInterface mImpl;

    public WebStorageAdapter(WebStorageBoundaryInterface r3) {
        this.mImpl = r3;
    }

    @Override // org.chromium.support_lib_boundary.WebStorageBoundaryInterface
    public void deleteBrowsingData(Executor r3, Runnable r4) {
        this.mImpl.deleteBrowsingData(r3, r4);
    }

    @Override // org.chromium.support_lib_boundary.WebStorageBoundaryInterface
    public String deleteBrowsingDataForSite(String r3, Executor r4, Runnable r5) {
        return this.mImpl.deleteBrowsingDataForSite(r3, r4, r5);
    }
}
