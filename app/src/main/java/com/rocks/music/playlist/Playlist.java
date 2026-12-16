package com.rocks.music.playlist;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 '2\u00020\u0001:\u0001(B-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0014\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010 ¨\u0006)"}, d2 = {"Lcom/rocks/music/playlist/Playlist;", "Landroid/os/Parcelable;", "", "id", "", "name", "", "_songCount", "data", "<init>", "(JLjava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "", "o", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "describeContents", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "d", "I", "songCount", "e", "firstThumnailPath", "f", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Playlist implements Parcelable {

    @NotNull
    private static final Parcelable.Creator<Playlist> CREATOR = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f67521f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f67522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f67523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f67524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f67526e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/music/playlist/Playlist$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f67521f = new Companion(null);
        CREATOR = new Playlist$Companion$CREATOR$1();
    }

    public Playlist(long r3, String r4, int r5, String r6) {
        this.f67522a = r3;
        this.f67523b = r4;
        this.f67525d = r5;
        this.f67524c = r6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L19:
        return false;
    L8:
        if (Intrinsics.c(Playlist.class, r7.getClass()) == false) goto L19;
        Playlist r8 = (Playlist) r7;
        if (this.f67522a == r8.f67522a) goto L13;
        return false;
    L13:
        String r3 = this.f67523b;
        String r9 = r8.f67523b;
        if (r3 != null) goto L16;
        if (r9 != null) goto L19;
        return true;
    L16:
        return Intrinsics.c(r3, r9);
    }

    public int hashCode() {
        long r3 = 31 * this.f67522a;
        String r4 = this.f67523b;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return (int) (r3 + ((long) r5));
    L5:
        r5 = 0;
        goto L7
    }

    public String toString() {
        return "Playlist{id=" + this.f67522a + ", name='" + this.f67523b + "', data='" + this.f67524c + "', songCount=" + this.f67525d + ", firstThumnailPath='" + this.f67526e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        Intrinsics.h(r3, "dest");
        r3.writeLong(this.f67522a);
        r3.writeString(this.f67523b);
        r3.writeInt(this.f67525d);
        r3.writeString(this.f67524c);
        r3.writeString(this.f67526e);
    }

    protected Playlist(Parcel r3) {
        Intrinsics.h(r3, "in");
        this.f67522a = r3.readInt();
        this.f67523b = r3.readString();
        this.f67525d = r3.readInt();
        this.f67524c = r3.readString();
        this.f67526e = r3.readString();
    }
}
