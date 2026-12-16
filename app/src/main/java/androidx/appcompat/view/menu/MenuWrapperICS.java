package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.RestrictTo;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class MenuWrapperICS extends BaseMenuWrapper implements Menu {
    private final SupportMenu mWrappedObject;

    public MenuWrapperICS(Context r3, SupportMenu r4) {
        super(r3);
        if (r4 == null) goto L7;
        this.mWrappedObject = r4;
        return;
    L7:
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence r3) {
        return getMenuItemWrapper(this.mWrappedObject.add(r3));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int r12, int r13, int r14, ComponentName r15, Intent[] r16, Intent r17, int r18, MenuItem[] r19) {
        if (r19 == null) goto L6;
        MenuItem[] r3 = new MenuItem[r19.length];
    L5:
        MenuItem[] r10 = r3;
        int r110 = this.mWrappedObject.addIntentOptions(r12, r13, r14, r15, r16, r17, r18, r10);
        if (r10 == null) goto L12;
        int r111 = r10.length;
        int r112 = 0;
    L10:
        if (r112 >= r111) goto L12;
        r19[r112] = getMenuItemWrapper(r10[r112]);
        r112 = r112 + 1;
    L12:
        return r110;
    L6:
        r3 = null;
        goto L5
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence r3) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(r3));
    }

    @Override // android.view.Menu
    public void clear() {
        internalClear();
        this.mWrappedObject.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.mWrappedObject.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int r3) {
        return getMenuItemWrapper(this.mWrappedObject.findItem(r3));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int r3) {
        return getMenuItemWrapper(this.mWrappedObject.getItem(r3));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.mWrappedObject.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int r3, KeyEvent r4) {
        return this.mWrappedObject.isShortcutKey(r3, r4);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int r3, int r4) {
        return this.mWrappedObject.performIdentifierAction(r3, r4);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int r3, KeyEvent r4, int r5) {
        return this.mWrappedObject.performShortcut(r3, r4, r5);
    }

    @Override // android.view.Menu
    public void removeGroup(int r3) {
        internalRemoveGroup(r3);
        this.mWrappedObject.removeGroup(r3);
    }

    @Override // android.view.Menu
    public void removeItem(int r3) {
        internalRemoveItem(r3);
        this.mWrappedObject.removeItem(r3);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int r3, boolean r4, boolean r5) {
        this.mWrappedObject.setGroupCheckable(r3, r4, r5);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int r3, boolean r4) {
        this.mWrappedObject.setGroupEnabled(r3, r4);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int r3, boolean r4) {
        this.mWrappedObject.setGroupVisible(r3, r4);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean r3) {
        this.mWrappedObject.setQwertyMode(r3);
    }

    @Override // android.view.Menu
    public int size() {
        return this.mWrappedObject.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int r3) {
        return getMenuItemWrapper(this.mWrappedObject.add(r3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int r3) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(r3));
    }

    @Override // android.view.Menu
    public MenuItem add(int r3, int r4, int r5, CharSequence r6) {
        return getMenuItemWrapper(this.mWrappedObject.add(r3, r4, r5, r6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int r3, int r4, int r5, CharSequence r6) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(r3, r4, r5, r6));
    }

    @Override // android.view.Menu
    public MenuItem add(int r3, int r4, int r5, int r6) {
        return getMenuItemWrapper(this.mWrappedObject.add(r3, r4, r5, r6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int r3, int r4, int r5, int r6) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(r3, r4, r5, r6));
    }
}
