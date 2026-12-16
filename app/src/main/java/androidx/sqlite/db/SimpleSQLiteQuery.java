package androidx.sqlite.db;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/sqlite/db/SimpleSQLiteQuery;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "", "bindArgs", "", "", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "[Ljava/lang/Object;", "sql", "getSql", "()Ljava/lang/String;", "bindTo", "", "statement", "Landroidx/sqlite/db/SupportSQLiteProgram;", "argCount", "", "getArgCount", "()I", "Companion", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleSQLiteQuery implements SupportSQLiteQuery {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private final Object[] bindArgs;

    /* JADX INFO: renamed from: query, reason: collision with root package name */
    @NotNull
    private final String f22007query;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\nJ\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\u000e"}, d2 = {"Landroidx/sqlite/db/SimpleSQLiteQuery$Companion;", "", "<init>", "()V", "bind", "", "statement", "Landroidx/sqlite/db/SupportSQLiteProgram;", "bindArgs", "", "(Landroidx/sqlite/db/SupportSQLiteProgram;[Ljava/lang/Object;)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "arg", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        public final void bind(@NotNull SupportSQLiteProgram r4, @Nullable Object[] r5) {
            Intrinsics.h(r4, "statement");
            if (r5 == null) goto L8;
            int r3 = r5.length;
            int r6 = 0;
        L6:
            if (r6 >= r3) goto L10;
            Object r7 = r5[r6];
            r6 = r6 + 1;
            bind(r4, r6, r7);
            goto L6
        L10:
            return;
        }

        private Companion() {
        }

        private final void bind(SupportSQLiteProgram r3, int r4, Object r5) {
            if (r5 != null) goto L6;
            r3.bindNull(r4);
            return;
        L6:
            if ((r5 instanceof byte[]) == false) goto L10;
            r3.bindBlob(r4, (byte[]) r5);
            return;
        L10:
            if ((r5 instanceof Float) == false) goto L14;
            r3.bindDouble(r4, ((Number) r5).floatValue());
            return;
        L14:
            if ((r5 instanceof Double) == false) goto L18;
            r3.bindDouble(r4, ((Number) r5).doubleValue());
            return;
        L18:
            if ((r5 instanceof Long) == false) goto L22;
            r3.bindLong(r4, ((Number) r5).longValue());
            return;
        L22:
            if ((r5 instanceof Integer) == false) goto L26;
            r3.bindLong(r4, ((Number) r5).intValue());
            return;
        L26:
            if ((r5 instanceof Short) == false) goto L30;
            r3.bindLong(r4, ((Number) r5).shortValue());
            return;
        L30:
            if ((r5 instanceof Byte) == false) goto L34;
            r3.bindLong(r4, ((Number) r5).byteValue());
            return;
        L34:
            if ((r5 instanceof String) == false) goto L38;
            r3.bindString(r4, (String) r5);
            return;
        L38:
            if ((r5 instanceof Boolean) == false) goto L46;
            if (((Boolean) r5).booleanValue() == false) goto L42;
            long r6 = 1;
        L43:
            r3.bindLong(r4, r6);
            return;
        L42:
            r6 = 0;
            goto L43
        L46:
            throw new IllegalArgumentException("Cannot bind " + r5 + " at index " + r4 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }
    }

    static {
        Companion = new Companion(null);
    }

    public SimpleSQLiteQuery(@NotNull String r3, @Nullable Object[] r4) {
        Intrinsics.h(r3, "query");
        this.f22007query = r3;
        this.bindArgs = r4;
    }

    @JvmStatic
    public static final void bind(@NotNull SupportSQLiteProgram r3, @Nullable Object[] r4) {
        Companion.bind(r3, r4);
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public void bindTo(@NotNull SupportSQLiteProgram r3) {
        Intrinsics.h(r3, "statement");
        Companion.bind(r3, this.bindArgs);
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public int getArgCount() {
        Object[] r3 = this.bindArgs;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.length;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    @NotNull
    public String getSql() {
        return this.f22007query;
    }

    public SimpleSQLiteQuery(@NotNull String r3) {
        Intrinsics.h(r3, "query");
        this(r3, null);
    }
}
