package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface DecorContentParent {
    boolean canShowOverflowMenu();

    void dismissPopups();

    CharSequence getTitle();

    boolean hasIcon();

    boolean hasLogo();

    boolean hideOverflowMenu();

    void initFeature(int r3);

    boolean isOverflowMenuShowPending();

    boolean isOverflowMenuShowing();

    void restoreToolbarHierarchyState(SparseArray<Parcelable> r3);

    void saveToolbarHierarchyState(SparseArray<Parcelable> r3);

    void setIcon(int r3);

    void setIcon(Drawable r3);

    void setLogo(int r3);

    void setMenu(Menu r3, MenuPresenter.Callback r4);

    void setMenuPrepared();

    void setUiOptions(int r3);

    void setWindowCallback(Window.Callback r3);

    void setWindowTitle(CharSequence r3);

    boolean showOverflowMenu();
}
