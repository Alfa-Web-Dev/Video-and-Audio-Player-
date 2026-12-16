package com.rocks.music;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001aR2\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u001aR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u001aR6\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b#\u0010\"¨\u0006*"}, d2 = {"Lcom/rocks/music/GenresPlaylistDetailsDataClass;", "", "", "itemName", "itemId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "itemPlaylistName", "itemBackColor", "itemColor", "Lcom/rocks/music/ytube/homepage/topplaylist/PlaylistModel;", "playlistDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setItemName", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getItemId", "setItemId", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setItemPlaylistName", "(Ljava/util/ArrayList;)V", "d", "getItemBackColor", "setItemBackColor", "e", "getItemColor", "setItemColor", "f", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenresPlaylistDetailsDataClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f61562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f61563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f61564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f61565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f61566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f61567f;

    public GenresPlaylistDetailsDataClass(String r3, String r4, ArrayList r5, String r6, String r7, ArrayList r8) {
        Intrinsics.h(r3, "itemName");
        Intrinsics.h(r4, "itemId");
        Intrinsics.h(r5, "itemPlaylistName");
        Intrinsics.h(r6, "itemBackColor");
        Intrinsics.h(r7, "itemColor");
        this.f61562a = r3;
        this.f61563b = r4;
        this.f61564c = r5;
        this.f61565d = r6;
        this.f61566e = r7;
        this.f61567f = r8;
    }

    public final String a() {
        return this.f61562a;
    }

    public final ArrayList b() {
        return this.f61564c;
    }

    public final ArrayList c() {
        return this.f61567f;
    }

    public final void d(ArrayList r3) {
        this.f61567f = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GenresPlaylistDetailsDataClass) == true) goto L8;
        return false;
    L8:
        GenresPlaylistDetailsDataClass r6 = (GenresPlaylistDetailsDataClass) r5;
        if (Intrinsics.c(this.f61562a, r6.f61562a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f61563b, r6.f61563b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f61564c, r6.f61564c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f61565d, r6.f61565d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f61566e, r6.f61566e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f61567f, r6.f61567f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public int hashCode() {
        int r3 = ((((((((this.f61562a.hashCode() * 31) + this.f61563b.hashCode()) * 31) + this.f61564c.hashCode()) * 31) + this.f61565d.hashCode()) * 31) + this.f61566e.hashCode()) * 31;
        ArrayList r4 = this.f61567f;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "GenresPlaylistDetailsDataClass(itemName=" + this.f61562a + ", itemId=" + this.f61563b + ", itemPlaylistName=" + this.f61564c + ", itemBackColor=" + this.f61565d + ", itemColor=" + this.f61566e + ", playlistDetail=" + this.f61567f + ")";
    }
}
