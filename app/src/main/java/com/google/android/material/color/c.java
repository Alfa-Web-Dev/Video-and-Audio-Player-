package com.google.android.material.color;

import android.app.UiModeManager;
import android.app.UiModeManager$ContrastChangeListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ void a(UiModeManager r3, Executor r4, UiModeManager$ContrastChangeListener r5) {
        r3.addContrastChangeListener(r4, r5);
    }
}
