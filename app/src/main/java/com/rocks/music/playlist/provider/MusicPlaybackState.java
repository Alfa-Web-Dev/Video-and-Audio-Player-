package com.rocks.music.playlist.provider;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0003\u0016\u0017\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/rocks/music/playlist/provider/MusicPlaybackState;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/database/sqlite/SQLiteDatabase;", UserDataStore.DATE_OF_BIRTH, "", "c", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "e", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "d", "Lcom/rocks/music/playlist/provider/MusicDB;", "a", "Lcom/rocks/music/playlist/provider/MusicDB;", "mMusicDatabase", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "PlaybackQueueColumns", "PlaybackHistoryColumns", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicPlaybackState {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f67604b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static MusicPlaybackState f67605c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MusicDB f67606a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/music/playlist/provider/MusicPlaybackState$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rocks/music/playlist/provider/MusicPlaybackState;", "a", "(Landroid/content/Context;)Lcom/rocks/music/playlist/provider/MusicPlaybackState;", "sInstance", "Lcom/rocks/music/playlist/provider/MusicPlaybackState;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final synchronized MusicPlaybackState a(Context r3) {
            monitor-enter(this);
            Intrinsics.h(r3, "context");     // Catch: Throwable -> L6
            if (MusicPlaybackState.a() != null) goto L8;
            Context r4 = r3.getApplicationContext();     // Catch: Throwable -> L6
            Intrinsics.g(r4, "getApplicationContext(...)");     // Catch: Throwable -> L6
            MusicPlaybackState.b(new MusicPlaybackState(r4));     // Catch: Throwable -> L6
        L8:
            MusicPlaybackState r5 = MusicPlaybackState.a();     // Catch: Throwable -> L6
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/playlist/provider/MusicPlaybackState$PlaybackHistoryColumns;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlaybackHistoryColumns {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PlaybackHistoryColumns f67607a = null;

        static {
            f67607a = new PlaybackHistoryColumns();
        }

        private PlaybackHistoryColumns() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/playlist/provider/MusicPlaybackState$PlaybackQueueColumns;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlaybackQueueColumns {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PlaybackQueueColumns f67608a = null;

        static {
            f67608a = new PlaybackQueueColumns();
        }

        private PlaybackQueueColumns() {
        }
    }

    static {
        f67604b = new Companion(null);
    }

    public MusicPlaybackState(Context r3) {
        Intrinsics.h(r3, "context");
        this.f67606a = MusicDB.f67601b.a(r3);
    }

    public static final /* synthetic */ MusicPlaybackState a() {
        return f67605c;
    }

    public static final /* synthetic */ void b(MusicPlaybackState r3) {
        f67605c = r3;
    }

    public final void c(SQLiteDatabase r6) {
        Intrinsics.h(r6, UserDataStore.DATE_OF_BIRTH);
        r6.execSQL("CREATE TABLE IF NOT EXISTS playbackqueue(trackid LONG NOT NULL,sourceid LONG NOT NULL,sourcetype INT NOT NULL,sourceposition INT NOT NULL);");
        StringBuilder r3 = new StringBuilder();
        r3.append("CREATE TABLE IF NOT EXISTS ");
        r3.append("playbackhistory");
        r3.append("(");
        r3.append("position");
        r3.append(" INT NOT NULL);");
        r6.execSQL(r3.toString());
    }

    public final void d(SQLiteDatabase r3, int r4, int r5) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        r3.execSQL("DROP TABLE IF EXISTS playbackqueue");
        r3.execSQL("DROP TABLE IF EXISTS playbackhistory");
        c(r3);
    }

    public final void e(SQLiteDatabase r3, int r4, int r5) {
        Intrinsics.h(r3, UserDataStore.DATE_OF_BIRTH);
        if (r4 >= 2) goto L7;
        if (r5 < 2) goto L8;
        c(r3);
        return;
    L8:
        return;
    }
}
