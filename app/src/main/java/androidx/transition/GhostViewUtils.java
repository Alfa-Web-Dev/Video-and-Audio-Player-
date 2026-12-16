package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class GhostViewUtils {
    private GhostViewUtils() {
    }

    @Nullable
    static GhostView addGhost(@NonNull View r3, @NonNull ViewGroup r4, @Nullable Matrix r5) {
        if (Build.VERSION.SDK_INT != 28) goto L7;
        return GhostViewPlatform.addGhost(r3, r4, r5);
    L7:
        return GhostViewPort.addGhost(r3, r4, r5);
    }

    static void removeGhost(View r3) {
        if (Build.VERSION.SDK_INT != 28) goto L6;
        GhostViewPlatform.removeGhost(r3);
        return;
    L6:
        GhostViewPort.removeGhost(r3);
    }
}
