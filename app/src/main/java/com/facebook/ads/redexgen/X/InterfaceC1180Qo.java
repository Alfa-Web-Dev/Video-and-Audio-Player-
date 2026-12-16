package com.facebook.ads.redexgen.X;

import android.media.AudioDeviceInfo;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface InterfaceC1180Qo {
    void A5i(C1278Uk r3, int r4, int[] r5) throws C1173Qh;

    void A6Y();

    void A6v();

    void A72();

    long A8G(boolean r3);

    UQ A9P();

    boolean AAI(ByteBuffer r3, long r4, int r5) throws C1174Qi, C1179Qn;

    void AAL();

    boolean AAS();

    boolean AB7();

    void AIE();

    void AIG() throws C1179Qn;

    void AKZ(C1290Ux r3);

    void AKa(int r3);

    void AKb(C1015Jq r3);

    @MetaExoPlayerCustomization
    void AKj(boolean r3);

    void AKo(InterfaceC1176Qk r3);

    void AKw(UQ r3);

    void AKz(QD r3);

    void AL1(AudioDeviceInfo r3);

    void AL7(boolean r3);

    boolean ALh(C1278Uk r3);

    @MetaExoPlayerCustomization
    boolean ALj(int r3, int r4);

    void flush();

    void pause();

    void setVolume(float r3);
}
