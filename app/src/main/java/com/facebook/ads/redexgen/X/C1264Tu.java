package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.StreamKey;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1264Tu {
    public String A00;
    public String A01;
    public List<StreamKey> A02;
    public byte[] A03;
    public byte[] A04;
    public final Uri A05;
    public final String A06;

    public C1264Tu(String r3, Uri r4) {
        this.A06 = r3;
        this.A05 = r4;
    }

    public final C1264Tu A00(String r3) {
        this.A00 = r3;
        return this;
    }

    public final C1264Tu A01(String r3) {
        this.A01 = r3;
        return this;
    }

    public final C1264Tu A02(List<StreamKey> streamKeys) {
        this.A02 = streamKeys;
        return this;
    }

    public final C1264Tu A03(byte[] r3) {
        this.A03 = r3;
        return this;
    }

    public final C1264Tu A04(byte[] r3) {
        this.A04 = r3;
        return this;
    }

    public final DownloadRequest A05() {
        String r3 = this.A06;
        Uri r4 = this.A05;
        String r5 = this.A01;
        if (this.A02 == null) goto L7;
        List r6 = this.A02;
    L6:
        return new DownloadRequest(r3, r4, r5, r6, this.A04, this.A00, this.A03, null);
    L7:
        r6 = AbstractC07539k.A03();
        goto L6
    }
}
