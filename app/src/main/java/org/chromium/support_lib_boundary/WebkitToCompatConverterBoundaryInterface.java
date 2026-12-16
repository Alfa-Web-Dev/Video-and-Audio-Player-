package org.chromium.support_lib_boundary;

import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import java.lang.reflect.InvocationHandler;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebkitToCompatConverterBoundaryInterface {
    InvocationHandler convertCookieManager(Object r3);

    Object convertSafeBrowsingResponse(InvocationHandler r3);

    InvocationHandler convertSafeBrowsingResponse(Object r3);

    Object convertServiceWorkerSettings(InvocationHandler r3);

    InvocationHandler convertServiceWorkerSettings(Object r3);

    InvocationHandler convertSettings(WebSettings r3);

    Object convertWebMessagePort(InvocationHandler r3);

    InvocationHandler convertWebMessagePort(Object r3);

    Object convertWebResourceError(InvocationHandler r3);

    InvocationHandler convertWebResourceError(Object r3);

    InvocationHandler convertWebResourceRequest(WebResourceRequest r3);

    InvocationHandler convertWebStorage(Object r3);
}
