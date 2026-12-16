package com.google.ads.mediation.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/google/ads/mediation/common/ErrorCodes;", "", "()V", "COMMON_MEDIATION_ERROR_DOMAIN", "", "ERROR_CODE_AGE_RESTRICTED", "", "ERROR_CODE_INVALID_ACCOUNT_KEY", "ERROR_CODE_INVALID_APP_KEY", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ErrorCodes {

    @NotNull
    public static final String COMMON_MEDIATION_ERROR_DOMAIN = "com.google.ads.mediation.common";
    public static final int ERROR_CODE_AGE_RESTRICTED = 132;
    public static final int ERROR_CODE_INVALID_ACCOUNT_KEY = 130;
    public static final int ERROR_CODE_INVALID_APP_KEY = 131;

    @NotNull
    public static final ErrorCodes INSTANCE = null;

    static {
        INSTANCE = new ErrorCodes();
    }

    private ErrorCodes() {
    }
}
