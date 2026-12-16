package com.rocks.music.playlist;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.activity.PlaylistNameDataholder;
import com.rocks.music.MusicUtils;
import com.rocks.music.playlist.playlisttrackloader.LastAddedLoader;
import com.rocks.music.playlist.playlisttrackloader.SortedCursor;
import com.rocks.music.playlist.playlisttrackloader.TopTracksLoader;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.SmartPlaylistSheetHook;
import com.rocks.themelibrary.mediaplaylist.MediaPlaylistDbModel;
import com.rocks.themelibrary.mediaplaylist.MediaStorePlaylistDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import query.QueryProjection;
import query.QuerySelection;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/rocks/music/playlist/PlaylistLoader;", "", "<init>", "()V", "", "mData_Id", "Landroid/content/Context;", "context", "Landroid/database/Cursor;", "a", "(JLandroid/content/Context;)Landroid/database/Cursor;", "Ljava/util/ArrayList;", "Lcom/rocks/music/playlist/Playlist;", "Lkotlin/collections/ArrayList;", "d", "(Landroid/content/Context;)Ljava/util/ArrayList;", "", "defaultIncluded", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Z)Ljava/util/List;", "c", "(Landroid/content/Context;)Z", "e", "(Landroid/content/Context;)Landroid/database/Cursor;", "PlaylistDetail", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PlaylistLoader f67566a = null;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/rocks/music/playlist/PlaylistLoader$PlaylistDetail;", "", "", "id", "", "name", "<init>", "(JLjava/lang/String;)V", "a", "J", "()J", "setId", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlaylistDetail {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f67567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f67568b;

        public PlaylistDetail(long r3, String r4) {
            this.f67567a = r3;
            this.f67568b = r4;
        }

        public final long a() {
            return this.f67567a;
        }

        public final String b() {
            return this.f67568b;
        }
    }

    static {
        f67566a = new PlaylistLoader();
    }

    private PlaylistLoader() {
    }

    private final Cursor a(long r8, Context r10) {
        Uri r3 = MediaStore.Audio.Playlists.Members.getContentUri("external", r8);
        return r10.getContentResolver().query(r3, QueryProjection.f99849g, QuerySelection.f99857f, null, "play_order");
    }

    private final ArrayList d(Context r12) {
        Resources r3 = r12.getResources();
        ArrayList r4 = new ArrayList();
        r4.add(new Playlist(-4, r12.getString(R.string.create_Playlist), 0, null));
        Cursor r5 = LastAddedLoader.f67587a.b(r12);     // Catch: Exception -> L10
        if (r5 == null) goto L6;
        int r6 = r5.getCount();     // Catch: Exception -> L10
    L7:
        if (r5 == null) goto L9;
        r5.close();     // Catch: Exception -> L10
    L9:
        int r9 = r6;
    L11:
        PlaylistUtils.PlaylistType r7 = PlaylistUtils.PlaylistType.f67580d;
        r4.add(new Playlist(r7.f67585a, r3.getString(r7.h()), r9, null));
        SortedCursor r8 = TopTracksLoader.f67594c.a(r12);     // Catch: Exception -> L19
        if (r8 == null) goto L15;
        int r10 = r8.getCount();     // Catch: Exception -> L19
    L16:
        if (r8 == null) goto L18;
        r8.close();     // Catch: Exception -> L19
    L18:
        int r11 = r10;
    L20:
        PlaylistUtils.PlaylistType r13 = PlaylistUtils.PlaylistType.f67581e;
        r4.add(new Playlist(r13.f67585a, r3.getString(r13.h()), r11, null));
        SortedCursor r14 = TopTracksLoader.f67594c.e(r12);     // Catch: Exception -> L28
        if (r14 == null) goto L24;
        int r15 = r14.getCount();     // Catch: Exception -> L28
    L25:
        if (r14 == null) goto L27;
        r14.close();     // Catch: Exception -> L28
    L27:
        int r16 = r15;
    L29:
        PlaylistUtils.PlaylistType r17 = PlaylistUtils.PlaylistType.f67582f;
        r4.add(new Playlist(r17.f67585a, r3.getString(r17.h()), r16, null));
        return r4;
    L24:
        r15 = 0;
    L28:
        r16 = 0;
        goto L29
    L15:
        r10 = 0;
    L19:
        r11 = 0;
        goto L20
    L6:
        r6 = 0;
    L10:
        r9 = 0;
        goto L11
    }

    public final List b(Context r12, boolean r13) {
        Intrinsics.h(r12, "context");
        SmartPlaylistSheetHook.Registry.k(r12);     // Catch: Exception -> L20
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L20
        r3.clear();     // Catch: Exception -> L20
        if (r13 == false) goto L6;
        r3.addAll(d(r12));     // Catch: Exception -> L20
    L6:
        MusicUtils.Companion r14 = MusicUtils.f61768a;     // Catch: Exception -> L20
        List r4 = r14.E(r12);     // Catch: Exception -> L20
        List r15 = r14.D(r12);     // Catch: Exception -> L20
        if (r4 == null) goto L9;
        PlaylistNameDataholder r5 = PlaylistNameDataholder.f60261a;     // Catch: Exception -> L20
        Intrinsics.f(r15, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");     // Catch: Exception -> L20
        r5.b((ArrayList) r15);     // Catch: Exception -> L20
    L9:
        if (r4 != null) goto L11;
    L19:
        return r3;
    L11:
        if (r4.size() <= 0) goto L19;
        ArrayList r16 = new ArrayList();     // Catch: Exception -> L20
        int r6 = r4.size();     // Catch: Exception -> L20
        int r7 = 0;
    L13:
        if (r7 >= r6) goto L18;
        Object r8 = r4.get(r7);     // Catch: Exception -> L20
        Intrinsics.e(r8);     // Catch: Exception -> L20
        String r9 = ((MediaPlaylistDbModel) r8).f76234b;     // Catch: Exception -> L20
        Object r10 = r4.get(r7);     // Catch: Exception -> L20
        Intrinsics.e(r10);     // Catch: Exception -> L20
        String r11 = ((MediaPlaylistDbModel) r10).f76238f;     // Catch: Exception -> L20
        int r17 = MediaStorePlaylistDatabase.d(r12).e().m(r9);     // Catch: Exception -> L20
        if (r17 <= 0) goto L17;
        r17 = r17 - 1;     // Catch: Exception -> L20
    L17:
        r16.add(new Playlist(87, r9, r17, r11));     // Catch: Exception -> L20
        r7 = r7 + 1;     // Catch: Exception -> L20
        goto L13
    L18:
        r3.addAll(r16);     // Catch: Exception -> L20
    L20:
        return null;
    }

    public final boolean c(Context r21) {
        Intrinsics.h(r21, "context");
        Cursor r3 = e(r21);     // Catch: Throwable -> L13
        if (r3 == null) goto L41;
        if (r3.getCount() <= 0) goto L41;
        if (r3.moveToFirst() == false) goto L41;
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L13
        ArrayList r5 = new ArrayList();     // Catch: Throwable -> L13
    L10:
        long r6 = r3.getLong(0);     // Catch: Throwable -> L13
        String r8 = r3.getString(1);     // Catch: Throwable -> L13
        if (r5.contains(r8) == true) goto L15;
        r4.add(new PlaylistDetail(r6, r8));     // Catch: Throwable -> L13
        r5.add(r8);     // Catch: Throwable -> L13
    L15:
        if (r3.moveToNext() == true) goto L10;
        if (r4.isEmpty() == true) goto L41;
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L13
        int r9 = r4.size();     // Catch: Throwable -> L13
        int r10 = 0;
    L19:
        if (r10 >= r9) goto L36;
        Object r11 = r4.get(r10);     // Catch: Throwable -> L13
        Intrinsics.e(r11);     // Catch: Throwable -> L13
        long r12 = ((PlaylistDetail) r11).a();     // Catch: Throwable -> L13
        Object r13 = r4.get(r10);     // Catch: Throwable -> L13
        Intrinsics.e(r13);     // Catch: Throwable -> L13
        String r19 = ((PlaylistDetail) r13).b();     // Catch: Throwable -> L13
        r7.add(new MediaPlaylistDbModel(0, 0, "", "", "", "", r19));     // Catch: Throwable -> L13
        Cursor r14 = a(r12, r21);     // Catch: Throwable -> L43
    L23:
        if (r14 == null) goto L34;
        if (r14.moveToNext() == false) goto L34;
        String r16 = r14.getString(r14.getColumnIndexOrThrow("title"));     // Catch: Throwable -> L43
        String r15 = r14.getString(r14.getColumnIndexOrThrow("artist"));     // Catch: Throwable -> L43
        if (r15 != null) goto L29;
    L32:
        r15 = "unknown";
    L33:
        String r18 = r19;
        r19 = r18;
        r7.add(new MediaPlaylistDbModel(r14.getLong(r14.getColumnIndexOrThrow("audio_id")), r14.getLong(r14.getColumnIndexOrThrow("album_id")), r15, r16, r14.getString(r14.getColumnIndexOrThrow("_data")), r18));     // Catch: Throwable -> L43
        goto L23
    L29:
        if (Intrinsics.c(r15, "<unknown>") == false) goto L33;
    L34:
        r10 = r10 + 1;     // Catch: Throwable -> L43
        goto L19
    L36:
        if (r7.isEmpty() == true) goto L41;
        MusicUtils.f61768a.j(r21, r7);     // Catch: Throwable -> L43
    L41:
        return true;
    L42:
        return false;
    }

    public final Cursor e(Context r8) {
        Intrinsics.h(r8, "context");
        return r8.getContentResolver().query(MediaStore.Audio.Playlists.EXTERNAL_CONTENT_URI, new String[]{"_id", "name", "_data"}, null, null, "name");
    }
}
