package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class SoftwareKeyboardControllerCompat {
    private final Impl mImpl;

    private static class Impl {
        Impl() {
        }

        void hide() {
        }

        void show() {
        }
    }

    @RequiresApi(20)
    private static class Impl20 extends Impl {

        @Nullable
        private final View mView;

        Impl20(@Nullable View r3) {
            this.mView = r3;
        }

        public static /* synthetic */ void a(View r3) {
            ((InputMethodManager) r3.getContext().getSystemService("input_method")).showSoftInput(r3, 0);
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void hide() {
            View r3 = this.mView;
            if (r3 == null) goto L6;
            ((InputMethodManager) r3.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
            return;
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void show() {
            final View r3 = this.mView;
            if (r3 != null) goto L6;
            return;
        L6:
            if (r3.isInEditMode() == false) goto L8;
        L11:
            r3.requestFocus();
        L12:
            if (r3 != null) goto L14;
            r3 = this.mView.getRootView().findViewById(R.id.content);
        L14:
            if (r3 != null) goto L16;
            return;
        L16:
            if (r3.hasWindowFocus() == false) goto L20;
            r3.post(new x(r3));
            return;
        L20:
            return;
        L8:
            if (r3.onCheckIsTextEditor() == true) goto L11;
            r3 = r3.getRootView().findFocus();
            goto L12
        }
    }

    @RequiresApi(30)
    private static class Impl30 extends Impl20 {

        @Nullable
        private View mView;

        @Nullable
        private WindowInsetsController mWindowInsetsController;

        Impl30(@NonNull View r3) {
            super(r3);
            this.mView = r3;
        }

        public static /* synthetic */ void b(AtomicBoolean r3, WindowInsetsController r4, int r5) {
            if ((r5 & 8) == 0) goto L5;
            boolean r6 = true;
        L6:
            r3.set(r6);
            return;
        L5:
            r6 = false;
            goto L6
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void hide() {
            WindowInsetsController r3 = this.mWindowInsetsController;
            if (r3 != null) goto L9;
            View r4 = this.mView;
            if (r4 == null) goto L8;
            r3 = y.a(r4);
            goto L9
        L8:
            r3 = null;
        L9:
            if (r3 == null) goto L17;
            final AtomicBoolean r5 = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener r6 = new e0(r5);
            b0.a(r3, r6);
            if (r5.get() == true) goto L15;
            View r7 = this.mView;
            if (r7 == null) goto L15;
            ((InputMethodManager) r7.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
        L15:
            c0.a(r3, r6);
            d0.a(r3, z.a());
            return;
        L17:
            super.hide();
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void show() {
            View r3 = this.mView;
            if (r3 != null) goto L5;
        L7:
            WindowInsetsController r4 = this.mWindowInsetsController;
            if (r4 != null) goto L14;
            View r5 = this.mView;
            if (r5 == null) goto L13;
            r4 = y.a(r5);
            goto L14
        L13:
            r4 = null;
        L14:
            if (r4 == null) goto L16;
            a0.a(r4, z.a());
        L16:
            super.show();
            return;
        L5:
            if (Build.VERSION.SDK_INT >= 33) goto L7;
            ((InputMethodManager) r3.getContext().getSystemService("input_method")).isActive();
            goto L7
        }

        Impl30(@Nullable WindowInsetsController r3) {
            super(null);
            this.mWindowInsetsController = r3;
        }
    }

    public SoftwareKeyboardControllerCompat(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        this.mImpl = new Impl30(r3);
        return;
    L6:
        this.mImpl = new Impl20(r3);
    }

    public void hide() {
        this.mImpl.hide();
    }

    public void show() {
        this.mImpl.show();
    }

    @RequiresApi(30)
    @Deprecated
    SoftwareKeyboardControllerCompat(@NonNull WindowInsetsController r3) {
        this.mImpl = new Impl30(r3);
    }
}
