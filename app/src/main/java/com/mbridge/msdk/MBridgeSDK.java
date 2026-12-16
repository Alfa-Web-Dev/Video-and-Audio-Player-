package com.mbridge.msdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AuthorityInfoBean;
import com.mbridge.msdk.foundation.controller.authoritycontroller.CallBackForDeveloper;
import com.mbridge.msdk.out.DeveloperTransferIdInfo;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.out.SDKInitStatusListener;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface MBridgeSDK {

    @Deprecated
    public static final enum PLUGIN_LOAD_STATUS extends Enum<PLUGIN_LOAD_STATUS> {
        private static final /* synthetic */ PLUGIN_LOAD_STATUS[] $VALUES = null;
        public static final PLUGIN_LOAD_STATUS COMPLETED = null;
        public static final PLUGIN_LOAD_STATUS INCOMPLETED = null;
        public static final PLUGIN_LOAD_STATUS INITIAL = null;

        private static /* synthetic */ PLUGIN_LOAD_STATUS[] $values() {
            return new PLUGIN_LOAD_STATUS[]{INITIAL, INCOMPLETED, COMPLETED};
        }

        static {
            INITIAL = new PLUGIN_LOAD_STATUS("INITIAL", 0);
            INCOMPLETED = new PLUGIN_LOAD_STATUS("INCOMPLETED", 1);
            COMPLETED = new PLUGIN_LOAD_STATUS("COMPLETED", 2);
            $VALUES = $values();
        }

        private PLUGIN_LOAD_STATUS(String r3, int r4) {
            super(r3, r4);
        }

        public static PLUGIN_LOAD_STATUS valueOf(String r3) {
            return (PLUGIN_LOAD_STATUS) Enum.valueOf(PLUGIN_LOAD_STATUS.class, r3);
        }

        public static PLUGIN_LOAD_STATUS[] values() {
            return (PLUGIN_LOAD_STATUS[]) $VALUES.clone();
        }
    }

    boolean getConsentStatus(Context r3);

    Map<String, String> getMBConfigurationMap(String r3, String r4);

    Map<String, String> getMBConfigurationMap(String r3, String r4, String r5);

    Map<String, String> getMBConfigurationMap(String r3, String r4, String r5, boolean r6);

    Map<String, String> getMBConfigurationMap(String r3, String r4, boolean r5);

    @Deprecated
    PLUGIN_LOAD_STATUS getStatus();

    @Deprecated
    void init(Map<String, String> r3, Application r4);

    @Deprecated
    void init(Map<String, String> r3, Application r4, SDKInitStatusListener r5);

    void init(Map<String, String> r3, Context r4);

    void init(Map<String, String> r3, Context r4, SDKInitStatusListener r5);

    @Deprecated
    void initAsync(Map<String, String> r3, Application r4);

    @Deprecated
    void initAsync(Map<String, String> r3, Application r4, SDKInitStatusListener r5);

    @Deprecated
    void initAsync(Map<String, String> r3, Context r4);

    @Deprecated
    void initAsync(Map<String, String> r3, Context r4, SDKInitStatusListener r5);

    void preload(Map<String, Object> r3);

    @Deprecated
    void preloadFrame(Map<String, Object> r3);

    void release();

    void setAllowAcquireIds(boolean r3);

    void setAllowTransferIdsIfLimit(boolean r3);

    void setConsentStatus(Context r3);

    void setConsentStatus(Context r3, int r4);

    void setConsentStatus(Context r3, OnCompletionListener r4);

    void setCoppaStatus(Context r3, boolean r4);

    void setDeveloperIds(DeveloperTransferIdInfo r3);

    void setDoNotTrackStatus(Context r3, boolean r4);

    @Deprecated
    void setDoNotTrackStatus(boolean r3);

    void setPlayVideoMute(int r3, int r4);

    @Deprecated
    void setThirdPartyFeatures(Map<String, Object> r3);

    void setUserPrivateInfoType(Context r3, String r4, int r5);

    @Deprecated
    void showUserPrivateInfoTips(Context r3, CallBackForDeveloper r4);

    void updateDialogWeakActivity(WeakReference<Activity> r3);

    AuthorityInfoBean userPrivateInfo(Context r3);
}
