package com.unity3d.ads.gatewayclient;

import com.unity3d.ads.core.data.model.OperationType;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"getRequestUrlOverrideType", "Lgatewayprotocol/v1/InitializationResponseOuterClass$RequestType;", "Lcom/unity3d/ads/core/data/model/OperationType;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidRequestUrlFactoryKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[OperationType.values().length];
            r3[OperationType.SHOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L35:
            r3[OperationType.LOAD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L51:
            r3[OperationType.LOAD_HEADER_BIDDING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L39:
            r3[OperationType.REFRESH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
        L43:
            r3[OperationType.PRIVACY_UPDATE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L21
        L29:
            r3[OperationType.INITIALIZATION_COMPLETED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L22
        L45:
            r3[OperationType.TRANSACTION_EVENT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L23
        L47:
            r3[OperationType.LIFECYCLE_EVENT.ordinal()] = 8;     // Catch: NoSuchFieldError -> L24
        L37:
            r3[OperationType.GET_TOKEN.ordinal()] = 9;     // Catch: NoSuchFieldError -> L25
        L41:
            r3[OperationType.DIAGNOSTIC_EVENT.ordinal()] = 10;     // Catch: NoSuchFieldError -> L26
        L31:
            r3[OperationType.OPERATIVE_EVENT.ordinal()] = 11;     // Catch: NoSuchFieldError -> L27
        L33:
            r3[OperationType.AD_VIEWER_REQUEST.ordinal()] = 12;     // Catch: NoSuchFieldError -> L28
        L15:
            $EnumSwitchMapping$0 = r3;
        }
    }

    public static final /* synthetic */ InitializationResponseOuterClass.RequestType access$getRequestUrlOverrideType(OperationType r3) {
        return getRequestUrlOverrideType(r3);
    }

    private static final InitializationResponseOuterClass.RequestType getRequestUrlOverrideType(OperationType r3) {
        switch(WhenMappings.$EnumSwitchMapping$0[r3.ordinal()]) {
            case 1: goto L27;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L21;
            case 6: goto L19;
            case 7: goto L17;
            case 8: goto L15;
            case 9: goto L13;
            case 10: goto L11;
            case 11: goto L9;
            case 12: goto L7;
            default: goto L4;
        };
    L4:
        return null;
    L7:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_AD_VIEWER;
    L9:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_OPERATIVE_EVENT;
    L11:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_DIAGNOSTIC_EVENT;
    L13:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_GET_TOKEN_EVENT;
    L15:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_LIFECYCLE_EVENT;
    L17:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_TRANSACTION_EVENT;
    L19:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_INITIALIZATION_COMPLETED;
    L21:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_PRIVACY_UPDATE;
    L23:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_AD_DATA_REFRESH;
    L25:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_AD_PLAYER_CONFIG;
    L27:
        return InitializationResponseOuterClass.RequestType.REQUEST_TYPE_AD;
    }
}
