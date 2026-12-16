package androidx.core.content.pm;

import android.content.IntentSender;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a1 {
    public static /* bridge */ /* synthetic */ boolean a(ShortcutManager r3, ShortcutInfo r4, IntentSender r5) {
        return r3.requestPinShortcut(r4, r5);
    }
}
