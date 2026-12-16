package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewConfigurationCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class MenuBuilder implements SupportMenu {
    private static final String ACTION_VIEW_STATES_KEY = "android:menu:actionviewstates";
    private static final String EXPANDED_ACTION_VIEW_ID = "android:menu:expandedactionview";
    private static final String PRESENTER_KEY = "android:menu:presenters";
    private static final String TAG = "MenuBuilder";
    private static final int[] sCategoryToOrder = null;
    private ArrayList<MenuItemImpl> mActionItems;
    private Callback mCallback;
    private final Context mContext;
    private ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    private int mDefaultShowAsAction;
    private MenuItemImpl mExpandedItem;
    private boolean mGroupDividerEnabled;
    Drawable mHeaderIcon;
    CharSequence mHeaderTitle;
    View mHeaderView;
    private boolean mIsActionItemsStale;
    private boolean mIsClosing;
    private boolean mIsVisibleItemsStale;
    private ArrayList<MenuItemImpl> mItems;
    private boolean mItemsChangedWhileDispatchPrevented;
    private ArrayList<MenuItemImpl> mNonActionItems;
    private boolean mOptionalIconsVisible;
    private boolean mOverrideVisibleItems;
    private CopyOnWriteArrayList<WeakReference<MenuPresenter>> mPresenters;
    private boolean mPreventDispatchingItemsChanged;
    private boolean mQwertyMode;
    private final Resources mResources;
    private boolean mShortcutsVisible;
    private boolean mStructureChangedWhileDispatchPrevented;
    private ArrayList<MenuItemImpl> mTempShortcutItemList;
    private ArrayList<MenuItemImpl> mVisibleItems;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface Callback {
        boolean onMenuItemSelected(@NonNull MenuBuilder r3, @NonNull MenuItem r4);

        void onMenuModeChange(@NonNull MenuBuilder r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface ItemInvoker {
        boolean invokeItem(MenuItemImpl r3);
    }

    static {
        sCategoryToOrder = new int[]{1, 4, 5, 3, 2, 0};
    }

    public MenuBuilder(Context r3) {
        this.mDefaultShowAsAction = 0;
        this.mPreventDispatchingItemsChanged = false;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        this.mOptionalIconsVisible = false;
        this.mIsClosing = false;
        this.mTempShortcutItemList = new ArrayList();
        this.mPresenters = new CopyOnWriteArrayList();
        this.mGroupDividerEnabled = false;
        this.mContext = r3;
        this.mResources = r3.getResources();
        this.mItems = new ArrayList();
        this.mVisibleItems = new ArrayList();
        this.mIsVisibleItemsStale = true;
        this.mActionItems = new ArrayList();
        this.mNonActionItems = new ArrayList();
        this.mIsActionItemsStale = true;
        setShortcutsVisibleInner(true);
    }

    private MenuItemImpl createNewMenuItem(int r9, int r10, int r11, int r12, CharSequence r13, int r14) {
        return new MenuItemImpl(this, r9, r10, r11, r12, r13, r14);
    }

    private void dispatchPresenterUpdate(boolean r4) {
        if (this.mPresenters.isEmpty() == false) goto L5;
        return;
    L5:
        stopDispatchingItemsChanged();
        Iterator<WeakReference<MenuPresenter>> r3 = this.mPresenters.iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        WeakReference<MenuPresenter> r5 = r3.next();
        MenuPresenter r6 = r5.get();
        if (r6 == null) goto L10;
        r6.updateMenuView(r4);
        goto L7
    L10:
        this.mPresenters.remove(r5);
        goto L7
    L12:
        startDispatchingItemsChanged();
    }

    private void dispatchRestoreInstanceState(Bundle r4) {
        SparseArray r5 = r4.getSparseParcelableArray(PRESENTER_KEY);
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.mPresenters.isEmpty() == true) goto L29;
        Iterator<WeakReference<MenuPresenter>> r3 = this.mPresenters.iterator();
    L9:
        if (r3.hasNext() == false) goto L30;
        WeakReference<MenuPresenter> r6 = r3.next();
        MenuPresenter r7 = r6.get();
        if (r7 == null) goto L12;
        int r8 = r7.getId();
        if (r8 <= 0) goto L9;
        Parcelable r9 = (Parcelable) r5.get(r8);
        if (r9 == null) goto L9;
        r7.onRestoreInstanceState(r9);
        goto L9
    L12:
        this.mPresenters.remove(r6);
        goto L9
    L30:
        return;
    }

    private void dispatchSaveInstanceState(Bundle r5) {
        if (this.mPresenters.isEmpty() == false) goto L5;
        return;
    L5:
        SparseArray<? extends Parcelable> r3 = new SparseArray();
        Iterator<WeakReference<MenuPresenter>> r4 = this.mPresenters.iterator();
    L7:
        if (r4.hasNext() == false) goto L16;
        WeakReference<MenuPresenter> r6 = r4.next();
        MenuPresenter r7 = r6.get();
        if (r7 == null) goto L10;
        int r8 = r7.getId();
        if (r8 <= 0) goto L7;
        Parcelable r9 = r7.onSaveInstanceState();
        if (r9 == null) goto L7;
        r3.put(r8, r9);
        goto L7
    L10:
        this.mPresenters.remove(r6);
        goto L7
    L16:
        r5.putSparseParcelableArray(PRESENTER_KEY, r3);
    }

    private boolean dispatchSubMenuSelected(SubMenuBuilder r4, MenuPresenter r5) {
        boolean r3 = false;
        if (this.mPresenters.isEmpty() == false) goto L5;
        return false;
    L5:
        if (r5 == null) goto L7;
        r3 = r5.onSubMenuSelected(r4);
    L7:
        Iterator<WeakReference<MenuPresenter>> r6 = this.mPresenters.iterator();
    L9:
        if (r6.hasNext() == false) goto L15;
        WeakReference<MenuPresenter> r7 = r6.next();
        MenuPresenter r8 = r7.get();
        if (r8 == null) goto L12;
        if (r3 == true) goto L9;
        r3 = r8.onSubMenuSelected(r4);
        goto L9
    L12:
        this.mPresenters.remove(r7);
        goto L9
    L15:
        return r3;
    }

    private static int findInsertIndex(ArrayList<MenuItemImpl> r3, int r4) {
        int r5 = r3.size() - 1;
    L3:
        if (r5 < 0) goto L9;
        if (r3.get(r5).getOrdering() <= r4) goto L7;
        r5 = r5 - 1;
        goto L3
    L7:
        return r5 + 1;
    L9:
        return 0;
    }

    private static int getOrdering(int r3) {
        int r4 = ((-65536) & r3) >> 16;
        if (r4 < 0) goto L9;
        int[] r5 = sCategoryToOrder;
        if (r4 >= r5.length) goto L9;
        int r6 = r3 & 65535;
        return r6 | (r5[r4] << 16);
    L9:
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void removeItemAtInt(int r3, boolean r4) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.mItems.size()) goto L12;
        this.mItems.remove(r3);
        if (r4 == false) goto L11;
        onItemsChanged(true);
        return;
    L11:
        return;
    }

    private void setHeaderInternal(int r3, CharSequence r4, int r5, Drawable r6, View r7) {
        Resources r8 = getResources();
        if (r7 == null) goto L5;
        this.mHeaderView = r7;
        this.mHeaderTitle = null;
        this.mHeaderIcon = null;
    L14:
        onItemsChanged(false);
        return;
    L5:
        if (r3 <= 0) goto L7;
        this.mHeaderTitle = r8.getText(r3);
    L9:
        if (r5 <= 0) goto L11;
        this.mHeaderIcon = ContextCompat.getDrawable(getContext(), r5);
    L13:
        this.mHeaderView = null;
        goto L14
    L11:
        if (r6 == null) goto L13;
        this.mHeaderIcon = r6;
        goto L13
    L7:
        if (r4 == null) goto L9;
        this.mHeaderTitle = r4;
        goto L9
    }

    private void setShortcutsVisibleInner(boolean r3) {
        if (r3 == false) goto L8;
        boolean r4 = true;
        if (this.mResources.getConfiguration().keyboard == 1) goto L8;
        if (ViewConfigurationCompat.shouldShowMenuShortcutsWhenKeyboardPresent(ViewConfiguration.get(this.mContext), this.mContext) == false) goto L8;
    L9:
        this.mShortcutsVisible = r4;
        return;
    L8:
        r4 = false;
        goto L9
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence r3) {
        return addInternal(0, 0, 0, r3);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int r8, int r9, int r10, ComponentName r11, Intent[] r12, Intent r13, int r14, MenuItem[] r15) {
        PackageManager r3 = this.mContext.getPackageManager();
        int r4 = 0;
        List<ResolveInfo> r16 = r3.queryIntentActivityOptions(r11, r12, r13, 0);
        if (r16 == null) goto L5;
        int r5 = r16.size();
    L7:
        if ((r14 & 1) != 0) goto L9;
        removeGroup(r8);
    L9:
        if (r4 >= r5) goto L20;
        ResolveInfo r17 = r16.get(r4);
        int r6 = r17.specificIndex;
        if (r6 >= 0) goto L13;
        Intent r7 = r13;
    L14:
        Intent r18 = new Intent(r7);
        ActivityInfo r19 = r17.activityInfo;
        r18.setComponent(new ComponentName(r19.applicationInfo.packageName, r19.name));
        MenuItem r20 = add(r8, r9, r10, r17.loadLabel(r3)).setIcon(r17.loadIcon(r3)).setIntent(r18);
        if (r15 == null) goto L19;
        int r110 = r17.specificIndex;
        if (r110 < 0) goto L19;
        r15[r110] = r20;
    L19:
        r4 = r4 + 1;
        goto L9
    L13:
        r7 = r12[r6];
        goto L14
    L20:
        return r5;
    L5:
        r5 = 0;
        goto L7
    }

    protected MenuItem addInternal(int r8, int r9, int r10, CharSequence r11) {
        int r4 = getOrdering(r10);
        MenuItemImpl r12 = createNewMenuItem(r8, r9, r10, r4, r11, this.mDefaultShowAsAction);
        ContextMenu.ContextMenuInfo r13 = this.mCurrentMenuInfo;
        if (r13 == null) goto L5;
        r12.setMenuInfo(r13);
    L5:
        ArrayList<MenuItemImpl> r14 = this.mItems;
        r14.add(findInsertIndex(r14, r4), r12);
        onItemsChanged(true);
        return r12;
    }

    public void addMenuPresenter(MenuPresenter r3) {
        addMenuPresenter(r3, this.mContext);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence r3) {
        return addSubMenu(0, 0, 0, r3);
    }

    public void changeMenuMode() {
        Callback r3 = this.mCallback;
        if (r3 == null) goto L6;
        r3.onMenuModeChange(this);
        return;
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl r3 = this.mExpandedItem;
        if (r3 == null) goto L5;
        collapseItemActionView(r3);
    L5:
        this.mItems.clear();
        onItemsChanged(true);
    }

    public void clearAll() {
        this.mPreventDispatchingItemsChanged = true;
        clear();
        clearHeader();
        this.mPresenters.clear();
        this.mPreventDispatchingItemsChanged = false;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        onItemsChanged(true);
    }

    public void clearHeader() {
        this.mHeaderIcon = null;
        this.mHeaderTitle = null;
        this.mHeaderView = null;
        onItemsChanged(false);
    }

    public final void close(boolean r4) {
        if (this.mIsClosing == false) goto L5;
        return;
    L5:
        this.mIsClosing = true;
        Iterator<WeakReference<MenuPresenter>> r3 = this.mPresenters.iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        WeakReference<MenuPresenter> r5 = r3.next();
        MenuPresenter r6 = r5.get();
        if (r6 == null) goto L10;
        r6.onCloseMenu(this, r4);
        goto L7
    L10:
        this.mPresenters.remove(r5);
        goto L7
    L12:
        this.mIsClosing = false;
    }

    public boolean collapseItemActionView(MenuItemImpl r5) {
        boolean r3 = false;
        if (this.mPresenters.isEmpty() == false) goto L5;
    L18:
        return r3;
    L5:
        if (this.mExpandedItem != r5) goto L18;
        stopDispatchingItemsChanged();
        Iterator<WeakReference<MenuPresenter>> r4 = this.mPresenters.iterator();
    L9:
        if (r4.hasNext() == false) goto L15;
        WeakReference<MenuPresenter> r6 = r4.next();
        MenuPresenter r7 = r6.get();
        if (r7 == null) goto L12;
        r3 = r7.collapseItemActionView(this, r5);
        if (r3 == false) goto L9;
    L12:
        this.mPresenters.remove(r6);
    L15:
        startDispatchingItemsChanged();
        if (r3 == false) goto L18;
        this.mExpandedItem = null;
        goto L18
    }

    boolean dispatchMenuItemSelected(@NonNull MenuBuilder r3, @NonNull MenuItem r4) {
        Callback r5 = this.mCallback;
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.onMenuItemSelected(r3, r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean expandItemActionView(MenuItemImpl r5) {
        boolean r3 = false;
        if (this.mPresenters.isEmpty() == false) goto L5;
        return false;
    L5:
        stopDispatchingItemsChanged();
        Iterator<WeakReference<MenuPresenter>> r4 = this.mPresenters.iterator();
    L7:
        if (r4.hasNext() == false) goto L13;
        WeakReference<MenuPresenter> r6 = r4.next();
        MenuPresenter r7 = r6.get();
        if (r7 == null) goto L10;
        r3 = r7.expandItemActionView(this, r5);
        if (r3 == false) goto L7;
    L10:
        this.mPresenters.remove(r6);
    L13:
        startDispatchingItemsChanged();
        if (r3 == false) goto L16;
        this.mExpandedItem = r5;
    L16:
        return r3;
    }

    public int findGroupIndex(int r3) {
        return findGroupIndex(r3, 0);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int r5) {
        int r3 = size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L13;
        MenuItemImpl r6 = this.mItems.get(r4);
        if (r6.getItemId() == r5) goto L6;
        if (r6.hasSubMenu() == false) goto L12;
        MenuItem r7 = r6.getSubMenu().findItem(r5);
        if (r7 == null) goto L12;
        return r7;
    L12:
        r4 = r4 + 1;
        goto L3
    L6:
        return r6;
    L13:
        return null;
    }

    public int findItemIndex(int r4) {
        int r3 = size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (this.mItems.get(r5).getItemId() == r4) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    MenuItemImpl findItemWithShortcutForKey(int r12, KeyEvent r13) {
        ArrayList<MenuItemImpl> r3 = this.mTempShortcutItemList;
        r3.clear();
        findItemsWithShortcutForKey(r3, r12, r13);
        if (r3.isEmpty() == false) goto L5;
        return null;
    L5:
        int r4 = r13.getMetaState();
        KeyCharacterMap.KeyData r5 = new KeyCharacterMap.KeyData();
        r13.getKeyData(r5);
        int r14 = r3.size();
        if (r14 == 1) goto L8;
        boolean r6 = isQwertyMode();
        int r7 = 0;
    L10:
        if (r7 >= r14) goto L30;
        MenuItemImpl r8 = r3.get(r7);
        if (r6 == false) goto L14;
        char r9 = r8.getAlphabeticShortcut();
    L15:
        char[] r10 = r5.meta;
        if (r9 != r10[0]) goto L20;
        if ((r4 & 2) != 0) goto L20;
    L28:
        return r8;
    L20:
        if (r9 == r10[2]) goto L22;
    L23:
        if (r6 == false) goto L29;
        if (r9 != '\b') goto L29;
        if (r12 == 67) goto L28;
    L29:
        r7 = r7 + 1;
        goto L10
    L22:
        if ((r4 & 2) != 0) goto L28;
    L14:
        r9 = r8.getNumericShortcut();
        goto L15
    L30:
        return null;
    L8:
        return r3.get(0);
    }

    void findItemsWithShortcutForKey(List<MenuItemImpl> r13, int r14, KeyEvent r15) {
        boolean r3 = isQwertyMode();
        int r4 = r15.getModifiers();
        KeyCharacterMap.KeyData r5 = new KeyCharacterMap.KeyData();
        if (r15.getKeyData(r5) == true) goto L6;
        if (r14 == 67) goto L6;
        return;
    L6:
        int r6 = this.mItems.size();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L41;
        MenuItemImpl r8 = this.mItems.get(r7);
        if (r8.hasSubMenu() == false) goto L11;
        ((MenuBuilder) r8.getSubMenu()).findItemsWithShortcutForKey(r13, r14, r15);
    L11:
        if (r3 == false) goto L13;
        char r9 = r8.getAlphabeticShortcut();
    L14:
        if (r3 == false) goto L16;
        int r10 = r8.getAlphabeticModifiers();
    L18:
        if ((r4 & SupportMenu.SUPPORTED_MODIFIERS_MASK) != (r10 & SupportMenu.SUPPORTED_MODIFIERS_MASK)) goto L31;
        if (r9 == 0) goto L31;
        char[] r11 = r5.meta;
        if (r9 == r11[0]) goto L29;
        if (r9 == r11[2]) goto L29;
        if (r3 == false) goto L31;
        if (r9 != '\b') goto L31;
        if (r14 != 67) goto L31;
    L29:
        if (r8.isEnabled() == false) goto L31;
        r13.add(r8);
    L31:
        r7 = r7 + 1;
        goto L7
    L16:
        r10 = r8.getNumericModifiers();
        goto L18
    L13:
        r9 = r8.getNumericShortcut();
        goto L14
    }

    public void flagActionItems() {
        ArrayList<MenuItemImpl> r3 = getVisibleItems();
        if (this.mIsActionItemsStale == true) goto L5;
        return;
    L5:
        Iterator<WeakReference<MenuPresenter>> r4 = this.mPresenters.iterator();
        boolean r5 = false;
    L7:
        if (r4.hasNext() == false) goto L12;
        WeakReference<MenuPresenter> r6 = r4.next();
        MenuPresenter r7 = r6.get();
        if (r7 == null) goto L10;
        r5 = r5 | r7.flagActionItems();
        goto L7
    L10:
        this.mPresenters.remove(r6);
        goto L7
    L12:
        if (r5 == false) goto L20;
        this.mActionItems.clear();
        this.mNonActionItems.clear();
        int r8 = r3.size();
        int r9 = 0;
    L14:
        if (r9 >= r8) goto L21;
        MenuItemImpl r10 = r3.get(r9);
        if (r10.isActionButton() == false) goto L18;
        this.mActionItems.add(r10);
    L19:
        r9 = r9 + 1;
        goto L14
    L18:
        this.mNonActionItems.add(r10);
    L21:
        this.mIsActionItemsStale = false;
        return;
    L20:
        this.mActionItems.clear();
        this.mNonActionItems.clear();
        this.mNonActionItems.addAll(getVisibleItems());
        goto L21
    }

    public ArrayList<MenuItemImpl> getActionItems() {
        flagActionItems();
        return this.mActionItems;
    }

    protected String getActionViewStatesKey() {
        return ACTION_VIEW_STATES_KEY;
    }

    public Context getContext() {
        return this.mContext;
    }

    public MenuItemImpl getExpandedItem() {
        return this.mExpandedItem;
    }

    public Drawable getHeaderIcon() {
        return this.mHeaderIcon;
    }

    public CharSequence getHeaderTitle() {
        return this.mHeaderTitle;
    }

    public View getHeaderView() {
        return this.mHeaderView;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int r3) {
        return this.mItems.get(r3);
    }

    public ArrayList<MenuItemImpl> getNonActionItems() {
        flagActionItems();
        return this.mNonActionItems;
    }

    boolean getOptionalIconsVisible() {
        return this.mOptionalIconsVisible;
    }

    Resources getResources() {
        return this.mResources;
    }

    public MenuBuilder getRootMenu() {
        return this;
    }

    @NonNull
    public ArrayList<MenuItemImpl> getVisibleItems() {
        if (this.mIsVisibleItemsStale == false) goto L5;
        this.mVisibleItems.clear();
        int r3 = this.mItems.size();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L12;
        MenuItemImpl r5 = this.mItems.get(r4);
        if (r5.isVisible() == false) goto L11;
        this.mVisibleItems.add(r5);
    L11:
        r4 = r4 + 1;
        goto L7
    L12:
        this.mIsVisibleItemsStale = false;
        this.mIsActionItemsStale = true;
        return this.mVisibleItems;
    L5:
        return this.mVisibleItems;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.mOverrideVisibleItems == false) goto L5;
        return true;
    L5:
        int r3 = size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.mItems.get(r4).isVisible() == true) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    public boolean isDispatchingItemsChanged() {
        return !this.mPreventDispatchingItemsChanged;
    }

    public boolean isGroupDividerEnabled() {
        return this.mGroupDividerEnabled;
    }

    boolean isQwertyMode() {
        return this.mQwertyMode;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int r3, KeyEvent r4) {
        if (findItemWithShortcutForKey(r3, r4) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isShortcutsVisible() {
        return this.mShortcutsVisible;
    }

    void onItemActionRequestChanged(MenuItemImpl r3) {
        this.mIsActionItemsStale = true;
        onItemsChanged(true);
    }

    void onItemVisibleChanged(MenuItemImpl r3) {
        this.mIsVisibleItemsStale = true;
        onItemsChanged(true);
    }

    public void onItemsChanged(boolean r3) {
        if (this.mPreventDispatchingItemsChanged == true) goto L8;
        if (r3 == false) goto L6;
        this.mIsVisibleItemsStale = true;
        this.mIsActionItemsStale = true;
    L6:
        dispatchPresenterUpdate(r3);
        return;
    L8:
        this.mItemsChangedWhileDispatchPrevented = true;
        if (r3 == false) goto L12;
        this.mStructureChangedWhileDispatchPrevented = true;
        return;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int r3, int r4) {
        return performItemAction(findItem(r3), r4);
    }

    public boolean performItemAction(MenuItem r3, int r4) {
        return performItemAction(r3, null, r4);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int r3, KeyEvent r4, int r5) {
        MenuItemImpl r6 = findItemWithShortcutForKey(r3, r4);
        if (r6 == null) goto L5;
        boolean r7 = performItemAction(r6, r5);
    L7:
        if ((r5 & 2) == 0) goto L9;
        close(true);
    L9:
        return r7;
    L5:
        r7 = false;
        goto L7
    }

    @Override // android.view.Menu
    public void removeGroup(int r6) {
        int r3 = findGroupIndex(r6);
        if (r3 < 0) goto L14;
        int r4 = this.mItems.size() - r3;
        int r5 = 0;
    L5:
        int r7 = r5 + 1;
        if (r5 >= r4) goto L10;
        if (this.mItems.get(r3).getGroupId() != r6) goto L10;
        removeItemAtInt(r3, false);
        r5 = r7;
    L10:
        onItemsChanged(true);
        return;
    }

    @Override // android.view.Menu
    public void removeItem(int r3) {
        removeItemAtInt(findItemIndex(r3), true);
    }

    public void removeItemAt(int r3) {
        removeItemAtInt(r3, true);
    }

    public void removeMenuPresenter(MenuPresenter r4) {
        Iterator<WeakReference<MenuPresenter>> r3 = this.mPresenters.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        WeakReference<MenuPresenter> r5 = r3.next();
        MenuPresenter r6 = r5.get();
        if (r6 == null) goto L8;
        if (r6 != r4) goto L4;
    L8:
        this.mPresenters.remove(r5);
        goto L4
    }

    public void restoreActionViewStates(Bundle r8) {
        if (r8 == null) goto L26;
        SparseArray<Parcelable> r3 = r8.getSparseParcelableArray(getActionViewStatesKey());
        int r4 = size();
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L15;
        MenuItem r6 = getItem(r5);
        View r7 = r6.getActionView();
        if (r7 == null) goto L12;
        if (r7.getId() == (-1)) goto L12;
        r7.restoreHierarchyState(r3);
    L12:
        if (r6.hasSubMenu() == false) goto L14;
        ((SubMenuBuilder) r6.getSubMenu()).restoreActionViewStates(r8);
    L14:
        r5 = r5 + 1;
        goto L5
    L15:
        int r9 = r8.getInt(EXPANDED_ACTION_VIEW_ID);
        if (r9 <= 0) goto L24;
        MenuItem r10 = findItem(r9);
        if (r10 == null) goto L25;
        r10.expandActionView();
        return;
    L25:
        return;
    L24:
        return;
    }

    public void restorePresenterStates(Bundle r3) {
        dispatchRestoreInstanceState(r3);
    }

    public void saveActionViewStates(Bundle r8) {
        int r3 = size();
        SparseArray<? extends Parcelable> r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L17;
        MenuItem r6 = getItem(r5);
        View r7 = r6.getActionView();
        if (r7 == null) goto L14;
        if (r7.getId() == (-1)) goto L14;
        if (r4 != null) goto L10;
        r4 = new SparseArray();
    L10:
        r7.saveHierarchyState(r4);
        if (r6.isActionViewExpanded() == false) goto L14;
        r8.putInt(EXPANDED_ACTION_VIEW_ID, r6.getItemId());
    L14:
        if (r6.hasSubMenu() == false) goto L16;
        ((SubMenuBuilder) r6.getSubMenu()).saveActionViewStates(r8);
    L16:
        r5 = r5 + 1;
        goto L3
    L17:
        if (r4 == null) goto L23;
        r8.putSparseParcelableArray(getActionViewStatesKey(), r4);
        return;
    }

    public void savePresenterStates(Bundle r3) {
        dispatchSaveInstanceState(r3);
    }

    public void setCallback(Callback r3) {
        this.mCallback = r3;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo r3) {
        this.mCurrentMenuInfo = r3;
    }

    public MenuBuilder setDefaultShowAsAction(int r3) {
        this.mDefaultShowAsAction = r3;
        return this;
    }

    void setExclusiveItemChecked(MenuItem r7) {
        int r3 = r7.getGroupId();
        int r4 = this.mItems.size();
        stopDispatchingItemsChanged();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L17;
        MenuItemImpl r6 = this.mItems.get(r5);
        if (r6.getGroupId() != r3) goto L16;
        if (r6.isExclusiveCheckable() == false) goto L16;
        if (r6.isCheckable() == false) goto L16;
        if (r6 != r7) goto L14;
        boolean r8 = true;
    L15:
        r6.setCheckedInt(r8);
        goto L16
    L14:
        r8 = false;
    L16:
        r5 = r5 + 1;
        goto L3
    L17:
        startDispatchingItemsChanged();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int r5, boolean r6, boolean r7) {
        int r3 = this.mItems.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        MenuItemImpl r8 = this.mItems.get(r4);
        if (r8.getGroupId() != r5) goto L7;
        r8.setExclusiveCheckable(r7);
        r8.setCheckable(r6);
    L7:
        r4 = r4 + 1;
        goto L3
    }

    @Override // androidx.core.internal.view.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean r3) {
        this.mGroupDividerEnabled = r3;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int r5, boolean r6) {
        int r3 = this.mItems.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        MenuItemImpl r7 = this.mItems.get(r4);
        if (r7.getGroupId() != r5) goto L7;
        r7.setEnabled(r6);
    L7:
        r4 = r4 + 1;
        goto L3
    }

    @Override // android.view.Menu
    public void setGroupVisible(int r7, boolean r8) {
        int r3 = this.mItems.size();
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r4 >= r3) goto L11;
        MenuItemImpl r6 = this.mItems.get(r4);
        if (r6.getGroupId() != r7) goto L10;
        if (r6.setVisibleInt(r8) == false) goto L10;
        r5 = true;
    L10:
        r4 = r4 + 1;
        goto L4
    L11:
        if (r5 == false) goto L18;
        onItemsChanged(true);
        return;
    }

    protected MenuBuilder setHeaderIconInt(Drawable r7) {
        setHeaderInternal(0, null, 0, r7, null);
        return this;
    }

    protected MenuBuilder setHeaderTitleInt(CharSequence r7) {
        setHeaderInternal(0, r7, 0, null, null);
        return this;
    }

    protected MenuBuilder setHeaderViewInt(View r7) {
        setHeaderInternal(0, null, 0, null, r7);
        return this;
    }

    public void setOptionalIconsVisible(boolean r3) {
        this.mOptionalIconsVisible = r3;
    }

    public void setOverrideVisibleItems(boolean r3) {
        this.mOverrideVisibleItems = r3;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean r3) {
        this.mQwertyMode = r3;
        onItemsChanged(false);
    }

    public void setShortcutsVisible(boolean r3) {
        if (this.mShortcutsVisible != r3) goto L5;
        return;
    L5:
        setShortcutsVisibleInner(r3);
        onItemsChanged(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.mItems.size();
    }

    public void startDispatchingItemsChanged() {
        this.mPreventDispatchingItemsChanged = false;
        if (this.mItemsChangedWhileDispatchPrevented == false) goto L6;
        this.mItemsChangedWhileDispatchPrevented = false;
        onItemsChanged(this.mStructureChangedWhileDispatchPrevented);
        return;
    }

    public void stopDispatchingItemsChanged() {
        if (this.mPreventDispatchingItemsChanged == true) goto L6;
        this.mPreventDispatchingItemsChanged = true;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        return;
    }

    @Override // android.view.Menu
    public MenuItem add(int r3) {
        return addInternal(0, 0, 0, this.mResources.getString(r3));
    }

    public void addMenuPresenter(MenuPresenter r3, Context r4) {
        this.mPresenters.add(new WeakReference(r3));
        r3.initForMenu(r4, this);
        this.mIsActionItemsStale = true;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int r3) {
        return addSubMenu(0, 0, 0, this.mResources.getString(r3));
    }

    public int findGroupIndex(int r3, int r4) {
        int r5 = size();
        if (r4 >= 0) goto L5;
        r4 = 0;
    L5:
        if (r4 >= r5) goto L10;
        if (this.mItems.get(r4).getGroupId() == r3) goto L8;
        r4 = r4 + 1;
        goto L5
    L8:
        return r4;
    L10:
        return -1;
    }

    public boolean performItemAction(MenuItem r7, MenuPresenter r8, int r9) {
        MenuItemImpl r10 = (MenuItemImpl) r7;
        if (r10 != null) goto L5;
    L40:
        return false;
    L5:
        if (r10.isEnabled() == false) goto L40;
        boolean r3 = r10.invoke();
        ActionProvider r4 = r10.getSupportActionProvider();
        if (r4 != null) goto L10;
    L12:
        boolean r5 = false;
    L14:
        if (r10.hasCollapsibleActionView() == false) goto L20;
        boolean r11 = r10.expandActionView() | r3;
        if (r11 == false) goto L18;
        close(true);
    L18:
        return r11;
    L20:
        if (r10.hasSubMenu() == true) goto L28;
        if (r5 == true) goto L28;
        if ((r9 & 1) != 0) goto L26;
        close(true);
    L26:
        return r3;
    L28:
        if ((r9 & 4) != 0) goto L31;
        close(false);
    L31:
        if (r10.hasSubMenu() == true) goto L33;
        r10.setSubMenu(new SubMenuBuilder(getContext(), this, r10));
    L33:
        SubMenuBuilder r12 = (SubMenuBuilder) r10.getSubMenu();
        if (r5 == false) goto L36;
        r4.onPrepareSubMenu(r12);
    L36:
        boolean r13 = dispatchSubMenuSelected(r12, r8) | r3;
        if (r13 == true) goto L39;
        close(true);
    L39:
        return r13;
    L10:
        if (r4.hasSubMenu() == false) goto L12;
        r5 = true;
        goto L14
    }

    protected MenuBuilder setHeaderIconInt(int r7) {
        setHeaderInternal(0, null, r7, null, null);
        return this;
    }

    protected MenuBuilder setHeaderTitleInt(int r7) {
        setHeaderInternal(r7, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(int r3, int r4, int r5, CharSequence r6) {
        return addInternal(r3, r4, r5, r6);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int r3, int r4, int r5, CharSequence r6) {
        MenuItemImpl r7 = (MenuItemImpl) addInternal(r3, r4, r5, r6);
        SubMenuBuilder r8 = new SubMenuBuilder(this.mContext, this, r7);
        r7.setSubMenu(r8);
        return r8;
    }

    @Override // android.view.Menu
    public MenuItem add(int r3, int r4, int r5, int r6) {
        return addInternal(r3, r4, r5, this.mResources.getString(r6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int r3, int r4, int r5, int r6) {
        return addSubMenu(r3, r4, r5, this.mResources.getString(r6));
    }

    @Override // android.view.Menu
    public void close() {
        close(true);
    }
}
