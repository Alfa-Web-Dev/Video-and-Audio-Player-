package androidx.room.paging;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLiteStatement;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\b\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\rH\u0016J\u0018\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/room/paging/CursorSQLiteStatement;", "Landroidx/sqlite/SQLiteStatement;", "cursor", "Landroid/database/Cursor;", "<init>", "(Landroid/database/Cursor;)V", "getBlob", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "getDouble", "", "getLong", "", "getText", "", "isNull", "", "getColumnCount", "getColumnName", "getColumnType", "step", "reset", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "bindBlob", "", "value", "bindDouble", "bindLong", "bindText", "bindNull", "clearBindings", "Companion", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CursorSQLiteStatement implements SQLiteStatement {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Cursor cursor;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¨\u0006\b"}, d2 = {"Landroidx/room/paging/CursorSQLiteStatement$Companion;", "", "<init>", "()V", "getDataType", "", "Landroid/database/Cursor;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ int access$getDataType(Companion r3, Cursor r4, int r5) {
            return r3.getDataType(r4, r5);
        }

        private final int getDataType(Cursor r3, int r4) {
            int r5 = r3.getType(r4);
            int r6 = r3.getType(r4);
            if (r6 == 0) goto L16;
            int r7 = 1;
            if (r6 == 1) goto L15;
            r7 = 2;
            if (r6 == 2) goto L15;
            r7 = 3;
            if (r6 == 3) goto L15;
            if (r6 != 4) goto L14;
            return 4;
        L14:
            throw new IllegalStateException(("Unknown field type: " + r5).toString());
        L15:
            return r7;
        L16:
            return 5;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public CursorSQLiteStatement(@NotNull Cursor r3) {
        Intrinsics.h(r3, "cursor");
        this.cursor = r3;
    }

    @Override // androidx.sqlite.SQLiteStatement
    /* JADX INFO: renamed from: bindBlob, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo66bindBlob(int r3, byte[] r4) {
        bindBlob(r3, r4);
    }

    @Override // androidx.sqlite.SQLiteStatement
    /* JADX INFO: renamed from: bindDouble, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo67bindDouble(int r3, double r4) {
        bindDouble(r3, r4);
    }

    @Override // androidx.sqlite.SQLiteStatement
    /* JADX INFO: renamed from: bindLong, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo68bindLong(int r3, long r4) {
        bindLong(r3, r4);
    }

    @Override // androidx.sqlite.SQLiteStatement
    /* JADX INFO: renamed from: bindNull, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo69bindNull(int r3) {
        bindNull(r3);
    }

    @Override // androidx.sqlite.SQLiteStatement
    /* JADX INFO: renamed from: bindText, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo70bindText(int r3, String r4) {
        bindText(r3, r4);
    }

    @Override // androidx.sqlite.SQLiteStatement
    /* JADX INFO: renamed from: clearBindings, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo71clearBindings() {
        clearBindings();
    }

    @Override // androidx.sqlite.SQLiteStatement, java.lang.AutoCloseable
    public void close() {
        this.cursor.close();
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    public byte[] getBlob(int r3) {
        byte[] r4 = this.cursor.getBlob(r3);
        Intrinsics.g(r4, "getBlob(...)");
        return r4;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public int getColumnCount() {
        return this.cursor.getColumnCount();
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    public String getColumnName(int r3) {
        String r4 = this.cursor.getColumnName(r3);
        Intrinsics.g(r4, "getColumnName(...)");
        return r4;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public int getColumnType(int r3) {
        return Companion.access$getDataType(Companion, this.cursor, r3);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public double getDouble(int r3) {
        return this.cursor.getDouble(r3);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public long getLong(int r3) {
        return this.cursor.getLong(r3);
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    public String getText(int r3) {
        String r4 = this.cursor.getString(r3);
        Intrinsics.g(r4, "getString(...)");
        return r4;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public boolean isNull(int r3) {
        return this.cursor.isNull(r3);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public void reset() {
        this.cursor.moveToPosition(-1);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public boolean step() {
        return this.cursor.moveToNext();
    }

    @NotNull
    public Void bindBlob(int r3, @NotNull byte[] r4) {
        Intrinsics.h(r4, "value");
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @NotNull
    public Void bindDouble(int r3, double r4) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @NotNull
    public Void bindLong(int r3, long r4) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @NotNull
    public Void bindNull(int r3) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @NotNull
    public Void bindText(int r3, @NotNull String r4) {
        Intrinsics.h(r4, "value");
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @NotNull
    public Void clearBindings() {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }
}
