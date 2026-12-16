package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.BoolRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableGroup;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ChipGroup extends FlowLayout {
    private static final int DEF_STYLE_RES = 0;
    private final CheckableGroup<Chip> checkableGroup;

    @Dimension
    private int chipSpacingHorizontal;

    @Dimension
    private int chipSpacingVertical;
    private final int defaultCheckedId;

    @Nullable
    private OnCheckedStateChangeListener onCheckedStateChangeListener;

    @NonNull
    private final PassThroughHierarchyChangeListener passThroughListener;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r3) {
            super(r3);
        }
    }

    @Deprecated
    public interface OnCheckedChangeListener {
        void onCheckedChanged(@NonNull ChipGroup r3, @IdRes int r4);
    }

    public interface OnCheckedStateChangeListener {
        void onCheckedChanged(@NonNull ChipGroup r3, @NonNull List<Integer> r4);
    }

    private class PassThroughHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        private ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener;
        final /* synthetic */ ChipGroup this$0;

        private PassThroughHierarchyChangeListener(ChipGroup r3) {
            this.this$0 = r3;
        }

        static /* synthetic */ ViewGroup.OnHierarchyChangeListener access$302(PassThroughHierarchyChangeListener r3, ViewGroup.OnHierarchyChangeListener r4) {
            r3.onHierarchyChangeListener = r4;
            return r4;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View r3, View r4) {
            if (r3 == this.this$0) goto L5;
        L10:
            ViewGroup.OnHierarchyChangeListener r5 = this.onHierarchyChangeListener;
            if (r5 == null) goto L14;
            r5.onChildViewAdded(r3, r4);
            return;
        L14:
            return;
        L5:
            if ((r4 instanceof Chip) == false) goto L10;
            if (r4.getId() != (-1)) goto L9;
            r4.setId(ViewCompat.generateViewId());
        L9:
            ChipGroup.access$200(this.this$0).addCheckable((Chip) r4);
            goto L10
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View r3, View r4) {
            ChipGroup r5 = this.this$0;
            if (r3 == r5) goto L5;
        L7:
            ViewGroup.OnHierarchyChangeListener r6 = this.onHierarchyChangeListener;
            if (r6 == null) goto L11;
            r6.onChildViewRemoved(r3, r4);
            return;
        L11:
            return;
        L5:
            if ((r4 instanceof Chip) == false) goto L7;
            ChipGroup.access$200(r5).removeCheckable((Chip) r4);
            goto L7
        }

        /* synthetic */ PassThroughHierarchyChangeListener(ChipGroup r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static {
        DEF_STYLE_RES = R.style.Widget_MaterialComponents_ChipGroup;
    }

    public ChipGroup(Context r3) {
        this(r3, null);
    }

    static /* synthetic */ OnCheckedStateChangeListener access$100(ChipGroup r3) {
        return r3.onCheckedStateChangeListener;
    }

    static /* synthetic */ CheckableGroup access$200(ChipGroup r3) {
        return r3.checkableGroup;
    }

    private int getVisibleChipCount() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= getChildCount()) goto L11;
        if ((getChildAt(r3) instanceof Chip) == false) goto L10;
        if (isChildVisible(r3) == false) goto L10;
        r4 = r4 + 1;
    L10:
        r3 = r3 + 1;
        goto L4
    L11:
        return r4;
    }

    private boolean isChildVisible(int r3) {
        if (getChildAt(r3).getVisibility() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void check(@IdRes int r3) {
        this.checkableGroup.check(r3);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if (super.checkLayoutParams(r3) == true) goto L5;
        return false;
    L5:
        if ((r3 instanceof LayoutParams) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void clearCheck() {
        this.checkableGroup.clearCheck();
    }

    @Override // android.view.ViewGroup
    @NonNull
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @IdRes
    public int getCheckedChipId() {
        return this.checkableGroup.getSingleCheckedId();
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        return this.checkableGroup.getCheckedIdsSortedByChildOrder(this);
    }

    @Dimension
    public int getChipSpacingHorizontal() {
        return this.chipSpacingHorizontal;
    }

    @Dimension
    public int getChipSpacingVertical() {
        return this.chipSpacingVertical;
    }

    int getIndexOfChip(@Nullable View r6) {
        if ((r6 instanceof Chip) == true) goto L5;
        return -1;
    L5:
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= getChildCount()) goto L17;
        View r5 = getChildAt(r3);
        if ((r5 instanceof Chip) == false) goto L16;
        if (isChildVisible(r3) == false) goto L16;
        if (((Chip) r5) == r6) goto L14;
        r4 = r4 + 1;
        goto L16
    L14:
        return r4;
    L16:
        r3 = r3 + 1;
        goto L7
    L17:
        return -1;
    }

    public boolean isSelectionRequired() {
        return this.checkableGroup.isSelectionRequired();
    }

    @Override // com.google.android.material.internal.FlowLayout
    public boolean isSingleLine() {
        return super.isSingleLine();
    }

    public boolean isSingleSelection() {
        return this.checkableGroup.isSingleSelection();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int r3 = this.defaultCheckedId;
        if (r3 == (-1)) goto L6;
        this.checkableGroup.check(r3);
        return;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo r5) {
        super.onInitializeAccessibilityNodeInfo(r5);
        AccessibilityNodeInfoCompat r6 = AccessibilityNodeInfoCompat.wrap(r5);
        if (isSingleLine() == false) goto L5;
        int r3 = getVisibleChipCount();
    L6:
        int r4 = getRowCount();
        if (isSingleSelection() == false) goto L9;
        int r7 = 1;
    L10:
        r6.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(r4, r3, false, r7));
        return;
    L9:
        r7 = 2;
        goto L10
    L5:
        r3 = -1;
        goto L6
    }

    public void setChipSpacing(@Dimension int r3) {
        setChipSpacingHorizontal(r3);
        setChipSpacingVertical(r3);
    }

    public void setChipSpacingHorizontal(@Dimension int r3) {
        if (this.chipSpacingHorizontal == r3) goto L6;
        this.chipSpacingHorizontal = r3;
        setItemSpacing(r3);
        requestLayout();
        return;
    }

    public void setChipSpacingHorizontalResource(@DimenRes int r3) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(r3));
    }

    public void setChipSpacingResource(@DimenRes int r3) {
        setChipSpacing(getResources().getDimensionPixelOffset(r3));
    }

    public void setChipSpacingVertical(@Dimension int r3) {
        if (this.chipSpacingVertical == r3) goto L6;
        this.chipSpacingVertical = r3;
        setLineSpacing(r3);
        requestLayout();
        return;
    }

    public void setChipSpacingVerticalResource(@DimenRes int r3) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(r3));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable r3) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(@Nullable Drawable r3) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int r3) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(@Nullable final OnCheckedChangeListener r3) {
        if (r3 != null) goto L5;
        setOnCheckedStateChangeListener(null);
        return;
    L5:
        setOnCheckedStateChangeListener(new AnonymousClass2(this, r3));
    }

    public void setOnCheckedStateChangeListener(@Nullable OnCheckedStateChangeListener r3) {
        this.onCheckedStateChangeListener = r3;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener r3) {
        PassThroughHierarchyChangeListener.access$302(this.passThroughListener, r3);
    }

    public void setSelectionRequired(boolean r3) {
        this.checkableGroup.setSelectionRequired(r3);
    }

    @Deprecated
    public void setShowDividerHorizontal(int r3) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int r3) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean r3) {
        super.setSingleLine(r3);
    }

    public void setSingleSelection(boolean r3) {
        this.checkableGroup.setSingleSelection(r3);
    }

    public ChipGroup(Context r3, AttributeSet r4) {
        this(r3, r4, R.attr.chipGroupStyle);
    }

    @Override // android.view.ViewGroup
    @NonNull
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return new LayoutParams(r3);
    }

    public void setSingleLine(@BoolRes int r3) {
        setSingleLine(getResources().getBoolean(r3));
    }

    public void setSingleSelection(@BoolRes int r3) {
        setSingleSelection(getResources().getBoolean(r3));
    }

    public ChipGroup(Context r9, AttributeSet r10, int r11) {
        int r4 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(r9, r10, r11, r4), r10, r11);
        CheckableGroup<Chip> r12 = new CheckableGroup();
        this.checkableGroup = r12;
        PassThroughHierarchyChangeListener r6 = new PassThroughHierarchyChangeListener(this, null);
        this.passThroughListener = r6;
        TypedArray r13 = ThemeEnforcement.obtainStyledAttributes(getContext(), r10, R.styleable.ChipGroup, r11, r4, new int[0]);
        int r14 = r13.getDimensionPixelOffset(R.styleable.ChipGroup_chipSpacing, 0);
        setChipSpacingHorizontal(r13.getDimensionPixelOffset(R.styleable.ChipGroup_chipSpacingHorizontal, r14));
        setChipSpacingVertical(r13.getDimensionPixelOffset(R.styleable.ChipGroup_chipSpacingVertical, r14));
        setSingleLine(r13.getBoolean(R.styleable.ChipGroup_singleLine, false));
        setSingleSelection(r13.getBoolean(R.styleable.ChipGroup_singleSelection, false));
        setSelectionRequired(r13.getBoolean(R.styleable.ChipGroup_selectionRequired, false));
        this.defaultCheckedId = r13.getResourceId(R.styleable.ChipGroup_checkedChip, -1);
        r13.recycle();
        r12.setOnCheckedStateChangeListener(new AnonymousClass1(this));
        super.setOnHierarchyChangeListener(r6);
        ViewCompat.setImportantForAccessibility(this, 1);
    }
}
