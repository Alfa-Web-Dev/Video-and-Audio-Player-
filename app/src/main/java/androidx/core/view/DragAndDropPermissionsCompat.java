package androidx.core.view;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropPermissionsCompat {
    private final DragAndDropPermissions mDragAndDropPermissions;

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static void release(DragAndDropPermissions r3) {
            r3.release();
        }

        static DragAndDropPermissions requestDragAndDropPermissions(Activity r3, DragEvent r4) {
            return r3.requestDragAndDropPermissions(r4);
        }
    }

    private DragAndDropPermissionsCompat(DragAndDropPermissions r3) {
        this.mDragAndDropPermissions = r3;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static DragAndDropPermissionsCompat request(@NonNull Activity r3, @NonNull DragEvent r4) {
        DragAndDropPermissions r5 = Api24Impl.requestDragAndDropPermissions(r3, r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        return new DragAndDropPermissionsCompat(r5);
    }

    public void release() {
        Api24Impl.release(this.mDragAndDropPermissions);
    }
}
