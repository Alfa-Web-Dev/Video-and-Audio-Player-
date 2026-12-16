package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: loaded from: classes2.dex */
public class EditTextPreference extends DialogPreference {
    private String mText;

    private static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        String text;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState(Parcel r3) {
            super(r3);
            this.text = r3.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeString(this.text);
        }

        public SavedState(Parcelable r3) {
            super(r3);
        }
    }

    public EditTextPreference(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
    }

    public String getText() {
        return this.mText;
    }

    @Override // androidx.preference.Preference
    protected Object onGetDefaultValue(TypedArray r3, int r4) {
        return r3.getString(r4);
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
        setText(r4.text);
    }

    @Override // androidx.preference.Preference
    protected Parcelable onSaveInstanceState() {
        Parcelable r3 = super.onSaveInstanceState();
        if (isPersistent() == false) goto L5;
        return r3;
    L5:
        SavedState r4 = new SavedState(r3);
        r4.text = getText();
        return r4;
    }

    @Override // androidx.preference.Preference
    protected void onSetInitialValue(Object r3) {
        setText(getPersistedString((String) r3));
    }

    public void setText(String r3) {
        boolean r4 = shouldDisableDependents();
        this.mText = r3;
        persistString(r3);
        boolean r5 = shouldDisableDependents();
        if (r5 == r4) goto L6;
        notifyDependencyChange(r5);
        return;
    }

    @Override // androidx.preference.Preference
    public boolean shouldDisableDependents() {
        if (TextUtils.isEmpty(this.mText) == false) goto L5;
        return true;
    L5:
        if (super.shouldDisableDependents() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public EditTextPreference(Context r3, AttributeSet r4, int r5) {
        this(r3, r4, r5, 0);
    }

    public EditTextPreference(Context r3, AttributeSet r4) {
        this(r3, r4, TypedArrayUtils.getAttr(r3, R.attr.editTextPreferenceStyle, 16842898));
    }

    public EditTextPreference(Context r3) {
        this(r3, null);
    }
}
