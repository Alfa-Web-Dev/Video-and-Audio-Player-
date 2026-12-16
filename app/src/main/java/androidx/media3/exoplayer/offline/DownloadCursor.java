package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.UnstableApi;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface DownloadCursor extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getCount();

    Download getDownload();

    int getPosition();

    default boolean isAfterLast() {
        if (getCount() != 0) goto L6;
        return true;
    L6:
        if (getPosition() != getCount()) goto L8;
        return true;
    L8:
        return false;
    }

    default boolean isBeforeFirst() {
        if (getCount() != 0) goto L6;
        return true;
    L6:
        if (getPosition() != (-1)) goto L8;
        return true;
    L8:
        return false;
    }

    boolean isClosed();

    default boolean isFirst() {
        if (getPosition() == 0) goto L5;
        return false;
    L5:
        if (getCount() == 0) goto L10;
        return true;
    L10:
        return false;
    }

    default boolean isLast() {
        int r3 = getCount();
        if (getPosition() != (r3 - 1)) goto L7;
        if (r3 == 0) goto L9;
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    default boolean moveToFirst() {
        return moveToPosition(0);
    }

    default boolean moveToLast() {
        return moveToPosition(getCount() - 1);
    }

    default boolean moveToNext() {
        return moveToPosition(getPosition() + 1);
    }

    boolean moveToPosition(int r3);

    default boolean moveToPrevious() {
        return moveToPosition(getPosition() - 1);
    }
}
