package androidx.core.view;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface WindowInsetsAnimationControlListenerCompat {
    void onCancelled(@Nullable WindowInsetsAnimationControllerCompat r3);

    void onFinished(@NonNull WindowInsetsAnimationControllerCompat r3);

    void onReady(@NonNull WindowInsetsAnimationControllerCompat r3, int r4);
}
