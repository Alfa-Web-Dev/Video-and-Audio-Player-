package com.rocks.music.playlist.playlisttrackloader;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import query.QueryProjection;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/rocks/music/playlist/playlisttrackloader/LastAddedLoader;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/database/Cursor;", "a", "(Landroid/content/Context;)Landroid/database/Cursor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/Cursor;", "mCursor", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LastAddedLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LastAddedLoader f67587a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Cursor f67588b;

    static {
        f67587a = new LastAddedLoader();
    }

    private LastAddedLoader() {
    }

    public static final Cursor a(Context r3) {
        Intrinsics.h(r3, "context");
        Cursor r4 = f67587a.b(r3);
        f67588b = r4;
        return r4;
    }

    public final Cursor b(Context r11) {
        Intrinsics.h(r11, "context");
        return r11.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, QueryProjection.f99846d, "is_music=1 AND title != '' AND date_added>" + ((System.currentTimeMillis() / ((long) 1000)) - ((long) 2419200)), null, "date_added DESC");
    L5:
        return null;
    }
}
