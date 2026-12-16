package com.rocks.music.playlist;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/rocks/music/playlist/PlaylistUtils;", "", "a", "PlaylistType", "IdType", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f67569a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f67570b = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/playlist/PlaylistUtils$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/rocks/music/playlist/PlaylistUtils$IdType;", "", "", "mId", "<init>", "(Ljava/lang/String;II)V", "a", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum IdType extends Enum<IdType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f67571b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final IdType f67572c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final IdType f67573d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final IdType f67574e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final IdType f67575f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ IdType[] f67576g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f67577h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f67578a;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/rocks/music/playlist/PlaylistUtils$IdType$Companion;", "", "<init>", "()V", "", "id", "Lcom/rocks/music/playlist/PlaylistUtils$IdType;", "a", "(I)Lcom/rocks/music/playlist/PlaylistUtils$IdType;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            public final IdType a(int r4) {
                Iterator<E> r3 = IdType.h().iterator();
            L4:
                if (r3.hasNext() == false) goto L9;
                IdType r5 = (IdType) r3.next();
                if (r5.i() != r4) goto L4;
                return r5;
            L9:
                throw new IllegalArgumentException("Unrecognized id: " + r4);
            }

            private Companion() {
            }
        }

        static {
            f67572c = new IdType("NA", 0, 0);
            f67573d = new IdType(ExifInterface.TAG_ARTIST, 1, 1);
            f67574e = new IdType("Album", 2, 2);
            f67575f = new IdType("Playlist", 3, 3);
            IdType[] r3 = d();
            f67576g = r3;
            f67577h = EnumEntriesKt.a(r3);
            f67571b = new Companion(null);
        }

        private IdType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f67578a = r5;
        }

        private static final /* synthetic */ IdType[] d() {
            return new IdType[]{f67572c, f67573d, f67574e, f67575f};
        }

        public static EnumEntries h() {
            return f67577h;
        }

        public static IdType valueOf(String r3) {
            return (IdType) Enum.valueOf(IdType.class, r3);
        }

        public static IdType[] values() {
            return (IdType[]) f67576g.clone();
        }

        public final int i() {
            return this.f67578a;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/rocks/music/playlist/PlaylistUtils$PlaylistType;", "", "", "mId", "", "mTitleId", "<init>", "(Ljava/lang/String;IJI)V", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "setMTitleId", "(I)V", "c", "Companion", "d", "e", "f", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum PlaylistType extends Enum<PlaylistType> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Companion f67579c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final PlaylistType f67580d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final PlaylistType f67581e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final PlaylistType f67582f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ PlaylistType[] f67583g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f67584h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f67585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f67586b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/playlist/PlaylistUtils$PlaylistType$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            private Companion() {
            }
        }

        static {
            f67580d = new PlaylistType("LastAdded", 0, -1, R.string.recentlyadded);
            f67581e = new PlaylistType("RecentlyPlayed", 1, -2, R.string.playlist_recently_played);
            f67582f = new PlaylistType("TopTracks", 2, -3, R.string.playlist_top_tracks);
            PlaylistType[] r3 = d();
            f67583g = r3;
            f67584h = EnumEntriesKt.a(r3);
            f67579c = new Companion(null);
        }

        private PlaylistType(String r3, int r4, long r5, int r6) {
            super(r3, r4);
            this.f67585a = r5;
            this.f67586b = r6;
        }

        private static final /* synthetic */ PlaylistType[] d() {
            return new PlaylistType[]{f67580d, f67581e, f67582f};
        }

        public static PlaylistType valueOf(String r3) {
            return (PlaylistType) Enum.valueOf(PlaylistType.class, r3);
        }

        public static PlaylistType[] values() {
            return (PlaylistType[]) f67583g.clone();
        }

        public final int h() {
            return this.f67586b;
        }
    }

    static {
        f67569a = new Companion(null);
        f67570b = "is_music=1 AND title != ''";
    }
}
