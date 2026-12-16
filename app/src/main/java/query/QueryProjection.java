package query;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lquery/QueryProjection;", "", "a", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueryProjection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f99843a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f99844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String[] f99845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String[] f99846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String[] f99847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String[] f99848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String[] f99849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f99850h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f99851i = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f"}, d2 = {"Lquery/QueryProjection$Companion;", "", "<init>", "()V", "mPlayListCols", "", "", "[Ljava/lang/String;", "mGenreCols", "mTrackCursorCols", "mTrackCursorCols2", "mArtistscolsProjection", "mPlaylistMemberCols", "IMAGE_PROJECTION", "VIDEO_PROJECTION", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f99843a = new Companion(null);
        f99844b = new String[]{"_id", "name"};
        f99845c = new String[]{"name", "_id"};
        f99846d = new String[]{"_id", "title", "_data", "album", "album_id", "artist", "artist_id", TypedValues.TransitionType.S_DURATION};
        f99847e = new String[]{"_id", "title", "_data", "album", "album_id", "artist", "artist_id", TypedValues.TransitionType.S_DURATION, "date_modified", "_size", "title_key"};
        f99848f = new String[]{"_id", "artist", "number_of_albums", "number_of_tracks"};
        f99849g = new String[]{"_id", "_id", "title", "_data", "album", "artist", "artist_id", TypedValues.TransitionType.S_DURATION, "play_order", "audio_id", "is_music", "album_id"};
        f99850h = new String[]{"_id", "datetaken", "date_modified", "mime_type", "_data", "orientation"};
        f99851i = new String[]{"_id", "datetaken", "date_modified", "mime_type", "0 AS orientation"};
    }
}
