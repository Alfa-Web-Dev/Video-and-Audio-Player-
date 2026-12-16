package com.rocks.themelibrary.adfree;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0004\"\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Lcom/rocks/themelibrary/adfree/RewardedAdData;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "enable_rewarded", "Z", "a", "()Z", "setEnable_rewarded", "(Z)V", "", "free_time", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "setFree_time", "(J)V", "no_of_ads", "d", "setNo_of_ads", "free_time_text", "Ljava/lang/String;", "c", "setFree_time_text", "(Ljava/lang/String;)V", "watch_rewarded_text", "e", "setWatch_rewarded_text", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardedAdData {

    @SerializedName("enable_rewarded")
    @Expose
    private boolean enable_rewarded;

    @SerializedName("free_time")
    @Expose
    private long free_time;

    @SerializedName("free_time_text")
    @Expose
    @Nullable
    private String free_time_text;

    @SerializedName("no_of_ads")
    @Expose
    private long no_of_ads;

    @SerializedName("watch_rewarded_text")
    @Expose
    @Nullable
    private String watch_rewarded_text;

    public final boolean a() {
        return this.enable_rewarded;
    }

    public final long b() {
        return this.free_time;
    }

    public final String c() {
        return this.free_time_text;
    }

    public final long d() {
        return this.no_of_ads;
    }

    public final String e() {
        return this.watch_rewarded_text;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof RewardedAdData) == true) goto L8;
        return false;
    L8:
        RewardedAdData r9 = (RewardedAdData) r8;
        if (this.enable_rewarded == r9.enable_rewarded) goto L12;
        return false;
    L12:
        if (this.free_time == r9.free_time) goto L15;
        return false;
    L15:
        if (this.no_of_ads == r9.no_of_ads) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.free_time_text, r9.free_time_text) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.watch_rewarded_text, r9.watch_rewarded_text) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        int r3 = ((((Boolean.hashCode(this.enable_rewarded) * 31) + Long.hashCode(this.free_time)) * 31) + Long.hashCode(this.no_of_ads)) * 31;
        String r4 = this.free_time_text;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.watch_rewarded_text;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "RewardedAdData(enable_rewarded=" + this.enable_rewarded + ", free_time=" + this.free_time + ", no_of_ads=" + this.no_of_ads + ", free_time_text=" + this.free_time_text + ", watch_rewarded_text=" + this.watch_rewarded_text + ")";
    }
}
