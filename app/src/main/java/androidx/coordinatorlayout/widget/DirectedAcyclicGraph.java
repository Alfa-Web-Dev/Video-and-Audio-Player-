package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class DirectedAcyclicGraph<T> {
    private final SimpleArrayMap<T, ArrayList<T>> mGraph;
    private final Pools.Pool<ArrayList<T>> mListPool;
    private final ArrayList<T> mSortResult;
    private final HashSet<T> mSortTmpMarked;

    public DirectedAcyclicGraph() {
        this.mListPool = new Pools.SimplePool(10);
        this.mGraph = new SimpleArrayMap();
        this.mSortResult = new ArrayList();
        this.mSortTmpMarked = new HashSet();
    }

    private void dfs(T r5, ArrayList<T> r6, HashSet<T> r7) {
        if (r6.contains(r5) == false) goto L6;
        return;
    L6:
        if (r7.contains(r5) == true) goto L15;
        r7.add(r5);
        ArrayList<T> r3 = this.mGraph.get(r5);
        if (r3 == null) goto L12;
        int r4 = r3.size();
        int r8 = 0;
    L10:
        if (r8 >= r4) goto L12;
        dfs(r3.get(r8), r6, r7);
        r8 = r8 + 1;
    L12:
        r7.remove(r5);
        r6.add(r5);
        return;
    L15:
        throw new RuntimeException("This graph contains cyclic dependencies");
    }

    @NonNull
    private ArrayList<T> getEmptyList() {
        ArrayList<T> r3 = this.mListPool.acquire();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return new ArrayList();
    }

    private void poolList(@NonNull ArrayList<T> r3) {
        r3.clear();
        this.mListPool.release(r3);
    }

    public void addEdge(@NonNull T r3, @NonNull T r4) {
        if (this.mGraph.containsKey(r3) == false) goto L12;
        if (this.mGraph.containsKey(r4) == false) goto L12;
        ArrayList<T> r5 = this.mGraph.get(r3);
        if (r5 != null) goto L9;
        r5 = getEmptyList();
        this.mGraph.put(r3, r5);
    L9:
        r5.add(r4);
        return;
    L12:
        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
    }

    public void addNode(@NonNull T r3) {
        if (this.mGraph.containsKey(r3) == true) goto L6;
        this.mGraph.put(r3, null);
        return;
    }

    public void clear() {
        int r3 = this.mGraph.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        ArrayList<T> r5 = this.mGraph.valueAt(r4);
        if (r5 == null) goto L7;
        poolList(r5);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        this.mGraph.clear();
    }

    public boolean contains(@NonNull T r3) {
        return this.mGraph.containsKey(r3);
    }

    @Nullable
    public List getIncomingEdges(@NonNull T r3) {
        return this.mGraph.get(r3);
    }

    @Nullable
    public List<T> getOutgoingEdges(@NonNull T r5) {
        int r3 = this.mGraph.size();
        ArrayList r4 = null;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L12;
        ArrayList<T> r7 = this.mGraph.valueAt(r6);
        if (r7 == null) goto L11;
        if (r7.contains(r5) == false) goto L11;
        if (r4 != null) goto L10;
        r4 = new ArrayList();
    L10:
        r4.add(this.mGraph.keyAt(r6));
    L11:
        r6 = r6 + 1;
        goto L3
    L12:
        return r4;
    }

    @NonNull
    public ArrayList<T> getSortedList() {
        this.mSortResult.clear();
        this.mSortTmpMarked.clear();
        int r3 = this.mGraph.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L6;
        dfs(this.mGraph.keyAt(r4), this.mSortResult, this.mSortTmpMarked);
        r4 = r4 + 1;
        goto L3
    L6:
        return this.mSortResult;
    }

    public boolean hasOutgoingEdges(@NonNull T r5) {
        int r3 = this.mGraph.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        ArrayList<T> r6 = this.mGraph.valueAt(r4);
        if (r6 == null) goto L10;
        if (r6.contains(r5) == false) goto L10;
        return true;
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        return false;
    }

    int size() {
        return this.mGraph.size();
    }
}
