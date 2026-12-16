package androidx.core.content.pm;

import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c1 {
    public static /* bridge */ /* synthetic */ Intent a(ShortcutManager r3, ShortcutInfo r4) {
        return r3.createShortcutResultIntent(r4);
    }
}
