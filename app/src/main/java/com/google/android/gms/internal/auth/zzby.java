package com.google.android.gms.internal.auth;

import androidx.annotation.Nullable;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final enum zzby extends Enum {
    public static final zzby zzA = null;
    public static final zzby zzB = null;
    public static final zzby zzC = null;
    public static final zzby zzD = null;
    public static final zzby zzE = null;
    public static final zzby zzF = null;
    public static final zzby zzG = null;
    public static final zzby zzH = null;
    public static final zzby zzI = null;
    public static final zzby zzJ = null;
    public static final zzby zzK = null;
    public static final zzby zzL = null;
    public static final zzby zzM = null;
    public static final zzby zzN = null;
    public static final zzby zzO = null;
    public static final zzby zzP = null;
    public static final zzby zzQ = null;
    public static final zzby zzR = null;
    public static final zzby zzS = null;
    public static final zzby zzT = null;
    public static final zzby zzU = null;
    public static final zzby zzV = null;
    public static final zzby zzW = null;
    public static final zzby zzX = null;
    public static final zzby zzY = null;
    public static final zzby zzZ = null;

    @Deprecated
    public static final zzby zza = null;
    public static final zzby zzaa = null;
    public static final zzby zzab = null;
    public static final zzby zzac = null;
    public static final zzby zzad = null;
    public static final zzby zzae = null;
    public static final zzby zzaf = null;
    public static final zzby zzag = null;
    public static final zzby zzah = null;
    public static final zzby zzai = null;
    private static final /* synthetic */ zzby[] zzaj = null;

    @Deprecated
    public static final zzby zzb = null;
    public static final zzby zzc = null;
    public static final zzby zzd = null;
    public static final zzby zze = null;
    public static final zzby zzf = null;
    public static final zzby zzg = null;
    public static final zzby zzh = null;
    public static final zzby zzi = null;
    public static final zzby zzj = null;
    public static final zzby zzk = null;
    public static final zzby zzl = null;
    public static final zzby zzm = null;
    public static final zzby zzn = null;
    public static final zzby zzo = null;
    public static final zzby zzp = null;
    public static final zzby zzq = null;
    public static final zzby zzr = null;
    public static final zzby zzs = null;
    public static final zzby zzt = null;
    public static final zzby zzu = null;
    public static final zzby zzv = null;
    public static final zzby zzw = null;
    public static final zzby zzx = null;
    public static final zzby zzy = null;
    public static final zzby zzz = null;
    private final String zzak;

    static {
        zzby r3 = new zzby("CLIENT_LOGIN_DISABLED", 0, "ClientLoginDisabled");
        zza = r3;
        zzby r4 = new zzby("SOCKET_TIMEOUT", 1, "SocketTimeout");
        zzb = r4;
        zzby r5 = new zzby("SUCCESS", 2, "Ok");
        zzc = r5;
        zzby r6 = new zzby("UNKNOWN_ERROR", 3, "UNKNOWN_ERR");
        zzd = r6;
        zzby r7 = new zzby("NETWORK_ERROR", 4, NativeProtocol.ERROR_NETWORK_ERROR);
        zze = r7;
        zzby r8 = new zzby("SERVICE_UNAVAILABLE", 5, "ServiceUnavailable");
        zzf = r8;
        zzby r9 = new zzby("INTNERNAL_ERROR", 6, "InternalError");
        zzg = r9;
        zzby r10 = new zzby("ILLEGAL_ARGUMENT", 7, "IllegalArgument");
        zzh = r10;
        zzby r11 = new zzby("BAD_AUTHENTICATION", 8, "BadAuthentication");
        zzi = r11;
        zzby r12 = new zzby("BAD_TOKEN_REQUEST", 9, "BAD_REQUEST");
        zzj = r12;
        zzby r13 = new zzby("EMPTY_CONSUMER_PKG_OR_SIG", 10, "EmptyConsumerPackageOrSig");
        zzk = r13;
        zzby r14 = new zzby("NEEDS_2F", 11, "InvalidSecondFactor");
        zzl = r14;
        zzby r15 = new zzby("NEEDS_POST_SIGN_IN_FLOW", 12, "PostSignInFlowRequired");
        zzm = r15;
        zzby r16 = new zzby("NEEDS_BROWSER", 13, "NeedsBrowser");
        zzn = r16;
        zzby r17 = new zzby("UNKNOWN", 14, AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN);
        zzo = r17;
        zzby r18 = new zzby("NOT_VERIFIED", 15, "NotVerified");
        zzp = r18;
        zzby r19 = new zzby("TERMS_NOT_AGREED", 16, "TermsNotAgreed");
        zzq = r19;
        zzby r20 = new zzby("ACCOUNT_DISABLED", 17, "AccountDisabled");
        zzr = r20;
        zzby r21 = new zzby("CAPTCHA", 18, "CaptchaRequired");
        zzs = r21;
        zzby r22 = new zzby("ACCOUNT_DELETED", 19, "AccountDeleted");
        zzt = r22;
        zzby r23 = new zzby("SERVICE_DISABLED", 20, NativeProtocol.ERROR_SERVICE_DISABLED);
        zzu = r23;
        zzby r24 = new zzby("CHALLENGE_REQUIRED", 21, "ChallengeRequired");
        zzv = r24;
        zzby r25 = new zzby("NEED_PERMISSION", 22, "NeedPermission");
        zzw = r25;
        zzby r26 = new zzby("NEED_REMOTE_CONSENT", 23, "NeedRemoteConsent");
        zzx = r26;
        zzby r27 = new zzby("INVALID_SCOPE", 24, "INVALID_SCOPE");
        zzy = r27;
        zzby r28 = new zzby("USER_CANCEL", 25, "UserCancel");
        zzz = r28;
        zzby r29 = new zzby("PERMISSION_DENIED", 26, NativeProtocol.ERROR_PERMISSION_DENIED);
        zzA = r29;
        zzby r30 = new zzby("RESTRICTED_CLIENT", 27, "RESTRICTED_CLIENT");
        zzB = r30;
        zzby r31 = new zzby("INVALID_AUDIENCE", 28, "INVALID_AUDIENCE");
        zzC = r31;
        zzby r32 = new zzby("UNREGISTERED_ON_API_CONSOLE", 29, "UNREGISTERED_ON_API_CONSOLE");
        zzD = r32;
        zzby r33 = new zzby("THIRD_PARTY_DEVICE_MANAGEMENT_REQUIRED", 30, "ThirdPartyDeviceManagementRequired");
        zzE = r33;
        zzby r34 = new zzby("DM_INTERNAL_ERROR", 31, "DeviceManagementInternalError");
        zzF = r34;
        zzby r35 = new zzby("DM_SYNC_DISABLED", 32, "DeviceManagementSyncDisabled");
        zzG = r35;
        zzby r36 = new zzby("DM_ADMIN_BLOCKED", 33, "DeviceManagementAdminBlocked");
        zzH = r36;
        zzby r37 = new zzby("DM_ADMIN_PENDING_APPROVAL", 34, "DeviceManagementAdminPendingApproval");
        zzI = r37;
        zzby r38 = new zzby("DM_STALE_SYNC_REQUIRED", 35, "DeviceManagementStaleSyncRequired");
        zzJ = r38;
        zzby r39 = new zzby("DM_DEACTIVATED", 36, "DeviceManagementDeactivated");
        zzK = r39;
        zzby r40 = new zzby("DM_SCREENLOCK_REQUIRED", 37, "DeviceManagementScreenlockRequired");
        zzL = r40;
        zzby r41 = new zzby("DM_REQUIRED", 38, "DeviceManagementRequired");
        zzM = r41;
        zzby r42 = new zzby("DEVICE_MANAGEMENT_REQUIRED", 39, "DeviceManagementRequiredOrSyncDisabled");
        zzN = r42;
        zzby r43 = new zzby("ALREADY_HAS_GMAIL", 40, "ALREADY_HAS_GMAIL");
        zzO = r43;
        zzby r44 = new zzby("BAD_PASSWORD", 41, "WeakPassword");
        zzP = r44;
        zzby r45 = new zzby("BAD_REQUEST", 42, "BadRequest");
        zzQ = r45;
        zzby r46 = new zzby("BAD_USERNAME", 43, "BadUsername");
        zzR = r46;
        zzby r47 = new zzby("DELETED_GMAIL", 44, "DeletedGmail");
        zzS = r47;
        zzby r48 = new zzby("EXISTING_USERNAME", 45, "ExistingUsername");
        zzT = r48;
        zzby r49 = new zzby("LOGIN_FAIL", 46, "LoginFail");
        zzU = r49;
        zzby r50 = new zzby("NOT_LOGGED_IN", 47, "NotLoggedIn");
        zzV = r50;
        zzby r51 = new zzby("NO_GMAIL", 48, "NoGmail");
        zzW = r51;
        zzby r52 = new zzby("REQUEST_DENIED", 49, "RequestDenied");
        zzX = r52;
        zzby r53 = new zzby("SERVER_ERROR", 50, "ServerError");
        zzY = r53;
        zzby r54 = new zzby("USERNAME_UNAVAILABLE", 51, "UsernameUnavailable");
        zzZ = r54;
        zzby r55 = new zzby("GPLUS_OTHER", 52, "GPlusOther");
        zzaa = r55;
        zzby r56 = new zzby("GPLUS_NICKNAME", 53, "GPlusNickname");
        zzab = r56;
        zzby r57 = new zzby("GPLUS_INVALID_CHAR", 54, "GPlusInvalidChar");
        zzac = r57;
        zzby r58 = new zzby("GPLUS_INTERSTITIAL", 55, "GPlusInterstitial");
        zzad = r58;
        zzby r59 = new zzby("GPLUS_PROFILE_ERROR", 56, "ProfileUpgradeError");
        zzae = r59;
        zzby r60 = new zzby("AUTH_SECURITY_ERROR", 57, "AuthSecurityError");
        zzaf = r60;
        zzby r61 = new zzby("AUTH_BINDING_ERROR", 58, "AuthBindingError");
        zzag = r61;
        zzby r62 = new zzby("ACCOUNT_NOT_PRESENT", 59, "AccountNotPresent");
        zzah = r62;
        zzby r63 = new zzby("APP_SUSPENDED", 60, "AppSuspended");
        zzai = r63;
        zzaj = new zzby[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63};
    }

    private zzby(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzak = r5;
    }

    public static zzby[] values() {
        return (zzby[]) zzaj.clone();
    }

    public static final zzby zza(@Nullable String r5) {
        zzby[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        zzby r7 = r3[r6];
        if (r7.zzak.equals(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return zzo;
    }
}
