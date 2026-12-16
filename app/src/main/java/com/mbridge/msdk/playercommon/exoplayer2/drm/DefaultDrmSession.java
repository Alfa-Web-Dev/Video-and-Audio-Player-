package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(18)
class DefaultDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {
    private static final int MAX_LICENSE_DURATION_TO_RENEW = 60;
    private static final int MSG_KEYS = 1;
    private static final int MSG_PROVISION = 0;
    private static final String TAG = "DefaultDrmSession";
    final MediaDrmCallback callback;
    private Object currentKeyRequest;
    private Object currentProvisionRequest;
    private final DefaultDrmSessionEventListener.EventDispatcher eventDispatcher;
    private final int initialDrmRequestRetryCount;
    private DrmSession.DrmSessionException lastException;
    private T mediaCrypto;
    private final ExoMediaDrm<T> mediaDrm;
    private final int mode;
    private byte[] offlineLicenseKeySetId;
    private int openCount;
    private final HashMap<String, String> optionalKeyRequestParameters;
    private DefaultDrmSession<T>.PostRequestHandler postRequestHandler;
    final DefaultDrmSession<T>.PostResponseHandler postResponseHandler;
    private final ProvisioningManager<T> provisioningManager;
    private HandlerThread requestHandlerThread;
    private final DrmInitData.SchemeData schemeData;
    private byte[] sessionId;
    private int state;
    final UUID uuid;

    @SuppressLint({"HandlerLeak"})
    private class PostRequestHandler extends Handler {
        final /* synthetic */ DefaultDrmSession this$0;

        public PostRequestHandler(DefaultDrmSession r3, Looper r4) {
            this.this$0 = r3;
            super(r4);
        }

        private long getRetryDelayMillis(int r3) {
            return Math.min((r3 - 1) * 1000, 5000);
        }

        private boolean maybeRetryRequest(Message r5) {
            if (r5.arg1 != 1) goto L9;
            int r3 = r5.arg2 + 1;
            if (r3 <= DefaultDrmSession.access$200(this.this$0)) goto L7;
            return false;
        L7:
            Message r6 = Message.obtain(r5);
            r6.arg2 = r3;
            sendMessageDelayed(r6, getRetryDelayMillis(r3));
            return true;
        L9:
            return false;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r6) {
            Object r3 = r6.obj;
            int r4 = r6.what;     // Catch: Exception -> L8
            if (r4 != 0) goto L6;
            DefaultDrmSession r5 = this.this$0;     // Catch: Exception -> L8
            e = r5.callback.executeProvisionRequest(r5.uuid, (ExoMediaDrm.ProvisionRequest) r3);     // Catch: Exception -> L8
        L17:
            this.this$0.postResponseHandler.obtainMessage(r6.what, Pair.create(r3, e)).sendToTarget();
            return;
        L6:
            if (r4 != 1) goto L11;
            Pair r7 = (Pair) r3;     // Catch: Exception -> L8
            ExoMediaDrm.KeyRequest r8 = (ExoMediaDrm.KeyRequest) r7.first;     // Catch: Exception -> L8
            String r9 = (String) r7.second;     // Catch: Exception -> L8
            DefaultDrmSession r10 = this.this$0;     // Catch: Exception -> L8
            e = r10.callback.executeKeyRequest(r10.uuid, r8, r9);     // Catch: Exception -> L8
            goto L17
        L11:
            throw new RuntimeException();     // Catch: Exception -> L8
        L8:
            e = e;
            if (maybeRetryRequest(r6) == false) goto L17;
        }

        void post(int r3, Object r4, boolean r5) {
            obtainMessage(r3, r5 ? 1 : 0, 0, r4).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class PostResponseHandler extends Handler {
        final /* synthetic */ DefaultDrmSession this$0;

        public PostResponseHandler(DefaultDrmSession r3, Looper r4) {
            this.this$0 = r3;
            super(r4);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            Pair r3 = (Pair) r4.obj;
            Object r5 = r3.first;
            Object r6 = r3.second;
            int r7 = r4.what;
            if (r7 != 0) goto L5;
            DefaultDrmSession.access$000(this.this$0, r5, r6);
            return;
        L5:
            if (r7 == 1) goto L7;
            return;
        L7:
            DefaultDrmSession.access$100(this.this$0, r5, r6);
        }
    }

    public interface ProvisioningManager<T extends ExoMediaCrypto> {
        void onProvisionCompleted();

        void onProvisionError(Exception r3);

        void provisionRequired(DefaultDrmSession<T> r3);
    }

    public DefaultDrmSession(UUID r3, ExoMediaDrm<T> r4, ProvisioningManager<T> r5, @Nullable DrmInitData.SchemeData r6, int r7, @Nullable byte[] r8, HashMap<String, String> r9, MediaDrmCallback r10, Looper r11, DefaultDrmSessionEventListener.EventDispatcher r12, int r13) {
        this.uuid = r3;
        this.provisioningManager = r5;
        this.mediaDrm = r4;
        this.mode = r7;
        this.offlineLicenseKeySetId = r8;
        if (r8 == null) goto L6;
        r6 = null;
    L6:
        this.schemeData = r6;
        this.optionalKeyRequestParameters = r9;
        this.callback = r10;
        this.initialDrmRequestRetryCount = r13;
        this.eventDispatcher = r12;
        this.state = 2;
        this.postResponseHandler = new PostResponseHandler(this, r11);
        HandlerThread r14 = new HandlerThread("DrmRequestHandler");
        this.requestHandlerThread = r14;
        r14.start();
        this.postRequestHandler = new PostRequestHandler(this, this.requestHandlerThread.getLooper());
    }

    static /* synthetic */ void access$000(DefaultDrmSession r3, Object r4, Object r5) {
        r3.onProvisionResponse(r4, r5);
    }

    static /* synthetic */ void access$100(DefaultDrmSession r3, Object r4, Object r5) {
        r3.onKeyResponse(r4, r5);
    }

    static /* synthetic */ int access$200(DefaultDrmSession r3) {
        return r3.initialDrmRequestRetryCount;
    }

    private void doLicense(boolean r8) {
        int r3 = this.mode;
        if (r3 == 0) goto L22;
        if (r3 == 1) goto L22;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L10;
        return;
    L10:
        if (restoreKeys() == false) goto L30;
        postKeyRequest(3, r8);
        return;
    L30:
        return;
    L14:
        if (this.offlineLicenseKeySetId != null) goto L18;
        postKeyRequest(2, r8);
        return;
    L18:
        if (restoreKeys() == false) goto L43;
        postKeyRequest(2, r8);
        return;
    L43:
        return;
    L22:
        if (this.offlineLicenseKeySetId != null) goto L26;
        postKeyRequest(1, r8);
        return;
    L26:
        if (this.state != 4) goto L28;
    L31:
        long r4 = getLicenseDurationRemainingSec();
        if (this.mode != 0) goto L38;
        if (r4 > 60) goto L38;
        Log.d(TAG, "Offline license has expired or will expire soon. Remaining seconds: " + r4);
        postKeyRequest(2, r8);
        return;
    L38:
        if (r4 > 0) goto L41;
        onError(new KeysExpiredException());
        return;
    L41:
        this.state = 4;
        this.eventDispatcher.drmKeysRestored();
        return;
    L28:
        if (restoreKeys() == true) goto L31;
    }

    private long getLicenseDurationRemainingSec() {
        if (C.WIDEVINE_UUID.equals(this.uuid) == true) goto L6;
        return Long.MAX_VALUE;
    L6:
        Pair<Long, Long> r3 = WidevineUtil.getLicenseDurationRemainingSec(this);
        return Math.min(((Long) r3.first).longValue(), ((Long) r3.second).longValue());
    }

    private boolean isOpen() {
        int r3 = this.state;
        if (r3 != 3) goto L5;
        return true;
    L5:
        if (r3 == 4) goto L11;
        return false;
    L11:
        return true;
    }

    private void onError(Exception r3) {
        this.lastException = new DrmSession.DrmSessionException(r3);
        this.eventDispatcher.drmSessionManagerError(r3);
        if (this.state == 4) goto L6;
        this.state = 1;
        return;
    }

    private void onKeyResponse(Object r3, Object r4) {
        if (r3 == this.currentKeyRequest) goto L5;
        return;
    L5:
        if (isOpen() == false) goto L32;
        this.currentKeyRequest = null;
        if ((r4 instanceof Exception) == false) goto L30;
        onKeysError((Exception) r4);
        return;
    L30:
        byte[] r5 = (byte[]) r4;     // Catch: Exception -> L15
        if (this.mode != 3) goto L17;
        this.mediaDrm.provideKeyResponse(this.offlineLicenseKeySetId, r5);     // Catch: Exception -> L15
        this.eventDispatcher.drmKeysRemoved();     // Catch: Exception -> L15
        return;
    L17:
        byte[] r6 = this.mediaDrm.provideKeyResponse(this.sessionId, r5);     // Catch: Exception -> L15
        int r7 = this.mode;     // Catch: Exception -> L15
        if (r7 == 2) goto L22;
        if (r7 == 0) goto L21;
    L26:
        this.state = 4;     // Catch: Exception -> L15
        this.eventDispatcher.drmKeysLoaded();     // Catch: Exception -> L15
        return;
    L21:
        if (this.offlineLicenseKeySetId == null) goto L26;
    L22:
        if (r6 == null) goto L26;
        if (r6.length == 0) goto L26;
        this.offlineLicenseKeySetId = r6;     // Catch: Exception -> L15
    L15:
        e = move-exception;
        onKeysError(e);
        return;
    }

    private void onKeysError(Exception r3) {
        if ((r3 instanceof NotProvisionedException) == false) goto L6;
        this.provisioningManager.provisionRequired(this);
        return;
    L6:
        onError(r3);
    }

    private void onKeysExpired() {
        if (this.state != 4) goto L6;
        this.state = 3;
        onError(new KeysExpiredException());
        return;
    }

    private void onProvisionResponse(Object r3, Object r4) {
        if (r3 == this.currentProvisionRequest) goto L5;
        return;
    L5:
        if (this.state != 2) goto L7;
    L9:
        this.currentProvisionRequest = null;
        if ((r4 instanceof Exception) == false) goto L19;
        this.provisioningManager.onProvisionError((Exception) r4);
        return;
    L19:
        this.mediaDrm.provideProvisionResponse((byte[]) r4);     // Catch: Exception -> L16
        this.provisioningManager.onProvisionCompleted();
        return;
    L16:
        e = move-exception;
        this.provisioningManager.onProvisionError(e);
        return;
    L7:
        if (isOpen() == true) goto L9;
    }

    private boolean openInternal(boolean r4) {
        if (isOpen() == false) goto L17;
        return true;
    L17:
        byte[] r3 = this.mediaDrm.openSession();     // Catch: Exception -> L7 NotProvisionedException -> L9
        this.sessionId = r3;     // Catch: Exception -> L7 NotProvisionedException -> L9
        this.mediaCrypto = (T) this.mediaDrm.createMediaCrypto(r3);     // Catch: Exception -> L7 NotProvisionedException -> L9
        this.state = 3;     // Catch: Exception -> L7 NotProvisionedException -> L9
        return true;
    L9:
        e = move-exception;
        if (r4 == false) goto L14;
        this.provisioningManager.provisionRequired(this);
        return false;
    L14:
        onError(e);
        return false;
    L7:
        e = move-exception;
        onError(e);
        return false;
    }

    private void postKeyRequest(int r8, boolean r9) {
        if (r8 != 3) goto L6;
        byte[] r3 = this.offlineLicenseKeySetId;
    L5:
        byte[] r4 = r3;
        DrmInitData.SchemeData r5 = this.schemeData;
        if (r5 == null) goto L10;
        byte[] r6 = r5.data;
        String r7 = r5.mimeType;
        String r10 = r5.licenseServerUrl;
        String r11 = r7;
        byte[] r12 = r6;
    L16:
        Pair r13 = Pair.create(this.mediaDrm.getKeyRequest(r4, r12, r11, r8, this.optionalKeyRequestParameters), r10);     // Catch: Exception -> L13
        this.currentKeyRequest = r13;     // Catch: Exception -> L13
        this.postRequestHandler.post(1, r13, r9);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        onKeysError(e);
        return;
    L10:
        r10 = null;
        r12 = null;
        r11 = null;
        goto L16
    L6:
        r3 = this.sessionId;
        goto L5
    }

    private boolean restoreKeys() {
        this.mediaDrm.restoreKeys(this.sessionId, this.offlineLicenseKeySetId);     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        Log.e(TAG, "Error trying to restore Widevine keys.", e);
        onError(e);
        return false;
    }

    public void acquire() {
        int r3 = this.openCount + 1;
        this.openCount = r3;
        if (r3 == 1) goto L5;
        return;
    L5:
        if (this.state != 1) goto L8;
        return;
    L8:
        if (openInternal(true) == false) goto L12;
        doLicense(true);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        if (this.state == 1) goto L5;
        return null;
    L5:
        return this.lastException;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
    public final T getMediaCrypto() {
        return this.mediaCrypto;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
    public byte[] getOfflineLicenseKeySetId() {
        return this.offlineLicenseKeySetId;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.state;
    }

    public boolean hasInitData(byte[] r3) {
        DrmInitData.SchemeData r4 = this.schemeData;
        if (r4 == null) goto L5;
        byte[] r5 = r4.data;
    L7:
        return Arrays.equals(r5, r3);
    L5:
        r5 = null;
        goto L7
    }

    public boolean hasSessionId(byte[] r3) {
        return Arrays.equals(this.sessionId, r3);
    }

    public void onMediaDrmEvent(int r3) {
        if (isOpen() == true) goto L6;
        return;
    L6:
        if (r3 != 1) goto L8;
        this.state = 3;
        this.provisioningManager.provisionRequired(this);
        return;
    L8:
        if (r3 == 2) goto L13;
        if (r3 == 3) goto L11;
        return;
    L11:
        onKeysExpired();
        return;
    L13:
        doLicense(false);
    }

    public void onProvisionCompleted() {
        if (openInternal(false) == false) goto L6;
        doLicense(true);
        return;
    }

    public void onProvisionError(Exception r3) {
        onError(r3);
    }

    public void provision() {
        ExoMediaDrm.ProvisionRequest r3 = this.mediaDrm.getProvisionRequest();
        this.currentProvisionRequest = r3;
        this.postRequestHandler.post(0, r3, true);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
    public Map<String, String> queryKeyStatus() {
        byte[] r3 = this.sessionId;
        if (r3 != null) goto L7;
        return null;
    L7:
        return this.mediaDrm.queryKeyStatus(r3);
    }

    public boolean release() {
        int r3 = this.openCount - 1;
        this.openCount = r3;
        if (r3 != 0) goto L8;
        this.state = 0;
        this.postResponseHandler.removeCallbacksAndMessages(null);
        this.postRequestHandler.removeCallbacksAndMessages(null);
        this.postRequestHandler = null;
        this.requestHandlerThread.quit();
        this.requestHandlerThread = null;
        this.mediaCrypto = null;
        this.lastException = null;
        this.currentKeyRequest = null;
        this.currentProvisionRequest = null;
        byte[] r4 = this.sessionId;
        if (r4 == null) goto L7;
        this.mediaDrm.closeSession(r4);
        this.sessionId = null;
    L7:
        return true;
    L8:
        return false;
    }
}
