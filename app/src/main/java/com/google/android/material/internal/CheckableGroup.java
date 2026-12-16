package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.google.android.material.internal.MaterialCheckable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@UiThread
public class CheckableGroup<T extends MaterialCheckable<T>> {
    private final Map<Integer, T> checkables;
    private final Set<Integer> checkedIds;
    private OnCheckedStateChangeListener onCheckedStateChangeListener;
    private boolean selectionRequired;
    private boolean singleSelection;

    public interface OnCheckedStateChangeListener {
        void onCheckedStateChanged(@NonNull Set<Integer> r3);
    }

    public CheckableGroup() {
        this.checkables = new HashMap();
        this.checkedIds = new HashSet();
    }

    static /* synthetic */ boolean access$000(CheckableGroup r3, MaterialCheckable r4) {
        return r3.checkInternal(r4);
    }

    static /* synthetic */ boolean access$100(CheckableGroup r3) {
        return r3.selectionRequired;
    }

    static /* synthetic */ boolean access$200(CheckableGroup r3, MaterialCheckable r4, boolean r5) {
        return r3.uncheckInternal(r4, r5);
    }

    static /* synthetic */ void access$300(CheckableGroup r3) {
        r3.onCheckedStateChanged();
    }

    private boolean checkInternal(@NonNull MaterialCheckable<T> r5) {
        int r3 = r5.getId();
        if (this.checkedIds.contains(Integer.valueOf(r3)) == false) goto L5;
        return false;
    L5:
        T r4 = this.checkables.get(Integer.valueOf(getSingleCheckedId()));
        if (r4 == null) goto L8;
        uncheckInternal(r4, false);
    L8:
        boolean r6 = this.checkedIds.add(Integer.valueOf(r3));
        if (r5.isChecked() == true) goto L11;
        r5.setChecked(true);
    L11:
        return r6;
    }

    private void onCheckedStateChanged() {
        OnCheckedStateChangeListener r3 = this.onCheckedStateChangeListener;
        if (r3 == null) goto L6;
        r3.onCheckedStateChanged(getCheckedIds());
        return;
    }

    private boolean uncheckInternal(@NonNull MaterialCheckable<T> r5, boolean r6) {
        int r3 = r5.getId();
        if (this.checkedIds.contains(Integer.valueOf(r3)) == true) goto L5;
        return false;
    L5:
        if (r6 == true) goto L7;
    L12:
        boolean r7 = this.checkedIds.remove(Integer.valueOf(r3));
        if (r5.isChecked() == false) goto L15;
        r5.setChecked(false);
    L15:
        return r7;
    L7:
        if (this.checkedIds.size() != 1) goto L12;
        if (this.checkedIds.contains(Integer.valueOf(r3)) == false) goto L12;
        r5.setChecked(true);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addCheckable(T r3) {
        this.checkables.put(Integer.valueOf(r3.getId()), r3);
        if (r3.isChecked() == false) goto L5;
        checkInternal(r3);
    L5:
        r3.setInternalOnCheckedChangeListener(new AnonymousClass1(this));
    }

    public void check(@IdRes int r3) {
        T r4 = this.checkables.get(Integer.valueOf(r3));
        if (r4 != null) goto L6;
        return;
    L6:
        if (checkInternal(r4) == false) goto L9;
        onCheckedStateChanged();
        return;
    }

    public void clearCheck() {
        boolean r3 = this.checkedIds.isEmpty();
        Iterator<T> r4 = this.checkables.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        uncheckInternal(r4.next(), false);
        goto L4
    L6:
        if (r3 == true) goto L10;
        onCheckedStateChanged();
        return;
    }

    @NonNull
    public Set<Integer> getCheckedIds() {
        return new HashSet(this.checkedIds);
    }

    @NonNull
    public List<Integer> getCheckedIdsSortedByChildOrder(@NonNull ViewGroup r6) {
        Set<Integer> r3 = getCheckedIds();
        ArrayList r4 = new ArrayList();
        int r5 = 0;
    L4:
        if (r5 >= r6.getChildCount()) goto L11;
        View r7 = r6.getChildAt(r5);
        if ((r7 instanceof MaterialCheckable) == false) goto L10;
        if (r3.contains(Integer.valueOf(r7.getId())) == false) goto L10;
        r4.add(Integer.valueOf(r7.getId()));
    L10:
        r5 = r5 + 1;
        goto L4
    L11:
        return r4;
    }

    @IdRes
    public int getSingleCheckedId() {
        if (this.singleSelection == true) goto L5;
        return -1;
    L5:
        if (this.checkedIds.isEmpty() == false) goto L7;
        return -1;
    L7:
        return this.checkedIds.iterator().next().intValue();
    }

    public boolean isSelectionRequired() {
        return this.selectionRequired;
    }

    public boolean isSingleSelection() {
        return this.singleSelection;
    }

    public void removeCheckable(T r3) {
        r3.setInternalOnCheckedChangeListener(null);
        this.checkables.remove(Integer.valueOf(r3.getId()));
        this.checkedIds.remove(Integer.valueOf(r3.getId()));
    }

    public void setOnCheckedStateChangeListener(@Nullable OnCheckedStateChangeListener r3) {
        this.onCheckedStateChangeListener = r3;
    }

    public void setSelectionRequired(boolean r3) {
        this.selectionRequired = r3;
    }

    public void setSingleSelection(boolean r3) {
        if (this.singleSelection == r3) goto L6;
        this.singleSelection = r3;
        clearCheck();
        return;
    }

    public void uncheck(@IdRes int r3) {
        T r4 = this.checkables.get(Integer.valueOf(r3));
        if (r4 != null) goto L6;
        return;
    L6:
        if (uncheckInternal(r4, this.selectionRequired) == false) goto L9;
        onCheckedStateChanged();
        return;
    }
}
