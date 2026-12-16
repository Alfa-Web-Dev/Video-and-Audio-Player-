package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface InterfaceC1231Sn {
    @MetaExoPlayerCustomization
    void A5h(MediaFormat r3, Surface r4, MediaCrypto r5, int r6, Object r7);

    int A6R();

    int A6T(MediaCodec.BufferInfo r3);

    ByteBuffer A8v(int r3);

    ByteBuffer A9H(int r3);

    MediaFormat A9I();

    @MetaExoPlayerCustomization
    Pair<Long, Integer> A9M();

    @MetaExoPlayerCustomization
    int A9x();

    void AIW(int r3, int r4, int r5, long r6, int r7);

    void AIY(int r3, int r4, C1114No r5, long r6, int r7);

    void AIq();

    void AIw(int r3, long r4);

    void AIx(int r3, boolean r4);

    void AKt(InterfaceC1230Sm r3, Handler r4);

    void AKu(Surface r3);

    void ALB(int r3);

    void flush();

    @MetaExoPlayerCustomization
    @Deprecated
    void reset();

    @MetaExoPlayerCustomization
    void start();

    @MetaExoPlayerCustomization
    @Deprecated
    void stop();
}
