package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.internal.view.SupportSubMenu;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class SubMenuWrapperICS extends MenuWrapperICS implements SubMenu {
    private final SupportSubMenu mSubMenu;

    SubMenuWrapperICS(Context r3, SupportSubMenu r4) {
        super(r3, r4);
        this.mSubMenu = r4;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.mSubMenu.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return getMenuItemWrapper(this.mSubMenu.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int r3) {
        this.mSubMenu.setHeaderIcon(r3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int r3) {
        this.mSubMenu.setHeaderTitle(r3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View r3) {
        this.mSubMenu.setHeaderView(r3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int r3) {
        this.mSubMenu.setIcon(r3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable r3) {
        this.mSubMenu.setHeaderIcon(r3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence r3) {
        this.mSubMenu.setHeaderTitle(r3);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable r3) {
        this.mSubMenu.setIcon(r3);
        return this;
    }
}
