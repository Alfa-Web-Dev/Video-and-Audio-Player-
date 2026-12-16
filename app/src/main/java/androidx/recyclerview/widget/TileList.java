package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
class TileList<T> {
    Tile<T> mLastAccessedTile;
    final int mTileSize;
    private final SparseArray<Tile<T>> mTiles;

    public static class Tile<T> {
        public int mItemCount;
        public final T[] mItems;
        Tile<T> mNext;
        public int mStartPosition;

        public Tile(Class<T> r3, int r4) {
            this.mItems = (T[]) ((Object[]) Array.newInstance(r3, r4));
        }

        boolean containsPosition(int r3) {
            int r4 = this.mStartPosition;
            if (r4 <= r3) goto L5;
            return false;
        L5:
            if (r3 >= (r4 + this.mItemCount)) goto L10;
            return true;
        L10:
            return false;
        }

        T getByPosition(int r3) {
            return this.mItems[r3 - this.mStartPosition];
        }
    }

    public TileList(int r3) {
        this.mTiles = new SparseArray(10);
        this.mTileSize = r3;
    }

    public Tile<T> addOrReplace(Tile<T> r4) {
        int r3 = this.mTiles.indexOfKey(r4.mStartPosition);
        if (r3 >= 0) goto L6;
        this.mTiles.put(r4.mStartPosition, r4);
        return null;
    L6:
        Tile<T> r5 = this.mTiles.valueAt(r3);
        this.mTiles.setValueAt(r3, r4);
        if (this.mLastAccessedTile != r5) goto L9;
        this.mLastAccessedTile = r4;
    L9:
        return r5;
    }

    public void clear() {
        this.mTiles.clear();
    }

    public Tile<T> getAtIndex(int r3) {
        if (r3 >= 0) goto L4;
        return null;
    L4:
        if (r3 < this.mTiles.size()) goto L7;
        return null;
    L7:
        return this.mTiles.valueAt(r3);
    }

    public T getItemAt(int r3) {
        Tile<T> r4 = this.mLastAccessedTile;
        if (r4 != null) goto L5;
    L6:
        int r5 = r3 - (r3 % this.mTileSize);
        int r6 = this.mTiles.indexOfKey(r5);
        if (r6 >= 0) goto L10;
        return null;
    L10:
        this.mLastAccessedTile = this.mTiles.valueAt(r6);
    L12:
        return this.mLastAccessedTile.getByPosition(r3);
    L5:
        if (r4.containsPosition(r3) == true) goto L12;
        goto L6
    }

    public Tile<T> removeAtPos(int r3) {
        Tile<T> r4 = this.mTiles.get(r3);
        if (this.mLastAccessedTile != r4) goto L5;
        this.mLastAccessedTile = null;
    L5:
        this.mTiles.delete(r3);
        return r4;
    }

    public int size() {
        return this.mTiles.size();
    }
}
