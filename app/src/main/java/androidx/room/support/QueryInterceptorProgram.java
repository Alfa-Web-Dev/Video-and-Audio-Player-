package androidx.room.support;

import androidx.sqlite.db.SupportSQLiteProgram;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016J\u001a\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002R\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/room/support/QueryInterceptorProgram;", "Landroidx/sqlite/db/SupportSQLiteProgram;", "<init>", "()V", "bindArgsCache", "", "", "getBindArgsCache$room_runtime_release", "()Ljava/util/List;", "bindNull", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "bindLong", "value", "", "bindDouble", "", "bindString", "", "bindBlob", "", "clearBindings", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "saveArgsToCache", "bindIndex", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QueryInterceptorProgram implements SupportSQLiteProgram {

    @NotNull
    private final List<Object> bindArgsCache;

    public QueryInterceptorProgram() {
        this.bindArgsCache = new ArrayList();
    }

    private final void saveArgsToCache(int r4, Object r5) {
        int r6 = r4 - 1;
        if (r6 < this.bindArgsCache.size()) goto L9;
        int r3 = this.bindArgsCache.size();
        if (r3 > r6) goto L9;
    L6:
        this.bindArgsCache.add(null);
        if (r3 == r6) goto L9;
        r3 = r3 + 1;
    L9:
        this.bindArgsCache.set(r6, r5);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void bindBlob(int r3, @NotNull byte[] r4) {
        Intrinsics.h(r4, "value");
        saveArgsToCache(r3, r4);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void bindDouble(int r3, double r4) {
        saveArgsToCache(r3, Double.valueOf(r4));
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void bindLong(int r3, long r4) {
        saveArgsToCache(r3, Long.valueOf(r4));
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void bindNull(int r3) {
        saveArgsToCache(r3, null);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void bindString(int r3, @NotNull String r4) {
        Intrinsics.h(r4, "value");
        saveArgsToCache(r3, r4);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void clearBindings() {
        this.bindArgsCache.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @NotNull
    public final List<Object> getBindArgsCache$room_runtime_release() {
        return this.bindArgsCache;
    }
}
