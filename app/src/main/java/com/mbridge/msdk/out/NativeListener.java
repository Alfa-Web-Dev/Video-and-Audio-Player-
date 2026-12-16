package com.mbridge.msdk.out;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class NativeListener {

    public interface FilpListener {
        void filpEvent(int r3);
    }

    public interface NativeAdListener {
        void onAdClick(Campaign r3);

        void onAdFramesLoaded(List<Frame> r3);

        void onAdLoadError(String r3);

        void onAdLoaded(List<Campaign> r3, int r4);

        void onLoggingImpression(int r3);
    }

    public interface NativeTrackingListener extends BaseTrackingListener {
        void onDismissLoading(Campaign r3);

        void onDownloadFinish(Campaign r3);

        void onDownloadProgress(int r3);

        void onDownloadStart(Campaign r3);

        boolean onInterceptDefaultLoadingDialog();

        void onShowLoading(Campaign r3);
    }

    public static class Template {
        private int adNum;
        private int id;

        public Template(int r3, int r4) {
            this.id = r3;
            this.adNum = r4;
        }

        public int getAdNum() {
            return this.adNum;
        }

        public int getId() {
            return this.id;
        }

        public void setAdNum(int r3) {
            this.adNum = r3;
        }

        public void setId(int r3) {
            this.id = r3;
        }
    }

    public interface TrackingExListener extends NativeTrackingListener {
        void onLeaveApp();
    }

    public NativeListener() {
    }
}
