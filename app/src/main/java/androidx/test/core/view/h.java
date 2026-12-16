package androidx.test.core.view;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ void a(ViewTreeObserver r3, Runnable r4) {
        r3.registerFrameCommitCallback(r4);
    }
}
