package androidx.webkit;

import android.os.CancellationSignal;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresOptIn;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface Profile {
    public static final String DEFAULT_PROFILE_NAME = "Default";

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalAddQuicHints {
    }

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalPreconnect {
    }

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalUrlPrefetch {
    }

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalWarmUpRendererProcess {
    }

    @UiThread
    default void addCustomHeader(CustomHeader r3) {
    }

    @ExperimentalAddQuicHints
    @UiThread
    default void addQuicHints(Set<String> r3) {
        throw new UnsupportedOperationException("Profile#addQuicHints is not implemented.");
    }

    @UiThread
    default void clearAllCustomHeaders() {
    }

    @UiThread
    default void clearCustomHeader(String r3) {
    }

    @ExperimentalUrlPrefetch
    @UiThread
    default void clearMaxPrerenders() {
        throw new UnsupportedOperationException("Profile#clearMaxPrerenders is not implemented.");
    }

    @ExperimentalPreconnect
    @UiThread
    default void enqueuePreconnect(String r3) {
        throw new UnsupportedOperationException("Profile#enqueuePreconnect is not implemented.");
    }

    @AnyThread
    CookieManager getCookieManager();

    @UiThread
    default Set<CustomHeader> getCustomHeaders() {
        return Collections.EMPTY_SET;
    }

    @AnyThread
    GeolocationPermissions getGeolocationPermissions();

    @UiThread
    default HttpCache getHttpCache() {
        throw new UnsupportedOperationException("Profile#getHttpCache is not implemented.");
    }

    @ExperimentalUrlPrefetch
    @UiThread
    default int getMaxPrerenders() {
        throw new UnsupportedOperationException("Profile#getMaxPrerenders is not implemented.");
    }

    @AnyThread
    String getName();

    @ExperimentalUrlPrefetch
    @AnyThread
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    default PrefetchCache getPrefetchCache() {
        throw new UnsupportedOperationException("Profile#getPrefetchCache is not implemented.");
    }

    @AnyThread
    ServiceWorkerController getServiceWorkerController();

    @AnyThread
    WebStorage getWebStorage();

    @UiThread
    default boolean hasCustomHeader(String r3) {
        return false;
    }

    @ExperimentalPreconnect
    @UiThread
    default void preconnect(String r3) {
        throw new UnsupportedOperationException("Profile#preconnect is not implemented.");
    }

    @ExperimentalUrlPrefetch
    @AnyThread
    @Deprecated
    void prefetchUrlAsync(String r3, CancellationSignal r4, Executor r5, SpeculativeLoadingParameters r6, WebViewOutcomeReceiver<Void, PrefetchException> r7);

    @ExperimentalUrlPrefetch
    @AnyThread
    @Deprecated
    void prefetchUrlAsync(String r3, CancellationSignal r4, Executor r5, WebViewOutcomeReceiver<Void, PrefetchException> r6);

    @ExperimentalUrlPrefetch
    @UiThread
    default void setMaxPrerenders(@IntRange(from = 1) int r3) {
        throw new UnsupportedOperationException("Profile#setMaxPrerenders is not implemented.");
    }

    @ExperimentalUrlPrefetch
    @UiThread
    @Deprecated(forRemoval = true)
    void setSpeculativeLoadingConfig(SpeculativeLoadingConfig r3);

    @ExperimentalWarmUpRendererProcess
    @UiThread
    void warmUpRendererProcess();

    @UiThread
    default void clearCustomHeader(String r3, String r4) {
    }

    @UiThread
    default Set<CustomHeader> getCustomHeaders(String r3) {
        return Collections.EMPTY_SET;
    }

    @UiThread
    default Set<CustomHeader> getCustomHeaders(String r3, String r4) {
        return Collections.EMPTY_SET;
    }
}
