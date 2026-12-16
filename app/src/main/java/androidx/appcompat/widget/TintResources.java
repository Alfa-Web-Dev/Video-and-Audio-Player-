package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class TintResources extends ResourcesWrapper {
    private final WeakReference<Context> mContextRef;

    public TintResources(@NonNull Context r3, @NonNull Resources r4) {
        super(r4);
        this.mContextRef = new WeakReference(r3);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int r4) throws Resources.NotFoundException {
        Drawable r3 = getDrawableCanonical(r4);
        Context r5 = this.mContextRef.get();
        if (r3 == null) goto L6;
        if (r5 == null) goto L6;
        ResourceManagerInternal.get().tintDrawableUsingColorFilter(r5, r4, r3);
    L6:
        return r3;
    }
}
