package androidx.webkit.internal;

import androidx.webkit.PrefetchException;
import androidx.webkit.PrefetchNetworkException;
import androidx.webkit.Profile;
import androidx.webkit.WebViewOutcomeReceiver;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
public class PrefetchOperationCallbackAdapter implements PrefetchOperationCallbackBoundaryInterface {
    private final WebViewOutcomeReceiver<Void, PrefetchException> mCallback;

    private PrefetchOperationCallbackAdapter(WebViewOutcomeReceiver<Void, PrefetchException> r3) {
        this.mCallback = r3;
    }

    @Profile.ExperimentalUrlPrefetch
    public static InvocationHandler buildInvocationHandler(WebViewOutcomeReceiver<Void, PrefetchException> r3) {
        return BoundaryInterfaceReflectionUtil.c(new PrefetchOperationCallbackAdapter(r3));
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"PREFETCH_WITH_CALLBACK_RESULT_V1"};
    }

    @Override // org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface
    public void onFailure(int r3, String r4, int r5) {
        if (r3 == 1) goto L6;
        this.mCallback.onError(new PrefetchException(r4));
        return;
    L6:
        this.mCallback.onError(new PrefetchNetworkException(r4, r5));
    }

    @Override // org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface
    public void onResult(int r3) {
        if (r3 != 0) goto L4;
        this.mCallback.onResult(null);
        return;
    L4:
        if (r3 != 1) goto L8;
        this.mCallback.onError(new PrefetchNetworkException("Duplicate prefetch request"));
        return;
    L8:
        throw new IllegalArgumentException("Given type isn't defined.");
    }

    @Override // org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface
    public void onSuccess() {
        this.mCallback.onResult(null);
    }
}
