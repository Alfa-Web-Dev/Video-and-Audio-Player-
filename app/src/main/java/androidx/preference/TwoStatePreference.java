package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TwoStatePreference extends Preference {
    protected boolean mChecked;
    private boolean mCheckedSet;
    private boolean mDisableDependentsState;
    private CharSequence mSummaryOff;
    private CharSequence mSummaryOn;

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean checked;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState(Parcel r3) {
            super(r3);
            boolean r4 = true;
            if (r3.readInt() == 1) goto L6;
            r4 = false;
        L6:
            this.checked = r4;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.checked ? 1 : 0);
        }

        public SavedState(Parcelable r3) {
            super(r3);
        }
    }

    public TwoStatePreference(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
    }

    public boolean getDisableDependentsState() {
        return this.mDisableDependentsState;
    }

    public CharSequence getSummaryOff() {
        return this.mSummaryOff;
    }

    public CharSequence getSummaryOn() {
        return this.mSummaryOn;
    }

    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // androidx.preference.Preference
    protected void onClick() {
        super.onClick();
        boolean r3 = !isChecked();
        if (callChangeListener(Boolean.valueOf(r3)) == false) goto L6;
        setChecked(r3);
        return;
    }

    @Override // androidx.preference.Preference
    protected Object onGetDefaultValue(TypedArray r3, int r4) {
        return Boolean.valueOf(r3.getBoolean(r4, false));
    }

    @Override // androidx.preference.Preference
    protected void onRestoreInstanceState(Parcelable r3) {
        if (r3 != null) goto L4;
    L8:
        super.onRestoreInstanceState(r3);
        return;
    L4:
        if (r3.getClass().equals(SavedState.class) == false) goto L8;
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        setChecked(r4.checked);
    }

    @Override // androidx.preference.Preference
    protected Parcelable onSaveInstanceState() {
        Parcelable r3 = super.onSaveInstanceState();
        if (isPersistent() == false) goto L5;
        return r3;
    L5:
        SavedState r4 = new SavedState(r3);
        r4.checked = isChecked();
        return r4;
    }

    @Override // androidx.preference.Preference
    protected void onSetInitialValue(Object r3) {
        if (r3 != null) goto L4;
        r3 = Boolean.FALSE;
    L4:
        setChecked(getPersistedBoolean(((Boolean) r3).booleanValue()));
    }

    public void setChecked(boolean r4) {
        if (this.mChecked == r4) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
    L9:
        this.mChecked = r4;
        this.mCheckedSet = true;
        persistBoolean(r4);
        if (r3 == false) goto L14;
        notifyDependencyChange(shouldDisableDependents());
        notifyChanged();
        return;
    L14:
        return;
    L8:
        if (this.mCheckedSet == false) goto L9;
        return;
    L5:
        r3 = false;
        goto L6
    }

    public void setDisableDependentsState(boolean r3) {
        this.mDisableDependentsState = r3;
    }

    public void setSummaryOff(CharSequence r3) {
        this.mSummaryOff = r3;
        if (isChecked() == true) goto L6;
        notifyChanged();
        return;
    }

    public void setSummaryOn(CharSequence r3) {
        this.mSummaryOn = r3;
        if (isChecked() == false) goto L6;
        notifyChanged();
        return;
    }

    @Override // androidx.preference.Preference
    public boolean shouldDisableDependents() {
        if (this.mDisableDependentsState == false) goto L6;
        boolean r3 = this.mChecked;
    L9:
        if (r3 == false) goto L11;
    L14:
        return true;
    L11:
        if (super.shouldDisableDependents() == true) goto L14;
        return false;
    L6:
        if (this.mChecked == true) goto L8;
        r3 = true;
        goto L9
    L8:
        r3 = false;
        goto L9
    }

    protected void syncSummaryView(PreferenceViewHolder r3) {
        syncSummaryView(r3.findViewById(android.R.id.summary));
    }

    public TwoStatePreference(Context r3, AttributeSet r4, int r5) {
        this(r3, r4, r5, 0);
    }

    public TwoStatePreference(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void syncSummaryView(View r5) {
        if ((r5 instanceof TextView) == false) goto L29;
        TextView r6 = (TextView) r5;
        int r3 = 0;
        if (this.mChecked == false) goto L12;
        if (TextUtils.isEmpty(this.mSummaryOn) == true) goto L12;
        r6.setText(this.mSummaryOn);
    L10:
        boolean r4 = false;
    L17:
        if (r4 == false) goto L21;
        CharSequence r7 = getSummary();
        if (TextUtils.isEmpty(r7) == true) goto L21;
        r6.setText(r7);
        r4 = false;
    L21:
        if (r4 == false) goto L25;
        r3 = 8;
    L25:
        if (r3 == r6.getVisibility()) goto L28;
        r6.setVisibility(r3);
        return;
    L28:
        return;
    L12:
        if (this.mChecked == false) goto L14;
    L16:
        r4 = true;
        goto L17
    L14:
        if (TextUtils.isEmpty(this.mSummaryOff) == true) goto L16;
        r6.setText(this.mSummaryOff);
        goto L10
    }

    public TwoStatePreference(Context r3) {
        this(r3, null);
    }

    public void setSummaryOff(int r3) {
        setSummaryOff(getContext().getString(r3));
    }

    public void setSummaryOn(int r3) {
        setSummaryOn(getContext().getString(r3));
    }
}
