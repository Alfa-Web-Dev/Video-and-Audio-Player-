package com.rocks.music.revampcode;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0005\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/rocks/music/revampcode/TimberUtils;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getMUSIC_ONLY_SELECTION", "()Ljava/lang/String;", "MUSIC_ONLY_SELECTION", "", "a", "()Z", "isGreaterThanEqalsOreo$annotations", "isGreaterThanEqalsOreo", "c", "isMarshmallow$annotations", "isMarshmallow", "isGreaterThanEqualsLollipop$annotations", "isGreaterThanEqualsLollipop", "IdType", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TimberUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimberUtils f67680a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f67681b = null;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/rocks/music/revampcode/TimberUtils$IdType;", "", "", "mId", "<init>", "(Ljava/lang/String;II)V", "a", "I", "getMId", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum IdType extends Enum<IdType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f67682b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final IdType f67683c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final IdType f67684d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final IdType f67685e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final IdType f67686f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ IdType[] f67687g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f67688h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f67689a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/revampcode/TimberUtils$IdType$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            private Companion() {
            }
        }

        static {
            f67683c = new IdType("NA", 0, 0);
            f67684d = new IdType(ExifInterface.TAG_ARTIST, 1, 1);
            f67685e = new IdType("Album", 2, 2);
            f67686f = new IdType("Playlist", 3, 3);
            IdType[] r3 = d();
            f67687g = r3;
            f67688h = EnumEntriesKt.a(r3);
            f67682b = new Companion(null);
        }

        private IdType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f67689a = r5;
        }

        private static final /* synthetic */ IdType[] d() {
            return new IdType[]{f67683c, f67684d, f67685e, f67686f};
        }

        public static IdType valueOf(String r3) {
            return (IdType) Enum.valueOf(IdType.class, r3);
        }

        public static IdType[] values() {
            return (IdType[]) f67687g.clone();
        }
    }

    static {
        f67680a = new TimberUtils();
        f67681b = "is_music=1 AND title != ''";
    }

    private TimberUtils() {
    }

    public static final boolean a() {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean b() {
        return true;
    }

    public static final boolean c() {
        return true;
    }
}
