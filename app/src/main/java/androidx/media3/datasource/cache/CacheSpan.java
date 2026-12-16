package androidx.media3.datasource.cache;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class CacheSpan implements Comparable<CacheSpan> {

    @Nullable
    public final File file;
    public final boolean isCached;
    public final String key;
    public final long lastTouchTimestamp;
    public final long length;
    public final long position;

    public CacheSpan(String r10, long r11, long r13) {
        this(r10, r11, r13, -9223372036854775807L, null);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(CacheSpan r3) {
        return compareTo2(r3);
    }

    public boolean isHoleSpan() {
        return !this.isCached;
    }

    public boolean isOpenEnded() {
        if (this.length != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return "[" + this.position + ", " + this.length + "]";
    }

    public CacheSpan(String r3, long r4, long r5, long r6, @Nullable File r8) {
        this.key = r3;
        this.position = r4;
        this.length = r5;
        if (r8 == null) goto L5;
        boolean r7 = true;
    L6:
        this.isCached = r7;
        this.file = r8;
        this.lastTouchTimestamp = r6;
        return;
    L5:
        r7 = false;
        goto L6
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(CacheSpan r5) {
        if (this.key.equals(r5.key) == false) goto L5;
        long r3 = this.position - r5.position;
        if (r3 != 0) goto L10;
        return 0;
    L10:
        if (r3 >= 0) goto L13;
        return -1;
    L13:
        return 1;
    L5:
        return this.key.compareTo(r5.key);
    }
}
