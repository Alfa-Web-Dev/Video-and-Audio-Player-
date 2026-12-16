package com.rocks.activity;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/rocks/activity/CommonMyMediaHeader;", "Ljava/io/Serializable;", "<init>", "()V", "", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "playListName", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "d", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)V", "count", "c", CmcdData.STREAMING_FORMAT_HLS, CampaignEx.JSON_KEY_AD_K, "thumbnailPath", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonMyMediaHeader implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f60215c;

    public CommonMyMediaHeader() {
    }

    public final int d() {
        return this.f60214b;
    }

    public final String g() {
        return this.f60213a;
    }

    public final String h() {
        return this.f60215c;
    }

    public final void i(int r3) {
        this.f60214b = r3;
    }

    public final void j(String r3) {
        this.f60213a = r3;
    }

    public final void k(String r3) {
        this.f60215c = r3;
    }
}
