package com.tiktok.appevents.edp;

import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.JSON;
import com.tiktok.util.TTUtil;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class EDPConfig {
    public static final String DEFAULT_SENSIG_FILTERING_REGEX_LIST = "([a-zA-Z0-9._-]+@[a-zA-Z0-9._-]+\\.[a-zA-Z0-9._-]+)|(\\+?0?86-?)?1[3-9]\\d{9}|(\\+\\d{1,2}\\s?)?\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4}";
    public static volatile Set<String> button_black_list = null;
    public static volatile boolean enable_app_launch_track = false;
    public static volatile boolean enable_click_track = false;
    public static volatile boolean enable_page_show_track = false;
    public static volatile boolean enable_pay_show_track = false;
    public static volatile boolean enable_sdk = false;
    public static volatile boolean enable_webview_request_track = false;
    public static volatile int page_detail_upload_deep_count = 12;
    public static volatile double report_frequency_control = 1.0d;
    public static volatile String sensig_filtering_regex_list;
    public static volatile int sensig_filtering_regex_version;
    public static volatile double time_diff_frequency_control;

    public interface ConfigConst {
        public static final String BUTTON_BLACK_LIST = "button_black_list";
        public static final String EDP_NATIVE_SDK_CONFIG = "enhanced_data_postback_native_config";
        public static final String EDP_UNITY_SDK_CONFIG = "enhanced_data_postback_unity_config";
        public static final String ENABLE_APP_LAUNCH_TRACK = "enable_app_launch_track";
        public static final String ENABLE_CLICK_TRACK = "enable_click_track";
        public static final String ENABLE_PAGE_SHOW_TRACK = "enable_page_show_track";
        public static final String ENABLE_PAY_SHOW_TRACK = "enable_pay_show_track";
        public static final String ENABLE_SDK = "enable_sdk";
        public static final String ENABLE_WEBVIEW_REQUEST_TRACK = "enable_webview_request_track";
        public static final String PAGE_DETAIL_UPLOAD_DEEP_COUNT = "page_detail_upload_deep_count";
        public static final String REPORT_FREQUENCY_CONTROL = "report_frequency_control";
        public static final String SENSIG_FILTERING_REGEX_LIST = "sensig_filtering_regex_list";
        public static final String SENSIG_FILTERING_REGEX_VERSION = "sensig_filtering_regex_version";
        public static final String TIME_DIFF_FREQUENCY_CONTROL = "time_diff_frequency_control";
    }

    static {
        button_black_list = new HashSet();
        sensig_filtering_regex_list = DEFAULT_SENSIG_FILTERING_REGEX_LIST;
        sensig_filtering_regex_version = 0;
    }

    public EDPConfig() {
    }

    public static void optConfig(JSONObject r6) {
        if (r6 == null) goto L60;
        enable_sdk = JSON.getBoolean(r6, ConfigConst.ENABLE_SDK, false);     // Catch: Throwable -> L50
        boolean r3 = true;
        if (enable_sdk == true) goto L7;
    L9:
        boolean r4 = false;
    L10:
        enable_app_launch_track = r4;     // Catch: Throwable -> L50
        if (enable_sdk == true) goto L13;
    L15:
        boolean r5 = false;
    L16:
        enable_page_show_track = r5;     // Catch: Throwable -> L50
        if (enable_sdk == true) goto L19;
    L21:
        boolean r7 = false;
    L22:
        enable_click_track = r7;     // Catch: Throwable -> L50
        if (enable_sdk == true) goto L25;
    L27:
        boolean r8 = false;
    L28:
        enable_webview_request_track = r8;     // Catch: Throwable -> L50
        if (enable_sdk == true) goto L31;
    L33:
        r3 = false;
    L34:
        enable_pay_show_track = r3;     // Catch: Throwable -> L50
        page_detail_upload_deep_count = JSON.getInt(r6, ConfigConst.PAGE_DETAIL_UPLOAD_DEEP_COUNT, 0);     // Catch: Throwable -> L50
        time_diff_frequency_control = JSON.getDouble(r6, ConfigConst.TIME_DIFF_FREQUENCY_CONTROL, 0.0d);     // Catch: Throwable -> L50
        report_frequency_control = JSON.getDouble(r6, ConfigConst.REPORT_FREQUENCY_CONTROL, 0.0d);     // Catch: Throwable -> L50
        JSONArray r9 = JSON.getJsonArray(r6, ConfigConst.BUTTON_BLACK_LIST);     // Catch: Throwable -> L50
        button_black_list.clear();     // Catch: Throwable -> L50
        if (r9 == null) goto L43;
        int r10 = r9.length();     // Catch: Throwable -> L50
        int r11 = 0;
    L38:
        if (r11 >= r10) goto L43;
        String r12 = r9.getString(r11);     // Catch: Throwable -> L49
        if (TextUtils.isEmpty(r12) == true) goto L42;
        button_black_list.add(r12);     // Catch: Throwable -> L49
    L42:
        r11 = r11 + 1;
    L43:
        JSONArray r13 = JSON.getJsonArray(r6, ConfigConst.SENSIG_FILTERING_REGEX_LIST);     // Catch: Throwable -> L50
        if (r13 == null) goto L58;
        String r14 = r13.getString(0);     // Catch: Throwable -> L50
        if (TextUtils.isEmpty(r14) == true) goto L59;
        sensig_filtering_regex_list = r14;     // Catch: Throwable -> L50
        sensig_filtering_regex_version = JSON.getInt(r6, ConfigConst.SENSIG_FILTERING_REGEX_VERSION);     // Catch: Throwable -> L50
        TTUtil.setSensigInfo(TikTokBusinessSdk.getApplicationContext(), new Sensig(sensig_filtering_regex_version, sensig_filtering_regex_list));     // Catch: Throwable -> L50
        return;
    L59:
        return;
    L58:
        return;
    L31:
        if (JSON.getBoolean(r6, ConfigConst.ENABLE_PAY_SHOW_TRACK, false) == false) goto L33;
    L25:
        if (JSON.getBoolean(r6, ConfigConst.ENABLE_WEBVIEW_REQUEST_TRACK, false) == false) goto L27;
        r8 = true;
        goto L28
    L19:
        if (JSON.getBoolean(r6, ConfigConst.ENABLE_CLICK_TRACK, false) == false) goto L21;
        r7 = true;
        goto L22
    L13:
        if (JSON.getBoolean(r6, ConfigConst.ENABLE_PAGE_SHOW_TRACK, false) == false) goto L15;
        r5 = true;
        goto L16
    L7:
        if (JSON.getBoolean(r6, ConfigConst.ENABLE_APP_LAUNCH_TRACK, false) == false) goto L9;
        r4 = true;
    L61:
        return;
    }
}
