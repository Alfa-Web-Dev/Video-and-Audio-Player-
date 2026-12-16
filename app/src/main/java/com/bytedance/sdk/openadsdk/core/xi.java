package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: loaded from: classes3.dex */
public class xi {
    public static String qam(int r4) {
        if (r4 == (-16)) goto L187;
        if (r4 == (-15)) goto L185;
        if (r4 != 117) goto L9;
        return "dynamic1 render time_out";
    L9:
        if (r4 != 118) goto L11;
        return "dynamic1 render error";
    L11:
        if (r4 != 127) goto L13;
        return "dynamic2 render time_out";
    L13:
        if (r4 != 128) goto L15;
        return "dynamic2 render error";
    L15:
        if (r4 != 137) goto L17;
        return "ugen render time_out";
    L17:
        if (r4 != 138) goto L19;
        return "ugen render error";
    L19:
        if (r4 == 201) goto L171;
        if (r4 == 202) goto L169;
        switch(r4) {
            case -100: goto L167;
            case 113: goto L164;
            case 123: goto L162;
            case 133: goto L160;
            case 20001: goto L159;
            case 40000: goto L157;
            case 40001: goto L155;
            case 40002: goto L153;
            case 40003: goto L151;
            case 40004: goto L149;
            case 40005: goto L147;
            case 40006: goto L145;
            case 40007: goto L143;
            case 40008: goto L141;
            case 40009: goto L139;
            case 40010: goto L137;
            case 40011: goto L135;
            case 40012: goto L133;
            case 40013: goto L131;
            case 40014: goto L129;
            case 40015: goto L127;
            case 40016: goto L125;
            case 40017: goto L133;
            case 40018: goto L123;
            case 40019: goto L121;
            case 40020: goto L119;
            case 40021: goto L117;
            case 40022: goto L115;
            case 40023: goto L113;
            case 40024: goto L111;
            case 40026: goto L109;
            case 40028: goto L107;
            case 40034: goto L105;
            case 40042: goto L103;
            case 40060: goto L100;
            case 50001: goto L99;
            case 60001: goto L97;
            case 60002: goto L95;
            case 60007: goto L93;
            default: goto L23;
        };
    L23:
        switch(r4) {
            case -12: goto L91;
            case -11: goto L89;
            case -10: goto L87;
            case -9: goto L85;
            case -8: goto L83;
            case -7: goto L81;
            case -6: goto L79;
            case -5: goto L77;
            case -4: goto L75;
            case -3: goto L73;
            case -2: goto L71;
            case -1: goto L69;
            default: goto L24;
        };
    L24:
        switch(r4) {
            case 101: goto L67;
            case 102: goto L65;
            case 103: goto L63;
            case 104: goto L61;
            case 105: goto L59;
            case 106: goto L57;
            case 107: goto L55;
            case 108: goto L53;
            case 109: goto L51;
            default: goto L26;
        };
    L26:
        switch(r4) {
            case 10002: goto L48;
            case 10003: goto L46;
            case 10004: goto L44;
            case 10005: goto L42;
            case 10006: goto L40;
            case 10007: goto L39;
            case 10008: goto L37;
            case 10009: goto L34;
            default: goto L27;
        };
    L27:
        switch(r4) {
            case 40052: goto L33;
            case 40053: goto L30;
            default: goto L29;
        };
    L30:
        return "The material meta data was incorrect.";
    L29:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_unknow");
    L33:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_empty_content");
    L34:
        return "Pangle SDK has disable,Please do not use PAGSdk.setSdkDisable";
    L40:
        return "Adx id not allow request,Please check adx id";
    L42:
        return "Token enable is invalid";
    L44:
        return "Not allowed PAConsent value, please set 0 or 1";
    L46:
        return "resource error";
    L48:
        return "load time out";
    L37:
        return "The user compliance status verification is incomplete or has failed-(" + com.bytedance.sdk.openadsdk.core.nih.nf.qam().qgq() + ")";
    L39:
        return "Pangle SDK does not provide advertising services for child users-(" + System.currentTimeMillis() + "-" + com.bytedance.sdk.openadsdk.core.nih.nf.qam().mug() + ")";
    L51:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_template_load_fail");
    L53:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_reder_ad_load_timeout");
    L55:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_fail_timeout");
    L57:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_fail_unknown");
    L59:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_fail_template_parse_error");
    L61:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_fail_meta_invalid");
    L63:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_diff_template_invalid");
    L65:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_main_template_invalid");
    L67:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_render_render_parse_error");
    L69:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_parse_fail");
    L71:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_net_error");
    L73:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_no_ad_parse");
    L75:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_ad_data_error");
    L77:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_banner_ad_load_image_error");
    L79:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_insert_ad_load_image_error");
    L81:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_splash_ad_load_image_error");
    L83:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_frequent_call_erroe");
    L85:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_request_body_error");
    L87:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_splash_cache_parse_error");
    L89:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_splash_cache_expired_error");
    L91:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_splash_not_have_cache_error");
    L100:
        return "Appid is not registered on pangle media platform";
    L160:
        return "ugen parse error";
    L162:
        return "dynamic2 parse error";
    L164:
        return "dynamic1 parse error";
    L93:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_verify_reward");
    L95:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_code_click_event_error");
    L97:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_ror_code_show_event_error");
    L99:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_sys_error");
    L103:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_interstitial_version");
    L105:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_bidding_type");
    L107:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_update_version");
    L109:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_device_ip");
    L111:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_union_sdk_too_old");
    L113:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_union_os_error");
    L115:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_origin_ad_error");
    L117:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_apk_sign_check_error");
    L119:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_new_register_limit");
    L121:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_adtype_differ");
    L123:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_package_name");
    L125:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_slot_id_app_id_differ");
    L127:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_request_invalid");
    L129:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_redirect");
    L131:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_splash_ad_type");
    L133:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_access_method_pass");
    L135:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_ad_type");
    L137:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_media_type");
    L139:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_media_id");
    L141:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_image_size");
    L143:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_code_adcount_error");
    L145:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_adslot_id_error");
    L147:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_adslot_size_empty");
    L149:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_adslot_empty");
    L151:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_wap_empty");
    L153:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_app_empty");
    L155:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_request_pb_error");
    L157:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_content_type");
    L159:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_no_ad");
    L167:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_init_setting_config_not_complete");
    L169:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_load_creative_icon_error");
    L171:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_load_creative_icon_response_error");
    L185:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_lack_android_manifest_configuration");
    L187:
        return com.bytedance.sdk.component.utils.ev.qam(xp.qam(), "tt_error_ad_able_false_msg");
    L188:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fvw/mhGfZsOF", "Vus+hgK7bA==", 311);
        return "";
    }
}
