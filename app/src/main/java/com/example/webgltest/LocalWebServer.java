package com.example.webgltest;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/example/webgltest/LocalWebServer;", "Lfi/iki/elonen/NanoHTTPD;", "", "path", "<init>", "(Ljava/lang/String;)V", "uri", "Ljava/io/InputStream;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/InputStream;", "Lfi/iki/elonen/NanoHTTPD$IHTTPSession;", "session", "Lfi/iki/elonen/NanoHTTPD$Response;", CampaignEx.JSON_KEY_AD_Q, "(Lfi/iki/elonen/NanoHTTPD$IHTTPSession;)Lfi/iki/elonen/NanoHTTPD$Response;", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalWebServer extends NanoHTTPD {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f31536l;

    public LocalWebServer(String r3) {
        Intrinsics.h(r3, "path");
        super(8080);
        this.f31536l = r3;
    }

    private final InputStream A(String r3, String r4) {
        File r5 = new File(r3 + r4);
        if (r5.exists() == true) goto L5;
        return null;
    L5:
        return new FileInputStream(r5);
    }

    @Override // fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response q(NanoHTTPD.IHTTPSession r5) {
        Intrinsics.h(r5, "session");
        String r6 = r5.getUri();
        Intrinsics.e(r6);
        if (StringsKt.K(r6, ".html", false, 2, null) == false) goto L6;
        String r3 = "text/html";
    L12:
        InputStream r7 = A(this.f31536l, r6);
        if (r7 == null) goto L16;
        NanoHTTPD.Response r8 = NanoHTTPD.n(NanoHTTPD.Response.Status.f81761d, r3, r7, -1);
        Intrinsics.e(r8);
        return r8;
    L16:
        NanoHTTPD.Response r9 = NanoHTTPD.o(NanoHTTPD.Response.Status.f81775r, r3, "File not found");
        Intrinsics.e(r9);
        return r9;
    L6:
        if (StringsKt.K(r6, ".js", false, 2, null) == false) goto L9;
        r3 = "application/javascript";
        goto L12
    L9:
        if (StringsKt.K(r6, ".css", false, 2, null) == false) goto L11;
        r3 = "text/css";
        goto L12
    L11:
        r3 = "text/plain";
        goto L12
    }
}
