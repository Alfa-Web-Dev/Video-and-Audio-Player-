package com.unity3d.services.banners;

import com.unity3d.services.core.misc.Utilities;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class BannerViewCache {
    private static BannerViewCache instance;
    private HashMap<String, WeakReference<BannerView>> _bannerViews;
    private final HashMap<String, Boolean> _deletedViewsFifo;

    public BannerViewCache() {
        this._bannerViews = new HashMap();
        this._deletedViewsFifo = new AnonymousClass1(this);
    }

    public static BannerViewCache getInstance() {
        if (instance != null) goto L6;
        instance = new BannerViewCache();
    L6:
        return instance;
    }

    public synchronized String addBannerView(BannerView r4) {
        monitor-enter(this);
        WeakReference<BannerView> r3 = new WeakReference(r4);     // Catch: Throwable -> L6
        this._bannerViews.put(r4.getViewId(), r3);     // Catch: Throwable -> L6
        String r5 = r4.getViewId();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized BannerView getBannerView(String r3) {
        monitor-enter(this);
        WeakReference<BannerView> r4 = this._bannerViews.get(r3);     // Catch: Throwable -> L10
        if (r4 != null) goto L6;
    L12:
        monitor-exit(this);
        return null;
    L6:
        if (r4.get() == null) goto L12;
        BannerView r5 = r4.get();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isBannerViewDeleted(String r3) {
        monitor-enter(this);
        Boolean r4 = this._deletedViewsFifo.get(r3);     // Catch: Throwable -> L8
        if (r4 == null) goto L10;
        boolean r5 = r4.booleanValue();     // Catch: Throwable -> L8
        monitor-exit(this);
        return r5;
    L10:
        monitor-exit(this);
        return false;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void removeBannerView(String r3) {
        monitor-enter(this);
        this._deletedViewsFifo.put(r3, Boolean.TRUE);     // Catch: Throwable -> L6
        this._bannerViews.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerBannerClickEvent(String r3) {
        monitor-enter(this);
        final BannerView r4 = getBannerView(r3);     // Catch: Throwable -> L9
        if (r4 != null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (r4.getListener() == null) goto L11;
        final BannerView.IListener r5 = r4.getListener();     // Catch: Throwable -> L9
        Utilities.runOnUiThread(new AnonymousClass4(this, r5, r4));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerBannerLeftApplicationEvent(String r3) {
        monitor-enter(this);
        final BannerView r4 = getBannerView(r3);     // Catch: Throwable -> L9
        if (r4 != null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (r4.getListener() == null) goto L11;
        final BannerView.IListener r5 = r4.getListener();     // Catch: Throwable -> L9
        Utilities.runOnUiThread(new AnonymousClass5(this, r5, r4));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerBannerLoadEvent(String r3) {
        monitor-enter(this);
        final BannerView r4 = getBannerView(r3);     // Catch: Throwable -> L9
        if (r4 != null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (r4.getListener() == null) goto L11;
        final BannerView.IListener r5 = r4.getListener();     // Catch: Throwable -> L9
        Utilities.runOnUiThread(new AnonymousClass2(this, r5, r4));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerBannerShowEvent(String r3) {
        monitor-enter(this);
        final BannerView r4 = getBannerView(r3);     // Catch: Throwable -> L9
        if (r4 != null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (r4.getListener() == null) goto L11;
        final BannerView.IListener r5 = r4.getListener();     // Catch: Throwable -> L9
        Utilities.runOnUiThread(new AnonymousClass3(this, r5, r4));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }
}
