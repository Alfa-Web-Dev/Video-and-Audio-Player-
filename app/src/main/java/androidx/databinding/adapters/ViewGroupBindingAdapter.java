package androidx.databinding.adapters;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:alwaysDrawnWithCache", method = "setAlwaysDrawnWithCacheEnabled", type = ViewGroup.class), @BindingMethod(attribute = "android:animationCache", method = "setAnimationCacheEnabled", type = ViewGroup.class), @BindingMethod(attribute = "android:splitMotionEvents", method = "setMotionEventSplittingEnabled", type = ViewGroup.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ViewGroupBindingAdapter {

    public interface OnAnimationEnd {
        void onAnimationEnd(Animation r3);
    }

    public interface OnAnimationRepeat {
        void onAnimationRepeat(Animation r3);
    }

    public interface OnAnimationStart {
        void onAnimationStart(Animation r3);
    }

    public interface OnChildViewAdded {
        void onChildViewAdded(View r3, View r4);
    }

    public interface OnChildViewRemoved {
        void onChildViewRemoved(View r3, View r4);
    }

    public ViewGroupBindingAdapter() {
    }

    @BindingAdapter({"android:animateLayoutChanges"})
    @TargetApi(11)
    public static void setAnimateLayoutChanges(ViewGroup r3, boolean r4) {
        if (r4 == false) goto L5;
        r3.setLayoutTransition(new LayoutTransition());
        return;
    L5:
        r3.setLayoutTransition(null);
    }

    @BindingAdapter(requireAll = false, value = {"android:onChildViewAdded", "android:onChildViewRemoved"})
    public static void setListener(ViewGroup r3, final OnChildViewAdded r4, final OnChildViewRemoved r5) {
        if (r4 != null) goto L6;
        if (r5 != null) goto L6;
        r3.setOnHierarchyChangeListener(null);
        return;
    L6:
        r3.setOnHierarchyChangeListener(new AnonymousClass1(r4, r5));
    }

    @BindingAdapter(requireAll = false, value = {"android:onAnimationStart", "android:onAnimationEnd", "android:onAnimationRepeat"})
    public static void setListener(ViewGroup r3, final OnAnimationStart r4, final OnAnimationEnd r5, final OnAnimationRepeat r6) {
        if (r4 != null) goto L7;
        if (r5 != null) goto L7;
        if (r6 != null) goto L7;
        r3.setLayoutAnimationListener(null);
        return;
    L7:
        r3.setLayoutAnimationListener(new AnonymousClass2(r4, r5, r6));
    }
}
