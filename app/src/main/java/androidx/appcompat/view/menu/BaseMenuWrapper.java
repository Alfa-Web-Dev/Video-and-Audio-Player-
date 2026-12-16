package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseMenuWrapper {
    final Context mContext;
    private SimpleArrayMap<SupportMenuItem, MenuItem> mMenuItems;
    private SimpleArrayMap<SupportSubMenu, SubMenu> mSubMenus;

    BaseMenuWrapper(Context r3) {
        this.mContext = r3;
    }

    final MenuItem getMenuItemWrapper(MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L11;
        SupportMenuItem r4 = (SupportMenuItem) r3;
        if (this.mMenuItems != null) goto L7;
        this.mMenuItems = new SimpleArrayMap();
    L7:
        MenuItem r5 = this.mMenuItems.get(r4);
        if (r5 != null) goto L12;
        MenuItemWrapperICS r6 = new MenuItemWrapperICS(this.mContext, r4);
        this.mMenuItems.put(r4, r6);
        return r6;
    L12:
        return r5;
    L11:
        return r3;
    }

    final SubMenu getSubMenuWrapper(SubMenu r3) {
        if ((r3 instanceof SupportSubMenu) == false) goto L11;
        SupportSubMenu r4 = (SupportSubMenu) r3;
        if (this.mSubMenus != null) goto L7;
        this.mSubMenus = new SimpleArrayMap();
    L7:
        SubMenu r5 = this.mSubMenus.get(r4);
        if (r5 != null) goto L12;
        SubMenuWrapperICS r6 = new SubMenuWrapperICS(this.mContext, r4);
        this.mSubMenus.put(r4, r6);
        return r6;
    L12:
        return r5;
    L11:
        return r3;
    }

    final void internalClear() {
        SimpleArrayMap<SupportMenuItem, MenuItem> r3 = this.mMenuItems;
        if (r3 == null) goto L5;
        r3.clear();
    L5:
        SimpleArrayMap<SupportSubMenu, SubMenu> r4 = this.mSubMenus;
        if (r4 == null) goto L9;
        r4.clear();
        return;
    }

    final void internalRemoveGroup(int r3) {
        if (this.mMenuItems == null) goto L12;
        int r4 = 0;
    L7:
        if (r4 >= this.mMenuItems.size()) goto L16;
        if (this.mMenuItems.keyAt(r4).getGroupId() != r3) goto L11;
        this.mMenuItems.removeAt(r4);
        r4 = r4 - 1;
    L11:
        r4 = r4 + 1;
        goto L7
    L16:
        return;
    }

    final void internalRemoveItem(int r3) {
        if (this.mMenuItems == null) goto L13;
        int r4 = 0;
    L7:
        if (r4 >= this.mMenuItems.size()) goto L16;
        if (this.mMenuItems.keyAt(r4).getItemId() == r3) goto L10;
        r4 = r4 + 1;
        goto L7
    L10:
        this.mMenuItems.removeAt(r4);
        return;
    L16:
        return;
    }
}
