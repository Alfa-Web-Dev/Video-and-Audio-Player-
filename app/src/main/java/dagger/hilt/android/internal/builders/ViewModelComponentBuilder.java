package dagger.hilt.android.internal.builders;

import androidx.lifecycle.SavedStateHandle;
import dagger.hilt.DefineComponent;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.components.ViewModelComponent;

/* JADX INFO: loaded from: classes6.dex */
@DefineComponent.Builder
public interface ViewModelComponentBuilder {
    ViewModelComponentBuilder a(SavedStateHandle r3);

    ViewModelComponentBuilder b(ViewModelLifecycle r3);

    ViewModelComponent build();
}
