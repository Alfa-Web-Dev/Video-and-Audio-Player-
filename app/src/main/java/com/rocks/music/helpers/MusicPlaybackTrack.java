package com.rocks.music.helpers;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.music.playlist.PlaylistUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 -2\u00020\u0001:\u0001.B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\b\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/rocks/music/helpers/MusicPlaybackTrack;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "in", "<init>", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "o", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "J", "getMId", "()J", "setMId", "(J)V", "mId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMSourceId", "setMSourceId", "mSourceId", "Lcom/rocks/music/playlist/PlaylistUtils$IdType;", "c", "Lcom/rocks/music/playlist/PlaylistUtils$IdType;", "getMSourceType", "()Lcom/rocks/music/playlist/PlaylistUtils$IdType;", "setMSourceType", "(Lcom/rocks/music/playlist/PlaylistUtils$IdType;)V", "mSourceType", "d", "I", "getMSourcePosition", "setMSourcePosition", "(I)V", "mSourcePosition", "e", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicPlaybackTrack implements Parcelable {

    @NotNull
    private static final Parcelable.Creator<MusicPlaybackTrack> CREATOR = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f65476e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f65477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f65478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlaylistUtils.IdType f65479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f65480d;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/helpers/MusicPlaybackTrack$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f65476e = new Companion(null);
        CREATOR = new MusicPlaybackTrack$Companion$CREATOR$1();
    }

    public MusicPlaybackTrack(Parcel r3) {
        Intrinsics.h(r3, "in");
        this.f65477a = r3.readLong();
        this.f65478b = r3.readLong();
        this.f65479c = PlaylistUtils.IdType.f67571b.a(r3.readInt());
        this.f65480d = r3.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof MusicPlaybackTrack) == false) goto L17;
        MusicPlaybackTrack r6 = (MusicPlaybackTrack) r5;
        if (this.f65477a == r6.f65477a) goto L7;
        return false;
    L7:
        if (this.f65478b == r6.f65478b) goto L9;
        return false;
    L9:
        if (this.f65479c == r6.f65479c) goto L11;
        return false;
    L11:
        if (this.f65480d != r6.f65480d) goto L20;
        return true;
    L20:
        return false;
    L17:
        return super.equals(r5);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        Intrinsics.h(r3, "dest");
        r3.writeLong(this.f65477a);
        r3.writeLong(this.f65478b);
        r3.writeInt(this.f65479c.i());
        r3.writeInt(this.f65480d);
    }
}
