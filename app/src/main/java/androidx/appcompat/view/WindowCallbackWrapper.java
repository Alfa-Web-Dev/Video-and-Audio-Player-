package androidx.appcompat.view;

import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class WindowCallbackWrapper implements Window.Callback {
    final Window.Callback mWrapped;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        @DoNotInline
        static boolean onSearchRequested(Window.Callback r3, SearchEvent r4) {
            return r3.onSearchRequested(r4);
        }

        @DoNotInline
        static android.view.ActionMode onWindowStartingActionMode(Window.Callback r3, android.view.ActionMode.Callback r4, int r5) {
            return r3.onWindowStartingActionMode(r4, r5);
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        @DoNotInline
        static void onProvideKeyboardShortcuts(Window.Callback r3, List<KeyboardShortcutGroup> r4, Menu r5, int r6) {
            r3.onProvideKeyboardShortcuts(r4, r5, r6);
        }
    }

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        @DoNotInline
        static void onPointerCaptureChanged(Window.Callback r3, boolean r4) {
            r3.onPointerCaptureChanged(r4);
        }
    }

    public WindowCallbackWrapper(Window.Callback r3) {
        if (r3 == null) goto L7;
        this.mWrapped = r3;
        return;
    L7:
        throw new IllegalArgumentException("Window callback may not be null");
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent r3) {
        return this.mWrapped.dispatchGenericMotionEvent(r3);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r3) {
        return this.mWrapped.dispatchKeyEvent(r3);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent r3) {
        return this.mWrapped.dispatchKeyShortcutEvent(r3);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r3) {
        return this.mWrapped.dispatchPopulateAccessibilityEvent(r3);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent r3) {
        return this.mWrapped.dispatchTouchEvent(r3);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent r3) {
        return this.mWrapped.dispatchTrackballEvent(r3);
    }

    public final Window.Callback getWrapped() {
        return this.mWrapped;
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(android.view.ActionMode r3) {
        this.mWrapped.onActionModeFinished(r3);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(android.view.ActionMode r3) {
        this.mWrapped.onActionModeStarted(r3);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.mWrapped.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.mWrapped.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int r3, Menu r4) {
        return this.mWrapped.onCreatePanelMenu(r3, r4);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int r3) {
        return this.mWrapped.onCreatePanelView(r3);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mWrapped.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int r3, MenuItem r4) {
        return this.mWrapped.onMenuItemSelected(r3, r4);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int r3, Menu r4) {
        return this.mWrapped.onMenuOpened(r3, r4);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int r3, Menu r4) {
        this.mWrapped.onPanelClosed(r3, r4);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(26)
    public void onPointerCaptureChanged(boolean r3) {
        Api26Impl.onPointerCaptureChanged(this.mWrapped, r3);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int r3, View r4, Menu r5) {
        return this.mWrapped.onPreparePanel(r3, r4, r5);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(24)
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> r3, Menu r4, int r5) {
        Api24Impl.onProvideKeyboardShortcuts(this.mWrapped, r3, r4, r5);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(23)
    public boolean onSearchRequested(SearchEvent r3) {
        return Api23Impl.onSearchRequested(this.mWrapped, r3);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams r3) {
        this.mWrapped.onWindowAttributesChanged(r3);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean r3) {
        this.mWrapped.onWindowFocusChanged(r3);
    }

    @Override // android.view.Window.Callback
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback r3) {
        return this.mWrapped.onWindowStartingActionMode(r3);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.mWrapped.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    @RequiresApi(23)
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback r3, int r4) {
        return Api23Impl.onWindowStartingActionMode(this.mWrapped, r3, r4);
    }
}
