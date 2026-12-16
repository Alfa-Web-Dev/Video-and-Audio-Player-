package androidx.sqlite.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u0007H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Ljava/io/Closeable;", "databaseName", "", "getDatabaseName", "()Ljava/lang/String;", "setWriteAheadLoggingEnabled", "", "enabled", "", "writableDatabase", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "getWritableDatabase", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "readableDatabase", "getReadableDatabase", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Callback", "Configuration", "Factory", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SupportSQLiteOpenHelper extends Closeable {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H&J \u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "", "version", "", "<init>", "(I)V", "onConfigure", "", UserDataStore.DATE_OF_BIRTH, "Landroidx/sqlite/db/SupportSQLiteDatabase;", "onCreate", "onUpgrade", "oldVersion", "newVersion", "onDowngrade", "onOpen", "onCorruption", "deleteDatabaseFile", "fileName", "", "Companion", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension
    public static abstract class Callback {

        @NotNull
        public static final Companion Companion = null;

        @NotNull
        private static final String TAG = "SupportSQLite";

        @JvmField
        public final int version;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback$Companion;", "", "<init>", "()V", AbstractID3v1Tag.TAG, "", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            private Companion() {
            }
        }

        static {
            Companion = new Companion(null);
        }

        public Callback(int r3) {
            this.version = r3;
        }

        private final void deleteDatabaseFile(String r8) {
            if (StringsKt.L(r8, ":memory:", true) == true) goto L41;
            int r3 = r8.length() - 1;
            int r4 = 0;
            boolean r5 = false;
        L5:
            if (r4 > r3) goto L21;
            if (r5 == true) goto L8;
            int r6 = r4;
        L10:
            if (Intrinsics.j(r8.charAt(r6), 32) > 0) goto L12;
            boolean r7 = true;
        L13:
            if (r5 == false) goto L14;
            if (r7 == false) goto L21;
            r3 = r3 - 1;
            goto L5
        L14:
            if (r7 == false) goto L15;
            r4 = r4 + 1;
            goto L5
        L15:
            r5 = true;
            goto L5
        L12:
            r7 = false;
            goto L13
        L8:
            r6 = r3;
        L21:
            if (r8.subSequence(r4, r3 + 1).toString().length() != 0) goto L23;
            return;
        L23:
            Log.w(TAG, "deleting the database file: " + r8);
            SQLiteDatabase.deleteDatabase(new File(r8));     // Catch: Exception -> L26
            return;
        L26:
            e = move-exception;
            Log.w(TAG, "delete failed: ", e);
            return;
        }

        public void onConfigure(@NotNull SupportSQLiteDatabase r3) {
            Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        }

        public void onCorruption(@NotNull SupportSQLiteDatabase r4) {
            Intrinsics.h(r4, UserDataStore.DATE_OF_BIRTH);
            Log.e(TAG, "Corruption reported by sqlite on database: " + r4 + ".path");
            if (r4.isOpen() == true) goto L8;
            String r5 = r4.getPath();
            if (r5 == null) goto L41;
            deleteDatabaseFile(r5);
            return;
        L41:
            return;
        L8:
            List<Pair<String, String>> r3 = null;
            r3 = r4.getAttachedDbs();     // Catch: Throwable -> L11 SQLiteException -> L33
        L11:
            th = move-exception;
            if (r3 == null) goto L20;
            Iterator<T> r6 = r3.iterator();
        L18:
            if (r6.hasNext() == false) goto L23;
            Object r7 = ((Pair) r6.next()).second;
            Intrinsics.g(r7, "second");
            deleteDatabaseFile((String) r7);
        L23:
            throw th;
        L20:
            String r8 = r4.getPath();
            if (r8 == null) goto L23;
            deleteDatabaseFile(r8);
        L35:
            r4.close();     // Catch: Throwable -> L11 IOException -> L34
        L24:
            if (r3 == null) goto L29;
            Iterator<T> r9 = r3.iterator();
        L27:
            if (r9.hasNext() == false) goto L43;
            Object r10 = ((Pair) r9.next()).second;
            Intrinsics.g(r10, "second");
            deleteDatabaseFile((String) r10);
            goto L27
        L43:
            return;
        L29:
            String r11 = r4.getPath();
            if (r11 == null) goto L42;
            deleteDatabaseFile(r11);
            return;
        }

        public abstract void onCreate(@NotNull SupportSQLiteDatabase r3);

        public void onDowngrade(@NotNull SupportSQLiteDatabase r3, int r4, int r5) {
            Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
            throw new SQLiteException("Can't downgrade database from version " + r4 + " to " + r5);
        }

        public void onOpen(@NotNull SupportSQLiteDatabase r3) {
            Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        }

        public abstract void onUpgrade(@NotNull SupportSQLiteDatabase r3, int r4, int r5);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;", "", "context", "Landroid/content/Context;", "name", "", "callback", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "useNoBackupDirectory", "", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;ZZ)V", "Builder", "Companion", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Configuration {

        @NotNull
        public static final Companion Companion = null;

        @JvmField
        public final boolean allowDataLossOnRecovery;

        @JvmField
        @NotNull
        public final Callback callback;

        @JvmField
        @NotNull
        public final Context context;

        @JvmField
        @Nullable
        public final String name;

        @JvmField
        public final boolean useNoBackupDirectory;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Builder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "name", "", "callback", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "useNoBackupDirectory", "", "allowDataLossOnRecovery", InAppPurchaseConstants.METHOD_BUILD, "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;", "noBackupDirectory", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension
        public static class Builder {
            private boolean allowDataLossOnRecovery;

            @Nullable
            private Callback callback;

            @NotNull
            private final Context context;

            @Nullable
            private String name;
            private boolean useNoBackupDirectory;

            public Builder(@NotNull Context r3) {
                Intrinsics.h(r3, "context");
                this.context = r3;
            }

            @NotNull
            public Builder allowDataLossOnRecovery(boolean r3) {
                this.allowDataLossOnRecovery = r3;
                return this;
            }

            @NotNull
            public Configuration build() {
                Callback r3 = this.callback;
                if (r3 == null) goto L16;
                if (this.useNoBackupDirectory == false) goto L14;
                String r4 = this.name;
                if (r4 == null) goto L12;
                if (r4.length() != 0) goto L14;
            L12:
                throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
            L14:
                return new Configuration(this.context, this.name, r3, this.useNoBackupDirectory, this.allowDataLossOnRecovery);
            L16:
                throw new IllegalArgumentException("Must set a callback to create the configuration.");
            }

            @NotNull
            public Builder callback(@NotNull Callback r3) {
                Intrinsics.h(r3, "callback");
                this.callback = r3;
                return this;
            }

            @NotNull
            public Builder name(@Nullable String r3) {
                this.name = r3;
                return this;
            }

            @NotNull
            public Builder noBackupDirectory(boolean r3) {
                this.useNoBackupDirectory = r3;
                return this;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Companion;", "", "<init>", "()V", "builder", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Builder;", "context", "Landroid/content/Context;", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            @JvmStatic
            @NotNull
            public final Builder builder(@NotNull Context r3) {
                Intrinsics.h(r3, "context");
                return new Builder(r3);
            }

            private Companion() {
            }
        }

        static {
            Companion = new Companion(null);
        }

        public Configuration(@NotNull Context r3, @Nullable String r4, @NotNull Callback r5, boolean r6, boolean r7) {
            Intrinsics.h(r3, "context");
            Intrinsics.h(r5, "callback");
            this.context = r3;
            this.name = r4;
            this.callback = r5;
            this.useNoBackupDirectory = r6;
            this.allowDataLossOnRecovery = r7;
        }

        @JvmStatic
        @NotNull
        public static final Builder builder(@NotNull Context r3) {
            return Companion.builder(r3);
        }

        public /* synthetic */ Configuration(Context r3, String r4, Callback r5, boolean r6, boolean r7, int r8, DefaultConstructorMarker r9) {
            if ((r8 & 8) == 0) goto L6;
            r6 = false;
        L6:
            if ((r8 & 16) == 0) goto L9;
            boolean r10 = false;
        L10:
            this(r3, r4, r5, r6, r10);
            return;
        L9:
            r10 = r7;
            goto L10
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;", "", "create", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "configuration", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Factory {
        @NotNull
        SupportSQLiteOpenHelper create(@NotNull Configuration r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @Nullable
    String getDatabaseName();

    @NotNull
    SupportSQLiteDatabase getReadableDatabase();

    @NotNull
    SupportSQLiteDatabase getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean r3);
}
