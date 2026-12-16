package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class MenuItemWrapperICS extends BaseMenuWrapper implements MenuItem {
    static final String LOG_TAG = "MenuItemWrapper";
    private Method mSetExclusiveCheckableMethod;
    private final SupportMenuItem mWrappedObject;

    private class ActionProviderWrapper extends ActionProvider implements android.view.ActionProvider.VisibilityListener {
        private final android.view.ActionProvider mInner;
        private ActionProvider.VisibilityListener mListener;
        final /* synthetic */ MenuItemWrapperICS this$0;

        ActionProviderWrapper(MenuItemWrapperICS r3, Context r4, android.view.ActionProvider r5) {
            this.this$0 = r3;
            super(r4);
            this.mInner = r5;
        }

        static /* synthetic */ android.view.ActionProvider access$000(ActionProviderWrapper r3) {
            return r3.mInner;
        }

        @Override // androidx.core.view.ActionProvider
        public boolean hasSubMenu() {
            return this.mInner.hasSubMenu();
        }

        @Override // androidx.core.view.ActionProvider
        public boolean isVisible() {
            return this.mInner.isVisible();
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean r3) {
            ActionProvider.VisibilityListener r4 = this.mListener;
            if (r4 == null) goto L6;
            r4.onActionProviderVisibilityChanged(r3);
            return;
        }

        @Override // androidx.core.view.ActionProvider
        public View onCreateActionView(MenuItem r3) {
            return this.mInner.onCreateActionView(r3);
        }

        @Override // androidx.core.view.ActionProvider
        public boolean onPerformDefaultAction() {
            return this.mInner.onPerformDefaultAction();
        }

        @Override // androidx.core.view.ActionProvider
        public void onPrepareSubMenu(SubMenu r3) {
            this.mInner.onPrepareSubMenu(this.this$0.getSubMenuWrapper(r3));
        }

        @Override // androidx.core.view.ActionProvider
        public boolean overridesItemVisibility() {
            return this.mInner.overridesItemVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        public void refreshVisibility() {
            this.mInner.refreshVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        public void setVisibilityListener(ActionProvider.VisibilityListener r3) {
            this.mListener = r3;
            android.view.ActionProvider r4 = this.mInner;
            if (r3 == null) goto L5;
            ActionProviderWrapper r5 = this;
        L6:
            r4.setVisibilityListener(r5);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // androidx.core.view.ActionProvider
        @NonNull
        public View onCreateActionView() {
            return this.mInner.onCreateActionView();
        }
    }

    static class CollapsibleActionViewWrapper extends FrameLayout implements CollapsibleActionView {
        final android.view.CollapsibleActionView mWrappedView;

        /* JADX WARN: Multi-variable type inference failed */
        CollapsibleActionViewWrapper(View r3) {
            super(r3.getContext());
            this.mWrappedView = (android.view.CollapsibleActionView) r3;
            addView(r3);
        }

        View getWrappedView() {
            return (View) this.mWrappedView;
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        public void onActionViewCollapsed() {
            this.mWrappedView.onActionViewCollapsed();
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        public void onActionViewExpanded() {
            this.mWrappedView.onActionViewExpanded();
        }
    }

    private class OnActionExpandListenerWrapper implements MenuItem.OnActionExpandListener {
        private final MenuItem.OnActionExpandListener mObject;
        final /* synthetic */ MenuItemWrapperICS this$0;

        OnActionExpandListenerWrapper(MenuItemWrapperICS r3, MenuItem.OnActionExpandListener r4) {
            this.this$0 = r3;
            this.mObject = r4;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem r3) {
            return this.mObject.onMenuItemActionCollapse(this.this$0.getMenuItemWrapper(r3));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem r3) {
            return this.mObject.onMenuItemActionExpand(this.this$0.getMenuItemWrapper(r3));
        }
    }

    private class OnMenuItemClickListenerWrapper implements MenuItem.OnMenuItemClickListener {
        private final MenuItem.OnMenuItemClickListener mObject;
        final /* synthetic */ MenuItemWrapperICS this$0;

        OnMenuItemClickListenerWrapper(MenuItemWrapperICS r3, MenuItem.OnMenuItemClickListener r4) {
            this.this$0 = r3;
            this.mObject = r4;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem r3) {
            return this.mObject.onMenuItemClick(this.this$0.getMenuItemWrapper(r3));
        }
    }

    public MenuItemWrapperICS(Context r3, SupportMenuItem r4) {
        super(r3);
        if (r4 == null) goto L7;
        this.mWrappedObject = r4;
        return;
    L7:
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.mWrappedObject.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.mWrappedObject.expandActionView();
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        ActionProvider r3 = this.mWrappedObject.getSupportActionProvider();
        if ((r3 instanceof ActionProviderWrapper) == true) goto L5;
        return null;
    L5:
        return ActionProviderWrapper.access$000((ActionProviderWrapper) r3);
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View r3 = this.mWrappedObject.getActionView();
        if ((r3 instanceof CollapsibleActionViewWrapper) == true) goto L5;
        return r3;
    L5:
        return ((CollapsibleActionViewWrapper) r3).getWrappedView();
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.mWrappedObject.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.mWrappedObject.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.mWrappedObject.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.mWrappedObject.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.mWrappedObject.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.mWrappedObject.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.mWrappedObject.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.mWrappedObject.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.mWrappedObject.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.mWrappedObject.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.mWrappedObject.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.mWrappedObject.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.mWrappedObject.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return getSubMenuWrapper(this.mWrappedObject.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.mWrappedObject.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.mWrappedObject.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.mWrappedObject.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.mWrappedObject.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.mWrappedObject.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.mWrappedObject.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.mWrappedObject.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.mWrappedObject.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.mWrappedObject.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider r3) {
        ActionProviderWrapper r4 = new ActionProviderWrapper(this, this.mContext, r3);
        SupportMenuItem r5 = this.mWrappedObject;
        if (r3 != null) goto L6;
        r4 = null;
    L6:
        r5.setSupportActionProvider(r4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View r3) {
        if ((r3 instanceof android.view.CollapsibleActionView) == false) goto L5;
        r3 = new CollapsibleActionViewWrapper(r3);
    L5:
        this.mWrappedObject.setActionView(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r3) {
        this.mWrappedObject.setAlphabeticShortcut(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean r3) {
        this.mWrappedObject.setCheckable(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean r3) {
        this.mWrappedObject.setChecked(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence r3) {
        this.mWrappedObject.setContentDescription(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean r3) {
        this.mWrappedObject.setEnabled(r3);
        return this;
    }

    public void setExclusiveCheckable(boolean r4) {
    L5:
        e = move-exception;
        Log.w(LOG_TAG, "Error while calling setExclusiveCheckable", e);
        return;
    L3:
        if (this.mSetExclusiveCheckableMethod != null) goto L7;
        this.mSetExclusiveCheckableMethod = this.mWrappedObject.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});     // Catch: Exception -> L5
    L7:
        this.mSetExclusiveCheckableMethod.invoke(this.mWrappedObject, new Object[]{Boolean.valueOf(r4)});     // Catch: Exception -> L5
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable r3) {
        this.mWrappedObject.setIcon(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList r3) {
        this.mWrappedObject.setIconTintList(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode r3) {
        this.mWrappedObject.setIconTintMode(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent r3) {
        this.mWrappedObject.setIntent(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char r3) {
        this.mWrappedObject.setNumericShortcut(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r3) {
        SupportMenuItem r4 = this.mWrappedObject;
        if (r3 == null) goto L5;
        OnActionExpandListenerWrapper r5 = new OnActionExpandListenerWrapper(this, r3);
    L6:
        r4.setOnActionExpandListener(r5);
        return this;
    L5:
        r5 = null;
        goto L6
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r3) {
        SupportMenuItem r4 = this.mWrappedObject;
        if (r3 == null) goto L5;
        OnMenuItemClickListenerWrapper r5 = new OnMenuItemClickListenerWrapper(this, r3);
    L6:
        r4.setOnMenuItemClickListener(r5);
        return this;
    L5:
        r5 = null;
        goto L6
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char r3, char r4) {
        this.mWrappedObject.setShortcut(r3, r4);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int r3) {
        this.mWrappedObject.setShowAsAction(r3);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int r3) {
        this.mWrappedObject.setShowAsActionFlags(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence r3) {
        this.mWrappedObject.setTitle(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence r3) {
        this.mWrappedObject.setTitleCondensed(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence r3) {
        this.mWrappedObject.setTooltipText(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean r3) {
        return this.mWrappedObject.setVisible(r3);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r3, int r4) {
        this.mWrappedObject.setAlphabeticShortcut(r3, r4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int r3) {
        this.mWrappedObject.setIcon(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char r3, int r4) {
        this.mWrappedObject.setNumericShortcut(r3, r4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char r3, char r4, int r5, int r6) {
        this.mWrappedObject.setShortcut(r3, r4, r5, r6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int r3) {
        this.mWrappedObject.setTitle(r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int r3) {
        this.mWrappedObject.setActionView(r3);
        View r4 = this.mWrappedObject.getActionView();
        if ((r4 instanceof android.view.CollapsibleActionView) == false) goto L5;
        this.mWrappedObject.setActionView(new CollapsibleActionViewWrapper(r4));
    L5:
        return this;
    }
}
