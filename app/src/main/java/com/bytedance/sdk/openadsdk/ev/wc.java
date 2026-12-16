package com.bytedance.sdk.openadsdk.ev;

import android.content.Context;
import android.hardware.SensorEventListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    private SensorEventListener jdl;
    private Map<String, qam> lej;
    private WeakReference<qgq> nf;
    private SensorEventListener no;
    private Context qam;
    private SensorEventListener sh;
    private SensorEventListener wc;

    interface qam {
        JSONObject qam(JSONObject r3) throws Throwable;
    }

    public wc(qgq r3) {
        this.lej = new HashMap();
        this.sh = new AnonymousClass1(this);
        this.jdl = new AnonymousClass12(this);
        this.wc = new AnonymousClass23(this);
        this.no = new AnonymousClass34(this);
        this.qam = r3.qam();
        this.nf = new WeakReference(r3);
        lej();
    }

    static /* synthetic */ SensorEventListener jdl(wc r3) {
        return r3.jdl;
    }

    static /* synthetic */ Context lej(wc r3) {
        return r3.qam;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.ev.qam nf(wc r3) {
        return r3.jdl();
    }

    static /* synthetic */ SensorEventListener no(wc r3) {
        return r3.no;
    }

    static /* synthetic */ qgq qam(wc r3) {
        return r3.sh();
    }

    static /* synthetic */ SensorEventListener sh(wc r3) {
        return r3.sh;
    }

    static /* synthetic */ SensorEventListener wc(wc r3) {
        return r3.wc;
    }

    private com.bytedance.sdk.openadsdk.ev.qam jdl() {
        qgq r3 = sh();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.xp();
    }

    private void lej() {
        this.lej.put("adInfo", new AnonymousClass45(this));
        this.lej.put("appInfo", new AnonymousClass56(this));
        this.lej.put("playableSDKInfo", new AnonymousClass62(this));
        this.lej.put("subscribe_app_ad", new AnonymousClass63(this));
        this.lej.put("download_app_ad", new AnonymousClass64(this));
        this.lej.put("isViewable", new AnonymousClass2(this));
        this.lej.put("getVolume", new AnonymousClass3(this));
        this.lej.put("getScreenSize", new AnonymousClass4(this));
        this.lej.put("start_accelerometer_observer", new AnonymousClass5(this));
        this.lej.put("close_accelerometer_observer", new AnonymousClass6(this));
        this.lej.put("start_gyro_observer", new AnonymousClass7(this));
        this.lej.put("close_gyro_observer", new AnonymousClass8(this));
        this.lej.put("start_accelerometer_grativityless_observer", new AnonymousClass9(this));
        this.lej.put("close_accelerometer_grativityless_observer", new AnonymousClass10(this));
        this.lej.put("start_rotation_vector_observer", new AnonymousClass11(this));
        this.lej.put("close_rotation_vector_observer", new AnonymousClass13(this));
        this.lej.put("device_shake", new AnonymousClass14(this));
        this.lej.put("device_shake_short", new AnonymousClass15(this));
        this.lej.put("playable_style", new AnonymousClass16(this));
        this.lej.put("sendReward", new AnonymousClass17(this));
        this.lej.put("playableInteractionTriggered", new AnonymousClass18(this));
        this.lej.put("webview_time_track", new AnonymousClass19(this));
        this.lej.put("playable_event", new AnonymousClass20(this));
        this.lej.put("reportAd", new AnonymousClass21(this));
        this.lej.put(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, new AnonymousClass22(this));
        this.lej.put("openAdLandPageLinks", new AnonymousClass24(this));
        this.lej.put("get_viewport", new AnonymousClass25(this));
        this.lej.put("jssdk_load_finish", new AnonymousClass26(this));
        this.lej.put("playable_material_render_result", new AnonymousClass27(this));
        this.lej.put("detect_change_playable_click", new AnonymousClass28(this));
        this.lej.put("check_camera_permission", new AnonymousClass29(this));
        this.lej.put("check_external_storage", new AnonymousClass30(this));
        this.lej.put("playable_open_camera", new AnonymousClass31(this));
        this.lej.put("playable_pick_photo", new AnonymousClass32(this));
        this.lej.put("playable_download_media_in_photos", new AnonymousClass33(this));
        this.lej.put("playable_preventTouchEvent", new AnonymousClass35(this));
        this.lej.put("playable_settings_info", new AnonymousClass36(this));
        this.lej.put("playable_load_main_scene", new AnonymousClass37(this));
        this.lej.put("playable_enter_section", new AnonymousClass38(this));
        this.lej.put("playable_end", new AnonymousClass39(this));
        this.lej.put("playable_finish_play_playable", new AnonymousClass40(this));
        this.lej.put("playable_transfrom_module_show", new AnonymousClass41(this));
        this.lej.put("playable_transfrom_module_change_color", new AnonymousClass42(this));
        this.lej.put("playable_set_scroll_rect", new AnonymousClass43(this));
        this.lej.put("playable_click_area", new AnonymousClass44(this));
        this.lej.put("playable_real_play_start", new AnonymousClass46(this));
        this.lej.put("playable_material_first_frame_show", new AnonymousClass47(this));
        this.lej.put("playable_stuck_check_pong", new AnonymousClass48(this));
        this.lej.put("playable_material_adnormal_mask", new AnonymousClass49(this));
        this.lej.put("playable_long_press_panel", new AnonymousClass50(this));
        this.lej.put("playable_alpha_player_play", new AnonymousClass51(this));
        this.lej.put("playable_transfrom_module_highlight", new AnonymousClass52(this));
        this.lej.put("playable_send_click_event", new AnonymousClass53(this));
        this.lej.put("playable_query_media_permission_declare", new AnonymousClass54(this));
        this.lej.put("playable_query_media_permission_enable", new AnonymousClass55(this));
        this.lej.put("playable_apply_media_permission", new AnonymousClass57(this));
        this.lej.put("playable_start_kws", new AnonymousClass58(this));
        this.lej.put("playable_close_kws", new AnonymousClass59(this));
        this.lej.put("playable_video_preload_task_add", new AnonymousClass60(this));
        this.lej.put("playable_video_preload_task_cancel", new AnonymousClass61(this));
    }

    private qgq sh() {
        WeakReference<qgq> r3 = this.nf;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    public void nf() {
        nih.qam(this.qam, this.sh);
        nih.qam(this.qam, this.jdl);
        nih.qam(this.qam, this.wc);
        nih.qam(this.qam, this.no);
    }

    public Set<String> qam() {
        return this.lej.keySet();
    }

    public JSONObject qam(String r4, JSONObject r5) {
        qam r6 = this.lej.get(r4);     // Catch: Throwable -> L6
        if (r6 != null) goto L9;
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L6
        r7.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, -1);     // Catch: Throwable -> L6
        return r7;
    L9:
        return r6.qam(r5);
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKqWfVPhRWnLQ==", "UuA7mgi5", 1180);
        no.qam("PlayableJsBridge", "invoke error", th);
        return null;
    }
}
