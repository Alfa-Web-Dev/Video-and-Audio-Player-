package com.rocks.themelibrary;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R2\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0014j\b\u0012\u0004\u0012\u00020\u0002`\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b\u001e\u0010\u0010R\"\u0010\u001f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004\"\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/rocks/themelibrary/GenresDetailsDataClass;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "itemName", "Ljava/lang/String;", "d", "setItemName", "(Ljava/lang/String;)V", "itemId", "c", "setItemId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "itemPlaylistName", "Ljava/util/ArrayList;", "e", "()Ljava/util/ArrayList;", "setItemPlaylistName", "(Ljava/util/ArrayList;)V", "itemBackColor", "a", "setItemBackColor", "itemColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setItemColor", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenresDetailsDataClass {

    @SerializedName("item_background_color")
    @Expose
    @NotNull
    private String itemBackColor;

    @SerializedName("item_color")
    @Expose
    @NotNull
    private String itemColor;

    @SerializedName("item_id")
    @Expose
    @NotNull
    private String itemId;

    @SerializedName("item_name")
    @Expose
    @NotNull
    private String itemName;

    @SerializedName("item_playlist_id")
    @Expose
    @NotNull
    private ArrayList<String> itemPlaylistName;

    public final String a() {
        return this.itemBackColor;
    }

    public final String b() {
        return this.itemColor;
    }

    public final String c() {
        return this.itemId;
    }

    public final String d() {
        return this.itemName;
    }

    public final ArrayList e() {
        return this.itemPlaylistName;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GenresDetailsDataClass) == true) goto L8;
        return false;
    L8:
        GenresDetailsDataClass r6 = (GenresDetailsDataClass) r5;
        if (Intrinsics.c(this.itemName, r6.itemName) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.itemId, r6.itemId) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.itemPlaylistName, r6.itemPlaylistName) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.itemBackColor, r6.itemBackColor) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.itemColor, r6.itemColor) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.itemName.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.itemPlaylistName.hashCode()) * 31) + this.itemBackColor.hashCode()) * 31) + this.itemColor.hashCode();
    }

    public String toString() {
        return "GenresDetailsDataClass(itemName=" + this.itemName + ", itemId=" + this.itemId + ", itemPlaylistName=" + this.itemPlaylistName + ", itemBackColor=" + this.itemBackColor + ", itemColor=" + this.itemColor + ")";
    }
}
