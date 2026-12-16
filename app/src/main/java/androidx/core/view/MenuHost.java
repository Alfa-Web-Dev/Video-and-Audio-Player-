package androidx.core.view;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public interface MenuHost {
    void addMenuProvider(@NonNull MenuProvider r3);

    void addMenuProvider(@NonNull MenuProvider r3, @NonNull LifecycleOwner r4);

    @SuppressLint({"LambdaLast"})
    void addMenuProvider(@NonNull MenuProvider r3, @NonNull LifecycleOwner r4, @NonNull Lifecycle.State r5);

    void invalidateMenu();

    void removeMenuProvider(@NonNull MenuProvider r3);
}
