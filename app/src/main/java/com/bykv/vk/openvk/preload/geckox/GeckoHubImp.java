package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class GeckoHubImp {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.GeckoHubImp$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static GeckoHubImp f25647a;

        static {
            f25647a = new GeckoHubImp(null);
        }

        static /* synthetic */ GeckoHubImp a() {
            return f25647a;
        }
    }

    /* synthetic */ GeckoHubImp(AnonymousClass1 r3) {
        this();
    }

    public static GeckoHubImp inst(Context r3) {
        c.a(r3);
        return a.a();
    }

    public static void setRandomHost(String r3) {
        c.a(r3);
    }

    public static void setThreadPoolExecutorCallback(IThreadPoolCallback r3) {
        b.a(r3);
    }

    public WebResourceResponse findRes(ILoader r3, String r4, String r5) {
        return c.a().a(r3, r4, r5).getWebResourceResponse();
    }

    public WebResourceResponseModel findResAndMsg(ILoader r3, String r4, String r5) {
        return c.a().a(r3, r4, r5);
    }

    public com.bykv.vk.openvk.preload.falconx.loader.a getGeckoResLoader() {
        c.a();
        return c.b();
    }

    public int getResCount(ILoader r3, String r4) {
        c.a();
        return c.a(r3, r4);
    }

    public void preload(String r3, IStatisticMonitor r4, Set<String> r5, INetWork r6) {
        c.a().a(r3, r4, r5, r6);
    }

    public void releaseGeckoResLoader(ILoader r3) {
        c.a();
        c.a(r3);
    }

    private GeckoHubImp() {
    }
}
