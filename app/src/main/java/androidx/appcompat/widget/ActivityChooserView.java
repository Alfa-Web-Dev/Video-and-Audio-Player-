package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.ActivityChooserModelClient {
    private final View mActivityChooserContent;
    private final Drawable mActivityChooserContentBackground;
    final ActivityChooserViewAdapter mAdapter;
    private final Callbacks mCallbacks;
    private int mDefaultActionButtonContentDescription;
    final FrameLayout mDefaultActivityButton;
    private final ImageView mDefaultActivityButtonImage;
    final FrameLayout mExpandActivityOverflowButton;
    private final ImageView mExpandActivityOverflowButtonImage;
    int mInitialActivityCount;
    private boolean mIsAttachedToWindow;
    boolean mIsSelectingDefaultActivity;
    private final int mListPopupMaxWidth;
    private ListPopupWindow mListPopupWindow;
    final DataSetObserver mModelDataSetObserver;
    PopupWindow.OnDismissListener mOnDismissListener;
    private final ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    ActionProvider mProvider;

    private class ActivityChooserViewAdapter extends BaseAdapter {
        private static final int ITEM_VIEW_TYPE_ACTIVITY = 0;
        private static final int ITEM_VIEW_TYPE_COUNT = 3;
        private static final int ITEM_VIEW_TYPE_FOOTER = 1;
        public static final int MAX_ACTIVITY_COUNT_DEFAULT = 4;
        public static final int MAX_ACTIVITY_COUNT_UNLIMITED = Integer.MAX_VALUE;
        private ActivityChooserModel mDataModel;
        private boolean mHighlightDefaultActivity;
        private int mMaxActivityCount;
        private boolean mShowDefaultActivity;
        private boolean mShowFooterView;
        final /* synthetic */ ActivityChooserView this$0;

        ActivityChooserViewAdapter(ActivityChooserView r3) {
            this.this$0 = r3;
            this.mMaxActivityCount = 4;
        }

        public int getActivityCount() {
            return this.mDataModel.getActivityCount();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int r3 = this.mDataModel.getActivityCount();
            if (this.mShowDefaultActivity == false) goto L5;
        L7:
            int r4 = Math.min(r3, this.mMaxActivityCount);
            if (this.mShowFooterView == true) goto L10;
            return r4;
        L10:
            return r4 + 1;
        L5:
            if (this.mDataModel.getDefaultActivity() == null) goto L7;
            r3 = r3 - 1;
            goto L7
        }

        public ActivityChooserModel getDataModel() {
            return this.mDataModel;
        }

        public ResolveInfo getDefaultActivity() {
            return this.mDataModel.getDefaultActivity();
        }

        public int getHistorySize() {
            return this.mDataModel.getHistorySize();
        }

        @Override // android.widget.Adapter
        public Object getItem(int r3) {
            int r4 = getItemViewType(r3);
            if (r4 == 0) goto L11;
            if (r4 != 1) goto L9;
            return null;
        L9:
            throw new IllegalArgumentException();
        L11:
            if (this.mShowDefaultActivity == true) goto L16;
            if (this.mDataModel.getDefaultActivity() == null) goto L16;
            r3 = r3 + 1;
        L16:
            return this.mDataModel.getActivity(r3);
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int r3) {
            if (this.mShowFooterView == true) goto L5;
            return 0;
        L5:
            if (r3 != (getCount() - 1)) goto L9;
            return 1;
        L9:
            return 0;
        }

        public boolean getShowDefaultActivity() {
            return this.mShowDefaultActivity;
        }

        @Override // android.widget.Adapter
        public View getView(int r6, View r7, ViewGroup r8) {
            int r3 = getItemViewType(r6);
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            if (r7 != null) goto L7;
        L10:
            View r9 = LayoutInflater.from(this.this$0.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, r8, false);
            r9.setId(1);
            ((TextView) r9.findViewById(R.id.title)).setText(this.this$0.getContext().getString(R.string.abc_activity_chooser_view_see_all));
            return r9;
        L7:
            if (r7.getId() != 1) goto L10;
            return r7;
        L13:
            throw new IllegalArgumentException();
        L14:
            if (r7 != null) goto L16;
        L17:
            r7 = LayoutInflater.from(this.this$0.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, r8, false);
        L18:
            PackageManager r10 = this.this$0.getContext().getPackageManager();
            ImageView r4 = (ImageView) r7.findViewById(R.id.icon);
            ResolveInfo r5 = (ResolveInfo) getItem(r6);
            r4.setImageDrawable(r5.loadIcon(r10));
            ((TextView) r7.findViewById(R.id.title)).setText(r5.loadLabel(r10));
            if (this.mShowDefaultActivity == false) goto L25;
            if (r6 != 0) goto L25;
            if (this.mHighlightDefaultActivity == false) goto L25;
            r7.setActivated(true);
            return r7;
        L25:
            r7.setActivated(false);
            return r7;
        L16:
            if (r7.getId() == R.id.list_item) goto L18;
            goto L17
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public int measureContentWidth() {
            int r3 = this.mMaxActivityCount;
            this.mMaxActivityCount = Integer.MAX_VALUE;
            int r4 = 0;
            int r5 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int r6 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int r7 = getCount();
            int r8 = 0;
            View r9 = null;
        L3:
            if (r4 >= r7) goto L5;
            r9 = getView(r4, r9, null);
            r9.measure(r5, r6);
            r8 = Math.max(r8, r9.getMeasuredWidth());
            r4 = r4 + 1;
            goto L3
        L5:
            this.mMaxActivityCount = r3;
            return r8;
        }

        public void setDataModel(ActivityChooserModel r3) {
            ActivityChooserModel r4 = this.this$0.mAdapter.getDataModel();
            if (r4 != null) goto L5;
        L7:
            this.mDataModel = r3;
            if (r3 != null) goto L10;
        L12:
            notifyDataSetChanged();
            return;
        L10:
            if (this.this$0.isShown() == false) goto L12;
            r3.registerObserver(this.this$0.mModelDataSetObserver);
            goto L12
        L5:
            if (this.this$0.isShown() == false) goto L7;
            r4.unregisterObserver(this.this$0.mModelDataSetObserver);
            goto L7
        }

        public void setMaxActivityCount(int r3) {
            if (this.mMaxActivityCount == r3) goto L6;
            this.mMaxActivityCount = r3;
            notifyDataSetChanged();
            return;
        }

        public void setShowDefaultActivity(boolean r3, boolean r4) {
            if (this.mShowDefaultActivity == r3) goto L5;
        L8:
            this.mShowDefaultActivity = r3;
            this.mHighlightDefaultActivity = r4;
            notifyDataSetChanged();
            return;
        L5:
            if (this.mHighlightDefaultActivity != r4) goto L8;
        }

        public void setShowFooterView(boolean r3) {
            if (this.mShowFooterView == r3) goto L6;
            this.mShowFooterView = r3;
            notifyDataSetChanged();
            return;
        }
    }

    private class Callbacks implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        final /* synthetic */ ActivityChooserView this$0;

        Callbacks(ActivityChooserView r3) {
            this.this$0 = r3;
        }

        private void notifyOnDismissListener() {
            PopupWindow.OnDismissListener r3 = this.this$0.mOnDismissListener;
            if (r3 == null) goto L6;
            r3.onDismiss();
            return;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            ActivityChooserView r4 = this.this$0;
            if (r3 != r4.mDefaultActivityButton) goto L9;
            r4.dismissPopup();
            ResolveInfo r5 = this.this$0.mAdapter.getDefaultActivity();
            int r6 = this.this$0.mAdapter.getDataModel().getActivityIndex(r5);
            Intent r7 = this.this$0.mAdapter.getDataModel().chooseActivity(r6);
            if (r7 == null) goto L14;
            r7.addFlags(524288);
            this.this$0.getContext().startActivity(r7);
            return;
        L14:
            return;
        L9:
            if (r3 != r4.mExpandActivityOverflowButton) goto L13;
            r4.mIsSelectingDefaultActivity = false;
            r4.showPopupUnchecked(r4.mInitialActivityCount);
            return;
        L13:
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            notifyOnDismissListener();
            ActionProvider r3 = this.this$0.mProvider;
            if (r3 == null) goto L6;
            r3.subUiVisibilityChanged(false);
            return;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r3, View r4, int r5, long r6) {
            int r7 = ((ActivityChooserViewAdapter) r3.getAdapter()).getItemViewType(r5);
            if (r7 != 0) goto L5;
            this.this$0.dismissPopup();
            ActivityChooserView r8 = this.this$0;
            if (r8.mIsSelectingDefaultActivity == false) goto L16;
            if (r5 <= 0) goto L23;
            r8.mAdapter.getDataModel().setDefaultActivity(r5);
            return;
        L23:
            return;
        L16:
            if (r8.mAdapter.getShowDefaultActivity() == true) goto L19;
            r5 = r5 + 1;
        L19:
            Intent r9 = this.this$0.mAdapter.getDataModel().chooseActivity(r5);
            if (r9 == null) goto L24;
            r9.addFlags(524288);
            this.this$0.getContext().startActivity(r9);
            return;
        L24:
            return;
        L5:
            if (r7 != 1) goto L9;
            this.this$0.showPopupUnchecked(Integer.MAX_VALUE);
            return;
        L9:
            throw new IllegalArgumentException();
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r3) {
            ActivityChooserView r4 = this.this$0;
            if (r3 != r4.mDefaultActivityButton) goto L9;
            if (r4.mAdapter.getCount() <= 0) goto L7;
            ActivityChooserView r5 = this.this$0;
            r5.mIsSelectingDefaultActivity = true;
            r5.showPopupUnchecked(r5.mInitialActivityCount);
        L7:
            return true;
        L9:
            throw new IllegalArgumentException();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static class InnerLayout extends LinearLayout {
        private static final int[] TINT_ATTRS = null;

        static {
            TINT_ATTRS = new int[]{android.R.attr.background};
        }

        public InnerLayout(Context r3, AttributeSet r4) {
            super(r3, r4);
            TintTypedArray r5 = TintTypedArray.obtainStyledAttributes(r3, r4, TINT_ATTRS);
            setBackgroundDrawable(r5.getDrawable(0));
            r5.recycle();
        }
    }

    public ActivityChooserView(@NonNull Context r3) {
        this(r3, null);
    }

    public boolean dismissPopup() {
        if (isShowingPopup() == false) goto L9;
        getListPopupWindow().dismiss();
        ViewTreeObserver r3 = getViewTreeObserver();
        if (r3.isAlive() == false) goto L10;
        r3.removeGlobalOnLayoutListener(this.mOnGlobalLayoutListener);
        return true;
    L10:
        return true;
    L9:
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ActivityChooserModel getDataModel() {
        return this.mAdapter.getDataModel();
    }

    ListPopupWindow getListPopupWindow() {
        if (this.mListPopupWindow != null) goto L6;
        ListPopupWindow r3 = new ListPopupWindow(getContext());
        this.mListPopupWindow = r3;
        r3.setAdapter(this.mAdapter);
        this.mListPopupWindow.setAnchorView(this);
        this.mListPopupWindow.setModal(true);
        this.mListPopupWindow.setOnItemClickListener(this.mCallbacks);
        this.mListPopupWindow.setOnDismissListener(this.mCallbacks);
    L6:
        return this.mListPopupWindow;
    }

    public boolean isShowingPopup() {
        return getListPopupWindow().isShowing();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel r3 = this.mAdapter.getDataModel();
        if (r3 == null) goto L5;
        r3.registerObserver(this.mModelDataSetObserver);
    L5:
        this.mIsAttachedToWindow = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel r3 = this.mAdapter.getDataModel();
        if (r3 == null) goto L5;
        r3.unregisterObserver(this.mModelDataSetObserver);
    L5:
        ViewTreeObserver r4 = getViewTreeObserver();
        if (r4.isAlive() == false) goto L9;
        r4.removeGlobalOnLayoutListener(this.mOnGlobalLayoutListener);
    L9:
        if (isShowingPopup() == false) goto L11;
        dismissPopup();
    L11:
        this.mIsAttachedToWindow = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        this.mActivityChooserContent.layout(0, 0, r6 - r4, r7 - r5);
        if (isShowingPopup() == true) goto L6;
        dismissPopup();
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        View r5 = this.mActivityChooserContent;
        if (this.mDefaultActivityButton.getVisibility() == 0) goto L5;
        r4 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r4), 1073741824);
    L5:
        measureChild(r5, r3, r4);
        setMeasuredDimension(r5.getMeasuredWidth(), r5.getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.ActivityChooserModel.ActivityChooserModelClient
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setActivityChooserModel(ActivityChooserModel r3) {
        this.mAdapter.setDataModel(r3);
        if (isShowingPopup() == false) goto L6;
        dismissPopup();
        showPopup();
        return;
    }

    public void setDefaultActionButtonContentDescription(int r3) {
        this.mDefaultActionButtonContentDescription = r3;
    }

    public void setExpandActivityOverflowButtonContentDescription(int r3) {
        String r4 = getContext().getString(r3);
        this.mExpandActivityOverflowButtonImage.setContentDescription(r4);
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable r3) {
        this.mExpandActivityOverflowButtonImage.setImageDrawable(r3);
    }

    public void setInitialActivityCount(int r3) {
        this.mInitialActivityCount = r3;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener r3) {
        this.mOnDismissListener = r3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setProvider(ActionProvider r3) {
        this.mProvider = r3;
    }

    public boolean showPopup() {
        if (isShowingPopup() == false) goto L5;
    L9:
        return false;
    L5:
        if (this.mIsAttachedToWindow == false) goto L9;
        this.mIsSelectingDefaultActivity = false;
        showPopupUnchecked(this.mInitialActivityCount);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void showPopupUnchecked(int r6) {
        if (this.mAdapter.getDataModel() == null) goto L28;
        getViewTreeObserver().addOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
        if (this.mDefaultActivityButton.getVisibility() != 0) goto L7;
        ?? r3 = 1;
    L8:
        int r4 = this.mAdapter.getActivityCount();
        if (r6 != Integer.MAX_VALUE) goto L11;
    L13:
        this.mAdapter.setShowFooterView(false);
        this.mAdapter.setMaxActivityCount(r6);
    L14:
        ListPopupWindow r7 = getListPopupWindow();
        if (r7.isShowing() == false) goto L17;
        return;
    L17:
        if (this.mIsSelectingDefaultActivity == true) goto L21;
        if (r3 == 0) goto L21;
        this.mAdapter.setShowDefaultActivity(false, false);
    L22:
        r7.setContentWidth(Math.min(this.mAdapter.measureContentWidth(), this.mListPopupMaxWidth));
        r7.show();
        ActionProvider r5 = this.mProvider;
        if (r5 == null) goto L25;
        r5.subUiVisibilityChanged(true);
    L25:
        r7.getListView().setContentDescription(getContext().getString(R.string.abc_activitychooserview_choose_application));
        r7.getListView().setSelector(new ColorDrawable(0));
        return;
    L21:
        this.mAdapter.setShowDefaultActivity(true, r3);
        goto L22
    L11:
        if (r4 <= (r6 + r3)) goto L13;
        this.mAdapter.setShowFooterView(true);
        this.mAdapter.setMaxActivityCount(r6 - 1);
        goto L14
    L7:
        r3 = 0;
        goto L8
    L28:
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    void updateAppearance() {
        if (this.mAdapter.getCount() <= 0) goto L5;
        this.mExpandActivityOverflowButton.setEnabled(true);
    L6:
        int r3 = this.mAdapter.getActivityCount();
        int r4 = this.mAdapter.getHistorySize();
        if (r3 == 1) goto L12;
        if (r3 <= 1) goto L11;
        if (r4 > 0) goto L12;
    L11:
        this.mDefaultActivityButton.setVisibility(8);
    L16:
        if (this.mDefaultActivityButton.getVisibility() != 0) goto L19;
        this.mActivityChooserContent.setBackgroundDrawable(this.mActivityChooserContentBackground);
        return;
    L19:
        this.mActivityChooserContent.setBackgroundDrawable(null);
        return;
    L12:
        this.mDefaultActivityButton.setVisibility(0);
        ResolveInfo r5 = this.mAdapter.getDefaultActivity();
        PackageManager r6 = getContext().getPackageManager();
        this.mDefaultActivityButtonImage.setImageDrawable(r5.loadIcon(r6));
        if (this.mDefaultActionButtonContentDescription == 0) goto L16;
        CharSequence r7 = r5.loadLabel(r6);
        String r8 = getContext().getString(this.mDefaultActionButtonContentDescription, new Object[]{r7});
        this.mDefaultActivityButton.setContentDescription(r8);
        goto L16
    L5:
        this.mExpandActivityOverflowButton.setEnabled(false);
        goto L6
    }

    public ActivityChooserView(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    public ActivityChooserView(@NonNull Context r11, @Nullable AttributeSet r12, int r13) {
        super(r11, r12, r13);
        this.mModelDataSetObserver = new AnonymousClass1(this);
        this.mOnGlobalLayoutListener = new AnonymousClass2(this);
        this.mInitialActivityCount = 4;
        TypedArray r7 = r11.obtainStyledAttributes(r12, R.styleable.ActivityChooserView, r13, 0);
        ViewCompat.saveAttributeDataForStyleable(this, r11, R.styleable.ActivityChooserView, r12, r7, r13, 0);
        this.mInitialActivityCount = r7.getInt(R.styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable r14 = r7.getDrawable(R.styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        r7.recycle();
        LayoutInflater.from(getContext()).inflate(R.layout.abc_activity_chooser_view, this, true);
        Callbacks r15 = new Callbacks(this);
        this.mCallbacks = r15;
        View r16 = findViewById(R.id.activity_chooser_view_content);
        this.mActivityChooserContent = r16;
        this.mActivityChooserContentBackground = r16.getBackground();
        FrameLayout r17 = (FrameLayout) findViewById(R.id.default_activity_button);
        this.mDefaultActivityButton = r17;
        r17.setOnClickListener(r15);
        r17.setOnLongClickListener(r15);
        this.mDefaultActivityButtonImage = (ImageView) r17.findViewById(R.id.image);
        final FrameLayout r18 = (FrameLayout) findViewById(R.id.expand_activities_button);
        r18.setOnClickListener(r15);
        r18.setAccessibilityDelegate(new AnonymousClass3(this));
        r18.setOnTouchListener(new AnonymousClass4(this, r18));
        this.mExpandActivityOverflowButton = r18;
        ImageView r19 = (ImageView) r18.findViewById(R.id.image);
        this.mExpandActivityOverflowButtonImage = r19;
        r19.setImageDrawable(r14);
        ActivityChooserViewAdapter r110 = new ActivityChooserViewAdapter(this);
        this.mAdapter = r110;
        r110.registerDataSetObserver(new AnonymousClass5(this));
        Resources r111 = r11.getResources();
        this.mListPopupMaxWidth = Math.max(r111.getDisplayMetrics().widthPixels / 2, r111.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
    }
}
