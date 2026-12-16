package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface InterfaceC1535bw {
    void AAH();

    boolean AAU();

    boolean AAV();

    boolean ABK();

    void AI5(boolean r3, int r4);

    void ALK(int r3);

    void ALP(EnumC1658dw r3, int r4);

    void ALZ(int r3);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    EnumC1658dw getStartReason();

    EnumC1531bs getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int r3);

    void setBackgroundPlaybackEnabled(boolean r3);

    void setControlsAnchorView(View r3);

    void setFullScreen(boolean r3);

    void setRequestedVolume(float r3);

    void setVideoMPD(String r3);

    void setVideoStateChangeListener(InterfaceC1529bq r3);

    void setup(Uri r3);
}
