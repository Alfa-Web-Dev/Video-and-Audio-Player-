package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
class GhostViewPlatform implements GhostView {
    private static final String TAG = "GhostViewApi21";
    private static Method sAddGhostMethod;
    private static boolean sAddGhostMethodFetched;
    private static Class<?> sGhostViewClass;
    private static boolean sGhostViewClassFetched;
    private static Method sRemoveGhostMethod;
    private static boolean sRemoveGhostMethodFetched;
    private final View mGhostView;

    private GhostViewPlatform(@NonNull View r3) {
        this.mGhostView = r3;
    }

    @SuppressLint({"BanUncheckedReflection"})
    static GhostView addGhost(View r3, ViewGroup r4, Matrix r5) {
        fetchAddGhostMethod();
        Method r6 = sAddGhostMethod;
        if (r6 != null) goto L11;
    L9:
        return null;
    L11:
        return new GhostViewPlatform((View) r6.invoke(null, new Object[]{r3, r4, r5}));
    L6:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    private static void fetchAddGhostMethod() {
        if (sAddGhostMethodFetched == false) goto L11;
        return;
    L11:
        fetchGhostViewClass();     // Catch: NoSuchMethodException -> L7
        Method r3 = sGhostViewClass.getDeclaredMethod("addGhost", new Class[]{View.class, ViewGroup.class, Matrix.class});     // Catch: NoSuchMethodException -> L7
        sAddGhostMethod = r3;     // Catch: NoSuchMethodException -> L7
        r3.setAccessible(true);     // Catch: NoSuchMethodException -> L7
    L9:
        sAddGhostMethodFetched = true;
        return;
    L7:
        e = move-exception;
        Log.i(TAG, "Failed to retrieve addGhost method", e);
        goto L9
    }

    private static void fetchGhostViewClass() {
        if (sGhostViewClassFetched == true) goto L12;
        sGhostViewClass = Class.forName("android.view.GhostView");     // Catch: ClassNotFoundException -> L6
    L8:
        sGhostViewClassFetched = true;
        return;
    L6:
        e = move-exception;
        Log.i(TAG, "Failed to retrieve GhostView class", e);
        goto L8
    }

    private static void fetchRemoveGhostMethod() {
        if (sRemoveGhostMethodFetched == false) goto L11;
        return;
    L11:
        fetchGhostViewClass();     // Catch: NoSuchMethodException -> L7
        Method r3 = sGhostViewClass.getDeclaredMethod("removeGhost", new Class[]{View.class});     // Catch: NoSuchMethodException -> L7
        sRemoveGhostMethod = r3;     // Catch: NoSuchMethodException -> L7
        r3.setAccessible(true);     // Catch: NoSuchMethodException -> L7
    L9:
        sRemoveGhostMethodFetched = true;
        return;
    L7:
        e = move-exception;
        Log.i(TAG, "Failed to retrieve removeGhost method", e);
        goto L9
    }

    @SuppressLint({"BanUncheckedReflection"})
    static void removeGhost(View r3) {
        fetchRemoveGhostMethod();
        Method r4 = sRemoveGhostMethod;
        if (r4 != null) goto L11;
        return;
    L11:
        r4.invoke(null, new Object[]{r3});     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L10
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    @Override // androidx.transition.GhostView
    public void reserveEndViewTransition(ViewGroup r3, View r4) {
    }

    @Override // androidx.transition.GhostView
    public void setVisibility(int r3) {
        this.mGhostView.setVisibility(r3);
    }
}
