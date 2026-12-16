package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class TooltipCompat {

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        @DoNotInline
        static void setTooltipText(View r3, CharSequence r4) {
            r3.setTooltipText(r4);
        }
    }

    private TooltipCompat() {
    }

    public static void setTooltipText(@NonNull View r3, @Nullable CharSequence r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setTooltipText(r3, r4);
        return;
    L6:
        TooltipCompatHandler.setTooltipText(r3, r4);
    }
}
