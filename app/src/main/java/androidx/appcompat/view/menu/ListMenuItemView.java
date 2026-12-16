package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.widget.TintTypedArray;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {
    private static final String TAG = "ListMenuItemView";
    private Drawable mBackground;
    private CheckBox mCheckBox;
    private LinearLayout mContent;
    private boolean mForceShowIcon;
    private ImageView mGroupDivider;
    private boolean mHasListDivider;
    private ImageView mIconView;
    private LayoutInflater mInflater;
    private MenuItemImpl mItemData;
    private boolean mPreserveIconSpacing;
    private RadioButton mRadioButton;
    private TextView mShortcutView;
    private Drawable mSubMenuArrow;
    private ImageView mSubMenuArrowView;
    private int mTextAppearance;
    private Context mTextAppearanceContext;
    private TextView mTitleView;

    public ListMenuItemView(Context r3, AttributeSet r4) {
        this(r3, r4, R.attr.listMenuViewStyle);
    }

    private void addContentView(View r3) {
        addContentView(r3, -1);
    }

    private LayoutInflater getInflater() {
        if (this.mInflater != null) goto L6;
        this.mInflater = LayoutInflater.from(getContext());
    L6:
        return this.mInflater;
    }

    private void insertCheckBox() {
        CheckBox r3 = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
        this.mCheckBox = r3;
        addContentView(r3);
    }

    private void insertIconView() {
        ImageView r3 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
        this.mIconView = r3;
        addContentView(r3, 0);
    }

    private void insertRadioButton() {
        RadioButton r3 = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
        this.mRadioButton = r3;
        addContentView(r3);
    }

    private void setSubMenuArrowVisible(boolean r3) {
        ImageView r4 = this.mSubMenuArrowView;
        if (r4 == null) goto L9;
        if (r3 == false) goto L6;
        int r5 = 0;
    L7:
        r4.setVisibility(r5);
        return;
    L6:
        r5 = 8;
        goto L7
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect r5) {
        ImageView r3 = this.mGroupDivider;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.getVisibility() != 0) goto L9;
        LinearLayout.LayoutParams r4 = (LinearLayout.LayoutParams) this.mGroupDivider.getLayoutParams();
        r5.top += (this.mGroupDivider.getHeight() + r4.topMargin) + r4.bottomMargin;
        return;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.mItemData;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl r3, int r4) {
        this.mItemData = r3;
        if (r3.isVisible() == false) goto L5;
        int r5 = 0;
    L6:
        setVisibility(r5);
        setTitle(r3.getTitleForItemView(this));
        setCheckable(r3.isCheckable());
        setShortcut(r3.shouldShowShortcut(), r3.getShortcut());
        setIcon(r3.getIcon());
        setEnabled(r3.isEnabled());
        setSubMenuArrowVisible(r3.hasSubMenu());
        setContentDescription(r3.getContentDescription());
        return;
    L5:
        r5 = 8;
        goto L6
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.mBackground);
        TextView r3 = (TextView) findViewById(R.id.title);
        this.mTitleView = r3;
        int r4 = this.mTextAppearance;
        if (r4 == (-1)) goto L5;
        r3.setTextAppearance(this.mTextAppearanceContext, r4);
    L5:
        this.mShortcutView = (TextView) findViewById(R.id.shortcut);
        ImageView r5 = (ImageView) findViewById(R.id.submenuarrow);
        this.mSubMenuArrowView = r5;
        if (r5 == null) goto L8;
        r5.setImageDrawable(this.mSubMenuArrow);
    L8:
        this.mGroupDivider = (ImageView) findViewById(R.id.group_divider);
        this.mContent = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        if (this.mIconView != null) goto L5;
    L11:
        super.onMeasure(r4, r5);
        return;
    L5:
        if (this.mPreserveIconSpacing == false) goto L11;
        ViewGroup.LayoutParams r3 = getLayoutParams();
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) this.mIconView.getLayoutParams();
        int r7 = r3.height;
        if (r7 <= 0) goto L11;
        if (r6.width > 0) goto L11;
        r6.width = r7;
        goto L11
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setCheckable(boolean r4) {
        if (r4 == true) goto L9;
        if (this.mRadioButton != null) goto L9;
        if (this.mCheckBox != null) goto L9;
        return;
    L9:
        if (this.mItemData.isExclusiveCheckable() == false) goto L15;
        if (this.mRadioButton != null) goto L13;
        insertRadioButton();
    L13:
        CompoundButton r3 = this.mRadioButton;
        View r5 = this.mCheckBox;
    L19:
        if (r4 == false) goto L28;
        r3.setChecked(this.mItemData.isChecked());
        if (r3.getVisibility() == 0) goto L23;
        r3.setVisibility(0);
    L23:
        if (r5 != null) goto L25;
        return;
    L25:
        if (r5.getVisibility() == 8) goto L36;
        r5.setVisibility(8);
        return;
    L36:
        return;
    L28:
        CheckBox r6 = this.mCheckBox;
        if (r6 == null) goto L31;
        r6.setVisibility(8);
    L31:
        RadioButton r7 = this.mRadioButton;
        if (r7 == null) goto L37;
        r7.setVisibility(8);
        return;
    L37:
        return;
    L15:
        if (this.mCheckBox != null) goto L17;
        insertCheckBox();
    L17:
        r3 = this.mCheckBox;
        r5 = this.mRadioButton;
        goto L19
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean r3) {
        if (this.mItemData.isExclusiveCheckable() == false) goto L9;
        if (this.mRadioButton != null) goto L7;
        insertRadioButton();
    L7:
        CompoundButton r4 = this.mRadioButton;
    L12:
        r4.setChecked(r3);
        return;
    L9:
        if (this.mCheckBox != null) goto L11;
        insertCheckBox();
    L11:
        r4 = this.mCheckBox;
        goto L12
    }

    public void setForceShowIcon(boolean r3) {
        this.mForceShowIcon = r3;
        this.mPreserveIconSpacing = r3;
    }

    public void setGroupDividerEnabled(boolean r3) {
        ImageView r4 = this.mGroupDivider;
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.mHasListDivider == true) goto L8;
        if (r3 == false) goto L8;
        int r5 = 0;
    L9:
        r4.setVisibility(r5);
        return;
    L8:
        r5 = 8;
        goto L9
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(Drawable r5) {
        if (this.mItemData.shouldShowIcon() == false) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
    L13:
        ImageView r4 = this.mIconView;
        if (r4 != null) goto L19;
        if (r5 != null) goto L19;
        if (this.mPreserveIconSpacing == true) goto L19;
        return;
    L19:
        if (r4 != null) goto L21;
        insertIconView();
    L21:
        if (r5 == null) goto L23;
    L27:
        ImageView r6 = this.mIconView;
        if (r3 == true) goto L31;
        r5 = null;
    L31:
        r6.setImageDrawable(r5);
        if (this.mIconView.getVisibility() == 0) goto L35;
        this.mIconView.setVisibility(0);
        return;
    L35:
        return;
    L23:
        if (this.mPreserveIconSpacing == true) goto L27;
        this.mIconView.setVisibility(8);
        return;
    L11:
        if (this.mPreserveIconSpacing == true) goto L13;
        return;
    L5:
        if (this.mForceShowIcon == true) goto L8;
        r3 = false;
        goto L9
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setShortcut(boolean r3, char r4) {
        if (r3 == true) goto L4;
    L6:
        int r5 = 8;
    L7:
        if (r5 != 0) goto L10;
        this.mShortcutView.setText(this.mItemData.getShortcutLabel());
    L10:
        if (this.mShortcutView.getVisibility() == r5) goto L13;
        this.mShortcutView.setVisibility(r5);
        return;
    L13:
        return;
    L4:
        if (this.mItemData.shouldShowShortcut() == false) goto L6;
        r5 = 0;
        goto L7
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence r3) {
        if (r3 == null) goto L8;
        this.mTitleView.setText(r3);
        if (this.mTitleView.getVisibility() == 0) goto L11;
        this.mTitleView.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (this.mTitleView.getVisibility() == 8) goto L12;
        this.mTitleView.setVisibility(8);
        return;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean showsIcon() {
        return this.mForceShowIcon;
    }

    public ListMenuItemView(Context r4, AttributeSet r5, int r6) {
        super(r4, r5);
        TintTypedArray r7 = TintTypedArray.obtainStyledAttributes(getContext(), r5, R.styleable.MenuView, r6, 0);
        this.mBackground = r7.getDrawable(R.styleable.MenuView_android_itemBackground);
        this.mTextAppearance = r7.getResourceId(R.styleable.MenuView_android_itemTextAppearance, -1);
        this.mPreserveIconSpacing = r7.getBoolean(R.styleable.MenuView_preserveIconSpacing, false);
        this.mTextAppearanceContext = r4;
        this.mSubMenuArrow = r7.getDrawable(R.styleable.MenuView_subMenuArrow);
        TypedArray r8 = r4.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.mHasListDivider = r8.hasValue(0);
        r7.recycle();
        r8.recycle();
    }

    private void addContentView(View r3, int r4) {
        LinearLayout r5 = this.mContent;
        if (r5 == null) goto L6;
        r5.addView(r3, r4);
        return;
    L6:
        addView(r3, r4);
    }
}
