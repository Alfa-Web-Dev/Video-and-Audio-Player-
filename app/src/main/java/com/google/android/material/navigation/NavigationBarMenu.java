package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class NavigationBarMenu extends MenuBuilder {
    private final int maxItemCount;

    @NonNull
    private final Class<?> viewClass;

    public NavigationBarMenu(@NonNull Context r3, @NonNull Class<?> r4, int r5) {
        super(r3);
        this.viewClass = r4;
        this.maxItemCount = r5;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    @NonNull
    protected MenuItem addInternal(int r4, int r5, int r6, @NonNull CharSequence r7) {
        if ((size() + 1) > this.maxItemCount) goto L9;
        stopDispatchingItemsChanged();
        MenuItem r8 = super.addInternal(r4, r5, r6, r7);
        if ((r8 instanceof MenuItemImpl) == false) goto L7;
        ((MenuItemImpl) r8).setExclusiveCheckable(true);
    L7:
        startDispatchingItemsChanged();
        return r8;
    L9:
        String r9 = this.viewClass.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + r9 + " is " + this.maxItemCount + ". Limit can be checked with " + r9 + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    @NonNull
    public SubMenu addSubMenu(int r3, int r4, int r5, @NonNull CharSequence r6) {
        throw new UnsupportedOperationException(this.viewClass.getSimpleName() + " does not support submenus");
    }

    public int getMaxItemCount() {
        return this.maxItemCount;
    }
}
