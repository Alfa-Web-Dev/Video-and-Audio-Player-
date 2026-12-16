package org.chromium.support_lib_boundary;

import android.os.CancellationSignal;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface ProfileBoundaryInterface {
    void addOriginMatchedHeader(String r3, String r4, Set<String> r5);

    void addQuicHints(Set<String> r3);

    void clearAllOriginMatchedHeaders();

    void clearMaxPrefetches();

    void clearMaxPrerenders();

    @Deprecated
    void clearOriginMatchedHeader(String r3);

    void clearOriginMatchedHeader(String r3, String r4);

    void clearPrefetch(String r3, Executor r4, InvocationHandler r5);

    void clearPrefetchTtl();

    void enqueuePreconnect(String r3);

    CookieManager getCookieManager();

    GeolocationPermissions getGeoLocationPermissions();

    InvocationHandler getHttpCache();

    int getMaxPrefetches();

    int getMaxPrerenders();

    String getName();

    List<InvocationHandler> getOriginMatchedHeaders(String r3, String r4);

    int getPrefetchTtlSeconds();

    ServiceWorkerController getServiceWorkerController();

    WebStorage getWebStorage();

    boolean hasOriginMatchedHeader(String r3);

    void preconnect(String r3);

    void prefetchUrl(String r3, CancellationSignal r4, Executor r5, InvocationHandler r6);

    void prefetchUrl(String r3, CancellationSignal r4, Executor r5, InvocationHandler r6, InvocationHandler r7);

    void setMaxPrefetches(int r3);

    void setMaxPrefetches(Integer r3);

    void setMaxPrerenders(int r3);

    void setMaxPrerenders(Integer r3);

    @Deprecated
    void setOriginMatchedHeader(String r3, String r4, Set<String> r5);

    void setPrefetchTtlSeconds(int r3);

    void setPrefetchTtlSeconds(Integer r3);

    void setSpeculativeLoadingConfig(InvocationHandler r3);

    void warmUpRendererProcess();
}
