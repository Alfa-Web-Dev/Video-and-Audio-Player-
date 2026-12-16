package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TintContextWrapper extends ContextWrapper {
    private static final Object CACHE_LOCK = null;
    private static ArrayList<WeakReference<TintContextWrapper>> sCache;
    private final Resources mResources;
    private final Resources.Theme mTheme;

    static {
        CACHE_LOCK = new Object();
    }

    private TintContextWrapper(@NonNull Context r3) {
        super(r3);
        if (VectorEnabledTintResources.shouldBeUsed() == false) goto L6;
        VectorEnabledTintResources r4 = new VectorEnabledTintResources(this, r3.getResources());
        this.mResources = r4;
        Resources.Theme r5 = r4.newTheme();
        this.mTheme = r5;
        r5.setTo(r3.getTheme());
        return;
    L6:
        this.mResources = new TintResources(this, r3.getResources());
        this.mTheme = null;
    }

    private static boolean shouldWrap(@NonNull Context r3) {
        if ((r3 instanceof TintContextWrapper) == false) goto L5;
    L13:
        return false;
    L5:
        if ((r3.getResources() instanceof TintResources) == true) goto L13;
        if ((r3.getResources() instanceof VectorEnabledTintResources) == true) goto L13;
        if (VectorEnabledTintResources.shouldBeUsed() == false) goto L13;
        return true;
    }

    public static Context wrap(@NonNull Context r4) {
        if (shouldWrap(r4) == false) goto L36;
        Object r3 = CACHE_LOCK;
        monitor-enter(r3);
        ArrayList<WeakReference<TintContextWrapper>> r5 = sCache;     // Catch: Throwable -> L9
        if (r5 != null) goto L11;
        sCache = new ArrayList();     // Catch: Throwable -> L9
    L31:
        TintContextWrapper r6 = new TintContextWrapper(r4);     // Catch: Throwable -> L9
        sCache.add(new WeakReference(r6));     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r6;
    L11:
        int r7 = r5.size() - 1;     // Catch: Throwable -> L9
    L12:
        if (r7 < 0) goto L19;
        WeakReference<TintContextWrapper> r8 = sCache.get(r7);     // Catch: Throwable -> L9
        if (r8 != null) goto L16;
    L17:
        sCache.remove(r7);     // Catch: Throwable -> L9
    L18:
        r7 = r7 - 1;     // Catch: Throwable -> L9
        goto L12
    L16:
        if (r8.get() != null) goto L18;
    L19:
        int r9 = sCache.size() - 1;     // Catch: Throwable -> L9
    L20:
        if (r9 < 0) goto L31;
        WeakReference<TintContextWrapper> r10 = sCache.get(r9);     // Catch: Throwable -> L9
        if (r10 == null) goto L24;
        TintContextWrapper r11 = r10.get();     // Catch: Throwable -> L9
    L25:
        if (r11 == null) goto L30;
        if (r11.getBaseContext() != r4) goto L30;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r11;
    L30:
        r9 = r9 - 1;     // Catch: Throwable -> L9
        goto L20
    L24:
        r11 = null;
    L9:
        th = move-exception;
        throw th;
    L36:
        return r4;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.mResources.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.mResources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme r3 = this.mTheme;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int r3) {
        Resources.Theme r4 = this.mTheme;
        if (r4 != null) goto L6;
        super.setTheme(r3);
        return;
    L6:
        r4.applyStyle(r3, true);
    }
}
