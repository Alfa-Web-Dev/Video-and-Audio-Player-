package com.mbridge.msdk.video.signal;

/* JADX INFO: loaded from: classes5.dex */
public interface j {
    void alertWebViewShowed();

    void closeVideoOperate(int r3, int r4);

    void dismissAllAlert();

    int getBorderViewHeight();

    int getBorderViewLeft();

    int getBorderViewRadius();

    int getBorderViewTop();

    int getBorderViewWidth();

    String getCurrentProgress();

    void hideAlertView(int r3);

    boolean isH5Canvas();

    void notifyCloseBtn(int r3);

    void progressBarOperate(int r3);

    void progressOperate(int r3, int r4);

    void setCover(boolean r3);

    void setMiniEndCardState(boolean r3);

    void setScaleFitXY(int r3);

    void setVisible(int r3);

    void showAlertView();

    void showIVRewardAlertView(String r3);

    void showVideoLocation(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11);

    void soundOperate(int r3, int r4);

    void soundOperate(int r3, int r4, String r5);

    void videoOperate(int r3);
}
