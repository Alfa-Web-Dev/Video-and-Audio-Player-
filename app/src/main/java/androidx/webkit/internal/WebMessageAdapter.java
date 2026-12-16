package androidx.webkit.internal;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import androidx.webkit.WebViewFeature;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessageAdapter implements WebMessageBoundaryInterface {
    private static final String[] sFeatures = null;
    private final WebMessageCompat mWebMessageCompat;

    static {
        sFeatures = new String[]{WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER};
    }

    public WebMessageAdapter(WebMessageCompat r3) {
        this.mWebMessageCompat = r3;
    }

    public static boolean isMessagePayloadTypeSupportedByWebView(int r3) {
        if (r3 == 0) goto L10;
        if (r3 == 1) goto L6;
        return false;
    L6:
        if (WebViewFeatureInternal.WEB_MESSAGE_ARRAY_BUFFER.isSupportedByWebView() == true) goto L10;
        return false;
    L10:
        return true;
    }

    private static WebMessagePortCompat[] toWebMessagePortCompats(InvocationHandler[] r4) {
        WebMessagePortCompat[] r3 = new WebMessagePortCompat[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = new WebMessagePortImpl(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    public static WebMessageCompat webMessageCompatFromBoundaryInterface(WebMessageBoundaryInterface r3) {
        WebMessagePortCompat[] r4 = toWebMessagePortCompats(r3.getPorts());
        if (WebViewFeatureInternal.WEB_MESSAGE_ARRAY_BUFFER.isSupportedByWebView() == false) goto L15;
        WebMessagePayloadBoundaryInterface r5 = (WebMessagePayloadBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebMessagePayloadBoundaryInterface.class, r3.getMessagePayload());
        int r6 = r5.getType();
        if (r6 == 0) goto L13;
        if (r6 == 1) goto L11;
        return null;
    L11:
        return new WebMessageCompat(r5.getAsArrayBuffer(), r4);
    L13:
        return new WebMessageCompat(r5.getAsString(), r4);
    L15:
        return new WebMessageCompat(r3.getData(), r4);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    @Deprecated
    public String getData() {
        return this.mWebMessageCompat.getData();
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler getMessagePayload() {
        int r3 = this.mWebMessageCompat.getType();
        if (r3 != 0) goto L5;
        WebMessagePayloadAdapter r4 = new WebMessagePayloadAdapter(this.mWebMessageCompat.getData());
    L11:
        return BoundaryInterfaceReflectionUtil.c(r4);
    L5:
        if (r3 != 1) goto L8;
        byte[] r5 = this.mWebMessageCompat.getArrayBuffer();
        Objects.requireNonNull(r5);
        r4 = new WebMessagePayloadAdapter(r5);
        goto L11
    L8:
        throw new IllegalStateException("Unknown web message payload type: " + this.mWebMessageCompat.getType());
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler[] getPorts() {
        WebMessagePortCompat[] r3 = this.mWebMessageCompat.getPorts();
        if (r3 != null) goto L6;
        return null;
    L6:
        InvocationHandler[] r4 = new InvocationHandler[r3.length];
        int r5 = 0;
    L8:
        if (r5 >= r3.length) goto L10;
        r4[r5] = r3[r5].getInvocationHandler();
        r5 = r5 + 1;
        goto L8
    L10:
        return r4;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return sFeatures;
    }
}
