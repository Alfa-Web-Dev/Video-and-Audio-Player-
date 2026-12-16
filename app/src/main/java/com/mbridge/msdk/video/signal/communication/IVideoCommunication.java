package com.mbridge.msdk.video.signal.communication;

/* JADX INFO: loaded from: classes5.dex */
public interface IVideoCommunication {
    void appendSubView(Object r3, String r4);

    void appendViewTo(Object r3, String r4);

    void bringViewToFront(Object r3, String r4);

    void broadcast(Object r3, String r4);

    void cai(Object r3, String r4);

    void clearAllCache(Object r3, String r4);

    void click(Object r3, String r4);

    void closeAd(Object r3, String r4);

    void closeVideoOperte(Object r3, String r4);

    void closeWeb(Object r3, String r4);

    void createNativeEC(Object r3, String r4);

    void createPlayerView(Object r3, String r4);

    void createSubPlayTemplateView(Object r3, String r4);

    void createView(Object r3, String r4);

    void createWebview(Object r3, String r4);

    void destroyComponent(Object r3, String r4);

    void getAllCache(Object r3, String r4);

    void getAppSetting(Object r3, String r4);

    void getComponentOptions(Object r3, String r4);

    void getCurrentProgress(Object r3, String r4);

    void getCutout(Object r3, String r4);

    void getEncryptPrice(Object r3, String r4);

    void getFileInfo(Object r3, String r4);

    void getMuteStatus(Object r3, String r4);

    void getRewardSetting(Object r3, String r4);

    void getRewardUnitSetting(Object r3, String r4);

    void getSDKInfo(Object r3, String r4);

    void getUnitSetting(Object r3, String r4);

    void handleNativeObject(Object r3, String r4);

    void handlerH5Exception(Object r3, String r4);

    void hideView(Object r3, String r4);

    void increaseOfferFrequence(Object r3, String r4);

    void init(Object r3, String r4);

    void insertViewAbove(Object r3, String r4);

    void insertViewBelow(Object r3, String r4);

    void isSystemResume(Object r3, String r4);

    void ivRewardAdsWithoutVideo(Object r3, String r4);

    void loadads(Object r3, String r4);

    void loadingResourceStatus(Object r3, String r4);

    void notifyCloseBtn(Object r3, String r4);

    void onlyAppendSubView(Object r3, String r4);

    void onlyAppendViewTo(Object r3, String r4);

    void onlyInsertViewAbove(Object r3, String r4);

    void onlyInsertViewBelow(Object r3, String r4);

    void openURL(Object r3, String r4);

    void playVideoFinishOperate(Object r3, String r4);

    void playerGetMuteState(Object r3, String r4);

    void playerMute(Object r3, String r4);

    void playerPause(Object r3, String r4);

    void playerPlay(Object r3, String r4);

    void playerResume(Object r3, String r4);

    void playerSetRenderType(Object r3, String r4);

    void playerSetSource(Object r3, String r4);

    void playerStop(Object r3, String r4);

    void playerUnmute(Object r3, String r4);

    void playerUpdateFrame(Object r3, String r4);

    void preloadSubPlayTemplateView(Object r3, String r4);

    void progressBarOperate(Object r3, String r4);

    void progressOperate(Object r3, String r4);

    void reactDeveloper(Object r3, String r4);

    void readyStatus(Object r3, String r4);

    void removeCacheItem(Object r3, String r4);

    void removeFromSuperView(Object r3, String r4);

    void reportData(Object r3, String r4);

    void reportUrls(Object r3, String r4);

    void setCacheItem(Object r3, String r4);

    void setScaleFitXY(Object r3, String r4);

    void setSubPlayTemplateInfo(Object r3, String r4);

    void setViewAlpha(Object r3, String r4);

    void setViewBgColor(Object r3, String r4);

    void setViewRect(Object r3, String r4);

    void setViewScale(Object r3, String r4);

    void showAlertView(Object r3, String r4);

    void showVideoClickView(Object r3, String r4);

    void showVideoLocation(Object r3, String r4);

    void showView(Object r3, String r4);

    void soundOperate(Object r3, String r4);

    void statistics(Object r3, String r4);

    void toggleCloseBtn(Object r3, String r4);

    void triggerCloseBtn(Object r3, String r4);

    void videoOperate(Object r3, String r4);

    void webviewFireEvent(Object r3, String r4);

    void webviewGoBack(Object r3, String r4);

    void webviewGoForward(Object r3, String r4);

    void webviewLoad(Object r3, String r4);

    void webviewReload(Object r3, String r4);
}
