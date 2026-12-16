package query;

import android.net.Uri;
import android.provider.MediaStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lquery/QuerySelection;", "", "a", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuerySelection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f99852a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Uri f99853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f99854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f99855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f99856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f99857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f99858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f99859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f99860i;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lquery/QuerySelection$Companion;", "", "<init>", "()V", "uri", "Landroid/net/Uri;", "PLAYLIST_SELECTION", "", "querySelectionGenre", "querySelectionGenreQ", "ALl_TRACK_SELECTION", "sortOrder", "mSortOrderGenre", "sortOrder_Title_key", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f99852a = new Companion(null);
        Uri r3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.g(r3, "EXTERNAL_CONTENT_URI");
        f99853b = r3;
        f99854c = "name != ''";
        f99855d = " _id in (select genre_id from audio_genres_map where audio_id in (select _id from audio_meta where is_music != 0))";
        f99856e = "_id !=0";
        f99857f = "title != '' AND duration > 1000";
        f99858g = "title ASC";
        f99859h = "name COLLATE NOCASE ASC";
        f99860i = "title_key COLLATE NOCASE ASC";
    }
}
