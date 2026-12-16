package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLiteStatement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/room/util/SQLiteStatementUtil__StatementUtilKt", "androidx/room/util/SQLiteStatementUtil__StatementUtil_androidKt"}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class SQLiteStatementUtil {
    public static final int columnIndexOf(@NotNull SQLiteStatement r3, @NotNull String r4) {
        return SQLiteStatementUtil__StatementUtil_androidKt.columnIndexOf(r3, r4);
    }

    public static final int columnIndexOfCommon(@NotNull SQLiteStatement r3, @NotNull String r4) {
        return SQLiteStatementUtil__StatementUtilKt.columnIndexOfCommon(r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int getColumnIndex(@NotNull SQLiteStatement r3, @NotNull String r4) {
        return SQLiteStatementUtil__StatementUtilKt.getColumnIndex(r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int getColumnIndexOrThrow(@NotNull SQLiteStatement r3, @NotNull String r4) {
        return SQLiteStatementUtil__StatementUtilKt.getColumnIndexOrThrow(r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final SQLiteStatement wrapMappedColumns(@NotNull SQLiteStatement r3, @NotNull String[] r4, @NotNull int[] r5) {
        return SQLiteStatementUtil__StatementUtilKt.wrapMappedColumns(r3, r4, r5);
    }
}
