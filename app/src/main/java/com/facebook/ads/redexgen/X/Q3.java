package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface Q3 extends KR {
    void A4X(int r3) throws IOException;

    boolean A4Y(int r3, boolean r4) throws IOException;

    long A90();

    long A9L();

    long A9Q();

    @MetaExoPlayerCustomization
    Uri AA2();

    int AI6(byte[] r3, int r4, int r5) throws IOException;

    void AI7(byte[] r3, int r4, int r5) throws IOException;

    boolean AI8(byte[] r3, int r4, int r5, boolean r6) throws IOException;

    boolean AIf(byte[] r3, int r4, int r5, boolean r6) throws IOException;

    void AK4();

    int ALJ(int r3) throws IOException;

    void ALM(int r3) throws IOException;

    @Override // com.facebook.ads.redexgen.X.KR
    int read(byte[] r3, int r4, int r5) throws IOException;

    void readFully(byte[] r3, int r4, int r5) throws IOException;
}
