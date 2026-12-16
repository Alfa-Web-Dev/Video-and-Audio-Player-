package com.unity3d.services.core.webview.bridge;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes6.dex */
public final enum CallbackStatus extends Enum<CallbackStatus> {
    private static final /* synthetic */ CallbackStatus[] $VALUES = null;
    public static final CallbackStatus ERROR = null;
    public static final CallbackStatus OK = null;

    private static /* synthetic */ CallbackStatus[] $values() {
        return new CallbackStatus[]{OK, ERROR};
    }

    static {
        OK = new CallbackStatus("OK", 0);
        ERROR = new CallbackStatus(MediaError.ERROR_TYPE_ERROR, 1);
        $VALUES = $values();
    }

    private CallbackStatus(String r3, int r4) {
        super(r3, r4);
    }

    public static CallbackStatus valueOf(String r3) {
        return (CallbackStatus) Enum.valueOf(CallbackStatus.class, r3);
    }

    public static CallbackStatus[] values() {
        return (CallbackStatus[]) $VALUES.clone();
    }
}
