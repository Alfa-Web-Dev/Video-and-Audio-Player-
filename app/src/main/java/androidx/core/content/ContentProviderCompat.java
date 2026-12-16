package androidx.core.content;

import android.content.ContentProvider;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class ContentProviderCompat {
    private ContentProviderCompat() {
    }

    @NonNull
    public static Context requireContext(@NonNull ContentProvider r3) {
        Context r4 = r3.getContext();
        if (r4 == null) goto L6;
        return r4;
    L6:
        throw new IllegalStateException("Cannot find context from the provider.");
    }
}
