package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface InterfaceC1444aT {
    boolean AEu(C1450aZ r3);

    HttpURLConnection AHz(String r3, Proxy r4) throws IOException;

    InputStream AI0(HttpURLConnection r3) throws IOException;

    OutputStream AI1(HttpURLConnection r3) throws IOException;

    void AIK(HttpURLConnection r3, EnumC1455ae r4, String r5) throws IOException;

    byte[] AIh(InputStream r3) throws IOException;

    void AMT(OutputStream r3, byte[] r4) throws IOException;
}
