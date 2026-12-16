package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class SubMenuBuilder extends MenuBuilder implements SubMenu {
    private MenuItemImpl mItem;
    private MenuBuilder mParentMenu;

    public SubMenuBuilder(Context r3, MenuBuilder r4, MenuItemImpl r5) {
        super(r3);
        this.mParentMenu = r4;
        this.mItem = r5;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public boolean collapseItemActionView(MenuItemImpl r3) {
        return this.mParentMenu.collapseItemActionView(r3);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    boolean dispatchMenuItemSelected(@NonNull MenuBuilder r3, @NonNull MenuItem r4) {
        if (super.dispatchMenuItemSelected(r3, r4) == false) goto L5;
        return true;
    L5:
        if (this.mParentMenu.dispatchMenuItemSelected(r3, r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public boolean expandItemActionView(MenuItemImpl r3) {
        return this.mParentMenu.expandItemActionView(r3);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public String getActionViewStatesKey() {
        MenuItemImpl r3 = this.mItem;
        if (r3 == null) goto L5;
        int r4 = r3.getItemId();
    L6:
        if (r4 != 0) goto L10;
        return null;
    L10:
        return super.getActionViewStatesKey() + ":" + r4;
    L5:
        r4 = 0;
        goto L6
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.mItem;
    }

    public Menu getParentMenu() {
        return this.mParentMenu;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public MenuBuilder getRootMenu() {
        return this.mParentMenu.getRootMenu();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public boolean isGroupDividerEnabled() {
        return this.mParentMenu.isGroupDividerEnabled();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public boolean isQwertyMode() {
        return this.mParentMenu.isQwertyMode();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public boolean isShortcutsVisible() {
        return this.mParentMenu.isShortcutsVisible();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public void setCallback(MenuBuilder.Callback r3) {
        this.mParentMenu.setCallback(r3);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, androidx.core.internal.view.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean r3) {
        this.mParentMenu.setGroupDividerEnabled(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable r3) {
        return (SubMenu) super.setHeaderIconInt(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence r3) {
        return (SubMenu) super.setHeaderTitleInt(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View r3) {
        return (SubMenu) super.setHeaderViewInt(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable r3) {
        this.mItem.setIcon(r3);
        return this;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean r3) {
        this.mParentMenu.setQwertyMode(r3);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public void setShortcutsVisible(boolean r3) {
        this.mParentMenu.setShortcutsVisible(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int r3) {
        return (SubMenu) super.setHeaderIconInt(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int r3) {
        return (SubMenu) super.setHeaderTitleInt(r3);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int r3) {
        this.mItem.setIcon(r3);
        return this;
    }
}
