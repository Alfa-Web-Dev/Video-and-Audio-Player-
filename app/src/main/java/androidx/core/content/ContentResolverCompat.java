package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.OperationCanceledException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
public final class ContentResolverCompat {
    private ContentResolverCompat() {
    }

    @Nullable
    @Deprecated
    public static Cursor query(@NonNull ContentResolver r7, @NonNull Uri r8, @Nullable String[] r9, @Nullable String r10, @Nullable String[] r11, @Nullable String r12, @Nullable CancellationSignal r13) {
        if (r13 == null) goto L5;
        android.os.CancellationSignal r14 = (android.os.CancellationSignal) r13.getCancellationSignalObject();
    L7:
        return query(r7, r8, r9, r10, r11, r12, r14);
    L5:
        r14 = null;
        goto L7
    }

    @Nullable
    public static Cursor query(@NonNull ContentResolver r3, @NonNull Uri r4, @Nullable String[] r5, @Nullable String r6, @Nullable String[] r7, @Nullable String r8, @Nullable android.os.CancellationSignal r9) {
        return r3.query(r4, r5, r6, r7, r8, r9);
    L4:
        e = move-exception;
        if ((e instanceof OperationCanceledException) == true) goto L8;
        throw e;
    L8:
        throw new androidx.core.os.OperationCanceledException();
    }
}
