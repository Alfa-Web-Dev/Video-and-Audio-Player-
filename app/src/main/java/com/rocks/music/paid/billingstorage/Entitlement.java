package com.rocks.music.paid.billingstorage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/rocks/music/paid/billingstorage/Entitlement;", "", "<init>", "()V", "", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "id", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Entitlement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f67353a;

    public Entitlement() {
        this.f67353a = 1;
    }

    public final int a() {
        return this.f67353a;
    }

    public final void b(int r3) {
        this.f67353a = r3;
    }
}
