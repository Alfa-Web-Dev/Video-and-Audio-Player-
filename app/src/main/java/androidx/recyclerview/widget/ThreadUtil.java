package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes2.dex */
interface ThreadUtil<T> {

    public interface BackgroundCallback<T> {
        void loadTile(int r3, int r4);

        void recycleTile(TileList.Tile<T> r3);

        void refresh(int r3);

        void updateRange(int r3, int r4, int r5, int r6, int r7);
    }

    public interface MainThreadCallback<T> {
        void addTile(int r3, TileList.Tile<T> r4);

        void removeTile(int r3, int r4);

        void updateItemCount(int r3, int r4);
    }

    BackgroundCallback<T> getBackgroundProxy(BackgroundCallback<T> r3);

    MainThreadCallback<T> getMainThreadProxy(MainThreadCallback<T> r3);
}
