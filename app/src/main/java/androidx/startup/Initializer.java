package androidx.startup;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface Initializer<T> {
    @NonNull
    T create(@NonNull Context r3);

    @NonNull
    List<Class<? extends Initializer<?>>> dependencies();
}
