package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TransitionValues {
    final ArrayList<Transition> mTargetedTransitions;
    public final Map<String, Object> values;

    @SuppressLint({"UnknownNullness"})
    public View view;

    @Deprecated
    public TransitionValues() {
        this.values = new HashMap();
        this.mTargetedTransitions = new ArrayList();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof TransitionValues) == false) goto L10;
        TransitionValues r4 = (TransitionValues) r3;
        if (this.view == r4.view) goto L7;
        return false;
    L7:
        if (this.values.equals(r4.values) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return (this.view.hashCode() * 31) + this.values.hashCode();
    }

    @NonNull
    public String toString() {
        String r3 = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.view + "\n") + "    values:";
        Iterator<String> r4 = this.values.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r5 = r4.next();
        r3 = r3 + "    " + r5 + ": " + this.values.get(r5) + "\n";
        goto L4
    L6:
        return r3;
    }

    public TransitionValues(@NonNull View r3) {
        this.values = new HashMap();
        this.mTargetedTransitions = new ArrayList();
        this.view = r3;
    }
}
