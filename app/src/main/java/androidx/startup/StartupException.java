package androidx.startup;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class StartupException extends RuntimeException {
    public StartupException(@NonNull String r3) {
        super(r3);
    }

    public StartupException(@NonNull Throwable r3) {
        super(r3);
    }

    public StartupException(@NonNull String r3, @NonNull Throwable r4) {
        super(r3, r4);
    }
}
