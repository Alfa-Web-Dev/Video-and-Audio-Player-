package com.google.android.play.core.splitinstall;

import com.google.android.gms.tasks.Task;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface SplitInstallManager {
    Task a(SplitInstallRequest r3);

    void b(SplitInstallStateUpdatedListener r3);

    void c(SplitInstallStateUpdatedListener r3);

    Set d();
}
