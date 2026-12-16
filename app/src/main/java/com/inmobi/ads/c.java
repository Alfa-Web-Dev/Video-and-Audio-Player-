package com.inmobi.ads;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46221a = null;

    static {
        int[] r3 = new int[InMobiAdRequestStatus.StatusCode.values().length];
        r3[InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L27
    L79:
        r3[InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L28
    L91:
        r3[InMobiAdRequestStatus.StatusCode.REQUEST_INVALID.ordinal()] = 3;     // Catch: NoSuchFieldError -> L29
    L57:
        r3[InMobiAdRequestStatus.StatusCode.REQUEST_PENDING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L30
    L61:
        r3[InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L31
    L73:
        r3[InMobiAdRequestStatus.StatusCode.SERVER_ERROR.ordinal()] = 6;     // Catch: NoSuchFieldError -> L32
    L85:
        r3[InMobiAdRequestStatus.StatusCode.NO_FILL.ordinal()] = 7;     // Catch: NoSuchFieldError -> L33
    L65:
        r3[InMobiAdRequestStatus.StatusCode.AD_ACTIVE.ordinal()] = 8;     // Catch: NoSuchFieldError -> L34
    L81:
        r3[InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 9;     // Catch: NoSuchFieldError -> L35
    L83:
        r3[InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE.ordinal()] = 10;     // Catch: NoSuchFieldError -> L36
    L51:
        r3[InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 11;     // Catch: NoSuchFieldError -> L37
    L77:
        r3[InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD.ordinal()] = 12;     // Catch: NoSuchFieldError -> L38
    L89:
        r3[InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 13;     // Catch: NoSuchFieldError -> L39
    L49:
        r3[InMobiAdRequestStatus.StatusCode.GET_SIGNALS_CALLED_WHILE_LOADING.ordinal()] = 14;     // Catch: NoSuchFieldError -> L40
    L63:
        r3[InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING.ordinal()] = 15;     // Catch: NoSuchFieldError -> L41
    L87:
        r3[InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD.ordinal()] = 16;     // Catch: NoSuchFieldError -> L42
    L55:
        r3[InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED.ordinal()] = 17;     // Catch: NoSuchFieldError -> L43
    L59:
        r3[InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD.ordinal()] = 18;     // Catch: NoSuchFieldError -> L44
    L75:
        r3[InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR.ordinal()] = 19;     // Catch: NoSuchFieldError -> L45
    L53:
        r3[InMobiAdRequestStatus.StatusCode.LOW_MEMORY.ordinal()] = 20;     // Catch: NoSuchFieldError -> L46
    L69:
        r3[InMobiAdRequestStatus.StatusCode.FEATURE_DISABLED.ordinal()] = 21;     // Catch: NoSuchFieldError -> L47
    L71:
        r3[InMobiAdRequestStatus.StatusCode.DEVICE_AUDIO_LEVEL_LOW.ordinal()] = 22;     // Catch: NoSuchFieldError -> L48
    L25:
        f46221a = r3;
    }
}
