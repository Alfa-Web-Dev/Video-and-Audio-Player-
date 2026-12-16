package com.rocks.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/rocks/model/Country;", "", "", "name", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "flagResource", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "I", "()I", "d", "colorCode", "e", "textColorCode", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Country {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f61114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61116e;

    public Country(String r3, String r4, int r5) {
        this.f61112a = r3;
        this.f61113b = r4;
        this.f61114c = r5;
    }

    public final int a() {
        return this.f61114c;
    }
}
