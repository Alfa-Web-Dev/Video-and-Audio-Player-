package com.google.android.gms.cast.framework;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface OptionsProvider {
    @Nullable
    List<SessionProvider> getAdditionalSessionProviders(@NonNull Context r3);

    @NonNull
    CastOptions getCastOptions(@NonNull Context r3);
}
