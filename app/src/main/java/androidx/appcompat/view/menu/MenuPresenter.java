package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface MenuPresenter {

    public interface Callback {
        void onCloseMenu(@NonNull MenuBuilder r3, boolean r4);

        boolean onOpenSubMenu(@NonNull MenuBuilder r3);
    }

    boolean collapseItemActionView(MenuBuilder r3, MenuItemImpl r4);

    boolean expandItemActionView(MenuBuilder r3, MenuItemImpl r4);

    boolean flagActionItems();

    int getId();

    MenuView getMenuView(ViewGroup r3);

    void initForMenu(Context r3, MenuBuilder r4);

    void onCloseMenu(MenuBuilder r3, boolean r4);

    void onRestoreInstanceState(Parcelable r3);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(SubMenuBuilder r3);

    void setCallback(Callback r3);

    void updateMenuView(boolean r3);
}
