package com.rocks.themelibrary;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.cast.MediaTrack;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/rocks/themelibrary/YtVideoResponse;", "Ljava/io/Serializable;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lcom/rocks/themelibrary/YtVideoResponse$YtVideoModel;", "data", "Ljava/util/List;", "d", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "YtVideoModel", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YtVideoResponse implements Serializable {

    @SerializedName("data")
    @Expose
    @Nullable
    private List<YtVideoModel> data;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/rocks/themelibrary/YtVideoResponse$YtVideoModel;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setTitle", "(Ljava/lang/String;)V", MediaTrack.ROLE_SUBTITLE, "a", "setSubtitle", CampaignEx.JSON_KEY_VIDEO_URL, "c", "setVideo_url", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class YtVideoModel {

        @SerializedName(MediaTrack.ROLE_SUBTITLE)
        @Expose
        @Nullable
        private String subtitle;

        @SerializedName("title")
        @Expose
        @Nullable
        private String title;

        @SerializedName(CampaignEx.JSON_KEY_VIDEO_URL)
        @Expose
        @Nullable
        private String video_url;

        public final String a() {
            return this.subtitle;
        }

        public final String b() {
            return this.title;
        }

        public final String c() {
            return this.video_url;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof YtVideoModel) == true) goto L8;
            return false;
        L8:
            YtVideoModel r6 = (YtVideoModel) r5;
            if (Intrinsics.c(this.title, r6.title) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.subtitle, r6.subtitle) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.video_url, r6.video_url) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            String r3 = this.title;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = r5 * 31;
            String r7 = this.subtitle;
            if (r7 != null) goto L9;
            int r8 = 0;
        L10:
            int r9 = (r6 + r8) * 31;
            String r10 = this.video_url;
            if (r10 == null) goto L15;
            r4 = r10.hashCode();
        L15:
            return r9 + r4;
        L9:
            r8 = r7.hashCode();
            goto L10
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        public String toString() {
            return "YtVideoModel(title=" + this.title + ", subtitle=" + this.subtitle + ", video_url=" + this.video_url + ")";
        }
    }

    public final List d() {
        return this.data;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof YtVideoResponse) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.data, ((YtVideoResponse) r4).data) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        List<YtVideoModel> r3 = this.data;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public String toString() {
        return "YtVideoResponse(data=" + this.data + ")";
    }
}
