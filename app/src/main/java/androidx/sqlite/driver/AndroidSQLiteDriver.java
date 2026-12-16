package androidx.sqlite.driver;

import android.database.sqlite.SQLiteDatabase;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Landroidx/sqlite/driver/AndroidSQLiteDriver;", "Landroidx/sqlite/SQLiteDriver;", "<init>", "()V", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "Landroidx/sqlite/SQLiteConnection;", "fileName", "", "sqlite-framework_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidSQLiteDriver implements SQLiteDriver {
    public AndroidSQLiteDriver() {
    }

    @Override // androidx.sqlite.SQLiteDriver
    @NotNull
    public SQLiteConnection open(@NotNull String r3) {
        Intrinsics.h(r3, "fileName");
        SQLiteDatabase r4 = SQLiteDatabase.openOrCreateDatabase(r3, null);
        Intrinsics.e(r4);
        return new AndroidSQLiteConnection(r4);
    }
}
