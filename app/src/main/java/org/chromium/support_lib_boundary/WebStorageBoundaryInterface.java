package org.chromium.support_lib_boundary;

import java.util.concurrent.Executor;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebStorageBoundaryInterface {
    void deleteBrowsingData(Executor r3, Runnable r4);

    String deleteBrowsingDataForSite(String r3, Executor r4, Runnable r5);
}
