package androidx.databinding.adapters;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.library.baseAdapters.R;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:backgroundTint", method = "setBackgroundTintList", type = View.class), @BindingMethod(attribute = "android:fadeScrollbars", method = "setScrollbarFadingEnabled", type = View.class), @BindingMethod(attribute = "android:getOutline", method = "setOutlineProvider", type = View.class), @BindingMethod(attribute = "android:nextFocusForward", method = "setNextFocusForwardId", type = View.class), @BindingMethod(attribute = "android:nextFocusLeft", method = "setNextFocusLeftId", type = View.class), @BindingMethod(attribute = "android:nextFocusRight", method = "setNextFocusRightId", type = View.class), @BindingMethod(attribute = "android:nextFocusUp", method = "setNextFocusUpId", type = View.class), @BindingMethod(attribute = "android:nextFocusDown", method = "setNextFocusDownId", type = View.class), @BindingMethod(attribute = "android:requiresFadingEdge", method = "setVerticalFadingEdgeEnabled", type = View.class), @BindingMethod(attribute = "android:scrollbarDefaultDelayBeforeFade", method = "setScrollBarDefaultDelayBeforeFade", type = View.class), @BindingMethod(attribute = "android:scrollbarFadeDuration", method = "setScrollBarFadeDuration", type = View.class), @BindingMethod(attribute = "android:scrollbarSize", method = "setScrollBarSize", type = View.class), @BindingMethod(attribute = "android:scrollbarStyle", method = "setScrollBarStyle", type = View.class), @BindingMethod(attribute = "android:transformPivotX", method = "setPivotX", type = View.class), @BindingMethod(attribute = "android:transformPivotY", method = "setPivotY", type = View.class), @BindingMethod(attribute = "android:onDrag", method = "setOnDragListener", type = View.class), @BindingMethod(attribute = "android:onClick", method = "setOnClickListener", type = View.class), @BindingMethod(attribute = "android:onApplyWindowInsets", method = "setOnApplyWindowInsetsListener", type = View.class), @BindingMethod(attribute = "android:onCreateContextMenu", method = "setOnCreateContextMenuListener", type = View.class), @BindingMethod(attribute = "android:onFocusChange", method = "setOnFocusChangeListener", type = View.class), @BindingMethod(attribute = "android:onGenericMotion", method = "setOnGenericMotionListener", type = View.class), @BindingMethod(attribute = "android:onHover", method = "setOnHoverListener", type = View.class), @BindingMethod(attribute = "android:onKey", method = "setOnKeyListener", type = View.class), @BindingMethod(attribute = "android:onLongClick", method = "setOnLongClickListener", type = View.class), @BindingMethod(attribute = "android:onSystemUiVisibilityChange", method = "setOnSystemUiVisibilityChangeListener", type = View.class), @BindingMethod(attribute = "android:onTouch", method = "setOnTouchListener", type = View.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ViewBindingAdapter {
    public static final int FADING_EDGE_HORIZONTAL = 1;
    public static final int FADING_EDGE_NONE = 0;
    public static final int FADING_EDGE_VERTICAL = 2;

    @TargetApi(12)
    public interface OnViewAttachedToWindow {
        void onViewAttachedToWindow(View r3);
    }

    @TargetApi(12)
    public interface OnViewDetachedFromWindow {
        void onViewDetachedFromWindow(View r3);
    }

    public ViewBindingAdapter() {
    }

    private static int pixelsToDimensionPixelSize(float r3) {
        int r4 = (int) (0.5f + r3);
        if (r4 == 0) goto L6;
        return r4;
    L6:
        if (r3 != 0.0f) goto L9;
        return 0;
    L9:
        if (r3 <= 0.0f) goto L12;
        return 1;
    L12:
        return -1;
    }

    @BindingAdapter({"android:background"})
    public static void setBackground(View r3, Drawable r4) {
        r3.setBackground(r4);
    }

    @BindingAdapter({"android:onClickListener", "android:clickable"})
    public static void setClickListener(View r3, View.OnClickListener r4, boolean r5) {
        r3.setOnClickListener(r4);
        r3.setClickable(r5);
    }

    @BindingAdapter(requireAll = false, value = {"android:onViewDetachedFromWindow", "android:onViewAttachedToWindow"})
    public static void setOnAttachStateChangeListener(View r3, final OnViewDetachedFromWindow r4, final OnViewAttachedToWindow r5) {
        if (r4 != null) goto L5;
        if (r5 != null) goto L5;
        View.OnAttachStateChangeListener r6 = null;
    L6:
        View.OnAttachStateChangeListener r7 = (View.OnAttachStateChangeListener) ListenerUtil.trackListener(r3, r6, R.id.onAttachStateChangeListener);
        if (r7 == null) goto L9;
        r3.removeOnAttachStateChangeListener(r7);
    L9:
        if (r6 == null) goto L12;
        r3.addOnAttachStateChangeListener(r6);
        return;
    L12:
        return;
    L5:
        r6 = new AnonymousClass1(r5, r4);
        goto L6
    }

    @BindingAdapter({"android:onClick", "android:clickable"})
    public static void setOnClick(View r3, View.OnClickListener r4, boolean r5) {
        r3.setOnClickListener(r4);
        r3.setClickable(r5);
    }

    @BindingAdapter({"android:onLayoutChange"})
    public static void setOnLayoutChangeListener(View r3, View.OnLayoutChangeListener r4, View.OnLayoutChangeListener r5) {
        if (r4 == null) goto L4;
        r3.removeOnLayoutChangeListener(r4);
    L4:
        if (r5 == null) goto L7;
        r3.addOnLayoutChangeListener(r5);
        return;
    }

    @BindingAdapter({"android:onLongClick", "android:longClickable"})
    public static void setOnLongClick(View r3, View.OnLongClickListener r4, boolean r5) {
        r3.setOnLongClickListener(r4);
        r3.setLongClickable(r5);
    }

    @BindingAdapter({"android:onLongClickListener", "android:longClickable"})
    public static void setOnLongClickListener(View r3, View.OnLongClickListener r4, boolean r5) {
        r3.setOnLongClickListener(r4);
        r3.setLongClickable(r5);
    }

    @BindingAdapter({"android:padding"})
    public static void setPadding(View r3, float r4) {
        int r5 = pixelsToDimensionPixelSize(r4);
        r3.setPadding(r5, r5, r5, r5);
    }

    @BindingAdapter({"android:paddingBottom"})
    public static void setPaddingBottom(View r3, float r4) {
        int r5 = pixelsToDimensionPixelSize(r4);
        r3.setPadding(r3.getPaddingLeft(), r3.getPaddingTop(), r3.getPaddingRight(), r5);
    }

    @BindingAdapter({"android:paddingEnd"})
    public static void setPaddingEnd(View r3, float r4) {
        int r5 = pixelsToDimensionPixelSize(r4);
        r3.setPaddingRelative(r3.getPaddingStart(), r3.getPaddingTop(), r5, r3.getPaddingBottom());
    }

    @BindingAdapter({"android:paddingLeft"})
    public static void setPaddingLeft(View r3, float r4) {
        r3.setPadding(pixelsToDimensionPixelSize(r4), r3.getPaddingTop(), r3.getPaddingRight(), r3.getPaddingBottom());
    }

    @BindingAdapter({"android:paddingRight"})
    public static void setPaddingRight(View r3, float r4) {
        int r5 = pixelsToDimensionPixelSize(r4);
        r3.setPadding(r3.getPaddingLeft(), r3.getPaddingTop(), r5, r3.getPaddingBottom());
    }

    @BindingAdapter({"android:paddingStart"})
    public static void setPaddingStart(View r3, float r4) {
        r3.setPaddingRelative(pixelsToDimensionPixelSize(r4), r3.getPaddingTop(), r3.getPaddingEnd(), r3.getPaddingBottom());
    }

    @BindingAdapter({"android:paddingTop"})
    public static void setPaddingTop(View r3, float r4) {
        int r5 = pixelsToDimensionPixelSize(r4);
        r3.setPadding(r3.getPaddingLeft(), r5, r3.getPaddingRight(), r3.getPaddingBottom());
    }

    @BindingAdapter({"android:requiresFadingEdge"})
    public static void setRequiresFadingEdge(View r3, int r4) {
        boolean r5 = false;
        if ((r4 & 2) == 0) goto L5;
        boolean r6 = true;
    L7:
        if ((r4 & 1) == 0) goto L9;
        r5 = true;
    L9:
        r3.setVerticalFadingEdgeEnabled(r6);
        r3.setHorizontalFadingEdgeEnabled(r5);
        return;
    L5:
        r6 = false;
        goto L7
    }
}
