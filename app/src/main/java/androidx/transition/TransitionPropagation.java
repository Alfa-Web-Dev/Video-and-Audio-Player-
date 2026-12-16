package androidx.transition;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TransitionPropagation {
    public TransitionPropagation() {
    }

    public abstract void captureValues(@NonNull TransitionValues r3);

    @Nullable
    @SuppressLint({"NullableCollection"})
    public abstract String[] getPropagationProperties();

    public abstract long getStartDelay(@NonNull ViewGroup r3, @NonNull Transition r4, @Nullable TransitionValues r5, @Nullable TransitionValues r6);
}
