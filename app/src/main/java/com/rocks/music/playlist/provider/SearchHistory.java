package com.rocks.music.playlist.provider;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/rocks/music/playlist/provider/SearchHistory;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/database/sqlite/SQLiteDatabase;", UserDataStore.DATE_OF_BIRTH, "", "c", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "e", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "d", "Lcom/rocks/music/playlist/provider/MusicDB;", "a", "Lcom/rocks/music/playlist/provider/MusicDB;", "mMusicDatabase", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "SearchHistoryColumns", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class SearchHistory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f67613b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SearchHistory f67614c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MusicDB f67615a;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/music/playlist/provider/SearchHistory$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rocks/music/playlist/provider/SearchHistory;", "a", "(Landroid/content/Context;)Lcom/rocks/music/playlist/provider/SearchHistory;", "", "MAX_ITEMS_IN_DB", "I", "sInstance", "Lcom/rocks/music/playlist/provider/SearchHistory;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final synchronized SearchHistory a(Context r3) {
            monitor-enter(this);
            Intrinsics.h(r3, "context");     // Catch: Throwable -> L6
            if (SearchHistory.a() != null) goto L8;
            Context r4 = r3.getApplicationContext();     // Catch: Throwable -> L6
            Intrinsics.g(r4, "getApplicationContext(...)");     // Catch: Throwable -> L6
            SearchHistory.b(new SearchHistory(r4));     // Catch: Throwable -> L6
        L8:
            SearchHistory r5 = SearchHistory.a();     // Catch: Throwable -> L6
            Intrinsics.e(r5);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/rocks/music/playlist/provider/SearchHistory$SearchHistoryColumns;", "", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SearchHistoryColumns {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/playlist/provider/SearchHistory$SearchHistoryColumns$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f67616a = null;

            static {
                f67616a = new Companion();
            }

            private Companion() {
            }
        }
    }

    static {
        f67613b = new Companion(null);
    }

    public SearchHistory(Context r3) {
        Intrinsics.h(r3, "context");
        this.f67615a = MusicDB.f67601b.a(r3);
    }

    public static final /* synthetic */ SearchHistory a() {
        return f67614c;
    }

    public static final /* synthetic */ void b(SearchHistory r3) {
        f67614c = r3;
    }

    public final void c(SQLiteDatabase r3) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        r3.execSQL("CREATE TABLE IF NOT EXISTS searchhistory (searchstring STRING NOT NULL,timesearched LONG NOT NULL);");
    }

    public final void d(SQLiteDatabase r3, int r4, int r5) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        r3.execSQL("DROP TABLE IF EXISTS searchhistory");
        c(r3);
    }

    public final void e(SQLiteDatabase r3, int r4, int r5) {
    }
}
