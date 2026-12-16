package com.unity3d.ads.adplayer;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"SHOW_EVENTS", "", "", "[Ljava/lang/String;", "LOAD_EVENTS", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebViewAdPlayerKt {

    @NotNull
    private static final String[] LOAD_EVENTS = null;

    @NotNull
    private static final String[] SHOW_EVENTS = null;

    static {
        SHOW_EVENTS = new String[]{ExposedFunctionLocation.STARTED, ExposedFunctionLocation.CLICKED, ExposedFunctionLocation.RECEIVED_REWARD, ExposedFunctionLocation.COMPLETED, ExposedFunctionLocation.FAILED, ExposedFunctionLocation.CANCEL_SHOW_TIMEOUT, ExposedFunctionLocation.LEFT_APPLICATION};
        LOAD_EVENTS = new String[]{ExposedFunctionLocation.LOAD_COMPLETE, ExposedFunctionLocation.LOAD_ERROR};
    }

    public static final /* synthetic */ String[] access$getLOAD_EVENTS$p() {
        return LOAD_EVENTS;
    }

    public static final /* synthetic */ String[] access$getSHOW_EVENTS$p() {
        return SHOW_EVENTS;
    }
}
