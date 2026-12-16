package androidx.core.app;

import android.app.Dialog;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class DialogCompat {

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static <T> T requireViewById(Dialog r3, int r4) {
            return (T) r3.requireViewById(r4);
        }
    }

    private DialogCompat() {
    }

    @NonNull
    public static View requireViewById(@NonNull Dialog r3, int r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        View r5 = r3.findViewById(r4);
        if (r5 == null) goto L10;
        return r5;
    L10:
        throw new IllegalArgumentException("ID does not reference a View inside this Dialog");
    L5:
        return (View) Api28Impl.requireViewById(r3, r4);
    }
}
