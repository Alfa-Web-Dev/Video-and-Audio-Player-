package org.chromium.support_lib_boundary;

import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface ServiceWorkerWebSettingsBoundaryInterface {
    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkLoads();

    int getCacheMode();

    boolean getIncludeCookiesOnIntercept();

    void setAllowContentAccess(boolean r3);

    void setAllowFileAccess(boolean r3);

    void setBlockNetworkLoads(boolean r3);

    void setCacheMode(int r3);

    void setIncludeCookiesOnIntercept(boolean r3);
}
