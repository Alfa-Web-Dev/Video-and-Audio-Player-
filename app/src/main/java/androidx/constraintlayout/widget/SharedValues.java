package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class SharedValues {
    public static final int UNSET = -1;
    private SparseIntArray mValues;
    private HashMap<Integer, HashSet<WeakReference<SharedValuesListener>>> mValuesListeners;

    public interface SharedValuesListener {
        void onNewValue(int r3, int r4, int r5);
    }

    public SharedValues() {
        this.mValues = new SparseIntArray();
        this.mValuesListeners = new HashMap();
    }

    public void addListener(int r3, SharedValuesListener r4) {
        HashSet<WeakReference<SharedValuesListener>> r5 = this.mValuesListeners.get(Integer.valueOf(r3));
        if (r5 != null) goto L5;
        r5 = new HashSet();
        this.mValuesListeners.put(Integer.valueOf(r3), r5);
    L5:
        r5.add(new WeakReference(r4));
    }

    public void clearListeners() {
        this.mValuesListeners.clear();
    }

    public void fireNewValue(int r6, int r7) {
        int r3 = this.mValues.get(r6, -1);
        if (r3 == r7) goto L36;
        this.mValues.put(r6, r7);
        HashSet<WeakReference<SharedValuesListener>> r4 = this.mValuesListeners.get(Integer.valueOf(r6));
        if (r4 == null) goto L37;
        Iterator<WeakReference<SharedValuesListener>> r5 = r4.iterator();
        boolean r8 = false;
    L10:
        if (r5.hasNext() == false) goto L15;
        SharedValuesListener r9 = r5.next().get();
        if (r9 != null) goto L13;
        r8 = true;
        goto L10
    L13:
        r9.onNewValue(r6, r7, r3);
        goto L10
    L15:
        if (r8 == false) goto L35;
        ArrayList r10 = new ArrayList();
        Iterator<WeakReference<SharedValuesListener>> r11 = r4.iterator();
    L18:
        if (r11.hasNext() == false) goto L22;
        WeakReference<SharedValuesListener> r12 = r11.next();
        if (r12.get() != null) goto L18;
        r10.add(r12);
        goto L18
    L22:
        r4.removeAll(r10);
        return;
    L35:
        return;
    L37:
        return;
    }

    public int getValue(int r3) {
        return this.mValues.get(r3, -1);
    }

    public void removeListener(int r5, SharedValuesListener r6) {
        HashSet<WeakReference<SharedValuesListener>> r7 = this.mValuesListeners.get(Integer.valueOf(r5));
        if (r7 != null) goto L5;
        return;
    L5:
        ArrayList r3 = new ArrayList();
        Iterator<WeakReference<SharedValuesListener>> r4 = r7.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        WeakReference<SharedValuesListener> r8 = r4.next();
        SharedValuesListener r9 = r8.get();
        if (r9 == null) goto L11;
        if (r9 != r6) goto L7;
    L11:
        r3.add(r8);
        goto L7
    L12:
        r7.removeAll(r3);
    }

    public void removeListener(SharedValuesListener r3) {
        Iterator<Integer> r4 = this.mValuesListeners.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        removeListener(r4.next().intValue(), r3);
        goto L4
    }
}
