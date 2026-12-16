package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.collection.SimpleArrayMap;
import androidx.core.R;
import androidx.core.util.Preconditions;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.autofill.AutofillIdCompat;
import androidx.core.view.contentcapture.ContentCaptureSessionCompat;
import androidx.webkit.ProxyConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class ViewCompat {
    private static final int[] ACCESSIBILITY_ACTIONS_RESOURCE_IDS = null;
    public static final int ACCESSIBILITY_LIVE_REGION_ASSERTIVE = 2;
    public static final int ACCESSIBILITY_LIVE_REGION_NONE = 0;
    public static final int ACCESSIBILITY_LIVE_REGION_POLITE = 1;

    @Deprecated
    public static final int IMPORTANT_FOR_ACCESSIBILITY_AUTO = 0;

    @Deprecated
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO = 2;

    @Deprecated
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS = 4;

    @Deprecated
    public static final int IMPORTANT_FOR_ACCESSIBILITY_YES = 1;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_AUTO = 0;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO = 2;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS = 8;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES = 1;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES_EXCLUDE_DESCENDANTS = 4;

    @Deprecated
    public static final int LAYER_TYPE_HARDWARE = 2;

    @Deprecated
    public static final int LAYER_TYPE_NONE = 0;

    @Deprecated
    public static final int LAYER_TYPE_SOFTWARE = 1;

    @Deprecated
    public static final int LAYOUT_DIRECTION_INHERIT = 2;

    @Deprecated
    public static final int LAYOUT_DIRECTION_LOCALE = 3;

    @Deprecated
    public static final int LAYOUT_DIRECTION_LTR = 0;

    @Deprecated
    public static final int LAYOUT_DIRECTION_RTL = 1;

    @Deprecated
    public static final int MEASURED_HEIGHT_STATE_SHIFT = 16;

    @Deprecated
    public static final int MEASURED_SIZE_MASK = 16777215;

    @Deprecated
    public static final int MEASURED_STATE_MASK = -16777216;

    @Deprecated
    public static final int MEASURED_STATE_TOO_SMALL = 16777216;
    private static final OnReceiveContentViewBehavior NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR = null;

    @Deprecated
    public static final int OVER_SCROLL_ALWAYS = 0;

    @Deprecated
    public static final int OVER_SCROLL_IF_CONTENT_SCROLLS = 1;

    @Deprecated
    public static final int OVER_SCROLL_NEVER = 2;
    public static final int SCROLL_AXIS_HORIZONTAL = 1;
    public static final int SCROLL_AXIS_NONE = 0;
    public static final int SCROLL_AXIS_VERTICAL = 2;
    public static final int SCROLL_INDICATOR_BOTTOM = 2;
    public static final int SCROLL_INDICATOR_END = 32;
    public static final int SCROLL_INDICATOR_LEFT = 4;
    public static final int SCROLL_INDICATOR_RIGHT = 8;
    public static final int SCROLL_INDICATOR_START = 16;
    public static final int SCROLL_INDICATOR_TOP = 1;
    private static final String TAG = "ViewCompat";
    public static final int TYPE_NON_TOUCH = 1;
    public static final int TYPE_TOUCH = 0;
    private static boolean sAccessibilityDelegateCheckFailed = false;
    private static Field sAccessibilityDelegateField;
    private static final AccessibilityPaneVisibilityManager sAccessibilityPaneVisibilityManager = null;
    private static Method sChildrenDrawingOrderMethod;
    private static Method sDispatchFinishTemporaryDetach;
    private static Method sDispatchStartTemporaryDetach;
    private static boolean sTempDetachBound;
    private static ThreadLocal<Rect> sThreadLocalRect;
    private static WeakHashMap<View, String> sTransitionNameMap;
    private static WeakHashMap<View, ViewPropertyAnimatorCompat> sViewPropertyAnimatorMap;

    static class AccessibilityPaneVisibilityManager implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        private final WeakHashMap<View, Boolean> mPanesToVisible;

        AccessibilityPaneVisibilityManager() {
            this.mPanesToVisible = new WeakHashMap();
        }

        private void checkPaneVisibility(Map.Entry<View, Boolean> r4) {
            View r3 = r4.getKey();
            boolean r5 = r4.getValue().booleanValue();
            if (r3.isShown() == true) goto L5;
        L7:
            boolean r6 = false;
        L8:
            if (r5 == r6) goto L14;
            if (r6 == false) goto L11;
            int r7 = 16;
        L12:
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(r3, r7);
            r4.setValue(Boolean.valueOf(r6));
            return;
        L11:
            r7 = 32;
            goto L12
        L14:
            return;
        L5:
            if (r3.getWindowVisibility() != 0) goto L7;
            r6 = true;
            goto L8
        }

        private void registerForLayoutCallback(View r3) {
            r3.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void unregisterForLayoutCallback(View r3) {
            r3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void addAccessibilityPane(View r3) {
            WeakHashMap<View, Boolean> r4 = this.mPanesToVisible;
            if (r3.isShown() == true) goto L5;
        L7:
            boolean r5 = false;
        L8:
            r4.put(r3, Boolean.valueOf(r5));
            r3.addOnAttachStateChangeListener(this);
            if (r3.isAttachedToWindow() == false) goto L12;
            registerForLayoutCallback(r3);
            return;
        L12:
            return;
        L5:
            if (r3.getWindowVisibility() != 0) goto L7;
            r5 = true;
            goto L8
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 28) goto L8;
            Iterator<Map.Entry<View, Boolean>> r3 = this.mPanesToVisible.entrySet().iterator();
        L6:
            if (r3.hasNext() == false) goto L10;
            checkPaneVisibility(r3.next());
            goto L6
        L10:
            return;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r3) {
            registerForLayoutCallback(r3);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
        }

        void removeAccessibilityPane(View r3) {
            this.mPanesToVisible.remove(r3);
            r3.removeOnAttachStateChangeListener(this);
            unregisterForLayoutCallback(r3);
        }
    }

    static abstract class AccessibilityViewProperty<T> {
        private final int mContentChangeType;
        private final int mFrameworkMinimumSdk;
        private final int mTagKey;
        private final Class<T> mType;

        AccessibilityViewProperty(int r3, Class<T> r4, int r5) {
            this(r3, r4, 0, r5);
        }

        private boolean frameworkAvailable() {
            if (Build.VERSION.SDK_INT < this.mFrameworkMinimumSdk) goto L6;
            return true;
        L6:
            return false;
        }

        boolean booleanNullToFalseEquals(Boolean r3, Boolean r4) {
            if (r3 != null) goto L5;
        L7:
            boolean r5 = false;
        L8:
            if (r4 != null) goto L10;
        L12:
            boolean r6 = false;
        L13:
            if (r5 != r6) goto L15;
            return true;
        L15:
            return false;
        L10:
            if (r4.booleanValue() == false) goto L12;
            r6 = true;
            goto L13
        L5:
            if (r3.booleanValue() == false) goto L7;
            r5 = true;
            goto L8
        }

        abstract T frameworkGet(View r3);

        abstract void frameworkSet(View r3, T r4);

        T get(View r3) {
            if (frameworkAvailable() == true) goto L5;
            T r4 = (T) r3.getTag(this.mTagKey);
            if (this.mType.isInstance(r4) == false) goto L9;
            return r4;
        L9:
            return null;
        L5:
            return frameworkGet(r3);
        }

        void set(View r3, T r4) {
            if (frameworkAvailable() == false) goto L7;
            frameworkSet(r3, r4);
            return;
        L7:
            if (shouldUpdate(get(r3), r4) == false) goto L10;
            ViewCompat.ensureAccessibilityDelegateCompat(r3);
            r3.setTag(this.mTagKey, r4);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(r3, this.mContentChangeType);
            return;
        }

        boolean shouldUpdate(T r3, T r4) {
            return !r4.equals(r3);
        }

        AccessibilityViewProperty(int r3, Class<T> r4, int r5, int r6) {
            this.mTagKey = r3;
            this.mType = r4;
            this.mContentChangeType = r5;
            this.mFrameworkMinimumSdk = r6;
        }
    }

    @RequiresApi(20)
    static class Api20Impl {
        private Api20Impl() {
        }

        static WindowInsets dispatchApplyWindowInsets(View r3, WindowInsets r4) {
            return r3.dispatchApplyWindowInsets(r4);
        }

        static WindowInsets onApplyWindowInsets(View r3, WindowInsets r4) {
            return r3.onApplyWindowInsets(r4);
        }

        static void requestApplyInsets(View r3) {
            r3.requestApplyInsets();
        }
    }

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        static void callCompatInsetAnimationCallback(@NonNull WindowInsets r3, @NonNull View r4) {
            View.OnApplyWindowInsetsListener r5 = (View.OnApplyWindowInsetsListener) r4.getTag(R.id.tag_window_insets_animation_callback);
            if (r5 == null) goto L6;
            r5.onApplyWindowInsets(r4, r3);
            return;
        }

        static WindowInsetsCompat computeSystemWindowInsets(@NonNull View r3, @NonNull WindowInsetsCompat r4, @NonNull Rect r5) {
            WindowInsets r6 = r4.toWindowInsets();
            if (r6 != null) goto L5;
            r5.setEmpty();
            return r4;
        L5:
            return WindowInsetsCompat.toWindowInsetsCompat(r3.computeSystemWindowInsets(r6, r5), r3);
        }

        static boolean dispatchNestedFling(@NonNull View r3, float r4, float r5, boolean r6) {
            return r3.dispatchNestedFling(r4, r5, r6);
        }

        static boolean dispatchNestedPreFling(@NonNull View r3, float r4, float r5) {
            return r3.dispatchNestedPreFling(r4, r5);
        }

        static boolean dispatchNestedPreScroll(View r3, int r4, int r5, int[] r6, int[] r7) {
            return r3.dispatchNestedPreScroll(r4, r5, r6, r7);
        }

        static boolean dispatchNestedScroll(View r3, int r4, int r5, int r6, int r7, int[] r8) {
            return r3.dispatchNestedScroll(r4, r5, r6, r7, r8);
        }

        static ColorStateList getBackgroundTintList(View r3) {
            return r3.getBackgroundTintList();
        }

        static PorterDuff.Mode getBackgroundTintMode(View r3) {
            return r3.getBackgroundTintMode();
        }

        static float getElevation(View r3) {
            return r3.getElevation();
        }

        @Nullable
        public static WindowInsetsCompat getRootWindowInsets(@NonNull View r3) {
            return WindowInsetsCompat.Api21ReflectionHolder.getRootWindowInsets(r3);
        }

        static String getTransitionName(View r3) {
            return r3.getTransitionName();
        }

        static float getTranslationZ(View r3) {
            return r3.getTranslationZ();
        }

        static float getZ(@NonNull View r3) {
            return r3.getZ();
        }

        static boolean hasNestedScrollingParent(View r3) {
            return r3.hasNestedScrollingParent();
        }

        static boolean isImportantForAccessibility(View r3) {
            return r3.isImportantForAccessibility();
        }

        static boolean isNestedScrollingEnabled(View r3) {
            return r3.isNestedScrollingEnabled();
        }

        static void setBackgroundTintList(View r3, ColorStateList r4) {
            r3.setBackgroundTintList(r4);
        }

        static void setBackgroundTintMode(View r3, PorterDuff.Mode r4) {
            r3.setBackgroundTintMode(r4);
        }

        static void setElevation(View r3, float r4) {
            r3.setElevation(r4);
        }

        static void setNestedScrollingEnabled(View r3, boolean r4) {
            r3.setNestedScrollingEnabled(r4);
        }

        static void setOnApplyWindowInsetsListener(@NonNull final View r3, @Nullable final OnApplyWindowInsetsListener r4) {
            if (Build.VERSION.SDK_INT >= 30) goto L5;
            r3.setTag(R.id.tag_on_apply_window_listener, r4);
        L5:
            if (r4 != null) goto L8;
            r3.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) r3.getTag(R.id.tag_window_insets_animation_callback));
            return;
        L8:
            r3.setOnApplyWindowInsetsListener(new AnonymousClass1(r3, r4));
        }

        static void setTransitionName(View r3, String r4) {
            r3.setTransitionName(r4);
        }

        static void setTranslationZ(View r3, float r4) {
            r3.setTranslationZ(r4);
        }

        static void setZ(@NonNull View r3, float r4) {
            r3.setZ(r4);
        }

        static boolean startNestedScroll(View r3, int r4) {
            return r3.startNestedScroll(r4);
        }

        static void stopNestedScroll(View r3) {
            r3.stopNestedScroll();
        }
    }

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        @Nullable
        public static WindowInsetsCompat getRootWindowInsets(@NonNull View r3) {
            WindowInsets r4 = r3.getRootWindowInsets();
            if (r4 != null) goto L6;
            return null;
        L6:
            WindowInsetsCompat r5 = WindowInsetsCompat.toWindowInsetsCompat(r4);
            r5.setRootWindowInsets(r5);
            r5.copyRootViewBounds(r3.getRootView());
            return r5;
        }

        static int getScrollIndicators(@NonNull View r3) {
            return r3.getScrollIndicators();
        }

        static void setScrollIndicators(@NonNull View r3, int r4) {
            r3.setScrollIndicators(r4);
        }

        static void setScrollIndicators(@NonNull View r3, int r4, int r5) {
            r3.setScrollIndicators(r4, r5);
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static void cancelDragAndDrop(@NonNull View r3) {
            r3.cancelDragAndDrop();
        }

        static void dispatchFinishTemporaryDetach(View r3) {
            r3.dispatchFinishTemporaryDetach();
        }

        static void dispatchStartTemporaryDetach(View r3) {
            r3.dispatchStartTemporaryDetach();
        }

        static void setPointerIcon(@NonNull View r3, PointerIcon r4) {
            r3.setPointerIcon(r4);
        }

        static boolean startDragAndDrop(@NonNull View r3, @Nullable ClipData r4, @NonNull View.DragShadowBuilder r5, @Nullable Object r6, int r7) {
            return r3.startDragAndDrop(r4, r5, r6, r7);
        }

        static void updateDragShadow(@NonNull View r3, @NonNull View.DragShadowBuilder r4) {
            r3.updateDragShadow(r4);
        }
    }

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static void addKeyboardNavigationClusters(@NonNull View r3, Collection<View> r4, int r5) {
            r3.addKeyboardNavigationClusters(r4, r5);
        }

        public static AutofillId getAutofillId(View r3) {
            return r3.getAutofillId();
        }

        static int getImportantForAutofill(View r3) {
            return r3.getImportantForAutofill();
        }

        static int getNextClusterForwardId(@NonNull View r3) {
            return r3.getNextClusterForwardId();
        }

        static boolean hasExplicitFocusable(@NonNull View r3) {
            return r3.hasExplicitFocusable();
        }

        static boolean isFocusedByDefault(@NonNull View r3) {
            return r3.isFocusedByDefault();
        }

        static boolean isImportantForAutofill(View r3) {
            return r3.isImportantForAutofill();
        }

        static boolean isKeyboardNavigationCluster(@NonNull View r3) {
            return r3.isKeyboardNavigationCluster();
        }

        static View keyboardNavigationClusterSearch(@NonNull View r3, View r4, int r5) {
            return r3.keyboardNavigationClusterSearch(r4, r5);
        }

        static boolean restoreDefaultFocus(@NonNull View r3) {
            return r3.restoreDefaultFocus();
        }

        static void setAutofillHints(@NonNull View r3, String... r4) {
            r3.setAutofillHints(r4);
        }

        static void setFocusedByDefault(@NonNull View r3, boolean r4) {
            r3.setFocusedByDefault(r4);
        }

        static void setImportantForAutofill(View r3, int r4) {
            r3.setImportantForAutofill(r4);
        }

        static void setKeyboardNavigationCluster(@NonNull View r3, boolean r4) {
            r3.setKeyboardNavigationCluster(r4);
        }

        static void setNextClusterForwardId(View r3, int r4) {
            r3.setNextClusterForwardId(r4);
        }

        static void setTooltipText(@NonNull View r3, CharSequence r4) {
            r3.setTooltipText(r4);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static void addOnUnhandledKeyEventListener(@NonNull View r3, @NonNull final OnUnhandledKeyEventListenerCompat r4) {
            SimpleArrayMap r5 = (SimpleArrayMap) r3.getTag(R.id.tag_unhandled_key_listeners);
            if (r5 != null) goto L5;
            r5 = new SimpleArrayMap();
            r3.setTag(R.id.tag_unhandled_key_listeners, r5);
        L5:
            Objects.requireNonNull(r4);
            View.OnUnhandledKeyEventListener r6 = new g0(r4);
            r5.put(r4, r6);
            r3.addOnUnhandledKeyEventListener(r6);
        }

        static CharSequence getAccessibilityPaneTitle(View r3) {
            return r3.getAccessibilityPaneTitle();
        }

        static boolean isAccessibilityHeading(View r3) {
            return r3.isAccessibilityHeading();
        }

        static boolean isScreenReaderFocusable(View r3) {
            return r3.isScreenReaderFocusable();
        }

        static void removeOnUnhandledKeyEventListener(@NonNull View r3, @NonNull OnUnhandledKeyEventListenerCompat r4) {
            SimpleArrayMap r5 = (SimpleArrayMap) r3.getTag(R.id.tag_unhandled_key_listeners);
            if (r5 == null) goto L10;
            View.OnUnhandledKeyEventListener r6 = (View.OnUnhandledKeyEventListener) r5.get(r4);
            if (r6 == null) goto L9;
            r3.removeOnUnhandledKeyEventListener(r6);
            return;
        L9:
            return;
        }

        static <T> T requireViewById(View r3, int r4) {
            return (T) r3.requireViewById(r4);
        }

        static void setAccessibilityHeading(View r3, boolean r4) {
            r3.setAccessibilityHeading(r4);
        }

        static void setAccessibilityPaneTitle(View r3, CharSequence r4) {
            r3.setAccessibilityPaneTitle(r4);
        }

        public static void setAutofillId(View r3, AutofillIdCompat r4) {
            if (r4 != null) goto L4;
            AutofillId r5 = null;
        L5:
            r3.setAutofillId(r5);
            return;
        L4:
            r5 = r4.toAutofillId();
            goto L5
        }

        static void setScreenReaderFocusable(View r3, boolean r4) {
            r3.setScreenReaderFocusable(r4);
        }
    }

    @RequiresApi(29)
    private static class Api29Impl {
        private Api29Impl() {
        }

        static View.AccessibilityDelegate getAccessibilityDelegate(View r3) {
            return r3.getAccessibilityDelegate();
        }

        static ContentCaptureSession getContentCaptureSession(View r3) {
            return r3.getContentCaptureSession();
        }

        static List<Rect> getSystemGestureExclusionRects(View r3) {
            return r3.getSystemGestureExclusionRects();
        }

        static void saveAttributeDataForStyleable(@NonNull View r3, @NonNull Context r4, @NonNull int[] r5, @Nullable AttributeSet r6, @NonNull TypedArray r7, int r8, int r9) {
            r3.saveAttributeDataForStyleable(r4, r5, r6, r7, r8, r9);
        }

        static void setContentCaptureSession(View r3, ContentCaptureSessionCompat r4) {
            if (r4 != null) goto L4;
            ContentCaptureSession r5 = null;
        L5:
            r3.setContentCaptureSession(r5);
            return;
        L4:
            r5 = r4.toContentCaptureSession();
            goto L5
        }

        static void setSystemGestureExclusionRects(View r3, List<Rect> r4) {
            r3.setSystemGestureExclusionRects(r4);
        }
    }

    @RequiresApi(30)
    private static class Api30Impl {
        private Api30Impl() {
        }

        static int getImportantForContentCapture(View r3) {
            return r3.getImportantForContentCapture();
        }

        static CharSequence getStateDescription(View r3) {
            return r3.getStateDescription();
        }

        @Nullable
        public static WindowInsetsControllerCompat getWindowInsetsController(@NonNull View r3) {
            WindowInsetsController r4 = r3.getWindowInsetsController();
            if (r4 != null) goto L5;
            return null;
        L5:
            return WindowInsetsControllerCompat.toWindowInsetsControllerCompat(r4);
        }

        static boolean isImportantForContentCapture(View r3) {
            return r3.isImportantForContentCapture();
        }

        static void setImportantForContentCapture(View r3, int r4) {
            r3.setImportantForContentCapture(r4);
        }

        static void setStateDescription(View r3, CharSequence r4) {
            r3.setStateDescription(r4);
        }
    }

    @RequiresApi(31)
    private static final class Api31Impl {
        private Api31Impl() {
        }

        @Nullable
        public static String[] getReceiveContentMimeTypes(@NonNull View r3) {
            return r3.getReceiveContentMimeTypes();
        }

        @Nullable
        public static ContentInfoCompat performReceiveContent(@NonNull View r3, @NonNull ContentInfoCompat r4) {
            ContentInfo r5 = r4.toContentInfo();
            ContentInfo r6 = r3.performReceiveContent(r5);
            if (r6 != null) goto L6;
            return null;
        L6:
            if (r6 != r5) goto L9;
            return r4;
        L9:
            return ContentInfoCompat.toContentInfoCompat(r6);
        }

        public static void setOnReceiveContentListener(@NonNull View r3, @Nullable String[] r4, @Nullable OnReceiveContentListener r5) {
            if (r5 != null) goto L5;
            r3.setOnReceiveContentListener(r4, null);
            return;
        L5:
            r3.setOnReceiveContentListener(r4, new OnReceiveContentListenerAdapter(r5));
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface FocusDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface FocusRealDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface FocusRelativeDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface NestedScrollType {
    }

    @RequiresApi(31)
    private static final class OnReceiveContentListenerAdapter implements android.view.OnReceiveContentListener {

        @NonNull
        private final OnReceiveContentListener mJetpackListener;

        OnReceiveContentListenerAdapter(@NonNull OnReceiveContentListener r3) {
            this.mJetpackListener = r3;
        }

        @Nullable
        public ContentInfo onReceiveContent(@NonNull View r3, @NonNull ContentInfo r4) {
            ContentInfoCompat r5 = ContentInfoCompat.toContentInfoCompat(r4);
            ContentInfoCompat r6 = this.mJetpackListener.onReceiveContent(r3, r5);
            if (r6 != null) goto L6;
            return null;
        L6:
            if (r6 != r5) goto L9;
            return r4;
        L9:
            return r6.toContentInfo();
        }
    }

    public interface OnUnhandledKeyEventListenerCompat {
        boolean onUnhandledKeyEvent(@NonNull View r3, @NonNull KeyEvent r4);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ScrollAxis {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ScrollIndicators {
    }

    static class UnhandledKeyEventManager {
        private static final ArrayList<WeakReference<View>> sViewsWithListeners = null;
        private SparseArray<WeakReference<View>> mCapturedKeys;
        private WeakReference<KeyEvent> mLastDispatchedPreViewKeyEvent;

        @Nullable
        private WeakHashMap<View, Boolean> mViewsContainingListeners;

        static {
            sViewsWithListeners = new ArrayList();
        }

        UnhandledKeyEventManager() {
            this.mViewsContainingListeners = null;
            this.mCapturedKeys = null;
            this.mLastDispatchedPreViewKeyEvent = null;
        }

        static UnhandledKeyEventManager at(View r3) {
            UnhandledKeyEventManager r4 = (UnhandledKeyEventManager) r3.getTag(R.id.tag_unhandled_key_event_manager);
            if (r4 != null) goto L6;
            UnhandledKeyEventManager r5 = new UnhandledKeyEventManager();
            r3.setTag(R.id.tag_unhandled_key_event_manager, r5);
            return r5;
        L6:
            return r4;
        }

        @Nullable
        private View dispatchInOrder(View r5, KeyEvent r6) {
            WeakHashMap<View, Boolean> r3 = this.mViewsContainingListeners;
            if (r3 != null) goto L5;
        L18:
            return null;
        L5:
            if (r3.containsKey(r5) == false) goto L18;
            if ((r5 instanceof ViewGroup) == false) goto L16;
            ViewGroup r4 = (ViewGroup) r5;
            int r7 = r4.getChildCount() - 1;
        L10:
            if (r7 < 0) goto L16;
            View r8 = dispatchInOrder(r4.getChildAt(r7), r6);
            if (r8 != null) goto L13;
            r7 = r7 - 1;
            goto L10
        L13:
            return r8;
        L16:
            if (onUnhandledKeyEvent(r5, r6) == false) goto L18;
            return r5;
        }

        private SparseArray<WeakReference<View>> getCapturedKeys() {
            if (this.mCapturedKeys != null) goto L6;
            this.mCapturedKeys = new SparseArray();
        L6:
            return this.mCapturedKeys;
        }

        private boolean onUnhandledKeyEvent(@NonNull View r5, @NonNull KeyEvent r6) {
            ArrayList r3 = (ArrayList) r5.getTag(R.id.tag_unhandled_key_listeners);
            if (r3 == null) goto L10;
            int r4 = r3.size() - 1;
        L5:
            if (r4 < 0) goto L14;
            if (((OnUnhandledKeyEventListenerCompat) r3.get(r4)).onUnhandledKeyEvent(r5, r6) == true) goto L8;
            r4 = r4 - 1;
            goto L5
        L8:
            return true;
        L14:
            return false;
        L10:
            return false;
        }

        private void recalcViewsWithUnhandled() {
            WeakHashMap<View, Boolean> r3 = this.mViewsContainingListeners;
            if (r3 == null) goto L5;
            r3.clear();
        L5:
            ArrayList<WeakReference<View>> r4 = sViewsWithListeners;
            if (r4.isEmpty() == false) goto L8;
            return;
        L8:
            monitor-enter(r4);
        L12:
            th = move-exception;
            throw th;
        L10:
            if (this.mViewsContainingListeners != null) goto L14;
            this.mViewsContainingListeners = new WeakHashMap();     // Catch: Throwable -> L12
        L14:
            int r5 = r4.size() - 1;     // Catch: Throwable -> L12
        L15:
            if (r5 < 0) goto L24;
            ArrayList<WeakReference<View>> r6 = sViewsWithListeners;     // Catch: Throwable -> L12
            View r7 = r6.get(r5).get();     // Catch: Throwable -> L12
            if (r7 != null) goto L19;
            r6.remove(r5);     // Catch: Throwable -> L12
        L23:
            r5 = r5 - 1;     // Catch: Throwable -> L12
            goto L15
        L19:
            this.mViewsContainingListeners.put(r7, Boolean.TRUE);     // Catch: Throwable -> L12
            ViewParent r8 = r7.getParent();     // Catch: Throwable -> L12
        L21:
            if ((r8 instanceof View) == false) goto L23;
            this.mViewsContainingListeners.put((View) r8, Boolean.TRUE);     // Catch: Throwable -> L12
            r8 = r8.getParent();     // Catch: Throwable -> L12
            goto L21
        L24:
            monitor-exit(r4);     // Catch: Throwable -> L12
        }

        static void registerListeningView(View r3) {
            ArrayList<WeakReference<View>> r4 = sViewsWithListeners;
            monitor-enter(r4);
            Iterator<WeakReference<View>> r5 = r4.iterator();     // Catch: Throwable -> L11
        L6:
            if (r5.hasNext() == false) goto L13;
            if (r5.next().get() != r3) goto L6;
            monitor-exit(r4);     // Catch: Throwable -> L11
            return;
        L13:
            sViewsWithListeners.add(new WeakReference(r3));     // Catch: Throwable -> L11
            monitor-exit(r4);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            throw th;
        }

        static void unregisterListeningView(View r4) {
            ArrayList<WeakReference<View>> r3 = sViewsWithListeners;
            monitor-enter(r3);
            int r5 = 0;
        L19:
            ArrayList<WeakReference<View>> r6 = sViewsWithListeners;     // Catch: Throwable -> L12
            if (r5 >= r6.size()) goto L15;
            if (r6.get(r5).get() == r4) goto L9;
            r5 = r5 + 1;     // Catch: Throwable -> L12
            goto L19
        L9:
            r6.remove(r5);     // Catch: Throwable -> L12
            monitor-exit(r3);     // Catch: Throwable -> L12
            return;
        L15:
            monitor-exit(r3);     // Catch: Throwable -> L12
            return;
        L12:
            th = move-exception;
            throw th;
        }

        boolean dispatch(View r3, KeyEvent r4) {
            if (r4.getAction() != 0) goto L5;
            recalcViewsWithUnhandled();
        L5:
            View r5 = dispatchInOrder(r3, r4);
            if (r4.getAction() != 0) goto L12;
            int r6 = r4.getKeyCode();
            if (r5 == null) goto L12;
            if (KeyEvent.isModifierKey(r6) == true) goto L12;
            getCapturedKeys().put(r6, new WeakReference(r5));
        L12:
            if (r5 == null) goto L15;
            return true;
        L15:
            return false;
        }

        boolean preDispatch(KeyEvent r6) {
            WeakReference<KeyEvent> r3 = this.mLastDispatchedPreViewKeyEvent;
            if (r3 != null) goto L5;
        L7:
            this.mLastDispatchedPreViewKeyEvent = new WeakReference(r6);
            SparseArray<WeakReference<View>> r4 = getCapturedKeys();
            if (r6.getAction() != 1) goto L12;
            int r5 = r4.indexOfKey(r6.getKeyCode());
            if (r5 < 0) goto L12;
            WeakReference<View> r7 = r4.valueAt(r5);
            r4.removeAt(r5);
        L13:
            if (r7 != null) goto L15;
            r7 = r4.get(r6.getKeyCode());
        L15:
            if (r7 == null) goto L22;
            View r8 = r7.get();
            if (r8 != null) goto L19;
        L21:
            return true;
        L19:
            if (r8.isAttachedToWindow() == false) goto L21;
            onUnhandledKeyEvent(r8, r6);
            goto L21
        L22:
            return false;
        L12:
            r7 = null;
            goto L13
        L5:
            if (r3.get() != r6) goto L7;
            return false;
        }
    }

    static {
        ACCESSIBILITY_ACTIONS_RESOURCE_IDS = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR = new f0();
        sAccessibilityPaneVisibilityManager = new AccessibilityPaneVisibilityManager();
    }

    @Deprecated
    protected ViewCompat() {
    }

    public static /* synthetic */ ContentInfoCompat a(ContentInfoCompat r3) {
        return r3;
    }

    private static AccessibilityViewProperty<Boolean> accessibilityHeadingProperty() {
        final int r3 = R.id.tag_accessibility_heading;
        final Class<Boolean> r4 = Boolean.class;
        final int r5 = 28;
        return new AnonymousClass4(r3, r4, r5);
    }

    public static int addAccessibilityAction(@NonNull View r3, @NonNull CharSequence r4, @NonNull AccessibilityViewCommand r5) {
        int r6 = getAvailableActionIdFromResources(r3, r4);
        if (r6 == (-1)) goto L5;
        addAccessibilityAction(r3, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(r6, r4, r5));
    L5:
        return r6;
    }

    public static void addKeyboardNavigationClusters(@NonNull View r3, @NonNull Collection<View> r4, int r5) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.addKeyboardNavigationClusters(r3, r4, r5);
        return;
    }

    public static void addOnUnhandledKeyEventListener(@NonNull View r3, @NonNull OnUnhandledKeyEventListenerCompat r4) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        Api28Impl.addOnUnhandledKeyEventListener(r3, r4);
        return;
    L6:
        ArrayList r5 = (ArrayList) r3.getTag(R.id.tag_unhandled_key_listeners);
        if (r5 != null) goto L9;
        r5 = new ArrayList();
        r3.setTag(R.id.tag_unhandled_key_listeners, r5);
    L9:
        r5.add(r4);
        if (r5.size() != 1) goto L13;
        UnhandledKeyEventManager.registerListeningView(r3);
        return;
    }

    @NonNull
    @Deprecated
    public static ViewPropertyAnimatorCompat animate(@NonNull View r3) {
        if (sViewPropertyAnimatorMap != null) goto L5;
        sViewPropertyAnimatorMap = new WeakHashMap();
    L5:
        ViewPropertyAnimatorCompat r4 = sViewPropertyAnimatorMap.get(r3);
        if (r4 != null) goto L9;
        ViewPropertyAnimatorCompat r5 = new ViewPropertyAnimatorCompat(r3);
        sViewPropertyAnimatorMap.put(r3, r5);
        return r5;
    L9:
        return r4;
    }

    private static void bindTempDetach() {
        sDispatchStartTemporaryDetach = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", null);     // Catch: NoSuchMethodException -> L5
        sDispatchFinishTemporaryDetach = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", null);     // Catch: NoSuchMethodException -> L5
    L7:
        sTempDetachBound = true;
        return;
    L5:
        e = move-exception;
        Log.e(TAG, "Couldn't find method", e);
        goto L7
    }

    @ReplaceWith(expression = "view.canScrollHorizontally(direction)")
    @Deprecated
    public static boolean canScrollHorizontally(View r3, int r4) {
        return r3.canScrollHorizontally(r4);
    }

    @ReplaceWith(expression = "view.canScrollVertically(direction)")
    @Deprecated
    public static boolean canScrollVertically(View r3, int r4) {
        return r3.canScrollVertically(r4);
    }

    public static void cancelDragAndDrop(@NonNull View r3) {
        Api24Impl.cancelDragAndDrop(r3);
    }

    @Deprecated
    public static int combineMeasuredStates(int r3, int r4) {
        return View.combineMeasuredStates(r3, r4);
    }

    private static void compatOffsetLeftAndRight(View r3, int r4) {
        r3.offsetLeftAndRight(r4);
        if (r3.getVisibility() != 0) goto L8;
        tickleInvalidationFlag(r3);
        Object r5 = r3.getParent();
        if ((r5 instanceof View) == false) goto L9;
        tickleInvalidationFlag((View) r5);
        return;
    L9:
        return;
    }

    private static void compatOffsetTopAndBottom(View r3, int r4) {
        r3.offsetTopAndBottom(r4);
        if (r3.getVisibility() != 0) goto L8;
        tickleInvalidationFlag(r3);
        Object r5 = r3.getParent();
        if ((r5 instanceof View) == false) goto L9;
        tickleInvalidationFlag((View) r5);
        return;
    L9:
        return;
    }

    @NonNull
    public static WindowInsetsCompat computeSystemWindowInsets(@NonNull View r3, @NonNull WindowInsetsCompat r4, @NonNull Rect r5) {
        return Api21Impl.computeSystemWindowInsets(r3, r4, r5);
    }

    @NonNull
    public static WindowInsetsCompat dispatchApplyWindowInsets(@NonNull View r3, @NonNull WindowInsetsCompat r4) {
        WindowInsets r5 = r4.toWindowInsets();
        if (r5 == null) goto L8;
        WindowInsets r6 = Api20Impl.dispatchApplyWindowInsets(r3, r5);
        if (r6.equals(r5) == true) goto L8;
        return WindowInsetsCompat.toWindowInsetsCompat(r6, r3);
    L8:
        return r4;
    }

    public static void dispatchFinishTemporaryDetach(@NonNull View r3) {
        Api24Impl.dispatchFinishTemporaryDetach(r3);
    }

    public static boolean dispatchNestedFling(@NonNull View r3, float r4, float r5, boolean r6) {
        return Api21Impl.dispatchNestedFling(r3, r4, r5, r6);
    }

    public static boolean dispatchNestedPreFling(@NonNull View r3, float r4, float r5) {
        return Api21Impl.dispatchNestedPreFling(r3, r4, r5);
    }

    public static boolean dispatchNestedPreScroll(@NonNull View r3, int r4, int r5, @Nullable int[] r6, @Nullable int[] r7) {
        return Api21Impl.dispatchNestedPreScroll(r3, r4, r5, r6, r7);
    }

    public static boolean dispatchNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, @Nullable int[] r8) {
        return Api21Impl.dispatchNestedScroll(r3, r4, r5, r6, r7, r8);
    }

    public static void dispatchStartTemporaryDetach(@NonNull View r3) {
        Api24Impl.dispatchStartTemporaryDetach(r3);
    }

    @UiThread
    static boolean dispatchUnhandledKeyEventBeforeCallback(View r3, KeyEvent r4) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return false;
    L7:
        return UnhandledKeyEventManager.at(r3).dispatch(r3, r4);
    }

    @UiThread
    static boolean dispatchUnhandledKeyEventBeforeHierarchy(View r3, KeyEvent r4) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return false;
    L7:
        return UnhandledKeyEventManager.at(r3).preDispatch(r4);
    }

    public static void enableAccessibleClickableSpanSupport(@NonNull View r3) {
        ensureAccessibilityDelegateCompat(r3);
    }

    static void ensureAccessibilityDelegateCompat(@NonNull View r3) {
        AccessibilityDelegateCompat r4 = getAccessibilityDelegate(r3);
        if (r4 != null) goto L5;
        r4 = new AccessibilityDelegateCompat();
    L5:
        setAccessibilityDelegate(r3, r4);
    }

    @Deprecated
    public static int generateViewId() {
        return View.generateViewId();
    }

    @Nullable
    public static AccessibilityDelegateCompat getAccessibilityDelegate(@NonNull View r3) {
        View.AccessibilityDelegate r4 = getAccessibilityDelegateInternal(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        if ((r4 instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter) == false) goto L11;
        return ((AccessibilityDelegateCompat.AccessibilityDelegateAdapter) r4).mCompat;
    L11:
        return new AccessibilityDelegateCompat(r4);
    }

    @Nullable
    private static View.AccessibilityDelegate getAccessibilityDelegateInternal(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return Api29Impl.getAccessibilityDelegate(r3);
    L7:
        return getAccessibilityDelegateThroughReflection(r3);
    }

    @Nullable
    private static View.AccessibilityDelegate getAccessibilityDelegateThroughReflection(@NonNull View r4) {
        if (sAccessibilityDelegateCheckFailed == false) goto L6;
        return null;
    L6:
        if (sAccessibilityDelegateField != null) goto L20;
        Field r3 = View.class.getDeclaredField("mAccessibilityDelegate");     // Catch: Throwable -> L9
        sAccessibilityDelegateField = r3;     // Catch: Throwable -> L9
        r3.setAccessible(true);     // Catch: Throwable -> L9
    L9:
        sAccessibilityDelegateCheckFailed = true;
        return null;
    L20:
        Object r5 = sAccessibilityDelegateField.get(r4);     // Catch: Throwable -> L16
        if ((r5 instanceof View.AccessibilityDelegate) == false) goto L15;
        return (View.AccessibilityDelegate) r5;
    L15:
        return null;
    L16:
        sAccessibilityDelegateCheckFailed = true;
        return null;
    }

    @ReplaceWith(expression = "view.getAccessibilityLiveRegion()")
    @Deprecated
    public static int getAccessibilityLiveRegion(@NonNull View r3) {
        return r3.getAccessibilityLiveRegion();
    }

    @Nullable
    public static AccessibilityNodeProviderCompat getAccessibilityNodeProvider(@NonNull View r3) {
        AccessibilityNodeProvider r4 = r3.getAccessibilityNodeProvider();
        if (r4 != null) goto L5;
        return null;
    L5:
        return new AccessibilityNodeProviderCompat(r4);
    }

    @Nullable
    @UiThread
    public static CharSequence getAccessibilityPaneTitle(@NonNull View r3) {
        return paneTitleProperty().get(r3);
    }

    private static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> getActionList(View r3) {
        ArrayList r4 = (ArrayList) r3.getTag(R.id.tag_accessibility_actions);
        if (r4 != null) goto L6;
        ArrayList r5 = new ArrayList();
        r3.setTag(R.id.tag_accessibility_actions, r5);
        return r5;
    L6:
        return r4;
    }

    @ReplaceWith(expression = "view.getAlpha()")
    @Deprecated
    public static float getAlpha(View r3) {
        return r3.getAlpha();
    }

    @Nullable
    public static AutofillIdCompat getAutofillId(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return null;
    L5:
        return AutofillIdCompat.toAutofillIdCompat(Api26Impl.getAutofillId(r3));
    }

    private static int getAvailableActionIdFromResources(View r8, @NonNull CharSequence r9) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> r10 = getActionList(r8);
        int r3 = 0;
    L4:
        if (r3 >= r10.size()) goto L10;
        if (TextUtils.equals(r9, r10.get(r3).getLabel()) == true) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r10.get(r3).getId();
    L10:
        int r4 = -1;
        int r5 = 0;
    L11:
        int[] r6 = ACCESSIBILITY_ACTIONS_RESOURCE_IDS;
        if (r5 >= r6.length) goto L25;
        if (r4 != (-1)) goto L25;
        int r7 = r6[r5];
        int r11 = 0;
        boolean r12 = true;
    L16:
        if (r11 >= r10.size()) goto L22;
        if (r10.get(r11).getId() == r7) goto L20;
        boolean r13 = true;
    L21:
        r12 = r12 & r13;
        r11 = r11 + 1;
        goto L16
    L20:
        r13 = false;
        goto L21
    L22:
        if (r12 == false) goto L24;
        r4 = r7;
    L24:
        r5 = r5 + 1;
    L25:
        return r4;
    }

    @Nullable
    public static ColorStateList getBackgroundTintList(@NonNull View r3) {
        return Api21Impl.getBackgroundTintList(r3);
    }

    @Nullable
    public static PorterDuff.Mode getBackgroundTintMode(@NonNull View r3) {
        return Api21Impl.getBackgroundTintMode(r3);
    }

    @Nullable
    @ReplaceWith(expression = "view.getClipBounds()")
    @Deprecated
    public static Rect getClipBounds(@NonNull View r3) {
        return r3.getClipBounds();
    }

    @Nullable
    public static ContentCaptureSessionCompat getContentCaptureSession(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 29) goto L9;
        ContentCaptureSession r4 = Api29Impl.getContentCaptureSession(r3);
        if (r4 != null) goto L8;
        return null;
    L8:
        return ContentCaptureSessionCompat.toContentCaptureSessionCompat(r4, r3);
    L9:
        return null;
    }

    @Nullable
    @ReplaceWith(expression = "view.getDisplay()")
    @Deprecated
    public static Display getDisplay(@NonNull View r3) {
        return r3.getDisplay();
    }

    public static float getElevation(@NonNull View r3) {
        return Api21Impl.getElevation(r3);
    }

    private static Rect getEmptyTempRect() {
        if (sThreadLocalRect != null) goto L5;
        sThreadLocalRect = new ThreadLocal();
    L5:
        Rect r3 = sThreadLocalRect.get();
        if (r3 != null) goto L8;
        r3 = new Rect();
        sThreadLocalRect.set(r3);
    L8:
        r3.setEmpty();
        return r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static OnReceiveContentViewBehavior getFallback(@NonNull View r3) {
        if ((r3 instanceof OnReceiveContentViewBehavior) == false) goto L7;
        return (OnReceiveContentViewBehavior) r3;
    L7:
        return NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR;
    }

    @ReplaceWith(expression = "view.getFitsSystemWindows()")
    @Deprecated
    public static boolean getFitsSystemWindows(@NonNull View r3) {
        return r3.getFitsSystemWindows();
    }

    @ReplaceWith(expression = "view.getImportantForAccessibility()")
    @Deprecated
    public static int getImportantForAccessibility(@NonNull View r3) {
        return r3.getImportantForAccessibility();
    }

    @SuppressLint({"InlinedApi"})
    public static int getImportantForAutofill(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return 0;
    L5:
        return Api26Impl.getImportantForAutofill(r3);
    }

    public static int getImportantForContentCapture(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return 0;
    L5:
        return Api30Impl.getImportantForContentCapture(r3);
    }

    @ReplaceWith(expression = "view.getLabelFor()")
    @Deprecated
    public static int getLabelFor(@NonNull View r3) {
        return r3.getLabelFor();
    }

    @ReplaceWith(expression = "view.getLayerType()")
    @Deprecated
    public static int getLayerType(View r3) {
        return r3.getLayerType();
    }

    @ReplaceWith(expression = "view.getLayoutDirection()")
    @Deprecated
    public static int getLayoutDirection(@NonNull View r3) {
        return r3.getLayoutDirection();
    }

    @Nullable
    @ReplaceWith(expression = "view.getMatrix()")
    @Deprecated
    public static Matrix getMatrix(View r3) {
        return r3.getMatrix();
    }

    @ReplaceWith(expression = "view.getMeasuredHeightAndState()")
    @Deprecated
    public static int getMeasuredHeightAndState(View r3) {
        return r3.getMeasuredHeightAndState();
    }

    @ReplaceWith(expression = "view.getMeasuredState()")
    @Deprecated
    public static int getMeasuredState(View r3) {
        return r3.getMeasuredState();
    }

    @ReplaceWith(expression = "view.getMeasuredWidthAndState()")
    @Deprecated
    public static int getMeasuredWidthAndState(View r3) {
        return r3.getMeasuredWidthAndState();
    }

    @ReplaceWith(expression = "view.getMinimumHeight()")
    @Deprecated
    public static int getMinimumHeight(@NonNull View r3) {
        return r3.getMinimumHeight();
    }

    @ReplaceWith(expression = "view.getMinimumWidth()")
    @Deprecated
    public static int getMinimumWidth(@NonNull View r3) {
        return r3.getMinimumWidth();
    }

    public static int getNextClusterForwardId(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return -1;
    L5:
        return Api26Impl.getNextClusterForwardId(r3);
    }

    @Nullable
    public static String[] getOnReceiveContentMimeTypes(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return Api31Impl.getReceiveContentMimeTypes(r3);
    L7:
        return (String[]) r3.getTag(R.id.tag_on_receive_content_mime_types);
    }

    @ReplaceWith(expression = "view.getOverScrollMode()")
    @Deprecated
    public static int getOverScrollMode(View r3) {
        return r3.getOverScrollMode();
    }

    @Px
    @ReplaceWith(expression = "view.getPaddingEnd()")
    @Deprecated
    public static int getPaddingEnd(@NonNull View r3) {
        return r3.getPaddingEnd();
    }

    @Px
    @ReplaceWith(expression = "view.getPaddingStart()")
    @Deprecated
    public static int getPaddingStart(@NonNull View r3) {
        return r3.getPaddingStart();
    }

    @Nullable
    @ReplaceWith(expression = "view.getParentForAccessibility()")
    @Deprecated
    public static ViewParent getParentForAccessibility(@NonNull View r3) {
        return r3.getParentForAccessibility();
    }

    @ReplaceWith(expression = "view.getPivotX()")
    @Deprecated
    public static float getPivotX(View r3) {
        return r3.getPivotX();
    }

    @ReplaceWith(expression = "view.getPivotY()")
    @Deprecated
    public static float getPivotY(View r3) {
        return r3.getPivotY();
    }

    @Nullable
    public static WindowInsetsCompat getRootWindowInsets(@NonNull View r3) {
        return Api23Impl.getRootWindowInsets(r3);
    }

    @ReplaceWith(expression = "view.getRotation()")
    @Deprecated
    public static float getRotation(View r3) {
        return r3.getRotation();
    }

    @ReplaceWith(expression = "view.getRotationX()")
    @Deprecated
    public static float getRotationX(View r3) {
        return r3.getRotationX();
    }

    @ReplaceWith(expression = "view.getRotationY()")
    @Deprecated
    public static float getRotationY(View r3) {
        return r3.getRotationY();
    }

    @ReplaceWith(expression = "view.getScaleX()")
    @Deprecated
    public static float getScaleX(View r3) {
        return r3.getScaleX();
    }

    @ReplaceWith(expression = "view.getScaleY()")
    @Deprecated
    public static float getScaleY(View r3) {
        return r3.getScaleY();
    }

    public static int getScrollIndicators(@NonNull View r3) {
        return Api23Impl.getScrollIndicators(r3);
    }

    @Nullable
    @UiThread
    public static CharSequence getStateDescription(@NonNull View r3) {
        return stateDescriptionProperty().get(r3);
    }

    @NonNull
    public static List<Rect> getSystemGestureExclusionRects(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return Api29Impl.getSystemGestureExclusionRects(r3);
    L7:
        return Collections.EMPTY_LIST;
    }

    @Nullable
    public static String getTransitionName(@NonNull View r3) {
        return Api21Impl.getTransitionName(r3);
    }

    @ReplaceWith(expression = "view.getTranslationX()")
    @Deprecated
    public static float getTranslationX(View r3) {
        return r3.getTranslationX();
    }

    @ReplaceWith(expression = "view.getTranslationY()")
    @Deprecated
    public static float getTranslationY(View r3) {
        return r3.getTranslationY();
    }

    public static float getTranslationZ(@NonNull View r3) {
        return Api21Impl.getTranslationZ(r3);
    }

    @Nullable
    @Deprecated
    public static WindowInsetsControllerCompat getWindowInsetsController(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        Context r4 = r3.getContext();
    L8:
        if ((r4 instanceof ContextWrapper) == false) goto L17;
        if ((r4 instanceof Activity) == true) goto L11;
        r4 = ((ContextWrapper) r4).getBaseContext();
        goto L8
    L11:
        Window r5 = ((Activity) r4).getWindow();
        if (r5 != null) goto L14;
        return null;
    L14:
        return WindowCompat.getInsetsController(r5, r3);
    L17:
        return null;
    L5:
        return Api30Impl.getWindowInsetsController(r3);
    }

    @ReplaceWith(expression = "view.getWindowSystemUiVisibility()")
    @Deprecated
    public static int getWindowSystemUiVisibility(@NonNull View r3) {
        return r3.getWindowSystemUiVisibility();
    }

    @ReplaceWith(expression = "view.getX()")
    @Deprecated
    public static float getX(View r3) {
        return r3.getX();
    }

    @ReplaceWith(expression = "view.getY()")
    @Deprecated
    public static float getY(View r3) {
        return r3.getY();
    }

    public static float getZ(@NonNull View r3) {
        return Api21Impl.getZ(r3);
    }

    public static boolean hasAccessibilityDelegate(@NonNull View r3) {
        if (getAccessibilityDelegateInternal(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean hasExplicitFocusable(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.hasExplicitFocusable(r3);
    L7:
        return r3.hasFocusable();
    }

    public static boolean hasNestedScrollingParent(@NonNull View r3) {
        return Api21Impl.hasNestedScrollingParent(r3);
    }

    @ReplaceWith(expression = "view.hasOnClickListeners()")
    @Deprecated
    public static boolean hasOnClickListeners(@NonNull View r3) {
        return r3.hasOnClickListeners();
    }

    @ReplaceWith(expression = "view.hasOverlappingRendering()")
    @Deprecated
    public static boolean hasOverlappingRendering(@NonNull View r3) {
        return r3.hasOverlappingRendering();
    }

    @ReplaceWith(expression = "view.hasTransientState()")
    @Deprecated
    public static boolean hasTransientState(@NonNull View r3) {
        return r3.hasTransientState();
    }

    @UiThread
    public static boolean isAccessibilityHeading(@NonNull View r3) {
        Boolean r4 = accessibilityHeadingProperty().get(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @ReplaceWith(expression = "view.isAttachedToWindow()")
    @Deprecated
    public static boolean isAttachedToWindow(@NonNull View r3) {
        return r3.isAttachedToWindow();
    }

    public static boolean isFocusedByDefault(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return false;
    L5:
        return Api26Impl.isFocusedByDefault(r3);
    }

    public static boolean isImportantForAccessibility(@NonNull View r3) {
        return Api21Impl.isImportantForAccessibility(r3);
    }

    public static boolean isImportantForAutofill(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return true;
    L5:
        return Api26Impl.isImportantForAutofill(r3);
    }

    public static boolean isImportantForContentCapture(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return false;
    L5:
        return Api30Impl.isImportantForContentCapture(r3);
    }

    @ReplaceWith(expression = "view.isInLayout()")
    @Deprecated
    public static boolean isInLayout(@NonNull View r3) {
        return r3.isInLayout();
    }

    public static boolean isKeyboardNavigationCluster(@NonNull View r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return false;
    L5:
        return Api26Impl.isKeyboardNavigationCluster(r3);
    }

    @ReplaceWith(expression = "view.isLaidOut()")
    @Deprecated
    public static boolean isLaidOut(@NonNull View r3) {
        return r3.isLaidOut();
    }

    @ReplaceWith(expression = "view.isLayoutDirectionResolved()")
    @Deprecated
    public static boolean isLayoutDirectionResolved(@NonNull View r3) {
        return r3.isLayoutDirectionResolved();
    }

    public static boolean isNestedScrollingEnabled(@NonNull View r3) {
        return Api21Impl.isNestedScrollingEnabled(r3);
    }

    @ReplaceWith(expression = "view.isOpaque()")
    @Deprecated
    public static boolean isOpaque(View r3) {
        return r3.isOpaque();
    }

    @ReplaceWith(expression = "view.isPaddingRelative()")
    @Deprecated
    public static boolean isPaddingRelative(@NonNull View r3) {
        return r3.isPaddingRelative();
    }

    @UiThread
    public static boolean isScreenReaderFocusable(@NonNull View r3) {
        Boolean r4 = screenReaderFocusableProperty().get(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @ReplaceWith(expression = "view.jumpDrawablesToCurrentState()")
    @Deprecated
    public static void jumpDrawablesToCurrentState(View r3) {
        r3.jumpDrawablesToCurrentState();
    }

    @Nullable
    public static View keyboardNavigationClusterSearch(@NonNull View r3, @Nullable View r4, int r5) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return null;
    L5:
        return Api26Impl.keyboardNavigationClusterSearch(r3, r4, r5);
    }

    static void notifyViewAccessibilityStateChangedIfNeeded(View r4, int r5) {
        AccessibilityManager r3 = (AccessibilityManager) r4.getContext().getSystemService("accessibility");
        if (r3.isEnabled() == true) goto L6;
        return;
    L6:
        if (getAccessibilityPaneTitle(r4) != null) goto L8;
    L12:
        boolean r6 = false;
    L13:
        int r7 = 32;
        if (r4.getAccessibilityLiveRegion() != 0) goto L28;
        if (r6 == true) goto L28;
        if (r5 != 32) goto L21;
        AccessibilityEvent r8 = AccessibilityEvent.obtain();
        r4.onInitializeAccessibilityEvent(r8);
        r8.setEventType(32);
        r8.setContentChangeTypes(r5);
        r8.setSource(r4);
        r4.onPopulateAccessibilityEvent(r8);
        r8.getText().add(getAccessibilityPaneTitle(r4));
        r3.sendAccessibilityEvent(r8);
        return;
    L21:
        if (r4.getParent() != null) goto L37;
        return;
    L37:
        r4.getParent().notifySubtreeAccessibilityStateChanged(r4, r4, r5);     // Catch: AbstractMethodError -> L25
        return;
    L25:
        e = move-exception;
        Log.e(TAG, r4.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e);
        return;
    L28:
        AccessibilityEvent r9 = AccessibilityEvent.obtain();
        if (r6 == true) goto L32;
        r7 = 2048;
    L32:
        r9.setEventType(r7);
        r9.setContentChangeTypes(r5);
        if (r6 == false) goto L35;
        r9.getText().add(getAccessibilityPaneTitle(r4));
        setImportantForAccessibilityIfNeeded(r4);
    L35:
        r4.sendAccessibilityEventUnchecked(r9);
        return;
    L8:
        if (r4.isShown() == false) goto L12;
        if (r4.getWindowVisibility() != 0) goto L12;
        r6 = true;
        goto L13
    }

    public static void offsetLeftAndRight(@NonNull View r3, int r4) {
        r3.offsetLeftAndRight(r4);
    }

    public static void offsetTopAndBottom(@NonNull View r3, int r4) {
        r3.offsetTopAndBottom(r4);
    }

    @NonNull
    public static WindowInsetsCompat onApplyWindowInsets(@NonNull View r3, @NonNull WindowInsetsCompat r4) {
        WindowInsets r5 = r4.toWindowInsets();
        if (r5 == null) goto L8;
        WindowInsets r6 = Api20Impl.onApplyWindowInsets(r3, r5);
        if (r6.equals(r5) == true) goto L8;
        return WindowInsetsCompat.toWindowInsetsCompat(r6, r3);
    L8:
        return r4;
    }

    @ReplaceWith(expression = "v.onInitializeAccessibilityEvent(event)")
    @Deprecated
    public static void onInitializeAccessibilityEvent(View r3, AccessibilityEvent r4) {
        r3.onInitializeAccessibilityEvent(r4);
    }

    @ReplaceWith(expression = "v.onInitializeAccessibilityNodeInfo(info.unwrap())")
    @Deprecated
    public static void onInitializeAccessibilityNodeInfo(@NonNull View r3, @NonNull AccessibilityNodeInfoCompat r4) {
        r3.onInitializeAccessibilityNodeInfo(r4.unwrap());
    }

    @ReplaceWith(expression = "v.onPopulateAccessibilityEvent(event)")
    @Deprecated
    public static void onPopulateAccessibilityEvent(View r3, AccessibilityEvent r4) {
        r3.onPopulateAccessibilityEvent(r4);
    }

    private static AccessibilityViewProperty<CharSequence> paneTitleProperty() {
        final int r3 = R.id.tag_accessibility_pane_title;
        final int r4 = 8;
        final int r5 = 28;
        final Class<CharSequence> r6 = CharSequence.class;
        return new AnonymousClass2(r3, r6, r4, r5);
    }

    @ReplaceWith(expression = "view.performAccessibilityAction(action, arguments)")
    @Deprecated
    public static boolean performAccessibilityAction(@NonNull View r3, int r4, @Nullable Bundle r5) {
        return r3.performAccessibilityAction(r4, r5);
    }

    public static boolean performHapticFeedback(@NonNull View r3, int r4) {
        int r5 = HapticFeedbackConstantsCompat.getFeedbackConstantOrFallback(r4);
        if (r5 != (-1)) goto L7;
        return false;
    L7:
        return r3.performHapticFeedback(r5);
    }

    @Nullable
    public static ContentInfoCompat performReceiveContent(@NonNull View r3, @NonNull ContentInfoCompat r4) {
        if (Log.isLoggable(TAG, 3) == false) goto L6;
        Log.d(TAG, "performReceiveContent: " + r4 + ", view=" + r3.getClass().getSimpleName() + "[" + r3.getId() + "]");
    L6:
        if (Build.VERSION.SDK_INT >= 31) goto L8;
        OnReceiveContentListener r5 = (OnReceiveContentListener) r3.getTag(R.id.tag_on_receive_content_listener);
        if (r5 == null) goto L18;
        ContentInfoCompat r6 = r5.onReceiveContent(r3, r4);
        if (r6 != null) goto L16;
        return null;
    L16:
        return getFallback(r3).onReceiveContent(r6);
    L18:
        return getFallback(r3).onReceiveContent(r4);
    L8:
        return Api31Impl.performReceiveContent(r3, r4);
    }

    @ReplaceWith(expression = "view.postInvalidateOnAnimation()")
    @Deprecated
    public static void postInvalidateOnAnimation(@NonNull View r3) {
        r3.postInvalidateOnAnimation();
    }

    @ReplaceWith(expression = "view.postOnAnimation(action)")
    @Deprecated
    public static void postOnAnimation(@NonNull View r3, @NonNull Runnable r4) {
        r3.postOnAnimation(r4);
    }

    @ReplaceWith(expression = "view.postOnAnimationDelayed(action, delayMillis)")
    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void postOnAnimationDelayed(@NonNull View r3, @NonNull Runnable r4, long r5) {
        r3.postOnAnimationDelayed(r4, r5);
    }

    public static void removeAccessibilityAction(@NonNull View r3, int r4) {
        removeActionWithId(r4, r3);
        notifyViewAccessibilityStateChangedIfNeeded(r3, 0);
    }

    private static void removeActionWithId(int r3, View r4) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> r5 = getActionList(r4);
        int r6 = 0;
    L4:
        if (r6 >= r5.size()) goto L10;
        if (r5.get(r6).getId() == r3) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        r5.remove(r6);
        return;
    }

    public static void removeOnUnhandledKeyEventListener(@NonNull View r3, @NonNull OnUnhandledKeyEventListenerCompat r4) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        Api28Impl.removeOnUnhandledKeyEventListener(r3, r4);
        return;
    L6:
        ArrayList r5 = (ArrayList) r3.getTag(R.id.tag_unhandled_key_listeners);
        if (r5 == null) goto L12;
        r5.remove(r4);
        if (r5.size() != 0) goto L13;
        UnhandledKeyEventManager.unregisterListeningView(r3);
        return;
    L13:
        return;
    }

    public static void replaceAccessibilityAction(@NonNull View r3, @NonNull AccessibilityNodeInfoCompat.AccessibilityActionCompat r4, @Nullable CharSequence r5, @Nullable AccessibilityViewCommand r6) {
        if (r6 != null) goto L6;
        if (r5 != null) goto L6;
        removeAccessibilityAction(r3, r4.getId());
        return;
    L6:
        addAccessibilityAction(r3, r4.createReplacementAction(r5, r6));
    }

    public static void requestApplyInsets(@NonNull View r3) {
        Api20Impl.requestApplyInsets(r3);
    }

    @NonNull
    public static <T extends View> T requireViewById(@NonNull View r3, @IdRes int r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        T r5 = (T) r3.findViewById(r4);
        if (r5 == null) goto L10;
        return r5;
    L10:
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    L5:
        return (T) Api28Impl.requireViewById(r3, r4);
    }

    @Deprecated
    public static int resolveSizeAndState(int r3, int r4, int r5) {
        return View.resolveSizeAndState(r3, r4, r5);
    }

    public static boolean restoreDefaultFocus(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.restoreDefaultFocus(r3);
    L7:
        return r3.requestFocus();
    }

    public static void saveAttributeDataForStyleable(@NonNull View r3, @NonNull @SuppressLint({"ContextFirst"}) Context r4, @NonNull int[] r5, @Nullable AttributeSet r6, @NonNull TypedArray r7, int r8, int r9) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Api29Impl.saveAttributeDataForStyleable(r3, r4, r5, r6, r7, r8, r9);
        return;
    }

    private static AccessibilityViewProperty<Boolean> screenReaderFocusableProperty() {
        final int r3 = R.id.tag_screen_reader_focusable;
        final Class<Boolean> r4 = Boolean.class;
        final int r5 = 28;
        return new AnonymousClass1(r3, r4, r5);
    }

    public static void setAccessibilityDelegate(@NonNull View r3, @Nullable AccessibilityDelegateCompat r4) {
        if (r4 == null) goto L4;
    L6:
        setImportantForAccessibilityIfNeeded(r3);
        if (r4 != null) goto L9;
        View.AccessibilityDelegate r5 = null;
    L10:
        r3.setAccessibilityDelegate(r5);
        return;
    L9:
        r5 = r4.getBridge();
        goto L10
    L4:
        if ((getAccessibilityDelegateInternal(r3) instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter) == false) goto L6;
        r4 = new AccessibilityDelegateCompat();
        goto L6
    }

    @UiThread
    public static void setAccessibilityHeading(@NonNull View r3, boolean r4) {
        accessibilityHeadingProperty().set(r3, Boolean.valueOf(r4));
    }

    @ReplaceWith(expression = "view.setAccessibilityLiveRegion(mode)")
    @Deprecated
    public static void setAccessibilityLiveRegion(@NonNull View r3, int r4) {
        r3.setAccessibilityLiveRegion(r4);
    }

    @UiThread
    public static void setAccessibilityPaneTitle(@NonNull View r3, @Nullable CharSequence r4) {
        paneTitleProperty().set(r3, r4);
        if (r4 == null) goto L6;
        sAccessibilityPaneVisibilityManager.addAccessibilityPane(r3);
        return;
    L6:
        sAccessibilityPaneVisibilityManager.removeAccessibilityPane(r3);
    }

    @ReplaceWith(expression = "view.setActivated(activated)")
    @Deprecated
    public static void setActivated(View r3, boolean r4) {
        r3.setActivated(r4);
    }

    @ReplaceWith(expression = "view.setAlpha(value)")
    @Deprecated
    public static void setAlpha(View r3, @FloatRange(from = 0.0d, to = 1.0d) float r4) {
        r3.setAlpha(r4);
    }

    public static void setAutofillHints(@NonNull View r3, @Nullable String... r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setAutofillHints(r3, r4);
        return;
    }

    public static void setAutofillId(@NonNull View r3, @Nullable AutofillIdCompat r4) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        Api28Impl.setAutofillId(r3, r4);
        return;
    }

    @ReplaceWith(expression = "view.setBackground(background)")
    @Deprecated
    public static void setBackground(@NonNull View r3, @Nullable Drawable r4) {
        r3.setBackground(r4);
    }

    public static void setBackgroundTintList(@NonNull View r3, @Nullable ColorStateList r4) {
        Api21Impl.setBackgroundTintList(r3, r4);
    }

    public static void setBackgroundTintMode(@NonNull View r3, @Nullable PorterDuff.Mode r4) {
        Api21Impl.setBackgroundTintMode(r3, r4);
    }

    @SuppressLint({"BanUncheckedReflection"})
    @Deprecated
    public static void setChildrenDrawingOrderEnabled(ViewGroup r5, boolean r6) {
        if (sChildrenDrawingOrderMethod != null) goto L23;
        sChildrenDrawingOrderMethod = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L6
    L8:
        sChildrenDrawingOrderMethod.setAccessible(true);
    L6:
        e = move-exception;
        Log.e(TAG, "Unable to find childrenDrawingOrderEnabled", e);
    L23:
        sChildrenDrawingOrderMethod.invoke(r5, new Object[]{Boolean.valueOf(r6)});     // Catch: InvocationTargetException -> L11 IllegalArgumentException -> L13 IllegalAccessException -> L15
    L27:
        return;
    L15:
        e = move-exception;
        Log.e(TAG, "Unable to invoke childrenDrawingOrderEnabled", e);
        return;
    L13:
        e = move-exception;
        Log.e(TAG, "Unable to invoke childrenDrawingOrderEnabled", e);
        return;
    L11:
        e = move-exception;
        Log.e(TAG, "Unable to invoke childrenDrawingOrderEnabled", e);
    }

    @ReplaceWith(expression = "view.setClipBounds(clipBounds)")
    @Deprecated
    public static void setClipBounds(@NonNull View r3, @Nullable Rect r4) {
        r3.setClipBounds(r4);
    }

    public static void setContentCaptureSession(@NonNull View r3, @Nullable ContentCaptureSessionCompat r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Api29Impl.setContentCaptureSession(r3, r4);
        return;
    }

    public static void setElevation(@NonNull View r3, float r4) {
        Api21Impl.setElevation(r3, r4);
    }

    @ReplaceWith(expression = "view.setFitsSystemWindows(fitSystemWindows)")
    @Deprecated
    public static void setFitsSystemWindows(View r3, boolean r4) {
        r3.setFitsSystemWindows(r4);
    }

    public static void setFocusedByDefault(@NonNull View r3, boolean r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setFocusedByDefault(r3, r4);
        return;
    }

    @ReplaceWith(expression = "view.setHasTransientState(hasTransientState)")
    @Deprecated
    public static void setHasTransientState(@NonNull View r3, boolean r4) {
        r3.setHasTransientState(r4);
    }

    @ReplaceWith(expression = "view.setImportantForAccessibility(mode)")
    @UiThread
    @Deprecated
    public static void setImportantForAccessibility(@NonNull View r3, int r4) {
        r3.setImportantForAccessibility(r4);
    }

    private static void setImportantForAccessibilityIfNeeded(View r3) {
        if (r3.getImportantForAccessibility() != 0) goto L6;
        r3.setImportantForAccessibility(1);
        return;
    }

    public static void setImportantForAutofill(@NonNull View r3, int r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setImportantForAutofill(r3, r4);
        return;
    }

    public static void setImportantForContentCapture(@NonNull View r3, int r4) {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        Api30Impl.setImportantForContentCapture(r3, r4);
        return;
    }

    public static void setKeyboardNavigationCluster(@NonNull View r3, boolean r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setKeyboardNavigationCluster(r3, r4);
        return;
    }

    @ReplaceWith(expression = "view.setLabelFor(labeledId)")
    @Deprecated
    public static void setLabelFor(@NonNull View r3, @IdRes int r4) {
        r3.setLabelFor(r4);
    }

    @ReplaceWith(expression = "view.setLayerPaint(paint)")
    @Deprecated
    public static void setLayerPaint(@NonNull View r3, @Nullable Paint r4) {
        r3.setLayerPaint(r4);
    }

    @ReplaceWith(expression = "view.setLayerType(layerType, paint)")
    @Deprecated
    public static void setLayerType(View r3, int r4, Paint r5) {
        r3.setLayerType(r4, r5);
    }

    @ReplaceWith(expression = "view.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void setLayoutDirection(@NonNull View r3, int r4) {
        r3.setLayoutDirection(r4);
    }

    public static void setNestedScrollingEnabled(@NonNull View r3, boolean r4) {
        Api21Impl.setNestedScrollingEnabled(r3, r4);
    }

    public static void setNextClusterForwardId(@NonNull View r3, int r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setNextClusterForwardId(r3, r4);
        return;
    }

    public static void setOnApplyWindowInsetsListener(@NonNull View r3, @Nullable OnApplyWindowInsetsListener r4) {
        Api21Impl.setOnApplyWindowInsetsListener(r3, r4);
    }

    public static void setOnReceiveContentListener(@NonNull View r6, @Nullable String[] r7, @Nullable OnReceiveContentListener r8) {
        if (Build.VERSION.SDK_INT < 31) goto L6;
        Api31Impl.setOnReceiveContentListener(r6, r7, r8);
        return;
    L6:
        if (r7 != null) goto L8;
    L9:
        r7 = null;
    L10:
        boolean r3 = false;
        if (r8 == null) goto L16;
        if (r7 == null) goto L14;
        boolean r4 = true;
    L15:
        Preconditions.checkArgument(r4, "When the listener is set, MIME types must also be set");
        goto L16
    L14:
        r4 = false;
    L16:
        if (r7 == null) goto L24;
        int r5 = r7.length;
        int r9 = 0;
    L18:
        if (r9 >= r5) goto L23;
        if (r7[r9].startsWith(ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L21;
        r9 = r9 + 1;
        goto L18
    L21:
        r3 = true;
    L23:
        Preconditions.checkArgument(!r3, "A MIME type set here must not start with *: " + Arrays.toString(r7));
    L24:
        r6.setTag(R.id.tag_on_receive_content_mime_types, r7);
        r6.setTag(R.id.tag_on_receive_content_listener, r8);
        return;
    L8:
        if (r7.length != 0) goto L10;
        goto L9
    }

    @ReplaceWith(expression = "view.setOverScrollMode(overScrollMode)")
    @Deprecated
    public static void setOverScrollMode(View r3, int r4) {
        r3.setOverScrollMode(r4);
    }

    @ReplaceWith(expression = "view.setPaddingRelative(start, top, end, bottom)")
    @Deprecated
    public static void setPaddingRelative(@NonNull View r3, @Px int r4, @Px int r5, @Px int r6, @Px int r7) {
        r3.setPaddingRelative(r4, r5, r6, r7);
    }

    @ReplaceWith(expression = "view.setPivotX(value)")
    @Deprecated
    public static void setPivotX(View r3, float r4) {
        r3.setPivotX(r4);
    }

    @ReplaceWith(expression = "view.setPivotY(value)")
    @Deprecated
    public static void setPivotY(View r3, float r4) {
        r3.setPivotY(r4);
    }

    public static void setPointerIcon(@NonNull View r3, @Nullable PointerIconCompat r4) {
        if (r4 == null) goto L4;
        Object r5 = r4.getPointerIcon();
    L5:
        Api24Impl.setPointerIcon(r3, (PointerIcon) r5);
        return;
    L4:
        r5 = null;
        goto L5
    }

    @ReplaceWith(expression = "view.setRotation(value)")
    @Deprecated
    public static void setRotation(View r3, float r4) {
        r3.setRotation(r4);
    }

    @ReplaceWith(expression = "view.setRotationX(value)")
    @Deprecated
    public static void setRotationX(View r3, float r4) {
        r3.setRotationX(r4);
    }

    @ReplaceWith(expression = "view.setRotationY(value)")
    @Deprecated
    public static void setRotationY(View r3, float r4) {
        r3.setRotationY(r4);
    }

    @ReplaceWith(expression = "view.setSaveFromParentEnabled(enabled)")
    @Deprecated
    public static void setSaveFromParentEnabled(View r3, boolean r4) {
        r3.setSaveFromParentEnabled(r4);
    }

    @ReplaceWith(expression = "view.setScaleX(value)")
    @Deprecated
    public static void setScaleX(View r3, float r4) {
        r3.setScaleX(r4);
    }

    @ReplaceWith(expression = "view.setScaleY(value)")
    @Deprecated
    public static void setScaleY(View r3, float r4) {
        r3.setScaleY(r4);
    }

    @UiThread
    public static void setScreenReaderFocusable(@NonNull View r3, boolean r4) {
        screenReaderFocusableProperty().set(r3, Boolean.valueOf(r4));
    }

    public static void setScrollIndicators(@NonNull View r3, int r4) {
        Api23Impl.setScrollIndicators(r3, r4);
    }

    @UiThread
    public static void setStateDescription(@NonNull View r3, @Nullable CharSequence r4) {
        stateDescriptionProperty().set(r3, r4);
    }

    public static void setSystemGestureExclusionRects(@NonNull View r3, @NonNull List<Rect> r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Api29Impl.setSystemGestureExclusionRects(r3, r4);
        return;
    }

    public static void setTooltipText(@NonNull View r3, @Nullable CharSequence r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setTooltipText(r3, r4);
        return;
    }

    public static void setTransitionName(@NonNull View r3, @Nullable String r4) {
        Api21Impl.setTransitionName(r3, r4);
    }

    @ReplaceWith(expression = "view.setTranslationX(value)")
    @Deprecated
    public static void setTranslationX(View r3, float r4) {
        r3.setTranslationX(r4);
    }

    @ReplaceWith(expression = "view.setTranslationY(value)")
    @Deprecated
    public static void setTranslationY(View r3, float r4) {
        r3.setTranslationY(r4);
    }

    public static void setTranslationZ(@NonNull View r3, float r4) {
        Api21Impl.setTranslationZ(r3, r4);
    }

    public static void setWindowInsetsAnimationCallback(@NonNull View r3, @Nullable WindowInsetsAnimationCompat.Callback r4) {
        WindowInsetsAnimationCompat.setCallback(r3, r4);
    }

    @ReplaceWith(expression = "view.setX(value)")
    @Deprecated
    public static void setX(View r3, float r4) {
        r3.setX(r4);
    }

    @ReplaceWith(expression = "view.setY(value)")
    @Deprecated
    public static void setY(View r3, float r4) {
        r3.setY(r4);
    }

    public static void setZ(@NonNull View r3, float r4) {
        Api21Impl.setZ(r3, r4);
    }

    public static boolean startDragAndDrop(@NonNull View r3, @Nullable ClipData r4, @NonNull View.DragShadowBuilder r5, @Nullable Object r6, int r7) {
        return Api24Impl.startDragAndDrop(r3, r4, r5, r6, r7);
    }

    public static boolean startNestedScroll(@NonNull View r3, int r4) {
        return Api21Impl.startNestedScroll(r3, r4);
    }

    private static AccessibilityViewProperty<CharSequence> stateDescriptionProperty() {
        final int r3 = R.id.tag_state_description;
        final int r4 = 64;
        final int r5 = 30;
        final Class<CharSequence> r6 = CharSequence.class;
        return new AnonymousClass3(r3, r6, r4, r5);
    }

    public static void stopNestedScroll(@NonNull View r3) {
        Api21Impl.stopNestedScroll(r3);
    }

    private static void tickleInvalidationFlag(View r3) {
        float r4 = r3.getTranslationY();
        r3.setTranslationY(1.0f + r4);
        r3.setTranslationY(r4);
    }

    public static void updateDragShadow(@NonNull View r3, @NonNull View.DragShadowBuilder r4) {
        Api24Impl.updateDragShadow(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean dispatchNestedPreScroll(@NonNull View r3, int r4, int r5, @Nullable int[] r6, @Nullable int[] r7, int r8) {
        if ((r3 instanceof NestedScrollingChild2) == true) goto L5;
        if (r8 == 0) goto L8;
        return false;
    L8:
        return dispatchNestedPreScroll(r3, r4, r5, r6, r7);
    L5:
        return ((NestedScrollingChild2) r3).dispatchNestedPreScroll(r4, r5, r6, r7, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void dispatchNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, @Nullable int[] r8, int r9, @NonNull int[] r10) {
        if ((r3 instanceof NestedScrollingChild3) == false) goto L6;
        ((NestedScrollingChild3) r3).dispatchNestedScroll(r4, r5, r6, r7, r8, r9, r10);
        return;
    L6:
        dispatchNestedScroll(r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean hasNestedScrollingParent(@NonNull View r3, int r4) {
        if ((r3 instanceof NestedScrollingChild2) == false) goto L5;
        ((NestedScrollingChild2) r3).hasNestedScrollingParent(r4);
        return false;
    L5:
        if (r4 == 0) goto L7;
        return false;
    L7:
        return hasNestedScrollingParent(r3);
    }

    @ReplaceWith(expression = "view.postInvalidateOnAnimation(left, top, right, bottom)")
    @Deprecated
    public static void postInvalidateOnAnimation(@NonNull View r3, int r4, int r5, int r6, int r7) {
        r3.postInvalidateOnAnimation(r4, r5, r6, r7);
    }

    public static void setScrollIndicators(@NonNull View r3, int r4, int r5) {
        Api23Impl.setScrollIndicators(r3, r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean startNestedScroll(@NonNull View r3, int r4, int r5) {
        if ((r3 instanceof NestedScrollingChild2) == true) goto L5;
        if (r5 == 0) goto L8;
        return false;
    L8:
        return startNestedScroll(r3, r4);
    L5:
        return ((NestedScrollingChild2) r3).startNestedScroll(r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void stopNestedScroll(@NonNull View r3, int r4) {
        if ((r3 instanceof NestedScrollingChild2) == false) goto L6;
        ((NestedScrollingChild2) r3).stopNestedScroll(r4);
        return;
    L6:
        if (r4 != 0) goto L9;
        stopNestedScroll(r3);
        return;
    }

    public static boolean performHapticFeedback(@NonNull View r3, int r4, int r5) {
        int r6 = HapticFeedbackConstantsCompat.getFeedbackConstantOrFallback(r4);
        if (r6 != (-1)) goto L7;
        return false;
    L7:
        return r3.performHapticFeedback(r6, r5);
    }

    private static void addAccessibilityAction(@NonNull View r3, @NonNull AccessibilityNodeInfoCompat.AccessibilityActionCompat r4) {
        ensureAccessibilityDelegateCompat(r3);
        removeActionWithId(r4.getId(), r3);
        getActionList(r3).add(r4);
        notifyViewAccessibilityStateChangedIfNeeded(r3, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean dispatchNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, @Nullable int[] r8, int r9) {
        if ((r3 instanceof NestedScrollingChild2) == true) goto L5;
        if (r9 == 0) goto L8;
        return false;
    L8:
        return dispatchNestedScroll(r3, r4, r5, r6, r7, r8);
    L5:
        return ((NestedScrollingChild2) r3).dispatchNestedScroll(r4, r5, r6, r7, r8, r9);
    }
}
