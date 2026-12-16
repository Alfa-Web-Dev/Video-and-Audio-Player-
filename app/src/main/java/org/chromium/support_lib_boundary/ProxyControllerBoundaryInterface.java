package org.chromium.support_lib_boundary;

import java.util.concurrent.Executor;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface ProxyControllerBoundaryInterface {
    void clearProxyOverride(Runnable r3, Executor r4);

    void setProxyOverride(String[][] r3, String[] r4, Runnable r5, Executor r6);

    void setProxyOverride(String[][] r3, String[] r4, Runnable r5, Executor r6, boolean r7);
}
