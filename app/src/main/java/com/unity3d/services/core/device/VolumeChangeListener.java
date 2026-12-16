package com.unity3d.services.core.device;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/unity3d/services/core/device/VolumeChangeListener;", "", "onVolumeChanged", "", MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, "", "getStreamType", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VolumeChangeListener {
    int getStreamType();

    void onVolumeChanged(int r3);
}
