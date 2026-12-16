package androidx.core.view;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface ViewPropertyAnimatorListener {
    void onAnimationCancel(@NonNull View r3);

    void onAnimationEnd(@NonNull View r3);

    void onAnimationStart(@NonNull View r3);
}
