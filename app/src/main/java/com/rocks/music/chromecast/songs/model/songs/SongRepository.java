package com.rocks.music.chromecast.songs.model.songs;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import query.QueryProjection;
import query.QuerySelection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/rocks/music/chromecast/songs/model/songs/SongRepository;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "dirPath", "Landroid/database/Cursor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/database/Cursor;", "", "pagerPos", "filePath", "a", "(ILjava/lang/String;)Landroid/database/Cursor;", "Landroid/content/Context;", "Ljava/lang/String;", "selection", "", "c", "[Ljava/lang/String;", "projection2", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f62473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f62474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f62475c;

    public SongRepository(Context r9) {
        Intrinsics.h(r9, "context");
        this.f62473a = r9;
        this.f62474b = "_data LIKE ? AND _data NOT LIKE ?";
        this.f62475c = new String[]{"_id", "artist", "title", "_data", "date_modified", "_display_name", TypedValues.TransitionType.S_DURATION, "album_id"};
    }

    private final Cursor b(String r8) {
        String r9 = r8 + "/";
        String[] r5 = {r9 + "%", r9 + "%/%"};
        ContentResolver r3 = this.f62473a.getContentResolver();
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, this.f62475c, this.f62474b, r5, "date_modified DESC");
    }

    public final Cursor a(int r8, String r9) {
        Intrinsics.h(r9, "filePath");
        if (r8 != 0) goto L7;
        return this.f62473a.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, QueryProjection.f99846d, QuerySelection.f99857f + " AND duration > 30000", null, "title ASC");
    L7:
        return b(r9);
    }
}
