package com.google.firebase.database.connection;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URI;

/* JADX INFO: loaded from: classes4.dex */
public class HostInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43012c;

    public HostInfo(String r3, String r4, boolean r5) {
        this.f43010a = r3;
        this.f43011b = r4;
        this.f43012c = r5;
    }

    public static URI a(String r3, boolean r4, String r5, String r6) {
        if (r4 == false) goto L4;
        String r7 = "wss";
    L5:
        String r8 = r7 + "://" + r3 + "/.ws?ns=" + r5 + "&v=" + CampaignEx.CLICKMODE_ON;
        if (r6 == null) goto L9;
        r8 = r8 + "&ls=" + r6;
    L9:
        return URI.create(r8);
    L4:
        r7 = "ws";
        goto L5
    }

    public String b() {
        return this.f43010a;
    }

    public String c() {
        return this.f43011b;
    }

    public boolean d() {
        return this.f43012c;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("http");
        if (this.f43012c == false) goto L5;
        String r4 = CmcdData.STREAMING_FORMAT_SS;
    L6:
        r3.append(r4);
        r3.append("://");
        r3.append(this.f43010a);
        return r3.toString();
    L5:
        r4 = "";
        goto L6
    }
}
