package androidx.preference;

import android.app.AlertDialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class MultiSelectListPreferenceDialogFragment extends PreferenceDialogFragment {
    private static final String SAVE_STATE_CHANGED = "MultiSelectListPreferenceDialogFragment.changed";
    private static final String SAVE_STATE_ENTRIES = "MultiSelectListPreferenceDialogFragment.entries";
    private static final String SAVE_STATE_ENTRY_VALUES = "MultiSelectListPreferenceDialogFragment.entryValues";
    private static final String SAVE_STATE_VALUES = "MultiSelectListPreferenceDialogFragment.values";
    CharSequence[] mEntries;
    CharSequence[] mEntryValues;
    Set<String> mNewValues;
    boolean mPreferenceChanged;

    public MultiSelectListPreferenceDialogFragment() {
        this.mNewValues = new HashSet();
    }

    private AbstractMultiSelectListPreference getListPreference() {
        return (AbstractMultiSelectListPreference) getPreference();
    }

    public static MultiSelectListPreferenceDialogFragment newInstance(String r3) {
        MultiSelectListPreferenceDialogFragment r4 = new MultiSelectListPreferenceDialogFragment();
        Bundle r5 = new Bundle(1);
        r5.putString("key", r3);
        r4.setArguments(r5);
        return r4;
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle r4) {
        super.onCreate(r4);
        if (r4 != null) goto L12;
        AbstractMultiSelectListPreference r5 = getListPreference();
        if (r5.getEntries() == null) goto L11;
        if (r5.getEntryValues() == null) goto L11;
        this.mNewValues.clear();
        this.mNewValues.addAll(r5.getValues());
        this.mPreferenceChanged = false;
        this.mEntries = r5.getEntries();
        this.mEntryValues = r5.getEntryValues();
        return;
    L11:
        throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
    L12:
        this.mNewValues.clear();
        this.mNewValues.addAll(r4.getStringArrayList(SAVE_STATE_VALUES));
        this.mPreferenceChanged = r4.getBoolean(SAVE_STATE_CHANGED, false);
        this.mEntries = r4.getCharSequenceArray(SAVE_STATE_ENTRIES);
        this.mEntryValues = r4.getCharSequenceArray(SAVE_STATE_ENTRY_VALUES);
    }

    @Override // androidx.preference.PreferenceDialogFragment
    public void onDialogClosed(boolean r3) {
        AbstractMultiSelectListPreference r4 = getListPreference();
        if (r3 == true) goto L5;
    L9:
        this.mPreferenceChanged = false;
        return;
    L5:
        if (this.mPreferenceChanged == false) goto L9;
        Set<String> r5 = this.mNewValues;
        if (r4.callChangeListener(r5) == false) goto L9;
        r4.setValues(r5);
        goto L9
    }

    @Override // androidx.preference.PreferenceDialogFragment
    protected void onPrepareDialogBuilder(AlertDialog.Builder r6) {
        super.onPrepareDialogBuilder(r6);
        int r3 = this.mEntryValues.length;
        boolean[] r4 = new boolean[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = this.mNewValues.contains(this.mEntryValues[r5].toString());
        r5 = r5 + 1;
        goto L3
    L5:
        r6.setMultiChoiceItems(this.mEntries, r4, new AnonymousClass1(this));
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle r3) {
        super.onSaveInstanceState(r3);
        r3.putStringArrayList(SAVE_STATE_VALUES, new ArrayList(this.mNewValues));
        r3.putBoolean(SAVE_STATE_CHANGED, this.mPreferenceChanged);
        r3.putCharSequenceArray(SAVE_STATE_ENTRIES, this.mEntries);
        r3.putCharSequenceArray(SAVE_STATE_ENTRY_VALUES, this.mEntryValues);
    }
}
