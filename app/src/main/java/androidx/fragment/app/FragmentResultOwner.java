package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public interface FragmentResultOwner {
    void clearFragmentResult(@NonNull String r3);

    void clearFragmentResultListener(@NonNull String r3);

    void setFragmentResult(@NonNull String r3, @NonNull Bundle r4);

    void setFragmentResultListener(@NonNull String r3, @NonNull LifecycleOwner r4, @NonNull FragmentResultListener r5);
}
