package com.rocks.music.playlist.provider;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/rocks/music/playlist/provider/MusicDB;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Landroid/database/sqlite/SQLiteDatabase;", UserDataStore.DATE_OF_BIRTH, "", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "onDowngrade", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicDB extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f67601b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static MusicDB f67602c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f67603a;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/rocks/music/playlist/provider/MusicDB$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rocks/music/playlist/provider/MusicDB;", "a", "(Landroid/content/Context;)Lcom/rocks/music/playlist/provider/MusicDB;", "", "DATABASENAME", "Ljava/lang/String;", "", "VERSION", "I", "sInstance", "Lcom/rocks/music/playlist/provider/MusicDB;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final synchronized MusicDB a(Context r3) {
            monitor-enter(this);
            Intrinsics.h(r3, "context");     // Catch: Throwable -> L6
            if (MusicDB.d() != null) goto L8;
            Context r4 = r3.getApplicationContext();     // Catch: Throwable -> L6
            Intrinsics.g(r4, "getApplicationContext(...)");     // Catch: Throwable -> L6
            MusicDB.e(new MusicDB(r4));     // Catch: Throwable -> L6
        L8:
            MusicDB r5 = MusicDB.d();     // Catch: Throwable -> L6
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

    static {
        f67601b = new Companion(null);
    }

    public MusicDB(Context r4) {
        Intrinsics.h(r4, "mContext");
        super(r4, "musicdb.db", null, 4);
        this.f67603a = r4;
    }

    public static final /* synthetic */ MusicDB d() {
        return f67602c;
    }

    public static final /* synthetic */ void e(MusicDB r3) {
        f67602c = r3;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        MusicPlaybackState.f67604b.a(this.f67603a).c(r3);
        RecentStore.f67609b.a(this.f67603a).f(r3);
        SongPlayCount.f67617d.h(this.f67603a).j(r3);
        SearchHistory.f67613b.a(this.f67603a).c(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        MusicPlaybackState.f67604b.a(this.f67603a).d(r3, r4, r5);
        RecentStore.f67609b.a(this.f67603a).g(r3, r4, r5);
        SongPlayCount.f67617d.h(this.f67603a).k(r3, r4, r5);
        SearchHistory.f67613b.a(this.f67603a).d(r3, r4, r5);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        MusicPlaybackState.f67604b.a(this.f67603a).e(r3, r4, r5);
        RecentStore.f67609b.a(this.f67603a).h(r3, r4, r5);
        SongPlayCount.f67617d.h(this.f67603a).l(r3, r4, r5);
        SearchHistory.f67613b.a(this.f67603a).e(r3, r4, r5);
    }
}
