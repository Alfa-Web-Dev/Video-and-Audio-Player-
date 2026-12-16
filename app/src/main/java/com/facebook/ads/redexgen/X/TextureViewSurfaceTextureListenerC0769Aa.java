package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import androidx.media3.exoplayer.RendererCapabilities;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.gms.cast.MediaError;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TextureViewSurfaceTextureListenerC0769Aa extends TextureView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener, InterfaceC1535bw {
    public static byte[] A0N;
    public static String[] A0O;
    public static final String A0P = null;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public MediaPlayer A06;
    public Uri A07;
    public Surface A08;
    public View A09;
    public MediaController A0A;
    public EnumC1658dw A0B;
    public EnumC1531bs A0C;
    public EnumC1531bs A0D;
    public InterfaceC1529bq A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final MediaController.MediaPlayerControl A0L;
    public final C0952Hc A0M;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0N, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0N = new byte[]{89, 87, 91, 89, 30, 3, 15, 9, 26, 89, 91, 65, 91, 89, 57, 102, 105, 75, 68, 68, 69, 94, 10, 90, 88, 79, 90, 75, 88, 79, 10, 71, 79, 78, 67, 75, 10, 90, 70, 75, 83, 79, 88, 10, 93, 67, 94, 66, 10, 121, 95, 88, 76, 75, 73, 79, 126, 79, 82, 94, 95, 88, 79, 16, 10, 45, 1, 27, 2, 10, 0, 73, 26, 78, 28, 11, 26, 28, 7, 11, 24, 11, 78, 24, 7, 10, 11, 1, 78, 7, 0, 8, 1, 28, 3, 15, 26, 7, 1, 0, 93, 122, 114, 119, 126, 127, 59, 111, 116, 59, 116, 107, 126, 117, 59, 122, 104, 104, 126, 111, 104, 15, 39, 39, 47, 36, 45, 104, 41, 36, 63, 41, 49, 59, 104, 60, 32, 58, 39, 63, 104, 41, 38, 104, 45, 48, 43, 45, 56, 60, 33, 39, 38, 104, 63, 33, 60, 32, 104, 59, 45, 60, 10, 41, 43, 35, 47, 58, 39, 61, 38, 44, 12, 58, 41, 63, 41, 42, 36, 45, 104, 39, 38, 104, 6, 39, 61, 47, 41, 60, 104, 41, 42, 39, 62, 45, 102, 104, 59, 39, 104, 63, 45, 104, 59, 33, 36, 45, 38, 60, 36, 49, 104, 33, 47, 38, 39, 58, 45, 104, 33, 60, 102, 50, 26, 26, 18, 25, 16, 85, 20, 25, 2, 20, 12, 6, 85, 1, 29, 7, 26, 2, 85, 20, 27, 85, 16, 13, 22, 16, 5, 1, 28, 26, 27, 85, 2, 28, 1, 29, 85, 6, 16, 1, 51, 26, 7, 16, 18, 7, 26, 0, 27, 17, 85, 26, 27, 85, 59, 26, 0, 18, 20, 1, 85, 20, 23, 26, 3, 16, 91, 85, 6, 26, 85, 2, 16, 85, 6, 28, 25, 16, 27, 1, 25, 12, 85, 28, 18, 27, 26, 7, 16, 85, 28, 1, 91, 2, 57, 54, 53, 59, 50, 119, 35, 56, 119, 52, 59, 56, 36, 50, 22, 49, 42, 99, 48, 43, 44, 54, 47, 39, 99, 45, 44, 55, 99, 33, 38, 99, 38, 46, 51, 55, 58, 109, 53, 10, 7, 6, 12, 67, 16, 23, 2, 23, 6, 67, 0, 11, 2, 13, 4, 6, 7, 67, 23, 12, 67, 97, 115, 115, 101, 116, 83, 79, 66, 90, 70, 81, 126, 39, 114, 109, 100, 113, 39, 37, 63, 37, 39};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r13) {
        if (C2205mv.A20(this.A0M) == true) goto L6;
        return;
    L6:
        if (this.A06 == null) goto L13;
        boolean r3 = A07();
        if (A0O[1].charAt(7) != 'q') goto L10;
        A0O[5] = "zsAx7U2aKSd2GPuux6v5Um4uWviEPJCj";
        if (r3 == true) goto L15;
        return;
    L15:
        if (this.A0I == true) goto L17;
        this.A0I = true;
        this.A0M.A0F().AKM();
    L17:
        long r5 = getCurrentPosition();
        long r7 = getCurrentPosition();
        long r9 = System.currentTimeMillis();
        float r11 = getVolume();
        InterfaceC1529bq r4 = this.A0E;
        String[] r6 = A0O;
        if (r6[3].charAt(29) == r6[6].charAt(29)) goto L26;
        String[] r8 = A0O;
        r8[3] = "TCNHct619CRWvR8yRaIVBXh7Z2mH2gE3";
        r8[6] = "2AsTeA1eT9kqgEVlM1kQIATZCRuMfgd6";
        if (r4 == null) goto L30;
    L21:
        InterfaceC1529bq r10 = this.A0E;
        if (A0O[7].length() == 4) goto L25;
        A0O[7] = "XlzlFYmLomexuVhEOMxg7o";
        r10.AF1(r5, r7, r9, r11);
        return;
    L25:
        r10.AF1(r5, r7, r9, r11);
        return;
    L30:
        return;
    L26:
        A0O[1] = "C2QiQOSq51SG1WbfoUh9oMjPHCAt1Ywe";
        if (r4 != null) goto L21;
        return;
    L10:
        throw new RuntimeException();
    }

    static {
        A0O = new String[]{"w6W1Pn4pGSy1veXw7fNic4Q20vJelJ2", "acNB2lhq8cVPZLtYghlcj8euurSBcqdx", "I2BPPFoGG3lXsTKKPy2FKKasdsM", "uMMu8699SI696vicAGdUyhB1Kjcnsg5D", "S7aPtd9QGtmzyQ9VrNW20IwmaDF5p1Ml", "zS648UlhjTBJXulz7NmFsyAIwaw2iCpI", "ZyXsHo9oibpczWLkt42IpHWLTZevRgPI", "euMEykkwaXnS"};
        A04();
        A0P = TextureViewSurfaceTextureListenerC0769Aa.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC0769Aa(C0952Hc r3) {
        super(r3);
        this.A0C = EnumC1531bs.A04;
        this.A0D = EnumC1531bs.A04;
        this.A0J = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0K = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = EnumC1658dw.A04;
        this.A0L = new C1539c0(this);
        this.A0I = false;
        this.A0M = r3;
    }

    public TextureViewSurfaceTextureListenerC0769Aa(C0952Hc r3, AttributeSet r4) {
        super(r3, r4);
        this.A0C = EnumC1531bs.A04;
        this.A0D = EnumC1531bs.A04;
        this.A0J = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0K = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = EnumC1658dw.A04;
        this.A0L = new C1539c0(this);
        this.A0I = false;
        this.A0M = r3;
    }

    public TextureViewSurfaceTextureListenerC0769Aa(C0952Hc r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A0C = EnumC1531bs.A04;
        this.A0D = EnumC1531bs.A04;
        this.A0J = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0K = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = EnumC1658dw.A04;
        this.A0L = new C1539c0(this);
        this.A0I = false;
        this.A0M = r3;
    }

    public static /* synthetic */ MediaPlayer A00(TextureViewSurfaceTextureListenerC0769Aa r3) {
        return r3.A06;
    }

    public static /* synthetic */ MediaController A01(TextureViewSurfaceTextureListenerC0769Aa r3) {
        return r3.A0A;
    }

    public static /* synthetic */ InterfaceC1529bq A02(TextureViewSurfaceTextureListenerC0769Aa r3) {
        return r3.A0E;
    }

    private final void A05(MediaPlayer r15, Uri r16) {
        String r3 = A03(317, 15, 37);
        AssetFileDescriptor r7 = null;
        String uriPath = r16.getPath();     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        if (TextUtils.isEmpty(uriPath) == true) goto L9;
        AssetFileDescriptor r8 = getContext().getAssets().openFd(uriPath.substring(1));     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        long r10 = r8.getStartOffset();     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        long r12 = r8.getLength();     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        r15.setDataSource(r8.getFileDescriptor(), r10, r12);     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
        if (r8 == null) goto L36;
        r8.close();     // Catch: IOException -> L16
    L29:
        return;
    L36:
        return;
    L9:
        throw new IOException(A03(MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA, 24, 49));     // Catch: IOException -> L10 Throwable -> L12 Throwable -> L19
    L16:
        e = move-exception;
        Log.w(A0P, r3, e);
        return;
    L12:
        e = move-exception;
        Log.w(A0P, A03(100, 21, 105), e);     // Catch: Throwable -> L19
        setVideoState(EnumC1531bs.A03);     // Catch: Throwable -> L19
        this.A0M.A0F().A45(2);     // Catch: Throwable -> L19
        if (0 == 0) goto L37;
        r7.close();     // Catch: IOException -> L16
        goto L29
    L37:
        return;
    L19:
        th = move-exception;
        if (0 != 0) goto L32;
    L26:
        throw th;
    L32:
        r7.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        String r4 = A0P;
        if (A0O[4].charAt(14) == '3') goto L28;
        A0O[4] = "5wOPn44R1hc3v6r9jW2gCadKB3w8Au79";
        Log.w(r4, r3, e);
        goto L26
    L28:
        throw new RuntimeException();
    }

    private boolean A06() {
        if (this.A0C != EnumC1531bs.A08) goto L5;
    L8:
        return false;
    L5:
        if (this.A0C == EnumC1531bs.A07) goto L8;
        return true;
    }

    private boolean A07() {
        if (this.A0C != EnumC1531bs.A07) goto L5;
    L10:
        return true;
    L5:
        if (this.A0C == EnumC1531bs.A0A) goto L10;
        if (this.A0C == EnumC1531bs.A05) goto L10;
        if (this.A0C == EnumC1531bs.A06) goto L10;
        return false;
    }

    private boolean A08() {
        if (this.A0C != EnumC1531bs.A08) goto L5;
    L8:
        return false;
    L5:
        if (this.A0C == EnumC1531bs.A07) goto L8;
        return true;
    }

    private boolean A09() {
        if (this.A06 != null) goto L10;
        return false;
    L10:
        this.A06.reset();     // Catch: IllegalStateException -> L7
        return true;
    L7:
        e = move-exception;
        InterfaceC2127le r5 = this.A0M.A08();
        int r4 = AbstractC2128lf.A2H;
        C2129lg r3 = new C2129lg(e);
        r5.ABz(A03(RendererCapabilities.DECODER_SUPPORT_MASK, 6, 81), r4, r3);
        return false;
    }

    private boolean A0A(Surface r8) {
        if (this.A06 != null) goto L10;
        return false;
    L10:
        this.A06.setSurface(r8);     // Catch: IllegalStateException -> L7
        return true;
    L7:
        e = move-exception;
        InterfaceC2127le r5 = this.A0M.A08();
        int r4 = AbstractC2128lf.A2I;
        C2129lg r3 = new C2129lg(e);
        r5.ABz(A03(RendererCapabilities.DECODER_SUPPORT_MASK, 6, 81), r4, r3);
        return false;
    }

    public static /* synthetic */ boolean A0B(TextureViewSurfaceTextureListenerC0769Aa r3) {
        return r3.A0G;
    }

    public final /* synthetic */ void A0C() {
        Activity activity = this.A0M.A0E();
        if (activity != null) goto L5;
    L7:
        AAH();
        return;
    L5:
        if (activity.isInMultiWindowMode() == false) goto L7;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void AAH() {
        if (this.A0F == true) goto L6;
        AI5(false, 3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final boolean AAU() {
        if (this.A06 != null) goto L17;
        return false;
    L17:
        MediaPlayer.TrackInfo[] r4 = this.A06.getTrackInfo();     // Catch: RuntimeException -> L13
        int r3 = r4.length;     // Catch: RuntimeException -> L13
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L12;
        if (r4[r5].getTrackType() == 2) goto L11;
        r5 = r5 + 1;     // Catch: RuntimeException -> L13
        goto L6
    L11:
        return true;
    L12:
        return false;
    L13:
        e = move-exception;
        Log.e(A0P, A03(65, 35, 28), e);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final boolean AAV() {
        return this.A0K;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final boolean ABK() {
        return this.A0J;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void AI5(boolean r3, int r4) {
        this.A0M.A0F().A41(r4);
        this.A0D = EnumC1531bs.A05;
        if (this.A06 != null) goto L5;
        setVideoState(EnumC1531bs.A04);
        return;
    L5:
        if (A06() == true) goto L7;
        return;
    L7:
        this.A0J = r3;
        this.A06.pause();
        if (this.A0C == EnumC1531bs.A06) goto L12;
        setVideoState(EnumC1531bs.A05);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void ALK(int r3) {
        this.A0M.A0F().ADO(r3);
        setVideoState(EnumC1531bs.A09);
        ALZ(5);
        this.A03 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void ALP(EnumC1658dw r6, int r7) {
        this.A0M.A0F().A4F(r7);
        this.A0J = false;
        this.A0D = EnumC1531bs.A0A;
        this.A0B = r6;
        if (this.A0C == EnumC1531bs.A0A) goto L15;
        if (this.A0C == EnumC1531bs.A07) goto L15;
        EnumC1531bs r4 = this.A0C;
        if (A0O[7].length() == 4) goto L33;
        A0O[4] = "NTKGPTGyq7PSuZ6pDxSrkOD3BAS3oRMw";
        if (r4 == EnumC1531bs.A04) goto L15;
        if (this.A0C == EnumC1531bs.A05) goto L15;
        if (this.A0C == EnumC1531bs.A06) goto L15;
    L18:
        if (isAvailable() == false) goto L34;
        SurfaceTexture r5 = getSurfaceTexture();
        if (A0O[1].charAt(7) == 'q') goto L23;
        A0O[4] = "Wn6W9Nu3dNfA4pP49CdphRQGwehyl3Rd";
        onSurfaceTextureAvailable(r5, 0, 0);
        return;
    L23:
        A0O[7] = "pXleF17jKjib";
        onSurfaceTextureAvailable(r5, 0, 0);
        return;
    L34:
        return;
    L33:
        throw new RuntimeException();
    L15:
        if (this.A06 != null) goto L25;
        setup(this.A07);
        goto L18
    L25:
        if (this.A03 <= 0) goto L27;
        this.A06.seekTo(this.A03);
    L27:
        this.A06.start();
        if (this.A0C == EnumC1531bs.A07) goto L30;
    L31:
        setVideoState(EnumC1531bs.A0A);
        goto L18
    L30:
        if (this.A0K == false) goto L18;
        goto L31
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void ALZ(int r4) {
        this.A0M.A0F().A4H(r4);
        this.A0D = EnumC1531bs.A04;
        if (this.A06 == null) goto L12;
        int currentPosition = this.A06.getCurrentPosition();
        if (currentPosition <= 0) goto L7;
        this.A03 = currentPosition;
    L7:
        this.A06.stop();
        if (A0O[4].charAt(14) == '3') goto L15;
        A0O[5] = "KulxFUFqA4xnUTvaQLfyg7cstmOjzycv";
        A09();
        this.A06.release();
        this.A06 = null;
        if (this.A0A == null) goto L12;
        this.A0A.hide();
        this.A0A.setEnabled(false);
        goto L12
    L15:
        throw new RuntimeException();
    L12:
        setVideoState(EnumC1531bs.A04);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void destroy() {
        if (this.A06 == null) goto L6;
        A0A(null);
        this.A06.setOnBufferingUpdateListener(null);
        this.A06.setOnCompletionListener(null);
        this.A06.setOnErrorListener(null);
        this.A06.setOnInfoListener(null);
        this.A06.setOnPreparedListener(null);
        this.A06.setOnVideoSizeChangedListener(null);
        this.A06.setOnSeekCompleteListener(null);
        A09();
        this.A06 = null;
        setVideoState(EnumC1531bs.A04);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getCurrentPosition() {
        if (this.A06 != null) goto L5;
        return 0;
    L5:
        if (A07() == true) goto L7;
        return 0;
    L7:
        return this.A06.getCurrentPosition();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getDuration() {
        if (this.A06 == null) goto L10;
        boolean r3 = A07();
        String[] r4 = A0O;
        String r5 = r4[3];
        String r6 = r4[6];
        if (r5.charAt(29) != r6.charAt(29)) goto L7;
        A0O[1] = "tqb6wmVqQGZxPylUtz2fkCIx7Bf2WilJ";
        if (r3 == true) goto L13;
        return 0;
    L13:
        return this.A06.getDuration();
    L7:
        throw new RuntimeException();
    L10:
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public long getInitialBufferTime() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public EnumC1658dw getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public EnumC1531bs getState() {
        return this.A0C;
    }

    public EnumC1531bs getTargetState() {
        return this.A0D;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getVideoHeight() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public int getVideoWidth() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.View
    public final boolean isHardwareAccelerated() {
        return super.isHardwareAccelerated();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isHardwareAccelerated() == true) goto L6;
        setVideoState(EnumC1531bs.A03);
        this.A0M.A0F().A45(5);
        ALZ(8);
        return;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer r3, int r4) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer r3) {
        if (this.A06 == null) goto L5;
        this.A06.pause();
    L5:
        setVideoState(EnumC1531bs.A06);
        seekTo(0);
        this.A03 = 0;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer r6, int r7, int r8) {
        this.A0M.A0F().ADN(A03(390, 11, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) + r7 + A03(0, 14, 9) + r8 + A03(14, 2, 105));
        if (this.A01 > 0) goto L5;
    L8:
        setVideoState(EnumC1531bs.A03);
        this.A0M.A0F().A45(1);
        ALZ(7);
    L7:
        return true;
    L5:
        if (getState() != EnumC1531bs.A0A) goto L8;
        this.A01--;
        ALZ(6);
        ALP(this.A0B, 10);
        goto L7
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer r6, int r7, int r8) {
        switch(r7) {
            case 3: goto L13;
            case 701: goto L12;
            case 702: goto L6;
            default: goto L3;
        };
    L3:
        return false;
    L12:
        setVideoState(EnumC1531bs.A02);
        return false;
    L13:
        this.A0K = true;
        if (this.A0D != EnumC1531bs.A0A) goto L18;
        EnumC1531bs r3 = EnumC1531bs.A0A;
        if (A0O[4].charAt(14) == '3') goto L19;
        String[] r4 = A0O;
        r4[3] = "iL0L5EQxu2M5tvy2sZDjl5tOkB9wsg4Q";
        r4[6] = "qEr4cYtmjtQdjlZthk5xBRgssZbq5gW6";
        setVideoState(r3);
        goto L18
    L19:
        setVideoState(r3);
    L18:
        return true;
    L6:
        if (A08() == false) goto L20;
        EnumC1531bs r5 = EnumC1531bs.A0A;
        String[] r9 = A0O;
        String r10 = r9[3];
        String r11 = r9[6];
        if (r10.charAt(29) != r11.charAt(29)) goto L10;
        String[] r12 = A0O;
        r12[3] = "BctcOQJYgBcKf8RdBMRoW9O8jkER1gO3";
        r12[6] = "NFF5b4NOHp1wMQpQtAU8ibXMpYWuxgZg";
        setVideoState(r5);
        return false;
    L10:
        throw new RuntimeException();
    L20:
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer r6) {
        setVideoState(EnumC1531bs.A07);
        if (this.A0H == true) goto L5;
    L18:
        setRequestedVolume(this.A00);
        this.A05 = r6.getVideoWidth();
        this.A04 = r6.getVideoHeight();
        if (this.A03 > 0) goto L21;
    L24:
        EnumC1531bs r4 = this.A0D;
        EnumC1531bs r3 = EnumC1531bs.A0A;
        String[] r5 = A0O;
        String r7 = r5[2];
        String r8 = r5[0];
        if (r7.length() == r8.length()) goto L31;
        String[] r9 = A0O;
        r9[3] = "i4HMjCzdRtS7Zf5jyUfqsJgJBFC3Hgk3";
        r9[6] = "nPyigXhxANl12gOwrMulZJ84NGYQcgH1";
        if (r4 != r3) goto L32;
        ALP(this.A0B, 8);
        return;
    L32:
        return;
    L31:
        throw new RuntimeException();
    L21:
        if (this.A03 < ((MediaPlayer) YI.A00(this.A06)).getDuration()) goto L23;
        this.A03 = 0;
    L23:
        this.A06.seekTo(this.A03);
        this.A03 = 0;
        goto L24
    L5:
        if (this.A0G == true) goto L18;
        Activity r10 = this.A0M.A0E();
        if (r10 == null) goto L16;
        this.A0A = new MediaController(r10);
        MediaController r11 = this.A0A;
        if (this.A09 != null) goto L15;
        View r12 = this;
    L11:
        r11.setAnchorView(r12);
        MediaController r13 = this.A0A;
        MediaController.MediaPlayerControl r14 = this.A0L;
        if (A0O[1].charAt(7) != 'q') goto L14;
        String[] r15 = A0O;
        r15[3] = "fPjFRSSzuUrY85KdwEQXHAUI7gq3zgJX";
        r15[6] = "QlnNj2Zi0n3XZkktRetea07zoE6PUgNL";
        r13.setMediaPlayer(r14);
        this.A0A.setEnabled(true);
        goto L18
    L14:
        throw new RuntimeException();
    L15:
        r12 = this.A09;
        goto L11
    L16:
        this.A0A = null;
        goto L18
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer r4) {
        if (this.A0E != null) goto L5;
        return;
    L5:
        this.A0E.AGz(this.A02, this.A03);
        this.A03 = 0;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        if (this.A08 != null) goto L6;
        this.A08 = new Surface(r3);
    L6:
        if (A0A(this.A08) == true) goto L10;
        setVideoState(EnumC1531bs.A03);
        this.A0M.A0F().A45(4);
        destroy();
        return;
    L10:
        if (this.A0C == EnumC1531bs.A05) goto L12;
        return;
    L12:
        if (this.A0J == true) goto L16;
        ALP(this.A0B, 7);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r5) {
        A0A(null);
        if (this.A08 == null) goto L6;
        this.A08.release();
        this.A08 = null;
    L6:
        if (this.A0C == EnumC1531bs.A05) goto L9;
        AI5(false, 5);
    L9:
        if (A0O[1].charAt(7) != 'q') goto L11;
        A0O[5] = "wJEag4Up5dB02EoPbWjrYUJlPYnnpJPt";
        return true;
    L11:
        throw new RuntimeException();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer r3, int r4, int r5) {
        this.A05 = r3.getVideoWidth();
        this.A04 = r3.getVideoHeight();
        if (this.A05 != 0) goto L5;
        return;
    L5:
        if (this.A04 == 0) goto L9;
        requestLayout();
        return;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r5) {
        super.onWindowFocusChanged(r5);
        if (this.A06 != null) goto L6;
        return;
    L6:
        if (this.A0A != null) goto L8;
    L10:
        if (r5 == true) goto L23;
        if (this.A0C != EnumC1531bs.A05) goto L14;
        return;
    L14:
        if (this.A0M.A0H().A01() == true) goto L18;
        if (C2205mv.A25(this.A0M) == true) goto L18;
    L21:
        AAH();
        return;
    L18:
        if (Build.VERSION.SDK_INT < 24) goto L21;
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1541c2(this), 1000);
        return;
    L23:
        if (this.A0C == EnumC1531bs.A05) goto L25;
        return;
    L25:
        if (this.A0J == true) goto L30;
        ALP(this.A0B, 9);
        return;
    L30:
        return;
    L8:
        if (this.A0A.isShowing() == false) goto L10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public final void seekTo(int r3) {
        if (this.A06 != null) goto L5;
    L11:
        this.A03 = r3;
        return;
    L5:
        if (A07() == false) goto L11;
        if (r3 >= getDuration()) goto L12;
        if (r3 <= 0) goto L13;
        this.A02 = getCurrentPosition();
        this.A03 = r3;
        this.A06.seekTo(r3);
        return;
    L13:
        return;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable r5) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        super.setBackgroundDrawable(r5);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L9;
        Log.w(A0P, A03(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 102, 58));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setBackgroundPlaybackEnabled(boolean r3) {
        this.A0F = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setControlsAnchorView(View r3) {
        this.A09 = r3;
        r3.setOnTouchListener(new ViewOnTouchListenerC1536bx(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable r5) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        super.setForeground(r5);
        return;
    L7:
        if (AdInternalSettings.isDebugBuild() == false) goto L9;
        Log.w(A0P, A03(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 94, 7));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setFullScreen(boolean r3) {
        this.A0H = r3;
        if (this.A0H == true) goto L5;
        return;
    L5:
        if (this.A0G == true) goto L9;
        setOnTouchListener(new ViewOnTouchListenerC1538bz(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setRequestedVolume(float r3) {
        this.A00 = r3;
        if (this.A06 != null) goto L5;
        return;
    L5:
        if (this.A0C != EnumC1531bs.A08) goto L7;
        return;
    L7:
        if (this.A0C == EnumC1531bs.A04) goto L12;
        this.A06.setVolume(r3, r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setVideoMPD(String r3) {
    }

    private void setVideoState(EnumC1531bs r5) {
        if (r5 != this.A0C) goto L5;
        return;
    L5:
        if (this.A0M.A05().AB6() == false) goto L7;
        String r3 = A03(356, 23, 17) + r5;
    L7:
        this.A0C = r5;
        if (this.A0E == null) goto L12;
        this.A0E.AHo(r5);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setVideoStateChangeListener(InterfaceC1529bq r3) {
        this.A0E = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1535bw
    public void setup(Uri r8) {
        this.A0M.A0F().A44();
        this.A0K = false;
        this.A07 = r8;
        if (this.A06 == null) goto L5;
        A09();
        A0A(null);
        MediaPlayer r3 = this.A06;
        setVideoState(EnumC1531bs.A04);
    L17:
    L11:
        e = move-exception;
        setVideoState(EnumC1531bs.A03);
        this.A0M.A0F().A45(3);
        r3.release();
        Log.e(A0P, A03(16, 49, 88) + e);
    L13:
        setSurfaceTextureListener(this);
        if (isAvailable() == false) goto L19;
        onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        return;
    L19:
        return;
    L7:
        if (((String) YI.A00(r8.getScheme())).equals(A03(379, 5, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE)) == false) goto L10;
        A05(r3, r8);     // Catch: Exception -> L11
    L9:
        r3.setLooping(false);     // Catch: Exception -> L11
        r3.setOnBufferingUpdateListener(this);     // Catch: Exception -> L11
        r3.setOnCompletionListener(this);     // Catch: Exception -> L11
        r3.setOnErrorListener(this);     // Catch: Exception -> L11
        r3.setOnInfoListener(this);     // Catch: Exception -> L11
        r3.setOnPreparedListener(this);     // Catch: Exception -> L11
        r3.setOnVideoSizeChangedListener(this);     // Catch: Exception -> L11
        r3.setOnSeekCompleteListener(this);     // Catch: Exception -> L11
        r3.prepareAsync();     // Catch: Exception -> L11
        this.A06 = r3;     // Catch: Exception -> L11
        setVideoState(EnumC1531bs.A08);     // Catch: Exception -> L11
        goto L13
    L10:
        r3.setDataSource(r8.toString());     // Catch: Exception -> L11
        goto L9
    L5:
        r3 = new MediaPlayer();
        goto L17
    }
}
