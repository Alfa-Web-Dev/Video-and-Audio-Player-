package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Preference implements Comparable<Preference> {
    public static final int DEFAULT_ORDER = Integer.MAX_VALUE;
    private boolean mAllowDividerAbove;
    private boolean mAllowDividerBelow;
    private boolean mBaseMethodCalled;
    private final View.OnClickListener mClickListener;
    private Context mContext;
    private Object mDefaultValue;
    private String mDependencyKey;
    private boolean mDependencyMet;
    private List<Preference> mDependents;
    private boolean mEnabled;
    private Bundle mExtras;
    private String mFragment;
    private boolean mHasId;
    private boolean mHasSingleLineTitleAttr;
    private Drawable mIcon;
    private int mIconResId;
    private boolean mIconSpaceReserved;
    private long mId;
    private Intent mIntent;
    private String mKey;
    private int mLayoutResId;
    private OnPreferenceChangeInternalListener mListener;
    private OnPreferenceChangeListener mOnChangeListener;
    private OnPreferenceClickListener mOnClickListener;
    private int mOrder;
    private boolean mParentDependencyMet;
    private PreferenceGroup mParentGroup;
    private boolean mPersistent;

    @Nullable
    private PreferenceDataStore mPreferenceDataStore;

    @Nullable
    private PreferenceManager mPreferenceManager;
    private boolean mRequiresKey;
    private boolean mSelectable;
    private boolean mShouldDisableView;
    private boolean mSingleLineTitle;
    private CharSequence mSummary;
    private CharSequence mTitle;
    private int mViewId;
    private boolean mVisible;
    private boolean mWasDetached;
    private int mWidgetLayoutResId;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = null;

        static {
            CREATOR = new AnonymousClass1();
        }

        public BaseSavedState(Parcel r3) {
            super(r3);
        }

        public BaseSavedState(Parcelable r3) {
            super(r3);
        }
    }

    interface OnPreferenceChangeInternalListener {
        void onPreferenceChange(Preference r3);

        void onPreferenceHierarchyChange(Preference r3);

        void onPreferenceVisibilityChange(Preference r3);
    }

    public interface OnPreferenceChangeListener {
        boolean onPreferenceChange(Preference r3, Object r4);
    }

    public interface OnPreferenceClickListener {
        boolean onPreferenceClick(Preference r3);
    }

    public Preference(Context r5, AttributeSet r6, int r7, int r8) {
        this.mOrder = Integer.MAX_VALUE;
        this.mViewId = 0;
        this.mEnabled = true;
        this.mSelectable = true;
        this.mPersistent = true;
        this.mDependencyMet = true;
        this.mParentDependencyMet = true;
        this.mVisible = true;
        this.mAllowDividerAbove = true;
        this.mAllowDividerBelow = true;
        this.mSingleLineTitle = true;
        this.mShouldDisableView = true;
        this.mLayoutResId = R.layout.preference;
        this.mClickListener = new AnonymousClass1(this);
        this.mContext = r5;
        TypedArray r9 = r5.obtainStyledAttributes(r6, R.styleable.Preference, r7, r8);
        this.mIconResId = TypedArrayUtils.getResourceId(r9, R.styleable.Preference_icon, R.styleable.Preference_android_icon, 0);
        this.mKey = TypedArrayUtils.getString(r9, R.styleable.Preference_key, R.styleable.Preference_android_key);
        this.mTitle = TypedArrayUtils.getText(r9, R.styleable.Preference_title, R.styleable.Preference_android_title);
        this.mSummary = TypedArrayUtils.getText(r9, R.styleable.Preference_summary, R.styleable.Preference_android_summary);
        this.mOrder = TypedArrayUtils.getInt(r9, R.styleable.Preference_order, R.styleable.Preference_android_order, Integer.MAX_VALUE);
        this.mFragment = TypedArrayUtils.getString(r9, R.styleable.Preference_fragment, R.styleable.Preference_android_fragment);
        this.mLayoutResId = TypedArrayUtils.getResourceId(r9, R.styleable.Preference_layout, R.styleable.Preference_android_layout, R.layout.preference);
        this.mWidgetLayoutResId = TypedArrayUtils.getResourceId(r9, R.styleable.Preference_widgetLayout, R.styleable.Preference_android_widgetLayout, 0);
        this.mEnabled = TypedArrayUtils.getBoolean(r9, R.styleable.Preference_enabled, R.styleable.Preference_android_enabled, true);
        this.mSelectable = TypedArrayUtils.getBoolean(r9, R.styleable.Preference_selectable, R.styleable.Preference_android_selectable, true);
        this.mPersistent = TypedArrayUtils.getBoolean(r9, R.styleable.Preference_persistent, R.styleable.Preference_android_persistent, true);
        this.mDependencyKey = TypedArrayUtils.getString(r9, R.styleable.Preference_dependency, R.styleable.Preference_android_dependency);
        int r10 = R.styleable.Preference_allowDividerAbove;
        this.mAllowDividerAbove = TypedArrayUtils.getBoolean(r9, r10, r10, this.mSelectable);
        int r11 = R.styleable.Preference_allowDividerBelow;
        this.mAllowDividerBelow = TypedArrayUtils.getBoolean(r9, r11, r11, this.mSelectable);
        if (r9.hasValue(R.styleable.Preference_defaultValue) == false) goto L6;
        this.mDefaultValue = onGetDefaultValue(r9, R.styleable.Preference_defaultValue);
    L8:
        this.mShouldDisableView = TypedArrayUtils.getBoolean(r9, R.styleable.Preference_shouldDisableView, R.styleable.Preference_android_shouldDisableView, true);
        boolean r12 = r9.hasValue(R.styleable.Preference_singleLineTitle);
        this.mHasSingleLineTitleAttr = r12;
        if (r12 == false) goto L11;
        this.mSingleLineTitle = TypedArrayUtils.getBoolean(r9, R.styleable.Preference_singleLineTitle, R.styleable.Preference_android_singleLineTitle, true);
    L11:
        this.mIconSpaceReserved = TypedArrayUtils.getBoolean(r9, R.styleable.Preference_iconSpaceReserved, R.styleable.Preference_android_iconSpaceReserved, false);
        int r13 = R.styleable.Preference_isPreferenceVisible;
        this.mVisible = TypedArrayUtils.getBoolean(r9, r13, r13, true);
        r9.recycle();
        return;
    L6:
        if (r9.hasValue(R.styleable.Preference_android_defaultValue) == false) goto L8;
        this.mDefaultValue = onGetDefaultValue(r9, R.styleable.Preference_android_defaultValue);
        goto L8
    }

    private void dispatchSetInitialValue() {
        if (getPreferenceDataStore() == null) goto L7;
        onSetInitialValue(true, this.mDefaultValue);
        return;
    L7:
        if (shouldPersist() == true) goto L9;
    L13:
        Object r3 = this.mDefaultValue;
        if (r3 == null) goto L17;
        onSetInitialValue(false, r3);
        return;
    L17:
        return;
    L9:
        if (getSharedPreferences().contains(this.mKey) == false) goto L13;
        onSetInitialValue(true, null);
    }

    private void registerDependency() {
        if (TextUtils.isEmpty(this.mDependencyKey) == false) goto L5;
        return;
    L5:
        Preference r3 = findPreferenceInHierarchy(this.mDependencyKey);
        if (r3 == null) goto L10;
        r3.registerDependent(this);
        return;
    L10:
        throw new IllegalStateException("Dependency \"" + this.mDependencyKey + "\" not found for preference \"" + this.mKey + "\" (title: \"" + this.mTitle + "\"");
    }

    private void registerDependent(Preference r3) {
        if (this.mDependents != null) goto L5;
        this.mDependents = new ArrayList();
    L5:
        this.mDependents.add(r3);
        r3.onDependencyChanged(this, shouldDisableDependents());
    }

    private void setEnabledStateOnViews(View r3, boolean r4) {
        r3.setEnabled(r4);
        if ((r3 instanceof ViewGroup) == false) goto L7;
        ViewGroup r5 = (ViewGroup) r3;
        int r6 = r5.getChildCount() - 1;
    L5:
        if (r6 < 0) goto L9;
        setEnabledStateOnViews(r5.getChildAt(r6), r4);
        r6 = r6 - 1;
        goto L5
    L9:
        return;
    }

    private void tryCommit(@NonNull SharedPreferences.Editor r3) {
        if (this.mPreferenceManager.shouldCommit() == false) goto L6;
        r3.apply();
        return;
    }

    private void unregisterDependency() {
        String r3 = this.mDependencyKey;
        if (r3 == null) goto L8;
        Preference r4 = findPreferenceInHierarchy(r3);
        if (r4 == null) goto L9;
        r4.unregisterDependent(this);
        return;
    L9:
        return;
    }

    private void unregisterDependent(Preference r3) {
        List<Preference> r4 = this.mDependents;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    void assignParent(@Nullable PreferenceGroup r3) {
        this.mParentGroup = r3;
    }

    public boolean callChangeListener(Object r3) {
        OnPreferenceChangeListener r4 = this.mOnChangeListener;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.onPreferenceChange(this, r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void clearWasDetached() {
        this.mWasDetached = false;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull Preference r3) {
        return compareTo2(r3);
    }

    void dispatchRestoreInstanceState(Bundle r3) {
        if (hasKey() == false) goto L11;
        Parcelable r4 = r3.getParcelable(this.mKey);
        if (r4 == null) goto L12;
        this.mBaseMethodCalled = false;
        onRestoreInstanceState(r4);
        if (this.mBaseMethodCalled == false) goto L10;
        return;
    L10:
        throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
    L12:
        return;
    }

    void dispatchSaveInstanceState(Bundle r3) {
        if (hasKey() == false) goto L11;
        this.mBaseMethodCalled = false;
        Parcelable r4 = onSaveInstanceState();
        if (this.mBaseMethodCalled == false) goto L10;
        if (r4 == null) goto L12;
        r3.putParcelable(this.mKey, r4);
        return;
    L12:
        return;
    L10:
        throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
    }

    protected Preference findPreferenceInHierarchy(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L9;
        PreferenceManager r4 = this.mPreferenceManager;
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.findPreference(r3);
    L9:
        return null;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDependency() {
        return this.mDependencyKey;
    }

    public Bundle getExtras() {
        if (this.mExtras != null) goto L6;
        this.mExtras = new Bundle();
    L6:
        return this.mExtras;
    }

    StringBuilder getFilterableStringBuilder() {
        StringBuilder r3 = new StringBuilder();
        CharSequence r4 = getTitle();
        if (TextUtils.isEmpty(r4) == true) goto L5;
        r3.append(r4);
        r3.append(TokenParser.SP);
    L5:
        CharSequence r5 = getSummary();
        if (TextUtils.isEmpty(r5) == true) goto L9;
        r3.append(r5);
        r3.append(TokenParser.SP);
    L9:
        if (r3.length() <= 0) goto L11;
        r3.setLength(r3.length() - 1);
    L11:
        return r3;
    }

    public String getFragment() {
        return this.mFragment;
    }

    public Drawable getIcon() {
        if (this.mIcon != null) goto L8;
        int r3 = this.mIconResId;
        if (r3 == 0) goto L8;
        this.mIcon = ContextCompat.getDrawable(this.mContext, r3);
    L8:
        return this.mIcon;
    }

    long getId() {
        return this.mId;
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    public String getKey() {
        return this.mKey;
    }

    public final int getLayoutResource() {
        return this.mLayoutResId;
    }

    public OnPreferenceChangeListener getOnPreferenceChangeListener() {
        return this.mOnChangeListener;
    }

    public OnPreferenceClickListener getOnPreferenceClickListener() {
        return this.mOnClickListener;
    }

    public int getOrder() {
        return this.mOrder;
    }

    @Nullable
    public PreferenceGroup getParent() {
        return this.mParentGroup;
    }

    protected boolean getPersistedBoolean(boolean r3) {
        if (shouldPersist() == true) goto L5;
        return r3;
    L5:
        PreferenceDataStore r4 = getPreferenceDataStore();
        if (r4 == null) goto L10;
        return r4.getBoolean(this.mKey, r3);
    L10:
        return this.mPreferenceManager.getSharedPreferences().getBoolean(this.mKey, r3);
    }

    protected float getPersistedFloat(float r3) {
        if (shouldPersist() == true) goto L5;
        return r3;
    L5:
        PreferenceDataStore r4 = getPreferenceDataStore();
        if (r4 == null) goto L10;
        return r4.getFloat(this.mKey, r3);
    L10:
        return this.mPreferenceManager.getSharedPreferences().getFloat(this.mKey, r3);
    }

    protected int getPersistedInt(int r3) {
        if (shouldPersist() == true) goto L5;
        return r3;
    L5:
        PreferenceDataStore r4 = getPreferenceDataStore();
        if (r4 == null) goto L10;
        return r4.getInt(this.mKey, r3);
    L10:
        return this.mPreferenceManager.getSharedPreferences().getInt(this.mKey, r3);
    }

    protected long getPersistedLong(long r3) {
        if (shouldPersist() == true) goto L5;
        return r3;
    L5:
        PreferenceDataStore r4 = getPreferenceDataStore();
        if (r4 == null) goto L10;
        return r4.getLong(this.mKey, r3);
    L10:
        return this.mPreferenceManager.getSharedPreferences().getLong(this.mKey, r3);
    }

    protected String getPersistedString(String r3) {
        if (shouldPersist() == true) goto L5;
        return r3;
    L5:
        PreferenceDataStore r4 = getPreferenceDataStore();
        if (r4 == null) goto L10;
        return r4.getString(this.mKey, r3);
    L10:
        return this.mPreferenceManager.getSharedPreferences().getString(this.mKey, r3);
    }

    public Set<String> getPersistedStringSet(Set<String> r3) {
        if (shouldPersist() == true) goto L5;
        return r3;
    L5:
        PreferenceDataStore r4 = getPreferenceDataStore();
        if (r4 == null) goto L10;
        return r4.getStringSet(this.mKey, r3);
    L10:
        return this.mPreferenceManager.getSharedPreferences().getStringSet(this.mKey, r3);
    }

    @Nullable
    public PreferenceDataStore getPreferenceDataStore() {
        PreferenceDataStore r3 = this.mPreferenceDataStore;
        if (r3 == null) goto L5;
        return r3;
    L5:
        PreferenceManager r4 = this.mPreferenceManager;
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.getPreferenceDataStore();
    }

    public PreferenceManager getPreferenceManager() {
        return this.mPreferenceManager;
    }

    public SharedPreferences getSharedPreferences() {
        if (this.mPreferenceManager != null) goto L5;
        return null;
    L5:
        if (getPreferenceDataStore() == null) goto L8;
        return null;
    L8:
        return this.mPreferenceManager.getSharedPreferences();
    }

    public boolean getShouldDisableView() {
        return this.mShouldDisableView;
    }

    public CharSequence getSummary() {
        return this.mSummary;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public final int getWidgetLayoutResource() {
        return this.mWidgetLayoutResId;
    }

    public boolean hasKey() {
        return !TextUtils.isEmpty(this.mKey);
    }

    public boolean isEnabled() {
        if (this.mEnabled == true) goto L5;
        return false;
    L5:
        if (this.mDependencyMet == true) goto L7;
        return false;
    L7:
        if (this.mParentDependencyMet == false) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean isIconSpaceReserved() {
        return this.mIconSpaceReserved;
    }

    public boolean isPersistent() {
        return this.mPersistent;
    }

    public boolean isSelectable() {
        return this.mSelectable;
    }

    public final boolean isShown() {
        if (isVisible() == true) goto L6;
        return false;
    L6:
        if (getPreferenceManager() != null) goto L9;
        return false;
    L9:
        if (this != getPreferenceManager().getPreferenceScreen()) goto L12;
        return true;
    L12:
        PreferenceGroup r3 = getParent();
        if (r3 != null) goto L16;
        return false;
    L16:
        return r3.isShown();
    }

    public boolean isSingleLineTitle() {
        return this.mSingleLineTitle;
    }

    public final boolean isVisible() {
        return this.mVisible;
    }

    protected void notifyChanged() {
        OnPreferenceChangeInternalListener r3 = this.mListener;
        if (r3 == null) goto L6;
        r3.onPreferenceChange(this);
        return;
    }

    public void notifyDependencyChange(boolean r5) {
        List<Preference> r3 = this.mDependents;
        if (r3 == null) goto L8;
        int r4 = r3.size();
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L10;
        r3.get(r6).onDependencyChanged(this, r5);
        r6 = r6 + 1;
        goto L6
    L10:
        return;
    }

    protected void notifyHierarchyChanged() {
        OnPreferenceChangeInternalListener r3 = this.mListener;
        if (r3 == null) goto L6;
        r3.onPreferenceHierarchyChange(this);
        return;
    }

    public void onAttached() {
        registerDependency();
    }

    protected void onAttachedToHierarchy(PreferenceManager r3) {
        this.mPreferenceManager = r3;
        if (this.mHasId == true) goto L5;
        this.mId = r3.getNextId();
    L5:
        dispatchSetInitialValue();
    }

    public void onBindViewHolder(PreferenceViewHolder r7) {
        r7.itemView.setOnClickListener(this.mClickListener);
        r7.itemView.setId(this.mViewId);
        TextView r3 = (TextView) r7.findViewById(android.R.id.title);
        int r4 = 8;
        if (r3 == null) goto L10;
        CharSequence r5 = getTitle();
        if (TextUtils.isEmpty(r5) == true) goto L9;
        r3.setText(r5);
        r3.setVisibility(0);
        if (this.mHasSingleLineTitleAttr == false) goto L10;
        r3.setSingleLine(this.mSingleLineTitle);
        goto L10
    L9:
        r3.setVisibility(8);
    L10:
        TextView r6 = (TextView) r7.findViewById(android.R.id.summary);
        if (r6 == null) goto L16;
        CharSequence r8 = getSummary();
        if (TextUtils.isEmpty(r8) == true) goto L15;
        r6.setText(r8);
        r6.setVisibility(0);
        goto L16
    L15:
        r6.setVisibility(8);
    L16:
        ImageView r9 = (ImageView) r7.findViewById(android.R.id.icon);
        if (r9 != null) goto L19;
    L36:
        View r10 = r7.findViewById(R.id.icon_frame);
        if (r10 != null) goto L39;
        r10 = r7.findViewById(16908350);
    L39:
        if (r10 == null) goto L48;
        if (this.mIcon == null) goto L44;
        r10.setVisibility(0);
        goto L48
    L44:
        if (this.mIconSpaceReserved == false) goto L46;
        r4 = 4;
    L46:
        r10.setVisibility(r4);
    L48:
        if (this.mShouldDisableView == false) goto L50;
        setEnabledStateOnViews(r7.itemView, isEnabled());
    L51:
        boolean r11 = isSelectable();
        r7.itemView.setFocusable(r11);
        r7.itemView.setClickable(r11);
        r7.setDividerAllowedAbove(this.mAllowDividerAbove);
        r7.setDividerAllowedBelow(this.mAllowDividerBelow);
        return;
    L50:
        setEnabledStateOnViews(r7.itemView, true);
        goto L51
    L19:
        if (this.mIconResId != 0) goto L23;
        if (this.mIcon != null) goto L23;
    L29:
        if (this.mIcon == null) goto L32;
        r9.setVisibility(0);
        goto L36
    L32:
        if (this.mIconSpaceReserved == false) goto L34;
        int r12 = 4;
    L35:
        r9.setVisibility(r12);
        goto L36
    L34:
        r12 = 8;
    L23:
        if (this.mIcon != null) goto L25;
        this.mIcon = ContextCompat.getDrawable(getContext(), this.mIconResId);
    L25:
        Drawable r13 = this.mIcon;
        if (r13 == null) goto L29;
        r9.setImageDrawable(r13);
        goto L29
    }

    protected void onClick() {
    }

    public void onDependencyChanged(Preference r3, boolean r4) {
        if (this.mDependencyMet != r4) goto L6;
        this.mDependencyMet = !r4;
        notifyDependencyChange(shouldDisableDependents());
        notifyChanged();
        return;
    }

    public void onDetached() {
        unregisterDependency();
        this.mWasDetached = true;
    }

    protected Object onGetDefaultValue(TypedArray r3, int r4) {
        return null;
    }

    @CallSuper
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat r3) {
    }

    public void onParentChanged(Preference r3, boolean r4) {
        if (this.mParentDependencyMet != r4) goto L6;
        this.mParentDependencyMet = !r4;
        notifyDependencyChange(shouldDisableDependents());
        notifyChanged();
        return;
    }

    protected void onPrepareForRemoval() {
        unregisterDependency();
    }

    protected void onRestoreInstanceState(Parcelable r3) {
        this.mBaseMethodCalled = true;
        if (r3 == AbsSavedState.EMPTY_STATE) goto L8;
        if (r3 != null) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
    }

    protected Parcelable onSaveInstanceState() {
        this.mBaseMethodCalled = true;
        return AbsSavedState.EMPTY_STATE;
    }

    protected void onSetInitialValue(@Nullable Object r3) {
    }

    public Bundle peekExtras() {
        return this.mExtras;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void performClick(View r3) {
        performClick();
    }

    protected boolean persistBoolean(boolean r4) {
        if (shouldPersist() == true) goto L7;
        return false;
    L7:
        if (r4 != getPersistedBoolean(!r4)) goto L9;
        return true;
    L9:
        PreferenceDataStore r3 = getPreferenceDataStore();
        if (r3 == null) goto L12;
        r3.putBoolean(this.mKey, r4);
    L13:
        return true;
    L12:
        SharedPreferences.Editor r5 = this.mPreferenceManager.getEditor();
        r5.putBoolean(this.mKey, r4);
        tryCommit(r5);
        goto L13
    }

    protected boolean persistFloat(float r4) {
        if (shouldPersist() == true) goto L7;
        return false;
    L7:
        if (r4 != getPersistedFloat(Float.NaN)) goto L9;
        return true;
    L9:
        PreferenceDataStore r3 = getPreferenceDataStore();
        if (r3 == null) goto L12;
        r3.putFloat(this.mKey, r4);
    L13:
        return true;
    L12:
        SharedPreferences.Editor r5 = this.mPreferenceManager.getEditor();
        r5.putFloat(this.mKey, r4);
        tryCommit(r5);
        goto L13
    }

    protected boolean persistInt(int r4) {
        if (shouldPersist() == true) goto L7;
        return false;
    L7:
        if (r4 != getPersistedInt(~r4)) goto L9;
        return true;
    L9:
        PreferenceDataStore r3 = getPreferenceDataStore();
        if (r3 == null) goto L12;
        r3.putInt(this.mKey, r4);
    L13:
        return true;
    L12:
        SharedPreferences.Editor r5 = this.mPreferenceManager.getEditor();
        r5.putInt(this.mKey, r4);
        tryCommit(r5);
        goto L13
    }

    protected boolean persistLong(long r4) {
        if (shouldPersist() == true) goto L7;
        return false;
    L7:
        if (r4 != getPersistedLong(~r4)) goto L9;
        return true;
    L9:
        PreferenceDataStore r3 = getPreferenceDataStore();
        if (r3 == null) goto L12;
        r3.putLong(this.mKey, r4);
    L13:
        return true;
    L12:
        SharedPreferences.Editor r5 = this.mPreferenceManager.getEditor();
        r5.putLong(this.mKey, r4);
        tryCommit(r5);
        goto L13
    }

    protected boolean persistString(String r4) {
        if (shouldPersist() == true) goto L7;
        return false;
    L7:
        if (TextUtils.equals(r4, getPersistedString(null)) == false) goto L9;
        return true;
    L9:
        PreferenceDataStore r3 = getPreferenceDataStore();
        if (r3 == null) goto L12;
        r3.putString(this.mKey, r4);
    L13:
        return true;
    L12:
        SharedPreferences.Editor r5 = this.mPreferenceManager.getEditor();
        r5.putString(this.mKey, r4);
        tryCommit(r5);
        goto L13
    }

    public boolean persistStringSet(Set<String> r4) {
        if (shouldPersist() == true) goto L7;
        return false;
    L7:
        if (r4.equals(getPersistedStringSet(null)) == false) goto L9;
        return true;
    L9:
        PreferenceDataStore r3 = getPreferenceDataStore();
        if (r3 == null) goto L12;
        r3.putStringSet(this.mKey, r4);
    L13:
        return true;
    L12:
        SharedPreferences.Editor r5 = this.mPreferenceManager.getEditor();
        r5.putStringSet(this.mKey, r4);
        tryCommit(r5);
        goto L13
    }

    void requireKey() {
        if (TextUtils.isEmpty(this.mKey) == true) goto L7;
        this.mRequiresKey = true;
        return;
    L7:
        throw new IllegalStateException("Preference does not have a key assigned.");
    }

    public void restoreHierarchyState(Bundle r3) {
        dispatchRestoreInstanceState(r3);
    }

    public void saveHierarchyState(Bundle r3) {
        dispatchSaveInstanceState(r3);
    }

    public void setDefaultValue(Object r3) {
        this.mDefaultValue = r3;
    }

    public void setDependency(String r3) {
        unregisterDependency();
        this.mDependencyKey = r3;
        registerDependency();
    }

    public void setEnabled(boolean r3) {
        if (this.mEnabled == r3) goto L6;
        this.mEnabled = r3;
        notifyDependencyChange(shouldDisableDependents());
        notifyChanged();
        return;
    }

    public void setFragment(String r3) {
        this.mFragment = r3;
    }

    public void setIcon(Drawable r3) {
        if (r3 == null) goto L4;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (this.mIcon == r3) goto L11;
    L8:
        this.mIcon = r3;
        this.mIconResId = 0;
        notifyChanged();
        return;
    L11:
        return;
    L4:
        if (this.mIcon != null) goto L8;
        goto L5
    }

    public void setIconSpaceReserved(boolean r3) {
        this.mIconSpaceReserved = r3;
        notifyChanged();
    }

    public void setIntent(Intent r3) {
        this.mIntent = r3;
    }

    public void setKey(String r3) {
        this.mKey = r3;
        if (this.mRequiresKey == true) goto L5;
        return;
    L5:
        if (hasKey() == true) goto L9;
        requireKey();
        return;
    }

    public void setLayoutResource(int r3) {
        this.mLayoutResId = r3;
    }

    final void setOnPreferenceChangeInternalListener(OnPreferenceChangeInternalListener r3) {
        this.mListener = r3;
    }

    public void setOnPreferenceChangeListener(OnPreferenceChangeListener r3) {
        this.mOnChangeListener = r3;
    }

    public void setOnPreferenceClickListener(OnPreferenceClickListener r3) {
        this.mOnClickListener = r3;
    }

    public void setOrder(int r3) {
        if (r3 == this.mOrder) goto L6;
        this.mOrder = r3;
        notifyHierarchyChanged();
        return;
    }

    public void setPersistent(boolean r3) {
        this.mPersistent = r3;
    }

    public void setPreferenceDataStore(PreferenceDataStore r3) {
        this.mPreferenceDataStore = r3;
    }

    public void setSelectable(boolean r3) {
        if (this.mSelectable == r3) goto L6;
        this.mSelectable = r3;
        notifyChanged();
        return;
    }

    public void setShouldDisableView(boolean r3) {
        this.mShouldDisableView = r3;
        notifyChanged();
    }

    public void setSingleLineTitle(boolean r3) {
        this.mHasSingleLineTitleAttr = true;
        this.mSingleLineTitle = r3;
    }

    public void setSummary(CharSequence r3) {
        if (r3 == null) goto L4;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.equals(this.mSummary) == true) goto L11;
    L8:
        this.mSummary = r3;
        notifyChanged();
        return;
    L11:
        return;
    L4:
        if (this.mSummary != null) goto L8;
        goto L5
    }

    public void setTitle(CharSequence r3) {
        if (r3 == null) goto L4;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.equals(this.mTitle) == true) goto L11;
    L8:
        this.mTitle = r3;
        notifyChanged();
        return;
    L11:
        return;
    L4:
        if (this.mTitle != null) goto L8;
        goto L5
    }

    public void setViewId(int r3) {
        this.mViewId = r3;
    }

    public final void setVisible(boolean r3) {
        if (this.mVisible == r3) goto L8;
        this.mVisible = r3;
        OnPreferenceChangeInternalListener r4 = this.mListener;
        if (r4 == null) goto L9;
        r4.onPreferenceVisibilityChange(this);
        return;
    L9:
        return;
    }

    public void setWidgetLayoutResource(int r3) {
        this.mWidgetLayoutResId = r3;
    }

    public boolean shouldDisableDependents() {
        return !isEnabled();
    }

    protected boolean shouldPersist() {
        if (this.mPreferenceManager != null) goto L5;
        return false;
    L5:
        if (isPersistent() == true) goto L7;
        return false;
    L7:
        if (hasKey() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public String toString() {
        return getFilterableStringBuilder().toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean wasDetached() {
        return this.mWasDetached;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull Preference r3) {
        int r4 = this.mOrder;
        int r5 = r3.mOrder;
        if (r4 != r5) goto L5;
        CharSequence r6 = this.mTitle;
        CharSequence r7 = r3.mTitle;
        if (r6 != r7) goto L10;
        return 0;
    L10:
        if (r6 != null) goto L13;
        return 1;
    L13:
        if (r7 != null) goto L17;
        return -1;
    L17:
        return r6.toString().compareToIgnoreCase(r3.mTitle.toString());
    L5:
        return r4 - r5;
    }

    @Deprecated
    protected void onSetInitialValue(boolean r3, Object r4) {
        onSetInitialValue(r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void performClick() {
        if (isEnabled() == false) goto L22;
        onClick();
        OnPreferenceClickListener r3 = this.mOnClickListener;
        if (r3 != null) goto L8;
    L10:
        PreferenceManager r4 = getPreferenceManager();
        if (r4 == null) goto L18;
        PreferenceManager.OnPreferenceTreeClickListener r5 = r4.getOnPreferenceTreeClickListener();
        if (r5 == null) goto L18;
        if (r5.onPreferenceTreeClick(this) == false) goto L18;
        return;
    L18:
        if (this.mIntent == null) goto L21;
        getContext().startActivity(this.mIntent);
        return;
    L21:
        return;
    L8:
        if (r3.onPreferenceClick(this) == false) goto L10;
        return;
    }

    public void setTitle(int r3) {
        setTitle(this.mContext.getString(r3));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void onAttachedToHierarchy(PreferenceManager r3, long r4) {
        this.mId = r4;
        this.mHasId = true;
        onAttachedToHierarchy(r3);     // Catch: Throwable -> L6
        this.mHasId = false;
        return;
    L6:
        th = move-exception;
        this.mHasId = false;
        throw th;
    }

    public void setIcon(int r3) {
        setIcon(ContextCompat.getDrawable(this.mContext, r3));
        this.mIconResId = r3;
    }

    public void setSummary(int r3) {
        setSummary(this.mContext.getString(r3));
    }

    public Preference(Context r3, AttributeSet r4, int r5) {
        this(r3, r4, r5, 0);
    }

    public Preference(Context r3, AttributeSet r4) {
        this(r3, r4, TypedArrayUtils.getAttr(r3, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }

    public Preference(Context r3) {
        this(r3, null);
    }
}
