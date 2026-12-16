package com.unity3d.services.banners;

import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.banners.bridge.BannerBridge;
import com.unity3d.services.core.configuration.IInitializationListener;
import com.unity3d.services.core.configuration.InitializationNotificationCenter;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.misc.ViewUtilities;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class BannerView extends RelativeLayout {
    private IInitializationListener initializationListener;
    private IListener listener;
    private String placementId;
    private UnityBannerSize size;
    private String viewId;

    public interface IListener {
        void onBannerClick(BannerView r3);

        void onBannerFailedToLoad(BannerView r3, BannerErrorInfo r4);

        void onBannerLeftApplication(BannerView r3);

        void onBannerLoaded(BannerView r3);

        void onBannerShown(BannerView r3);
    }

    public static abstract class Listener implements IListener {
        public Listener() {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public void onBannerClick(BannerView r3) {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public void onBannerFailedToLoad(BannerView r3, BannerErrorInfo r4) {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public void onBannerLeftApplication(BannerView r3) {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public void onBannerLoaded(BannerView r3) {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public void onBannerShown(BannerView r3) {
        }
    }

    @Deprecated
    public BannerView(Context r3, String r4, UnityBannerSize r5) {
        super(r3);
        this.viewId = UUID.randomUUID().toString();
        this.placementId = r4;
        this.size = r5;
        setupLayoutParams();
        setBackgroundColor(0);
        BannerViewCache.getInstance().addBannerView(this);
    }

    static /* synthetic */ void access$000(BannerView r3) {
        r3.unregisterInitializeListener();
    }

    static /* synthetic */ void access$100(BannerView r3) {
        r3.bridgeLoad();
    }

    private void bridgeLoad() {
        BannerBridge.INSTANCE.load(this.placementId, this.viewId, this.size, new UnityAdsLoadOptions());
    }

    private void registerInitializeListener() {
        unregisterInitializeListener();
        this.initializationListener = new AnonymousClass2(this, this);
        InitializationNotificationCenter.getInstance().addListener(this.initializationListener);
    }

    private void setupLayoutParams() {
        setLayoutParams(new RelativeLayout.LayoutParams(Math.round(ViewUtilities.pxFromDp(getContext(), this.size.getWidth())), Math.round(ViewUtilities.pxFromDp(getContext(), this.size.getHeight()))));
        setGravity(17);
        requestLayout();
    }

    private void unregisterInitializeListener() {
        if (this.initializationListener == null) goto L5;
        InitializationNotificationCenter.getInstance().removeListener(this.initializationListener);
    L5:
        this.initializationListener = null;
    }

    public void destroy() {
        UnityAdsSDK r3 = new UnityAdsSDK();
        r3.sendBannerDestroyed();
        BannerViewCache.getInstance().removeBannerView(this.viewId);
        unregisterInitializeListener();
        r3.finishOMIDSession(this.viewId);
        BannerBridge.destroy(this.placementId);
        Utilities.runOnUiThread(new AnonymousClass1(this, this));
        DeviceLog.info("Banner [" + this.placementId + "] was destroyed");
        this.viewId = null;
        this.listener = null;
    }

    public IListener getListener() {
        return this.listener;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public UnityBannerSize getSize() {
        return this.size;
    }

    String getViewId() {
        return this.viewId;
    }

    public void load() {
        bridgeLoad();
    }

    public void setListener(IListener r3) {
        this.listener = r3;
    }

    private void bridgeLoad(UnityAdsLoadOptions r5) {
        if (r5 == null) goto L6;
        String r3 = r5.getObjectId();
        if (r3 == null) goto L6;
        BannerViewCache r4 = BannerViewCache.getInstance();
        r4.removeBannerView(this.viewId);
        this.viewId = r3;
        r4.addBannerView(this);
    L6:
        BannerBridge.INSTANCE.load(this.placementId, this.viewId, this.size, r5);
    }

    public void load(UnityAdsLoadOptions r3) {
        bridgeLoad(r3);
    }
}
