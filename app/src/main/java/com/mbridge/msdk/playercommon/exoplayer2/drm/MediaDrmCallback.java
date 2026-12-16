package com.mbridge.msdk.playercommon.exoplayer2.drm;

import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public interface MediaDrmCallback {
    byte[] executeKeyRequest(UUID r3, ExoMediaDrm.KeyRequest r4, @Nullable String r5) throws Exception;

    byte[] executeProvisionRequest(UUID r3, ExoMediaDrm.ProvisionRequest r4) throws Exception;
}
