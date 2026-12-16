package androidx.core.view;

import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes.dex */
public final class MenuCompat {

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static void setGroupDividerEnabled(Menu r3, boolean r4) {
            r3.setGroupDividerEnabled(r4);
        }
    }

    private MenuCompat() {
    }

    public static void setGroupDividerEnabled(@NonNull Menu r3, boolean r4) {
        if ((r3 instanceof SupportMenu) == false) goto L7;
        ((SupportMenu) r3).setGroupDividerEnabled(r4);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 28) goto L10;
        Api28Impl.setGroupDividerEnabled(r3, r4);
        return;
    }

    @ReplaceWith(expression = "item.setShowAsAction(actionEnum)")
    @Deprecated
    public static void setShowAsAction(MenuItem r3, int r4) {
        r3.setShowAsAction(r4);
    }
}
