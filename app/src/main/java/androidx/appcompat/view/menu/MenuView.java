package androidx.appcompat.view.menu;

import android.graphics.drawable.Drawable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface MenuView {

    public interface ItemView {
        MenuItemImpl getItemData();

        void initialize(MenuItemImpl r3, int r4);

        boolean prefersCondensedTitle();

        void setCheckable(boolean r3);

        void setChecked(boolean r3);

        void setEnabled(boolean r3);

        void setIcon(Drawable r3);

        void setShortcut(boolean r3, char r4);

        void setTitle(CharSequence r3);

        boolean showsIcon();
    }

    int getWindowAnimations();

    void initialize(MenuBuilder r3);
}
