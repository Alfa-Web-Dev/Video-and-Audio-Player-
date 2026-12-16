package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1217Rz implements InterfaceC1231Sn {
    public ByteBuffer[] A00;
    public ByteBuffer[] A01;
    public final MediaCodec A02;

    @MetaExoPlayerCustomization
    public C1217Rz(MediaCodec r3) {
        this.A02 = r3;
    }

    public final /* synthetic */ void A00(InterfaceC1230Sm r7, MediaCodec r8, long r9, long r11) {
        r7.AF2(this, r9, r11);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    @MetaExoPlayerCustomization
    public final void A5h(MediaFormat r3, Surface r4, MediaCrypto r5, int r6, Object r7) {
        this.A02.configure(r3, r4, r5, r6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final int A6R() {
        return this.A02.dequeueInputBuffer(0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final int A6T(MediaCodec.BufferInfo r5) {
    L2:
        int r3 = this.A02.dequeueOutputBuffer(r5, 0);
        if (r3 != (-3)) goto L7;
        if (N1.A02 >= 21) goto L7;
        this.A01 = this.A02.getOutputBuffers();
    L7:
        if (r3 == (-3)) goto L2;
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final ByteBuffer A8v(int r3) {
        if (N1.A02 < 21) goto L7;
        return this.A02.getInputBuffer(r3);
    L7:
        return ((ByteBuffer[]) N1.A0f(this.A00))[r3];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final ByteBuffer A9H(int r3) {
        if (N1.A02 < 21) goto L7;
        return this.A02.getOutputBuffer(r3);
    L7:
        return ((ByteBuffer[]) N1.A0f(this.A01))[r3];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final MediaFormat A9I() {
        return this.A02.getOutputFormat();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    @MetaExoPlayerCustomization
    public final Pair<Long, Integer> A9M() {
        return new Pair(0L, 0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    @MetaExoPlayerCustomization
    public final int A9x() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AIW(int r8, int r9, int r10, long r11, int r13) {
        this.A02.queueInputBuffer(r8, r9, r10, r11, r13);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AIY(int r8, int r9, C1114No r10, long r11, int r13) {
        this.A02.queueSecureInputBuffer(r8, r9, r10.A00(), r11, r13);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AIq() {
        this.A00 = null;
        this.A01 = null;
        this.A02.release();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AIw(int r3, long r4) {
        this.A02.releaseOutputBuffer(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AIx(int r3, boolean r4) {
        this.A02.releaseOutputBuffer(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AKt(final InterfaceC1230Sm r3, Handler r4) {
        this.A02.setOnFrameRenderedListener(new TO(this, r3), r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void AKu(Surface r3) {
        this.A02.setOutputSurface(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void ALB(int r3) {
        this.A02.setVideoScalingMode(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    public final void flush() {
        this.A02.flush();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    @MetaExoPlayerCustomization
    public final void reset() {
        this.A02.reset();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    @MetaExoPlayerCustomization
    public final void start() {
        this.A02.start();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1231Sn
    @MetaExoPlayerCustomization
    public final void stop() {
        this.A02.stop();
    }
}
