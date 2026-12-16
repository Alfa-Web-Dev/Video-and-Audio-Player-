package androidx.preference.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import androidx.preference.DialogPreference;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class AbstractMultiSelectListPreference extends DialogPreference {
    public AbstractMultiSelectListPreference(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
    }

    public abstract CharSequence[] getEntries();

    public abstract CharSequence[] getEntryValues();

    public abstract Set<String> getValues();

    public abstract void setValues(Set<String> r3);

    public AbstractMultiSelectListPreference(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    public AbstractMultiSelectListPreference(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    public AbstractMultiSelectListPreference(Context r3) {
        super(r3);
    }
}
