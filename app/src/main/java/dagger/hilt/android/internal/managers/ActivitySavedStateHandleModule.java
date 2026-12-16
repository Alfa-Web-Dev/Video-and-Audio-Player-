package dagger.hilt.android.internal.managers;

import androidx.lifecycle.SavedStateHandle;
import dagger.Module;
import dagger.hilt.InstallIn;

/* JADX INFO: loaded from: classes6.dex */
@Module
@InstallIn
abstract class ActivitySavedStateHandleModule {
    static SavedStateHandle a(SavedStateHandleHolder r3) {
        return r3.b();
    }
}
