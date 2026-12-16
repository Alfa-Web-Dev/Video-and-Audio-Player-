package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.extractor.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1402Zm {
    public final ByteArrayOutputStream A00;
    public final DataOutputStream A01;

    public C1402Zm() {
        this.A00 = new ByteArrayOutputStream(512);
        this.A01 = new DataOutputStream(this.A00);
    }

    public static void A00(DataOutputStream r3, String r4) throws IOException {
        r3.writeBytes(r4);
        r3.writeByte(0);
    }

    public final byte[] A01(EventMessage r4) {
        this.A00.reset();
        A00(this.A01, r4.A03);     // Catch: IOException -> L9
        if (r4.A04 == null) goto L7;
        String r3 = r4.A04;     // Catch: IOException -> L9
    L6:
        A00(this.A01, r3);     // Catch: IOException -> L9
        this.A01.writeLong(r4.A01);     // Catch: IOException -> L9
        this.A01.writeLong(r4.A02);     // Catch: IOException -> L9
        this.A01.write(r4.A05);     // Catch: IOException -> L9
        this.A01.flush();     // Catch: IOException -> L9
        return this.A00.toByteArray();
    L7:
        r3 = "";
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
