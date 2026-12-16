package androidx.sqlite.db;

import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0000J\u001d\u0010\b\u001a\u00020\u00002\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0002\u0010\u0012J)\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0012\u0010\f\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0002\u0010\u0013J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u0016\u001a\u00020\u0017*\u00060\u0018j\u0002`\u00192\u0006\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0002J%\u0010\u001c\u001a\u00020\u0017*\u00060\u0018j\u0002`\u00192\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\tH\u0002¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteQueryBuilder;", "", "table", "", "<init>", "(Ljava/lang/String;)V", "distinct", "", "columns", "", "[Ljava/lang/String;", "selection", "bindArgs", "[Ljava/lang/Object;", "groupBy", "having", "orderBy", "limit", "([Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder;", "create", "Landroidx/sqlite/db/SupportSQLiteQuery;", "appendClause", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "name", "clause", "appendColumns", "(Ljava/lang/StringBuilder;[Ljava/lang/String;)V", "Companion", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class SupportSQLiteQueryBuilder {

    @NotNull
    public static final Companion Companion = null;
    private static final Pattern limitPattern = null;

    @Nullable
    private Object[] bindArgs;

    @Nullable
    private String[] columns;
    private boolean distinct;

    @Nullable
    private String groupBy;

    @Nullable
    private String having;

    @Nullable
    private String limit;

    @Nullable
    private String orderBy;

    @Nullable
    private String selection;

    @NotNull
    private final String table;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteQueryBuilder$Companion;", "", "<init>", "()V", "limitPattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "builder", "Landroidx/sqlite/db/SupportSQLiteQueryBuilder;", "tableName", "", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SupportSQLiteQueryBuilder builder(@NotNull String r3) {
            Intrinsics.h(r3, "tableName");
            return new SupportSQLiteQueryBuilder(r3, null);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        limitPattern = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    }

    public /* synthetic */ SupportSQLiteQueryBuilder(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    private final void appendClause(StringBuilder r3, String r4, String r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length() == 0) goto L9;
        r3.append(r4);
        r3.append(r5);
        return;
    }

    private final void appendColumns(StringBuilder r5, String[] r6) {
        int r3 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        String r7 = r6[r4];
        if (r4 <= 0) goto L7;
        r5.append(", ");
    L7:
        r5.append(r7);
        r4 = r4 + 1;
        goto L3
    L8:
        r5.append(TokenParser.SP);
    }

    @JvmStatic
    @NotNull
    public static final SupportSQLiteQueryBuilder builder(@NotNull String r3) {
        return Companion.builder(r3);
    }

    @NotNull
    public final SupportSQLiteQueryBuilder columns(@Nullable String[] r3) {
        this.columns = r3;
        return this;
    }

    @NotNull
    public final SupportSQLiteQuery create() {
        String r3 = this.groupBy;
        if (r3 != null) goto L5;
    L6:
        String r4 = this.having;
        if (r4 != null) goto L9;
    L13:
        StringBuilder r5 = new StringBuilder(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
        r5.append("SELECT ");
        if (this.distinct == false) goto L16;
        r5.append("DISTINCT ");
    L16:
        String[] r6 = this.columns;
        if (r6 != null) goto L19;
    L22:
        r5.append("* ");
    L23:
        r5.append("FROM ");
        r5.append(this.table);
        appendClause(r5, " WHERE ", this.selection);
        appendClause(r5, " GROUP BY ", this.groupBy);
        appendClause(r5, " HAVING ", this.having);
        appendClause(r5, " ORDER BY ", this.orderBy);
        appendClause(r5, " LIMIT ", this.limit);
        return new SimpleSQLiteQuery(r5.toString(), this.bindArgs);
    L19:
        if (r6.length == 0) goto L22;
        Intrinsics.e(r6);
        appendColumns(r5, r6);
        goto L23
    L9:
        if (r4.length() == 0) goto L13;
        throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
    L5:
        if (r3.length() != 0) goto L13;
        goto L6
    }

    @NotNull
    public final SupportSQLiteQueryBuilder distinct() {
        this.distinct = true;
        return this;
    }

    @NotNull
    public final SupportSQLiteQueryBuilder groupBy(@Nullable String r3) {
        this.groupBy = r3;
        return this;
    }

    @NotNull
    public final SupportSQLiteQueryBuilder having(@Nullable String r3) {
        this.having = r3;
        return this;
    }

    @NotNull
    public final SupportSQLiteQueryBuilder limit(@NotNull String r3) {
        Intrinsics.h(r3, "limit");
        boolean r4 = limitPattern.matcher(r3).matches();
        if (r3.length() == 0) goto L6;
        if (r4 == true) goto L6;
        throw new IllegalArgumentException(("invalid LIMIT clauses:" + r3).toString());
    L6:
        this.limit = r3;
        return this;
    }

    @NotNull
    public final SupportSQLiteQueryBuilder orderBy(@Nullable String r3) {
        this.orderBy = r3;
        return this;
    }

    @NotNull
    public final SupportSQLiteQueryBuilder selection(@Nullable String r3, @Nullable Object[] r4) {
        this.selection = r3;
        this.bindArgs = r4;
        return this;
    }

    private SupportSQLiteQueryBuilder(String r3) {
        this.table = r3;
    }
}
