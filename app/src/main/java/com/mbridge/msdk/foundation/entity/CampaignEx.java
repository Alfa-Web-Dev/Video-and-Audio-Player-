package com.mbridge.msdk.foundation.entity;

import android.net.Uri;
import android.text.TextUtils;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class CampaignEx extends DomainCampaignEx {
    public static final int CAMPAIN_NV_T2_VALUE_3 = 3;
    public static final int CAMPAIN_NV_T2_VALUE_4 = 4;
    public static final String CLICKMODE_ON = "5";
    public static final int CLICK_TIMEOUT_INTERVAL_DEFAULT_VALUE = 2;
    public static final int C_UA_DEFAULT_VALUE = 1;
    private static final int DEFAULT_READY_RATE = 100;
    public static final String ENDCARD_URL = "endcard_url";
    public static final int FLAG_DEFAULT_SPARE_OFFER = -1;
    public static final int FLAG_IS_SPARE_OFFER = 1;
    public static final int FLAG_NOT_SPARE_OFFER = 0;
    public static final int IMP_UA_DEFAULT_VALUE = 1;
    public static final int IV_RV_DEFAULT_PROGRESS_BAR_SHOW_STATE = 0;
    public static final int IV_RV_DEFAULT_USE_SKIP_TIME = 0;
    public static final String JSON_AD_IMP_KEY = "sec";
    public static final String JSON_AD_IMP_VALUE = "url";
    public static final String JSON_KEY_AAB = "aab";
    public static final String JSON_KEY_ADVIMP = "adv_imp";
    public static final String JSON_KEY_AD_AKS = "aks";
    public static final String JSON_KEY_AD_AL = "al";
    public static final String JSON_KEY_AD_HTML = "ad_html";
    public static final String JSON_KEY_AD_K = "k";
    public static final String JSON_KEY_AD_MP = "mp";
    public static final String JSON_KEY_AD_Q = "q";
    public static final String JSON_KEY_AD_R = "r";
    public static final String JSON_KEY_AD_SOURCE_ID = "ad_source_id";
    public static final String JSON_KEY_AD_TMP_IDS = "tmp_ids";
    public static final String JSON_KEY_AD_TRACKING_DROPOUT_TRACK = "dropout_track";
    public static final String JSON_KEY_AD_TRACKING_IMPRESSION_T2 = "impression_t2";
    public static final String JSON_KEY_AD_TRACKING_PLYCMPT_TRACK = "plycmpt_track";
    public static final String JSON_KEY_AD_URL_LIST = "ad_url_list";
    public static final String JSON_KEY_AD_ZIP = "ad_tpl_url";
    public static final String JSON_KEY_APP_SIZE = "app_size";
    public static final String JSON_KEY_AUTO_SHOW_MINI_CARD = "auto_mc";
    public static final String JSON_KEY_BANNER_HTML = "banner_html";
    public static final String JSON_KEY_BANNER_URL = "banner_url";
    public static final String JSON_KEY_BTY = "ctype";
    public static final String JSON_KEY_CAMPAIGN_UNITID = "unitId";
    public static final String JSON_KEY_CLICK_INTERVAL = "c_ct";
    public static final String JSON_KEY_CLICK_MODE = "click_mode";
    public static final String JSON_KEY_CLICK_TIMEOUT_INTERVAL = "c_toi";
    public static final String JSON_KEY_CLICK_URL = "click_url";
    public static final String JSON_KEY_CREATIVE_ID = "creative_id";
    public static final String JSON_KEY_CTA_TEXT = "ctatext";
    public static final String JSON_KEY_C_C_TIME = "c_c_time";
    public static final String JSON_KEY_C_UA = "c_ua";
    public static final String JSON_KEY_DEEP_LINK_URL = "deep_link";
    public static final String JSON_KEY_DESC = "desc";
    public static final String JSON_KEY_ECPPV = "encrypt_ecppv";
    public static final String JSON_KEY_EC_CREATIVE_ID = "ec_crtv_id";
    public static final String JSON_KEY_EC_TEMP_ID = "ec_temp_id";
    public static final String JSON_KEY_ENCRYPT_PRICE = "encrypt_p";
    public static final String JSON_KEY_ENDCARD_CLICK = "endcard_click_result";
    public static final String JSON_KEY_EXT_DATA = "ext_data";
    public static final String JSON_KEY_FAC = "fac";
    public static final String JSON_KEY_FCA = "fca";
    public static final String JSON_KEY_FCB = "fcb";
    public static final String JSON_KEY_FLB = "flb";
    public static final String JSON_KEY_FLB_SKIP_TIME = "flb_skiptime";
    public static final String JSON_KEY_GIF_URL = "gif_url";
    public static final String JSON_KEY_GUIDELINES = "guidelines";
    public static final String JSON_KEY_HASMBTPLMARK = "hasMBTplMark";
    public static final String JSON_KEY_HB = "hb";
    public static final String JSON_KEY_ICON_URL = "icon_url";
    public static final String JSON_KEY_ID = "id";
    public static final String JSON_KEY_IMAGE_SIZE = "image_size";
    public static final String JSON_KEY_IMAGE_URL = "image_url";
    public static final String JSON_KEY_IMPRESSION_URL = "impression_url";
    public static final String JSON_KEY_IMP_REPORT_TYPE = "imp_report_type";
    public static final String JSON_KEY_IMP_UA = "imp_ua";
    public static final String JSON_KEY_JM_PD = "jm_pd";
    public static final String JSON_KEY_LANDING_TYPE = "landing_type";
    public static final String JSON_KEY_LINK_TYPE = "link_type";
    public static final String JSON_KEY_LOCAL_REQUEST_ID = "local_rid";
    public static final String JSON_KEY_MAITVE = "maitve";
    public static final String JSON_KEY_MAITVESRC = "maitve_src";
    public static final String JSON_KEY_MRAID = "mraid";
    public static final String JSON_KEY_MRAIDFORH5 = "mraid_src";
    public static final String JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T = "adspace_t";
    public static final String JSON_KEY_NEW_INTERSTITIAL_CBD = "cbd";
    public static final String JSON_KEY_NEW_INTERSTITIAL_VST = "vst";
    public static final String JSON_KEY_NOTICE_URL = "notice_url";
    public static final String JSON_KEY_NUMBER_RATING = "number_rating";
    public static final String JSON_KEY_NV_T2 = "nv_t2";
    public static final String JSON_KEY_OFFER_TYPE = "offer_type";
    public static final String JSON_KEY_PACKAGE_NAME = "package_name";
    public static final String JSON_KEY_PLCT = "plct";
    public static final String JSON_KEY_PLCTB = "plctb";
    public static final String JSON_KEY_PRIVACY_URL = "privacy_url";
    public static final String JSON_KEY_PROG_BAR = "prog_bar";
    public static final String JSON_KEY_PV_URLS = "pv_urls";
    public static final String JSON_KEY_READY_RATE = "ready_rate";
    public static final String JSON_KEY_RETARGET_OFFER = "retarget_offer";
    public static final String JSON_KEY_RETARGET_TYPE = "rtins_type";
    public static final String JSON_KEY_REWARD_AMOUNT = "reward_amount";
    public static final String JSON_KEY_REWARD_NAME = "reward_name";
    public static final String JSON_KEY_REWARD_PLUS = "rw_pl";
    public static final String JSON_KEY_REWARD_TEMPLATE = "rv";
    public static final String JSON_KEY_REWARD_VIDEO_MD5 = "md5_file";
    public static final String JSON_KEY_RS_IGNORE_CHECK_RULE = "rs_ignc_r";
    public static final String JSON_KEY_SHOW_MINI_CARD_DELAY_TIME = "mc_trig_t";
    public static final String JSON_KEY_STAR = "rating";
    public static final String JSON_KEY_ST_IEX = "iex";
    public static final String JSON_KEY_ST_TS = "ts";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_TIMESTAMP = "timestamp";
    public static final String JSON_KEY_TITLE = "title";
    public static final String JSON_KEY_TOKEN_RULE = "token_r";
    public static final String JSON_KEY_TP_OFFER = "tp_offer";
    public static final String JSON_KEY_T_IMP = "t_imp";
    public static final String JSON_KEY_USER_ACTIVATION = "user_activation";
    public static final String JSON_KEY_USE_SKIP_TIME = "use_skip_time";
    public static final String JSON_KEY_VCN = "vcn";
    public static final String JSON_KEY_VIDEO_CHECK_TYPE = "vck_t";
    public static final String JSON_KEY_VIDEO_COMPLETE_TIME = "view_com_time";
    public static final String JSON_KEY_VIDEO_CREATIVE_ID = "vid_crtv_id";
    public static final String JSON_KEY_VIDEO_CTN_TYPE = "vctn_t";
    public static final String JSON_KEY_VIDEO_LENGTHL = "video_length";
    public static final String JSON_KEY_VIDEO_RESOLUTION = "video_resolution";
    public static final String JSON_KEY_VIDEO_SIZE = "video_size";
    public static final String JSON_KEY_VIDEO_URL = "video_url";
    public static final String JSON_KEY_WATCH_MILE = "watch_mile";
    public static final String JSON_KEY_WITHOUT_INSTALL_CHECK = "wtick";
    public static final String JSON_NATIVE_VIDEO_AD_TRACKING = "ad_tracking";
    public static final String JSON_NATIVE_VIDEO_CLICK = "click";
    public static final String JSON_NATIVE_VIDEO_CLOSE = "close";
    public static final String JSON_NATIVE_VIDEO_COMPLETE = "complete";
    public static final String JSON_NATIVE_VIDEO_ENDCARD = "endcard";
    public static final String JSON_NATIVE_VIDEO_ENDCARD_SHOW = "endcard_show";
    public static final String JSON_NATIVE_VIDEO_ERROR = "error";
    public static final String JSON_NATIVE_VIDEO_FIRST_QUARTILE = "first_quartile";
    public static final String JSON_NATIVE_VIDEO_MIDPOINT = "midpoint";
    public static final String JSON_NATIVE_VIDEO_MUTE = "mute";
    public static final String JSON_NATIVE_VIDEO_PAUSE = "pause";
    public static final String JSON_NATIVE_VIDEO_PLAY_PERCENTAGE = "play_percentage";
    public static final String JSON_NATIVE_VIDEO_RESUME = "resume";
    public static final String JSON_NATIVE_VIDEO_START = "start";
    public static final String JSON_NATIVE_VIDEO_THIRD_QUARTILE = "third_quartile";
    public static final String JSON_NATIVE_VIDEO_UNMUTE = "unmute";
    public static final String JSON_NATIVE_VIDEO_VIDEO_CLICK = "video_click";
    public static final String JSON_NATIVE_VIDOE_IMPRESSION = "impression";
    public static final String KEY_ACTIVITY_CHECK_SWITCH = "ac_s";
    public static final String KEY_ACTIVITY_PATH_AND_NAME = "ac";
    public static final String KEY_ADCHOICE = "adchoice";
    public static final String KEY_AD_TYPE = "ad_type";
    public static final String KEY_CLICK_TEMP_SOURCE = "click_temp_source";
    public static final String KEY_EC_TEMP_DISPLAY_TYPE = "ec_temp_display_type";
    public static final String KEY_IA_CACHE = "ia_cache";
    public static final String KEY_IA_EXT1 = "ia_ext1";
    public static final String KEY_IA_EXT2 = "ia_ext2";
    public static final String KEY_IA_ICON = "ia_icon";
    public static final String KEY_IA_ORI = "ia_ori";
    public static final String KEY_IA_RST = "ia_rst";
    public static final String KEY_IA_URL = "ia_url";
    public static final String KEY_IS_CMPT_ENTRY = "cmpt=1";
    public static final String KEY_IS_DOWNLOAD = "is_download_zip";
    public static final String KEY_LOCAL_ALLOW_TRACK_CLICK = "latc";
    public static final String KEY_LOCAL_CHECK_STATE = "lcs";
    public static final String KEY_OC_TIME = "oc_time";
    public static final String KEY_OC_TYPE = "oc_type";
    public static final String KEY_OMID = "omid";
    public static final String KEY_PLAY_TEMP_DISPLAY_TYPE = "play_temp_display_type";
    public static final String KEY_SECOND_FILTER_AD_SHOW_CALL_STATE = "f_a_s_c_s";
    public static final String KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE = "f_a_v_c_s";
    public static final String KEY_SECOND_REQUEST_CALLBACK_STATE = "i_s_c_t";
    public static final String KEY_SECOND_REQUEST_INDEX = "r_index";
    public static final String KEY_SECOND_SHOW_INDEX = "s_show_index";
    public static final String KEY_SHOW_INDEX = "show_index";
    public static final String KEY_SHOW_TYPE = "show_type";
    public static final String KEY_TRIGGER_CLICK_SOURCE = "trigger_click_source";
    public static final String KEY_T_LIST = "t_list";
    public static final int LANDING_TYPE_VALUE_OPEN_BROWSER = 1;
    public static final int LANDING_TYPE_VALUE_OPEN_GP_BY_PACKAGE = 3;
    public static final int LANDING_TYPE_VALUE_OPEN_WEBVIEW = 2;
    public static final int LINK_TYPE_1 = 1;
    public static final int LINK_TYPE_2 = 2;
    public static final int LINK_TYPE_3 = 3;
    public static final int LINK_TYPE_4 = 4;
    public static final int LINK_TYPE_8 = 8;
    public static final int LINK_TYPE_9 = 9;
    public static final int LINK_TYPE_MINI_PROGRAM = 12;
    public static final int NEW_INTERSTITIAL_DEFAULT_AD_SPACE_T = 1;
    public static final int NEW_INTERSTITIAL_DEFAULT_CBD = -2;
    public static final int NEW_INTERSTITIAL_DEFAULT_VST = -2;
    public static final String PLAYABLE_ADS_WITHOUT_VIDEO = "playable_ads_without_video";
    public static final int PLAYABLE_ADS_WITHOUT_VIDEO_DEFAULT = 1;
    public static final int PLAYABLE_ADS_WITHOUT_VIDEO_ENDCARD = 2;
    public static final String PRIVACY_BUTTON_VIDEO_TEMPLATE_SWITCH = "show_privacy_btn";
    public static final int RETAR_GETING_IS = 1;
    public static final int RETAR_GETING_NOT = 2;
    public static final int RTINS_TYPE_DONE = 1;
    public static final int RTINS_TYPE_NOT_DONE = 2;
    public static final String TAG = "CampaignEx";
    public static final String URL_KEY_EXP_IDS = "exp_ids";
    public static final String VIDEO_END_TYPE = "video_end_type";
    public static final int VIDEO_END_TYPE_BROWSER = 5;
    public static final int VIDEO_END_TYPE_DEFAULT = 2;
    public static final int VIDEO_END_TYPE_FINISH = 1;
    public static final int VIDEO_END_TYPE_NATIVE = 100;
    public static final int VIDEO_END_TYPE_REULSE = 2;
    public static final int VIDEO_END_TYPE_VAST = 3;
    public static final int VIDEO_END_TYPE_WEBVIEW = 4;
    private static final long serialVersionUID = 1;
    private String CMPTEntryUrl;
    private AabEntity aabEntity;
    private String ac;
    private int ac_s;
    private String adHtml;
    private int adSpaceT;
    private int adType;
    private String adZip;
    private String ad_url_list;
    private a adchoice;
    private String advImp;
    private HashMap<String, String> aks;
    private String al;
    private int autoShowStoreMiniCard;
    private String bannerHtml;
    private String bannerUrl;
    private String bidToken;
    private int bty;
    private int cUA;
    private long cVersionCode;
    private int cacheLevel;
    private boolean campaignIsFiltered;
    private String campaignUnitId;
    private boolean canStart2C1Anim;
    private boolean canStartMoreOfferAnim;
    private long candidateCacheTime;
    private int cbd;
    private int cbt;
    private int clickInterval;
    private int clickTempSource;
    private int clickTimeOutInterval;
    private int clickType;
    private String clickURL;
    private String click_mode;
    private long creativeId;
    private String deepLinkUrl;
    private int dynamicTempCode;
    private long ecCrtvId;
    private long ecTemplateId;
    private String ecppv;
    private String encryptPrice;
    private String endScreenUrl;
    private int endcard_click_result;
    private String endcard_url;
    private String expIds;
    private String ext_data;
    private int fac;
    private int fca;
    private int fcb;
    private int filterAdsShowCallState;
    private int filterAdsVideoCallState;
    private int filterCallBackState;
    private int flb;
    private int flbSkipTime;
    private String gifUrl;
    private String guidelines;
    private boolean hasMBTplMark;
    private boolean hasReportAdTrackPause;
    private String htmlUrl;
    private String ia_ext1;
    private String ia_ext2;
    private int iex;
    private String imageSize;
    private int impReportType;
    private int impUA;
    private String impressionURL;
    private String interactiveCache;
    private int isAddSuccesful;
    private boolean isBidCampaign;
    private boolean isCallBackImpression;
    private boolean isCallbacked;
    private int isClick;
    private int isDeleted;
    private int isDownLoadZip;
    private boolean isDynamicView;
    private boolean isECTemplateRenderSucc;
    private boolean isMraid;
    private boolean isReady;
    private boolean isReport;
    private boolean isReportClick;
    public boolean isRewardPopViewShowed;
    private boolean isTemplateRenderSucc;
    private int isTimeoutCheckVideoStatus;
    private int jmPd;
    private JumpLoaderResult jumpResult;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f53548k;
    private String keyIaIcon;
    private int keyIaOri;
    private int keyIaRst;
    private String keyIaUrl;
    private String label;
    private String landingType;
    private int linkType;
    private int loadTimeoutState;
    private int localAllowTrackClick;
    private int localCheckShow;
    private String localRequestId;
    public boolean mMoreOfferImpShow;
    private int maitve;
    private String maitve_src;
    private b mediaViewHolder;
    private String mof_template_url;
    private int mof_tplid;
    private String moreOfferJsonData;
    private String mp;
    private String mraid;
    private String n_lrid;
    private String n_rid;
    private j nativeVideoTracking;
    private String nativeVideoTrackingString;
    private String netAddress;
    private String noticeUrl;
    private int nscpt;
    private int nvT2;
    private int oc_time;
    private int oc_type;
    private int offerType;
    private String omid;
    private String onlyImpressionURL;
    private String pkgSource;
    private String placementId;
    private int playable_ads_without_video;
    private long plct;
    private long plctb;
    private int privacyButtonTemplateVisibility;
    private String privacyUrl;
    private int progressBarShow;
    private List<String> pv_urls;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f53549q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f53550r;
    private int readyState;
    private int ready_rate;
    private String reasond;
    private String req_ext_data;
    private String requestId;
    private String requestIdNotice;
    private int retarget_offer;
    private int rewardAmount;
    private int rewardPlayStatus;
    public RewardPlus rewardPlus;
    private c rewardTemplateMode;
    private String reward_name;
    private ArrayList<Integer> rsIgnoreCheckRule;
    private int rtinsType;
    private int secondRequestIndex;
    private int secondShowIndex;
    private int showCount;
    private int showIndex;
    private int showStoreMiniCardDelayTime;
    private int showType;
    private int spareOfferFlag;
    private int t_imp;
    private String t_list;
    private int tab;
    private int template;
    private int tokenRule;
    private int tpOffer;
    private int trackingTcpPort;
    private int triggerClickSource;
    private long ts;
    private int typed;
    private int useSkipTime;
    private boolean userActivation;
    private int vcn;
    private long vidCrtvId;
    private int videoCheckType;
    private int videoCompleteTime;
    private int videoCtnType;
    public String videoMD5Value;
    private int videoPlayProgress;
    private String videoResolution;
    private int videoSize;
    private String videoUrlEncode;
    private int video_end_type;
    private int vst;
    private int watchMile;
    private int wtick;

    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f53551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f53552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f53553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f53554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f53555e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f53556f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f53557g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f53558h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f53559i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f53560j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f53561k;

        public a() {
            this.f53551a = "";
            this.f53552b = "";
            this.f53553c = "";
            this.f53554d = "";
            this.f53555e = "";
            this.f53556f = 0;
            this.f53557g = 0;
            this.f53558h = "";
            this.f53559i = "";
            this.f53560j = "";
            this.f53561k = "";
        }

        public static a a(JSONObject r3) {
            a r4 = null;
            if (r3 != null) goto L24;
        L23:
            return r4;
        L24:
            a r5 = new a();     // Catch: Throwable -> L13 Exception -> L15
        L26:
            r5.f(r3.optString("adchoice_icon"));     // Catch: Throwable -> L7 Exception -> L9
            r5.g(r3.optString("adchoice_link"));     // Catch: Throwable -> L7 Exception -> L9
            String r6 = r3.optString("adchoice_size");     // Catch: Throwable -> L7 Exception -> L9
            r5.h(r6);     // Catch: Throwable -> L7 Exception -> L9
            r5.d(r3.optString("ad_logo_link"));     // Catch: Throwable -> L7 Exception -> L9
            r5.i(r3.optString("adv_logo"));     // Catch: Throwable -> L7 Exception -> L9
            r5.j(r3.optString("adv_name"));     // Catch: Throwable -> L7 Exception -> L9
            r5.k(r3.optString("platform_logo"));     // Catch: Throwable -> L7 Exception -> L9
            r5.l(r3.optString("platform_name"));     // Catch: Throwable -> L7 Exception -> L9
            r5.a(a(r6));     // Catch: Throwable -> L7 Exception -> L9
            r5.b(b(r6));     // Catch: Throwable -> L7 Exception -> L9
            r5.e(r3.toString());     // Catch: Throwable -> L7 Exception -> L9
            return r5;
        L9:
            e = e;
            r4 = r5;
        L21:
            if (MBridgeConstans.DEBUG == false) goto L23;
            e.printStackTrace();
        L7:
            th = th;
            r4 = r5;
        L18:
            if (MBridgeConstans.DEBUG == false) goto L23;
            th.printStackTrace();
        L15:
            e = e;
        L13:
            th = th;
            goto L18
        }

        public static int b(String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L15;
            return 0;
        L15:
            if (r3.contains("x") == false) goto L13;
            String[] r4 = r3.split("x");     // Catch: Throwable -> L14
            if (r4 == null) goto L13;
            if (r4.length <= 0) goto L13;
            return Integer.parseInt(r4[0]);
        L13:
            return 0;
        }

        public static a c(String r3) {
            /*  JADX ERROR: Simple mode code generation failed
                java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
                	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
                	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
                	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
                	at java.base/java.util.Objects.checkIndex(Objects.java:385)
                	at java.base/java.util.ArrayList.get(ArrayList.java:427)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                r0 = 0
                boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
                if (r1 == 0) goto L8
                return r0
            L8:
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
                com.mbridge.msdk.foundation.entity.CampaignEx$a r2 = a(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
                return r2
            L12:
                r2 = move-exception
                goto L16
            L14:
                r2 = move-exception
                goto L1e
            L16:
                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r1 == 0) goto L25
                r2.printStackTrace()
                goto L25
            L1e:
                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r1 == 0) goto L25
                r2.printStackTrace()
            L25:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.entity.CampaignEx.a.c(java.lang.String):com.mbridge.msdk.foundation.entity.CampaignEx$a");
        }

        public void d(String r3) {
            this.f53551a = r3;
        }

        public void e(String r3) {
            this.f53552b = r3;
        }

        public void f(String r3) {
            this.f53553c = r3;
        }

        public String g() {
            return this.f53553c;
        }

        public String h() {
            return this.f53554d;
        }

        public String i() {
            return this.f53555e;
        }

        public int j() {
            return this.f53556f;
        }

        public int k() {
            return this.f53557g;
        }

        public void l(String r3) {
            this.f53561k = r3;
        }

        public String d() {
            return this.f53552b;
        }

        public void g(String r3) {
            this.f53554d = r3;
        }

        public void h(String r3) {
            this.f53555e = r3;
        }

        public void i(String r3) {
            this.f53558h = r3;
        }

        public void j(String r3) {
            this.f53559i = r3;
        }

        public void k(String r3) {
            this.f53560j = r3;
        }

        public void b(int r3) {
            this.f53557g = r3;
        }

        public static int a(String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L15;
            return 0;
        L15:
            if (r3.contains("x") == false) goto L13;
            String[] r4 = r3.split("x");     // Catch: Throwable -> L14
            if (r4 == null) goto L13;
            if (r4.length <= 1) goto L13;
            return Integer.parseInt(r4[1]);
        L13:
            return 0;
        }

        public void a(int r3) {
            this.f53556f = r3;
        }
    }

    public static final class b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map<Integer, String> f53562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f53563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f53564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f53565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f53566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f53567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f53568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f53569h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f53570i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f53571j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f53572k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f53573l;

        public b() {
            this.f53563b = false;
            this.f53564c = false;
            this.f53565d = false;
            this.f53566e = false;
            this.f53567f = false;
            this.f53568g = false;
            this.f53569h = false;
            this.f53570i = false;
            this.f53571j = false;
            this.f53572k = false;
            this.f53573l = false;
        }
    }

    public static final class c implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<a> f53574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f53575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f53576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f53577d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f53578e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f53579f;

        public static final class a implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public List<String> f53580a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f53581b;

            public a() {
                this.f53580a = new ArrayList();
            }
        }

        public c(String r3) {
            this.f53577d = r3;
        }

        static /* synthetic */ String a(c r3) {
            return r3.f53578e;
        }

        public void b(String r3) {
            this.f53576c = r3;
        }

        public void c(String r3) {
            this.f53578e = r3;
        }

        public List<a> d() {
            return this.f53574a;
        }

        public int g() {
            return this.f53575b;
        }

        public String h() {
            return this.f53576c;
        }

        public String i() {
            return this.f53577d;
        }

        public String j() {
            return this.f53578e;
        }

        public int k() {
            return this.f53579f;
        }

        public static c a(String r3) {
            if (a1.b(r3) == false) goto L6;
            return a(new JSONObject(r3));
        L6:
            return null;
        L11:
            return null;
        }

        public void b(int r3) {
            this.f53579f = r3;
        }

        public static c a(JSONObject r6) {
            if (r6 != null) goto L21;
            return null;
        L21:
            if (a1.b(r6.toString()) == false) goto L31;
            c r3 = new c(r6.toString());     // Catch: Throwable -> L20
            r3.b(r6.optInt("video_template", 1));     // Catch: Throwable -> L20
            r3.c(r6.optString("template_url"));     // Catch: Throwable -> L20
            r3.a(r6.optInt("orientation"));     // Catch: Throwable -> L20
            r3.b(r6.optString("paused_url"));     // Catch: Throwable -> L20
            JSONObject r7 = r6.optJSONObject("image");     // Catch: Throwable -> L20
            if (r7 == null) goto L17;
            ArrayList r4 = new ArrayList();     // Catch: Throwable -> L20
            Iterator<String> r5 = r7.keys();     // Catch: Throwable -> L20
        L8:
            if (r5 == null) goto L16;
            if (r5.hasNext() == false) goto L16;
            String r8 = r5.next();     // Catch: Throwable -> L20
            List<String> r9 = v0.b(r7.optJSONArray(r8));     // Catch: Throwable -> L20
            if (r9 == null) goto L8;
            if (r9.size() <= 0) goto L8;
            a r10 = new a();     // Catch: Throwable -> L20
            r10.f53581b = r8;     // Catch: Throwable -> L20
            r10.f53580a.addAll(r9);     // Catch: Throwable -> L20
            r4.add(r10);     // Catch: Throwable -> L20
        L16:
            r3.a(r4);     // Catch: Throwable -> L20
        L17:
            return r3;
        L31:
            return null;
        L32:
            return null;
        }

        public void a(List<a> r3) {
            this.f53574a = r3;
        }

        public void a(int r3) {
            this.f53575b = r3;
        }
    }

    static {
    }

    public CampaignEx() {
        this.isRewardPopViewShowed = false;
        this.mMoreOfferImpShow = false;
        this.videoMD5Value = "";
        this.adHtml = "";
        this.adZip = "";
        this.bannerHtml = "";
        this.bannerUrl = "";
        this.bidToken = "";
        this.cUA = 1;
        this.campaignIsFiltered = false;
        this.canStart2C1Anim = false;
        this.canStartMoreOfferAnim = false;
        this.cbd = -2;
        this.clickTimeOutInterval = 2;
        this.clickURL = "";
        this.creativeId = 0;
        this.deepLinkUrl = "";
        this.dynamicTempCode = 0;
        this.ecCrtvId = 0;
        this.ecTemplateId = 0;
        this.encryptPrice = "";
        this.typed = -1;
        this.fac = 0;
        this.hasReportAdTrackPause = false;
        this.imageSize = "";
        this.impReportType = 0;
        this.impUA = 1;
        this.impressionURL = "";
        this.isCallBackImpression = false;
        this.isDynamicView = false;
        this.isReady = false;
        this.isTimeoutCheckVideoStatus = -1;
        this.loadTimeoutState = 0;
        this.moreOfferJsonData = "";
        this.noticeUrl = "";
        this.nscpt = 1;
        this.nvT2 = 6;
        this.oc_type = 0;
        this.omid = null;
        this.onlyImpressionURL = "";
        this.playable_ads_without_video = 1;
        this.plct = 0;
        this.plctb = 0;
        this.candidateCacheTime = 0;
        this.privacyButtonTemplateVisibility = 0;
        this.privacyUrl = "";
        this.readyState = 1;
        this.ready_rate = -1;
        this.spareOfferFlag = -1;
        this.tab = -1;
        this.tokenRule = 0;
        this.tpOffer = 0;
        this.trackingTcpPort = 9377;
        this.userActivation = false;
        this.vcn = 0;
        this.vidCrtvId = 0;
        this.videoCheckType = 2;
        this.videoCompleteTime = 0;
        this.videoCtnType = 1;
        this.videoPlayProgress = 0;
        this.videoUrlEncode = "";
        this.video_end_type = 2;
        this.vst = -2;
        this.wtick = 0;
        this.showIndex = com.mbridge.msdk.foundation.same.report.metrics.a.f54001a;
        this.showType = com.mbridge.msdk.foundation.same.report.metrics.a.f54003c;
        this.clickTempSource = 0;
        this.clickType = 2;
        this.triggerClickSource = 0;
        this.isTemplateRenderSucc = true;
        this.isECTemplateRenderSucc = true;
        this.ac_s = 1;
        this.ac = "";
        this.secondRequestIndex = 0;
        this.secondShowIndex = 0;
        this.filterCallBackState = 0;
        this.filterAdsVideoCallState = 0;
        this.filterAdsShowCallState = 0;
        this.netAddress = "";
        this.localAllowTrackClick = 0;
    }

    public static j TrackingStr2Object(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        JSONObject r4 = new JSONObject(r3);     // Catch: JSONException -> L8
        j r5 = new j();     // Catch: JSONException -> L8
        r5.k(processNativeVideoTrackingArray(r4.optJSONArray("impression")));     // Catch: JSONException -> L8
        r5.p(processNativeVideoTrackingArray(r4.optJSONArray("start")));     // Catch: JSONException -> L8
        r5.j(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_FIRST_QUARTILE)));     // Catch: JSONException -> L8
        r5.l(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_MIDPOINT)));     // Catch: JSONException -> L8
        r5.q(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_THIRD_QUARTILE)));     // Catch: JSONException -> L8
        r5.f(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_COMPLETE)));     // Catch: JSONException -> L8
        r5.a(parsePlayCentage(r4.optJSONArray(JSON_NATIVE_VIDEO_PLAY_PERCENTAGE)));     // Catch: JSONException -> L8
        r5.m(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_MUTE)));     // Catch: JSONException -> L8
        r5.r(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_UNMUTE)));     // Catch: JSONException -> L8
        r5.d(processNativeVideoTrackingArray(r4.optJSONArray("click")));     // Catch: JSONException -> L8
        r5.n(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_PAUSE)));     // Catch: JSONException -> L8
        r5.o(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_RESUME)));     // Catch: JSONException -> L8
        r5.i(processNativeVideoTrackingArray(r4.optJSONArray("error")));     // Catch: JSONException -> L8
        r5.g(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_ENDCARD)));     // Catch: JSONException -> L8
        r5.e(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_CLOSE)));     // Catch: JSONException -> L8
        r5.h(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_ENDCARD_SHOW)));     // Catch: JSONException -> L8
        r5.s(processNativeVideoTrackingArray(r4.optJSONArray(JSON_NATIVE_VIDEO_VIDEO_CLICK)));     // Catch: JSONException -> L8
        r5.c(processNativeVideoTrackingArray(r4.optJSONArray(JSON_KEY_AD_TRACKING_IMPRESSION_T2)));     // Catch: JSONException -> L8
        r5.a(processNativeVideoTrackingArray(r4.optJSONArray(JSON_KEY_AD_TRACKING_DROPOUT_TRACK)));     // Catch: JSONException -> L8
        r5.b(processNativeVideoTrackingArray(r4.optJSONArray(JSON_KEY_AD_TRACKING_PLYCMPT_TRACK)));     // Catch: JSONException -> L8
        return DomainCampaignEx.trackingStr2Object(r4, r5);
    L7:
        return null;
    }

    public static JSONObject campaignToJsonObject(CampaignEx r3, boolean r4, boolean r5) throws JSONException {
        JSONObject r6 = campaignToJsonObject(r3);
        r6.put("isReady", r4);
        r6.put("expired", r5);
        return r6;
    }

    private void checkAndReSetDynamicViewState(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (r3.equals(this.mof_template_url) == false) goto L8;
    L10:
        boolean r4 = v0.i(r3);
        int r5 = v0.b(r3);
        if (r4 == false) goto L14;
        setDynamicView(true);
        setDynamicTempCode(r5);
        return;
    L14:
        return;
    L8:
        if (this.isDynamicView == false) goto L10;
    }

    private static JSONObject dealV5Temp(JSONObject r6) {
    L21:
        return null;
    L4:
        if (r6.has(JSON_KEY_AD_TMP_IDS) == false) goto L20;
        JSONArray r3 = r6.optJSONArray(JSON_KEY_AD_TMP_IDS);     // Catch: JSONException -> L21
        if (r3 == null) goto L20;
        if (r3.length() <= 0) goto L20;
        r6.remove(JSON_KEY_AD_TMP_IDS);     // Catch: JSONException -> L21
        int r4 = 0;
    L11:
        if (r4 >= r3.length()) goto L20;
        String r5 = r3.getString(r4);     // Catch: JSONException -> L21
        JSONObject r7 = com.mbridge.msdk.foundation.db.middle.b.a().a(r5);     // Catch: JSONException -> L21
        if (r7 == null) goto L19;
        Iterator<String> r8 = r7.keys();     // Catch: JSONException -> L21
    L16:
        if (r8.hasNext() == false) goto L19;
        String r9 = r8.next();     // Catch: JSONException -> L21
        r6.put(r9, r7.opt(r9));     // Catch: JSONException -> L21
    L19:
        r4 = r4 + 1;
    L20:
        return r6;
    }

    private Map<Integer, String> generateAdImpression(String r6) {
        HashMap r3 = null;
        if (TextUtils.isEmpty(r6) == false) goto L19;
    L18:
        return r3;
    L19:
        JSONArray r4 = new JSONArray(r6);     // Catch: Exception -> L16
        if (r4.length() <= 0) goto L18;
        HashMap r7 = new HashMap();     // Catch: Exception -> L16
        int r5 = 0;
    L21:
    L12:
        e = e;
        r3 = r7;
    L17:
        e.printStackTrace();
        goto L18
    L9:
        if (r5 >= r4.length()) goto L14;
        JSONObject r8 = r4.optJSONObject(r5);     // Catch: Exception -> L12
        int r9 = r8.optInt(JSON_AD_IMP_KEY);     // Catch: Exception -> L12
        String r10 = r8.optString("url");     // Catch: Exception -> L12
        r7.put(Integer.valueOf(r9), r10);     // Catch: Exception -> L12
        r5 = r5 + 1;
        goto L21
    L14:
        return r7;
    L16:
        e = e;
        goto L17
    }

    private static boolean isBreakCampainOrSetItByEndCard(CampaignEx r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return false;
    L6:
        if (com.mbridge.msdk.foundation.controller.c.n().l() == 2) goto L8;
    L11:
        r3.setendcard_url(r4);
        return false;
    L8:
        if ("1".equals(Uri.parse(r4).getQueryParameter("dpwgl")) == false) goto L11;
        return true;
    }

    public static String object2TrackingStr(j r4) {
        if (r4 != null) goto L73;
    L72:
        return "";
    L73:
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L7
        if (r4.p() == null) goto L10;
        r3.put("impression", processNativeVideoTrackingArray2Json(r4.p()));     // Catch: Exception -> L7
    L10:
        if (r4.v() == null) goto L13;
        r3.put("start", processNativeVideoTrackingArray2Json(r4.v()));     // Catch: Exception -> L7
    L13:
        if (r4.o() == null) goto L16;
        r3.put(JSON_NATIVE_VIDEO_FIRST_QUARTILE, processNativeVideoTrackingArray2Json(r4.o()));     // Catch: Exception -> L7
    L16:
        if (r4.q() == null) goto L19;
        r3.put(JSON_NATIVE_VIDEO_MIDPOINT, processNativeVideoTrackingArray2Json(r4.q()));     // Catch: Exception -> L7
    L19:
        if (r4.w() == null) goto L22;
        r3.put(JSON_NATIVE_VIDEO_THIRD_QUARTILE, processNativeVideoTrackingArray2Json(r4.w()));     // Catch: Exception -> L7
    L22:
        if (r4.k() == null) goto L25;
        r3.put(JSON_NATIVE_VIDEO_COMPLETE, processNativeVideoTrackingArray2Json(r4.k()));     // Catch: Exception -> L7
    L25:
        if (r4.t() == null) goto L28;
        r3.put(JSON_NATIVE_VIDEO_PLAY_PERCENTAGE, reparsePlayCentage(r4.t()));     // Catch: Exception -> L7
    L28:
        if (r4.r() == null) goto L31;
        r3.put(JSON_NATIVE_VIDEO_MUTE, processNativeVideoTrackingArray2Json(r4.r()));     // Catch: Exception -> L7
    L31:
        if (r4.x() == null) goto L34;
        r3.put(JSON_NATIVE_VIDEO_UNMUTE, processNativeVideoTrackingArray2Json(r4.x()));     // Catch: Exception -> L7
    L34:
        if (r4.i() == null) goto L37;
        r3.put("click", processNativeVideoTrackingArray2Json(r4.i()));     // Catch: Exception -> L7
    L37:
        if (r4.s() == null) goto L40;
        r3.put(JSON_NATIVE_VIDEO_PAUSE, processNativeVideoTrackingArray2Json(r4.s()));     // Catch: Exception -> L7
    L40:
        if (r4.u() == null) goto L43;
        r3.put(JSON_NATIVE_VIDEO_RESUME, processNativeVideoTrackingArray2Json(r4.u()));     // Catch: Exception -> L7
    L43:
        if (r4.n() == null) goto L46;
        r3.put("error", processNativeVideoTrackingArray2Json(r4.n()));     // Catch: Exception -> L7
    L46:
        if (r4.l() == null) goto L49;
        r3.put(JSON_NATIVE_VIDEO_ENDCARD, processNativeVideoTrackingArray2Json(r4.l()));     // Catch: Exception -> L7
    L49:
        if (r4.j() == null) goto L52;
        r3.put(JSON_NATIVE_VIDEO_CLOSE, processNativeVideoTrackingArray2Json(r4.j()));     // Catch: Exception -> L7
    L52:
        if (r4.m() == null) goto L55;
        r3.put(JSON_NATIVE_VIDEO_ENDCARD_SHOW, processNativeVideoTrackingArray2Json(r4.m()));     // Catch: Exception -> L7
    L55:
        if (r4.y() == null) goto L58;
        r3.put(JSON_NATIVE_VIDEO_VIDEO_CLICK, processNativeVideoTrackingArray2Json(r4.l()));     // Catch: Exception -> L7
    L58:
        if (r4.h() == null) goto L61;
        r3.put(JSON_KEY_AD_TRACKING_IMPRESSION_T2, processNativeVideoTrackingArray2Json(r4.h()));     // Catch: Exception -> L7
    L61:
        if (r4.d() == null) goto L64;
        r3.put(JSON_KEY_AD_TRACKING_DROPOUT_TRACK, processNativeVideoTrackingArray2Json(r4.d()));     // Catch: Exception -> L7
    L64:
        if (r4.g() == null) goto L66;
        r3.put(JSON_KEY_AD_TRACKING_PLYCMPT_TRACK, processNativeVideoTrackingArray2Json(r4.g()));     // Catch: Exception -> L7
    L66:
        JSONObject r5 = DomainCampaignEx.object2TrackingStr(r3, r4);     // Catch: Exception -> L7
        if (r5 != null) goto L69;
        return "";
    L69:
        return r5.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L72
    }

    public static CampaignEx parseCampaign(JSONObject r8, String r9, String r10, String r11, boolean r12, CampaignUnit r13) {
        return parseCampaign(r8, r9, r10, r11, r12, r13, "", "");
    }

    public static CampaignEx parseCampaignWithBackData(JSONObject r18) {
        if (r18 != null) goto L159;
        return null;
    L159:
        CampaignEx r15 = new CampaignEx();     // Catch: Exception -> L141
        r15.setId(r18.optString("id"));     // Catch: Exception -> L9
        r15.setAppName(r18.optString("title"));     // Catch: Exception -> L9
        r15.setAppDesc(r18.optString(JSON_KEY_DESC));     // Catch: Exception -> L9
        r15.setPackageName(r18.optString("package_name"));     // Catch: Exception -> L9
        r15.setRtinsType(r18.optInt(JSON_KEY_RETARGET_TYPE));     // Catch: Exception -> L9
        r15.setIconUrl(r18.optString(JSON_KEY_ICON_URL));     // Catch: Exception -> L9
        r15.setImageUrl(r18.optString(JSON_KEY_IMAGE_URL));     // Catch: Exception -> L9
        r15.setSize(r18.optString(JSON_KEY_APP_SIZE));     // Catch: Exception -> L9
        r15.setImageSize(r18.optString(JSON_KEY_IMAGE_SIZE));     // Catch: Exception -> L9
        r15.setImpressionURL(r18.optString(JSON_KEY_IMPRESSION_URL));     // Catch: Exception -> L9
        r15.setClickURL(r18.optString(JSON_KEY_CLICK_URL));     // Catch: Exception -> L9
        r15.setRewardPlus(RewardPlus.parseByString(r18.optString(JSON_KEY_REWARD_PLUS)));     // Catch: Exception -> L9
        r15.setWtick(r18.optInt(JSON_KEY_WITHOUT_INSTALL_CHECK));     // Catch: Exception -> L9
        r15.setDeepLinkUrl(r18.optString(JSON_KEY_DEEP_LINK_URL));     // Catch: Exception -> L9
        r15.setUserActivation(r18.optBoolean(JSON_KEY_USER_ACTIVATION, false));     // Catch: Exception -> L9
        r15.setNoticeUrl(r18.optString(JSON_KEY_NOTICE_URL));     // Catch: Exception -> L9
        r15.setTemplate(r18.optInt("template"));     // Catch: Exception -> L9
        r15.setType(r18.optInt(JSON_KEY_AD_SOURCE_ID, 1));     // Catch: Exception -> L9
        r15.setFca(r18.optInt(JSON_KEY_FCA));     // Catch: Exception -> L9
        r15.setFcb(r18.optInt(JSON_KEY_FCB));     // Catch: Exception -> L9
        r15.setEndcard_click_result(r18.optInt(JSON_KEY_ENDCARD_CLICK));     // Catch: Exception -> L9
        if (TextUtils.isEmpty(r18.optString("rating")) == true) goto L13;
        r15.setRating(Double.parseDouble(r18.optString("rating", "0")));     // Catch: Exception -> L9
    L13:
        if (TextUtils.isEmpty(r18.optString(JSON_KEY_NUMBER_RATING)) == true) goto L15;
        r15.setNumberRating(r18.optInt(JSON_KEY_NUMBER_RATING, 333333));     // Catch: Exception -> L9
    L15:
        r15.setClick_mode(r18.optString(JSON_KEY_CLICK_MODE));     // Catch: Exception -> L9
        r15.setLandingType(r18.optString(JSON_KEY_LANDING_TYPE));     // Catch: Exception -> L9
        r15.setLinkType(r18.optInt(JSON_KEY_LINK_TYPE, 4));     // Catch: Exception -> L9
        r15.setClickInterval(r18.optInt(JSON_KEY_CLICK_INTERVAL));     // Catch: Exception -> L9
        r15.setAdCall(r18.optString(JSON_KEY_CTA_TEXT));     // Catch: Exception -> L9
        r15.setAd_url_list(r18.optString(JSON_KEY_AD_URL_LIST));     // Catch: Exception -> L9
        r15.setRetarget_offer(r18.optInt(JSON_KEY_RETARGET_OFFER, 2));     // Catch: Exception -> L9
        r15.setVideoUrlEncode(r18.optString(JSON_KEY_VIDEO_URL));     // Catch: Exception -> L9
        r15.setVideoLength(r18.optInt(JSON_KEY_VIDEO_LENGTHL));     // Catch: Exception -> L9
        r15.setVideoSize(r18.optInt(JSON_KEY_VIDEO_SIZE));     // Catch: Exception -> L9
        r15.setVideoResolution(r18.optString(JSON_KEY_VIDEO_RESOLUTION));     // Catch: Exception -> L9
        r15.setWatchMile(r18.optInt(JSON_KEY_WATCH_MILE));     // Catch: Exception -> L9
        r15.setTimestamp(System.currentTimeMillis());     // Catch: Exception -> L9
        r15.setBty(r18.optInt(JSON_KEY_BTY));     // Catch: Exception -> L9
        r15.setAdvImp(r18.optString(JSON_KEY_ADVIMP));     // Catch: Exception -> L9
        r15.setTImp(r18.optInt(JSON_KEY_T_IMP));     // Catch: Exception -> L9
        r15.setHtmlUrl(r18.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL));     // Catch: Exception -> L9
        r15.setEndScreenUrl(r18.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL));     // Catch: Exception -> L9
        r15.setGuidelines(r18.optString(JSON_KEY_GUIDELINES));     // Catch: Exception -> L9
        r15.setOfferType(r18.optInt(JSON_KEY_OFFER_TYPE));     // Catch: Exception -> L9
        r15.setRewardName(r18.optString(JSON_KEY_REWARD_NAME));     // Catch: Exception -> L9
        r15.setRewardAmount(r18.optInt(JSON_KEY_REWARD_AMOUNT));     // Catch: Exception -> L9
        if (r18.has(JSON_NATIVE_VIDEO_AD_TRACKING) == false) goto L157;
        String r3 = r18.optString(JSON_NATIVE_VIDEO_AD_TRACKING);     // Catch: Exception -> L147
        if (TextUtils.isEmpty(r3) == true) goto L157;
        r15.setNativeVideoTrackingString(r3);     // Catch: Exception -> L147
        r15.setNativeVideoTracking(TrackingStr2Object(r3));     // Catch: Exception -> L147
    L157:
        r15.setReady_rate(r18.optInt(JSON_KEY_READY_RATE, -1));     // Catch: Exception -> L148
        JSONObject r4 = r18.optJSONObject(JSON_KEY_EXT_DATA);     // Catch: Exception -> L148
        if (r4 == null) goto L24;
        r15.setExt_data(r4.toString());     // Catch: Exception -> L148
    L27:
        r15.setMof_tplid(r18.optInt(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID));     // Catch: Exception -> L148
        r15.setMof_template_url(r18.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL));     // Catch: Exception -> L148
        r15.setNscpt(r18.optInt(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT));     // Catch: Exception -> L148
        new JSONArray();     // Catch: Exception -> L148
        JSONArray r5 = r18.optJSONArray("pv_urls");     // Catch: Exception -> L148
        if (r5 != null) goto L30;
    L35:
        ArrayList r7 = null;
    L36:
        r15.setPv_urls(r7);     // Catch: Exception -> L148
        JSONObject r6 = r18.optJSONObject(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA);     // Catch: Exception -> L148
        if (r6 == null) goto L39;
        r15.setReq_ext_data(r6.toString());     // Catch: Exception -> L148
        goto L39
    L30:
        if (r5.length() <= 0) goto L35;
        r7 = new ArrayList(r5.length());     // Catch: Exception -> L148
        int r8 = 0;
    L33:
        if (r8 >= r5.length()) goto L36;
        r7.add(r5.optString(r8));     // Catch: Exception -> L148
        r8 = r8 + 1;     // Catch: Exception -> L148
        goto L33
    L24:
        String r9 = r18.optString(JSON_KEY_EXT_DATA);     // Catch: Exception -> L148
        if (TextUtils.isEmpty(r9) == true) goto L27;
        r15.setExt_data(r9);     // Catch: Exception -> L148
    L39:
        r15.setVideo_end_type(r18.optInt(VIDEO_END_TYPE, 2));     // Catch: Exception -> L9
        if (isBreakCampainOrSetItByEndCard(r15, r18.optString(ENDCARD_URL)) == false) goto L42;
        return null;
    L42:
        r15.setPlayable_ads_without_video(r18.optInt(PLAYABLE_ADS_WITHOUT_VIDEO, 1));     // Catch: Exception -> L9
        r15.setVideoMD5Value("");     // Catch: Exception -> L9
        if (r18.has(JSON_KEY_NV_T2) == false) goto L46;
        r15.setNvT2(r18.optInt(JSON_KEY_NV_T2));     // Catch: Exception -> L9
    L46:
        if (r18.has(JSON_KEY_GIF_URL) == false) goto L165;
        r15.setGifUrl(r18.optString(JSON_KEY_GIF_URL));     // Catch: Exception -> L9
    L165:
        JSONObject r10 = r18.optJSONObject(JSON_KEY_REWARD_TEMPLATE);     // Catch: Exception -> L51
        if (r10 == null) goto L53;
        r15.setRewardTemplateMode(c.a(r10));     // Catch: Exception -> L51
    L60:
        r15.setClickTimeOutInterval(r18.optInt(JSON_KEY_CLICK_TIMEOUT_INTERVAL, 2));     // Catch: Exception -> L9
        r15.setImpUA(r18.optInt(JSON_KEY_IMP_UA, 1));     // Catch: Exception -> L9
        r15.setcUA(r18.optInt(JSON_KEY_C_UA, 1));     // Catch: Exception -> L9
        r15.setJmPd(r18.optInt(JSON_KEY_JM_PD));     // Catch: Exception -> L9
        r15.setKeyIaIcon(r18.optString("ia_icon"));     // Catch: Exception -> L9
        r15.setKeyIaRst(r18.optInt("ia_rst"));     // Catch: Exception -> L9
        r15.setKeyIaUrl(r18.optString("ia_url"));     // Catch: Exception -> L9
        r15.setKeyIaOri(r18.optInt("ia_ori"));     // Catch: Exception -> L9
        r15.setAdType(r18.optInt("ad_type"));     // Catch: Exception -> L9
        r15.setTpOffer(r18.optInt(JSON_KEY_TP_OFFER));     // Catch: Exception -> L9
        r15.setFac(r18.optInt(JSON_KEY_FAC));     // Catch: Exception -> L9
        r15.setIa_ext1(r18.optString(KEY_IA_EXT1));     // Catch: Exception -> L9
        r15.setIa_ext2(r18.optString(KEY_IA_EXT2));     // Catch: Exception -> L9
        r15.setIsDownLoadZip(r18.optInt(KEY_IS_DOWNLOAD));     // Catch: Exception -> L9
        r15.setInteractiveCache(r18.optString(KEY_IA_CACHE));     // Catch: Exception -> L9
        r15.setOc_time(r18.optInt(KEY_OC_TIME));     // Catch: Exception -> L9
        r15.setOc_type(r18.optInt(KEY_OC_TYPE));     // Catch: Exception -> L9
        r15.setT_list(r18.optString(KEY_T_LIST));     // Catch: Exception -> L9
        r15.setAdchoice(a.c(r18.optString(KEY_ADCHOICE, "")));     // Catch: Exception -> L9
        r15.setPlct(r18.optLong(JSON_KEY_PLCT));     // Catch: Exception -> L9
        r15.setPlctb(r18.optLong(JSON_KEY_PLCTB));     // Catch: Exception -> L9
        r15.setCandidateCacheTime(r18.optLong(JSON_KEY_C_C_TIME));     // Catch: Exception -> L9
        JSONArray r11 = r18.optJSONArray(KEY_OMID);     // Catch: Exception -> L9
        if (r11 == null) goto L63;
        r15.setOmid(r11.toString());     // Catch: Exception -> L9
    L67:
        r15.setCreativeId(r18.optLong(JSON_KEY_CREATIVE_ID));     // Catch: Exception -> L9
        r15.setVidCrtvId(r18.optLong(JSON_KEY_VIDEO_CREATIVE_ID));     // Catch: Exception -> L9
        r15.setEcCrtvId(r18.optLong(JSON_KEY_EC_CREATIVE_ID));     // Catch: Exception -> L9
        r15.setEcTemplateId(r18.optLong(JSON_KEY_EC_TEMP_ID));     // Catch: Exception -> L9
        r15.setLocalRequestId(r18.optString(JSON_KEY_LOCAL_REQUEST_ID, ""));     // Catch: Exception -> L9
        String r12 = r18.optString("cam_tpl_url");     // Catch: Exception -> L9
        Uri r13 = Uri.parse(r12);     // Catch: Exception -> L9
        if (TextUtils.isEmpty(r13.getPath()) == false) goto L70;
    L74:
        r15.setBannerUrl(r12);     // Catch: Exception -> L9
    L75:
        r15.setBannerHtml(r18.optString("cam_html"));     // Catch: Exception -> L9
        r15.setAdHtml(r18.optString("cam_html"));     // Catch: Exception -> L9
        r15.setCampaignUnitId(r18.optString("unitId"));     // Catch: Exception -> L9
        String r14 = r18.optString(JSON_KEY_MRAID);     // Catch: Exception -> L9
        if (TextUtils.isEmpty(r14) == false) goto L79;
        r14 = r18.optString(JSON_KEY_MRAIDFORH5);     // Catch: Exception -> L9
    L79:
        if (TextUtils.isEmpty(r14) == true) goto L82;
        r15.setIsMraid(true);     // Catch: Exception -> L9
        r15.setMraid(r14);     // Catch: Exception -> L9
    L87:
        r15.setNetAddress(r18.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I));     // Catch: Exception -> L9
        String r16 = r18.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ONLY_IMPRESSION_URL);     // Catch: Exception -> L149
        if (TextUtils.isEmpty(r16) == true) goto L94;
        r15.setOnlyImpressionURL(r16);     // Catch: Exception -> L149
        Uri r17 = Uri.parse(r16);     // Catch: Exception -> L149
        if (r17 == null) goto L94;
        r15.setRequestId(r17.getQueryParameter(JSON_KEY_AD_K));     // Catch: Exception -> L149
    L94:
        String r19 = r18.optString(JSON_KEY_NOTICE_URL);     // Catch: Exception -> L149
        if (TextUtils.isEmpty(r19) == true) goto L151;
        r15.setNoticeUrl(r19);     // Catch: Exception -> L149
        Uri r20 = Uri.parse(r19);     // Catch: Exception -> L149
        if (r20 == null) goto L151;
        r15.setRequestIdNotice(r20.getQueryParameter(JSON_KEY_AD_K));     // Catch: Exception -> L149
    L151:
        String r21 = r18.optString(JSON_KEY_ECPPV);     // Catch: Exception -> L103
        if (TextUtils.isEmpty(r21) == true) goto L105;
        r15.setEcppv(r21);     // Catch: Exception -> L103
    L105:
        r15.setAc_s(r18.optInt(KEY_ACTIVITY_CHECK_SWITCH, 1));     // Catch: Exception -> L149
    L103:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L149
    L106:
        r15.setIsBidCampaign(r18.optBoolean(JSON_KEY_HB, false));     // Catch: Exception -> L9
        r15.setPlacementId(r18.optString(MBridgeConstans.PLACEMENT_ID));     // Catch: Exception -> L9
        r15.setMaitve(r18.optInt(JSON_KEY_MAITVE));     // Catch: Exception -> L9
        r15.setMaitve_src(r18.optString(JSON_KEY_MAITVESRC));     // Catch: Exception -> L9
        r15.setFlb(r18.optInt(JSON_KEY_FLB));     // Catch: Exception -> L9
        r15.setFlbSkipTime(r18.optInt(JSON_KEY_FLB_SKIP_TIME));     // Catch: Exception -> L9
        r15.setCbd(r18.optInt(JSON_KEY_NEW_INTERSTITIAL_CBD, -2));     // Catch: Exception -> L9
        r15.setVst(r18.optInt(JSON_KEY_NEW_INTERSTITIAL_VST, -2));     // Catch: Exception -> L9
        r15.setUseSkipTime(r18.optInt(JSON_KEY_USE_SKIP_TIME, 0));     // Catch: Exception -> L9
        r15.setProgressBarShow(r18.optInt(JSON_KEY_PROG_BAR, 0));     // Catch: Exception -> L9
        r15.setAdSpaceT(r18.optInt(JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, 1));     // Catch: Exception -> L9
        CampaignEx r22 = DomainCampaignEx.parseCampaignWithBackData(r18, r15);     // Catch: Exception -> L9
        r22.setVcn(r18.optInt("vcn"));     // Catch: Exception -> L113
        r22.setTokenRule(r18.optInt("token_r"));     // Catch: Exception -> L113
        r22.setEncryptPrice(r18.optString("encrypt_p"));     // Catch: Exception -> L113
        r22.setVideoCompleteTime(r18.optInt(JSON_KEY_VIDEO_COMPLETE_TIME));     // Catch: Exception -> L113
        r22.setVideoCheckType(r18.optInt(JSON_KEY_VIDEO_CHECK_TYPE, 2));     // Catch: Exception -> L113
        r22.setVideoCtnType(r18.optInt(JSON_KEY_VIDEO_CTN_TYPE, 1));     // Catch: Exception -> L113
        JSONArray r23 = r18.optJSONArray(r3);     // Catch: Exception -> L113
        if (r23 != null) goto L115;
        String r24 = r18.optString(JSON_KEY_RS_IGNORE_CHECK_RULE);     // Catch: Exception -> L113
        if (TextUtils.isEmpty(r24) == true) goto L115;
        r23 = new JSONArray(r24);     // Catch: Exception -> L113 JSONException -> L150
    L115:
        if (r23 == null) goto L126;
        if (r23.length() <= 0) goto L126;
        ArrayList<Integer> r25 = new ArrayList();     // Catch: Exception -> L113
        int r26 = 0;
    L120:
        if (r26 >= r23.length()) goto L123;
        r25.add(Integer.valueOf(r23.optInt(r26)));     // Catch: Exception -> L113
        r26 = r26 + 1;     // Catch: Exception -> L113
        goto L120
    L123:
        if (r25.size() <= 0) goto L126;
        r22.setRsIgnoreCheckRule(r25);     // Catch: Exception -> L113
    L126:
        if (r18.has(JSON_KEY_AAB) == false) goto L161;
        r22.setAabEntity(AabEntity.parser(r18.getString(JSON_KEY_AAB)));     // Catch: Exception -> L113
    L161:
        r22.setPrivacyUrl(r18.optString(JSON_KEY_PRIVACY_URL, ""));     // Catch: Exception -> L130
        r22.setPrivacyButtonTemplateVisibility(r18.optInt(PRIVACY_BUTTON_VIDEO_TEMPLATE_SWITCH, 0));     // Catch: Exception -> L130
    L132:
        r22.setImpReportType(r18.optInt(JSON_KEY_IMP_REPORT_TYPE, 0));     // Catch: Exception -> L113
        r22.setTrackingTcpPort(r18.optInt(com.mbridge.msdk.foundation.entity.b.JSON_KEY_TK_TCP_PORT, 9377));     // Catch: Exception -> L113
        r22.setAutoShowStoreMiniCard(r18.optInt(JSON_KEY_AUTO_SHOW_MINI_CARD, 0));     // Catch: Exception -> L113
        r22.setShowStoreMiniCardDelayTime(r18.optInt(JSON_KEY_SHOW_MINI_CARD_DELAY_TIME, 0));     // Catch: Exception -> L113
        r22.setShowIndex(r18.optInt(KEY_SHOW_INDEX, 1));     // Catch: Exception -> L113
        r22.setShowType(r18.optInt(KEY_SHOW_TYPE, 1));     // Catch: Exception -> L113
        r22.setClickTempSource(r18.optInt(KEY_CLICK_TEMP_SOURCE));     // Catch: Exception -> L113
        r22.setTemplateRenderSucc(r18.optBoolean(KEY_PLAY_TEMP_DISPLAY_TYPE));     // Catch: Exception -> L113
        r22.setECTemplateRenderSucc(r18.optBoolean(KEY_EC_TEMP_DISPLAY_TYPE));     // Catch: Exception -> L113
        r22.setTriggerClickSource(r18.optInt(KEY_TRIGGER_CLICK_SOURCE));     // Catch: Exception -> L113
        String r27 = r18.optString(KEY_ACTIVITY_PATH_AND_NAME);     // Catch: Exception -> L113
        if (TextUtils.isEmpty(r27) == false) goto L168;
    L138:
        r22.setSecondRequestIndex(r18.optInt("r_index", 0));     // Catch: Exception -> L113
        r22.setSecondShowIndex(r18.optInt("s_show_index", 0));     // Catch: Exception -> L113
        r22.setFilterCallBackState(r18.optInt(KEY_SECOND_REQUEST_CALLBACK_STATE, 2));     // Catch: Exception -> L113
        r22.setFilterAdsShowCallState(r18.optInt(KEY_SECOND_FILTER_AD_SHOW_CALL_STATE, 0));     // Catch: Exception -> L113
        r22.setFilterAdsVideoCallState(r18.optInt(KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE, 2));     // Catch: Exception -> L113
        r22.setLocalCheckShow(r18.optInt(KEY_LOCAL_CHECK_STATE));     // Catch: Exception -> L113
        r22.setLocalAllowTrackClick(r18.optInt(KEY_LOCAL_ALLOW_TRACK_CLICK));     // Catch: Exception -> L113
        return r22;
    L168:
        r22.setAc(r27);     // Catch: Exception -> L136
    L136:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L113
        goto L138
    L130:
        e = move-exception;
        q0.b(MBInterstitialActivity.INTENT_CAMAPIGN, e.getMessage());     // Catch: Exception -> L113
    L113:
        e = e;
        CampaignEx r110 = r22;
    L143:
        e.printStackTrace();
        return r110;
    L82:
        if (TextUtils.isEmpty(r15.getAdHtml()) == false) goto L84;
    L86:
        r15.setIsMraid(false);     // Catch: Exception -> L9
        goto L87
    L84:
        if (r15.getAdHtml().contains("<MBTPLMARK>") == true) goto L86;
        r15.setIsMraid(true);     // Catch: Exception -> L9
        goto L87
    L70:
        if (r13.getPath().endsWith(".zip") == false) goto L72;
    L73:
        r15.setAdZip(r12);     // Catch: Exception -> L9
        goto L75
    L72:
        if (r13.getPath().endsWith(".ZIP") == false) goto L74;
    L63:
        if (TextUtils.isEmpty(r18.optString(KEY_OMID)) == true) goto L65;
        r15.setOmid(r18.optString(KEY_OMID));     // Catch: Exception -> L9
        goto L67
    L65:
        r15.setOmid(null);     // Catch: Exception -> L9
        goto L67
    L53:
        String r28 = r18.optString(JSON_KEY_REWARD_TEMPLATE);     // Catch: Exception -> L51
        if (TextUtils.isEmpty(r28) == true) goto L60;
        r15.setRewardTemplateMode(c.a(new JSONObject(r28)));     // Catch: Exception -> L51
    L51:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L60;
        e.printStackTrace();     // Catch: Exception -> L9
    L9:
        e = e;
        r110 = r15;
    L141:
        e = e;
        r110 = null;
        goto L143
    }

    public static JSONArray parseCamplistToJson(List<CampaignEx> r3) {
        JSONArray r4 = null;
        if (r3 != null) goto L23;
    L22:
        return r4;
    L23:
    L20:
        e = e;
    L21:
        e.printStackTrace();
        goto L22
    L5:
        if (r3.size() <= 0) goto L22;
        JSONArray r5 = new JSONArray();     // Catch: Exception -> L20
        Iterator<CampaignEx> r6 = r3.iterator();     // Catch: Exception -> L16
    L8:
        if (r6.hasNext() == false) goto L18;
        r5.put(campaignToJsonObject(r6.next()));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        th.printStackTrace();     // Catch: Exception -> L16
        goto L8
    L18:
        return r5;
    L16:
        e = e;
        r4 = r5;
        goto L21
    }

    private static List<Map<Integer, String>> parsePlayCentage(JSONArray r6) {
        ArrayList r3 = new ArrayList();
        if (r6 == null) goto L11;
        int r4 = 0;
    L13:
        if (r4 >= r6.length()) goto L11;
        String r5 = r6.getString(r4);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r5) == true) goto L10;
        JSONObject r7 = new JSONObject(r5);     // Catch: Throwable -> L12
        HashMap r8 = new HashMap();     // Catch: Throwable -> L12
        int r9 = r7.getInt("rate");     // Catch: Throwable -> L12
        String r10 = r7.getString("url");     // Catch: Throwable -> L12
        r8.put(Integer.valueOf(r9), r10);     // Catch: Throwable -> L12
        r3.add(r8);     // Catch: Throwable -> L12
    L10:
        r4 = r4 + 1;
    L11:
        return r3;
    }

    public static CampaignEx parseSettingCampaign(JSONObject r3) {
        if (r3 == null) goto L5;
        CampaignEx r4 = new CampaignEx();
        r4.setId(r3.optString("campaignid"));
        r4.setPackageName(r3.optString("packageName"));
        r4.setAppName(r3.optString("title"));
        r4.setAdCall(r3.optString(InMobiNetworkValues.CTA));
        r4.setAppDesc(r3.optString(JSON_KEY_DESC));
        r4.setImpressionURL(r3.optString(JSON_KEY_IMPRESSION_URL));
        r4.setImageUrl(r3.optString(JSON_KEY_IMAGE_URL));
        r4.setPlct(r3.optLong(JSON_KEY_PLCT));
        r4.setPlctb(r3.optLong(JSON_KEY_PLCTB));
        r4.setCandidateCacheTime(r3.optLong(JSON_KEY_C_C_TIME));
        r4.setAdHtml(r3.optString(JSON_KEY_AD_HTML));
        r4.setAdZip(r3.optString(JSON_KEY_AD_ZIP));
        r4.setBannerUrl(r3.optString(JSON_KEY_BANNER_URL));
        r4.setBannerHtml(r3.optString(JSON_KEY_BANNER_HTML));
        r4.setCreativeId(r3.optLong(JSON_KEY_CREATIVE_ID));
        r4.setVidCrtvId(r3.optLong(JSON_KEY_VIDEO_CREATIVE_ID));
        r4.setEcCrtvId(r3.optLong(JSON_KEY_EC_CREATIVE_ID));
        r4.setEcTemplateId(r3.optLong(JSON_KEY_EC_TEMP_ID));
        r4.setPlacementId(r3.optString(MBridgeConstans.PLACEMENT_ID));
        return r4;
    L5:
        return null;
    }

    protected static String[] processNativeVideoTrackingArray(JSONArray r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() <= 0) goto L13;
        String[] r4 = new String[r3.length()];
        int r5 = 0;
    L7:
        if (r5 >= r3.length()) goto L9;
        r4[r5] = r3.optString(r5);
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    L13:
        return null;
    }

    protected static JSONArray processNativeVideoTrackingArray2Json(String[] r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length <= 0) goto L12;
        JSONArray r3 = new JSONArray();
        int r5 = r4.length;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L8;
        r3.put(r4[r6]);
        r6 = r6 + 1;
        goto L6
    L8:
        return r3;
    L12:
        return null;
    }

    private static JSONArray reparsePlayCentage(List<Map<Integer, String>> r6) {
        JSONArray r3 = new JSONArray();
        if (r6 == null) goto L11;
        int r4 = 0;
    L12:
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    L6:
        if (r4 >= r6.size()) goto L11;
        Map<Integer, String> r5 = r6.get(r4);     // Catch: Exception -> L9
        JSONObject r7 = new JSONObject();     // Catch: Exception -> L9
        r7.put("rate", r5.keySet().iterator().next());     // Catch: Exception -> L9
        r7.put("url", r5.values().iterator().next());     // Catch: Exception -> L9
        r3.put(r7);     // Catch: Exception -> L9
        r4 = r4 + 1;
    L11:
        return r3;
    }

    private void setMoreOfferAdControl(String r6, String r7) {
        int r3 = v0.e(r6, MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF);     // Catch: Exception -> L9
        if (r3 != 0) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(this.moreOfferJsonData) == false) goto L11;
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L9
    L12:
        int r8 = v0.e(r6, MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM);     // Catch: Exception -> L9
        JSONObject r5 = new JSONObject();     // Catch: Exception -> L9
        r5.put(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF, r3);     // Catch: Exception -> L9
        r5.put(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM, r8);     // Catch: Exception -> L9
        r4.put(r7, r5);     // Catch: Exception -> L9
        this.moreOfferJsonData = r4.toString();     // Catch: Exception -> L9
        return;
    L11:
        r4 = new JSONObject(this.moreOfferJsonData);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        q0.a(TAG, e.getMessage());
    }

    public AabEntity getAabEntity() {
        return this.aabEntity;
    }

    public String getAc() {
        return this.ac;
    }

    public int getAc_s() {
        return this.ac_s;
    }

    public String getAdHtml() {
        return this.adHtml;
    }

    public int getAdSpaceT() {
        return this.adSpaceT;
    }

    public int getAdType() {
        return this.adType;
    }

    public List<String> getAdUrlList() {
        String r3 = getAd_url_list();
    L14:
        e = move-exception;
        Exception e3 = e;
        ArrayList r4 = null;
    L17:
        e3.printStackTrace();
        return r4;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L16;
        JSONArray r5 = new JSONArray(r3);     // Catch: Exception -> L14
        r4 = new ArrayList();     // Catch: Exception -> L14
        int r6 = 0;
    L21:
    L11:
        e3 = e;
        goto L17
    L8:
        if (r6 >= r5.length()) goto L13;
        r4.add(r5.optString(r6));     // Catch: Exception -> L11
        r6 = r6 + 1;
        goto L21
    L13:
        return r4;
    L16:
        return null;
    }

    public String getAdZip() {
        return this.adZip;
    }

    public String getAd_url_list() {
        return this.ad_url_list;
    }

    public a getAdchoice() {
        return this.adchoice;
    }

    public String getAdvImp() {
        return this.advImp;
    }

    public Map<Integer, String> getAdvImpList() {
        return generateAdImpression(this.advImp);
    }

    public HashMap<String, String> getAks() {
        return this.aks;
    }

    public String getAl() {
        return this.al;
    }

    public int getAutoShowStoreMiniCard() {
        return this.autoShowStoreMiniCard;
    }

    public String getBannerHtml() {
        return this.bannerHtml;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public String getBidToken() {
        return this.bidToken;
    }

    public int getBty() {
        return this.bty;
    }

    public String getCMPTEntryUrl() {
        return this.CMPTEntryUrl;
    }

    public int getCacheLevel() {
        return this.cacheLevel;
    }

    public String getCampaignUnitId() {
        return this.campaignUnitId;
    }

    public boolean getCanStart2C1Anim() {
        return this.canStart2C1Anim;
    }

    public boolean getCanStartMoreOfferAnim() {
        return this.canStartMoreOfferAnim;
    }

    public long getCandidateCacheTime() {
        return this.candidateCacheTime;
    }

    public int getCbd() {
        return this.cbd;
    }

    public int getCbt() {
        return this.cbt;
    }

    public int getClickInterval() {
        return this.clickInterval;
    }

    public int getClickTempSource() {
        return this.clickTempSource;
    }

    public int getClickTimeOutInterval() {
        return this.clickTimeOutInterval;
    }

    public int getClickType() {
        return this.clickType;
    }

    public String getClickURL() {
        return this.clickURL;
    }

    public String getClick_mode() {
        return this.click_mode;
    }

    @Override // com.mbridge.msdk.out.Campaign, com.mbridge.msdk.out.BaseCampaign
    public long getCreativeId() {
        return this.creativeId;
    }

    public String getCurrentLocalRid() {
        if (TextUtils.isEmpty(this.n_lrid) == false) goto L7;
        return this.localRequestId;
    L7:
        return this.n_lrid;
    }

    public String getDeepLinkURL() {
        return this.deepLinkUrl;
    }

    public int getDynamicTempCode() {
        return this.dynamicTempCode;
    }

    public long getEcCrtvId() {
        return this.ecCrtvId;
    }

    public long getEcTemplateId() {
        return this.ecTemplateId;
    }

    public String getEcppv() {
        return this.ecppv;
    }

    public String getEncryptPrice() {
        return this.encryptPrice;
    }

    public String getEndScreenUrl() {
        return this.endScreenUrl;
    }

    public int getEndcard_click_result() {
        return this.endcard_click_result;
    }

    public String getExpIds() {
        return this.expIds;
    }

    public String getExt_data() {
        return this.ext_data;
    }

    public int getFac() {
        return this.fac;
    }

    public int getFca() {
        return this.fca;
    }

    public int getFcb() {
        return this.fcb;
    }

    public int getFilterAdsShowCallState() {
        return this.filterAdsShowCallState;
    }

    public int getFilterAdsVideoCallState() {
        return this.filterAdsVideoCallState;
    }

    public int getFilterCallBackState() {
        return this.filterCallBackState;
    }

    public int getFlb() {
        return this.flb;
    }

    public int getFlbSkipTime() {
        return this.flbSkipTime;
    }

    public String getGifUrl() {
        return this.gifUrl;
    }

    public String getGuidelines() {
        return this.guidelines;
    }

    public String getHost() {
        if (TextUtils.isEmpty(getNoticeUrl()) == true) goto L14;
        Uri r3 = Uri.parse(getNoticeUrl());     // Catch: Exception -> L8
        if (r3 == null) goto L15;
        return r3.getScheme() + "://" + r3.getHost();
    L15:
        return "";
    L8:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        return "";
    L14:
        return "";
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getIa_ext1() {
        return this.ia_ext1;
    }

    public String getIa_ext2() {
        return this.ia_ext2;
    }

    public int getIex() {
        return this.iex;
    }

    public String getImageSize() {
        return this.imageSize;
    }

    public int getImpReportType() {
        return this.impReportType;
    }

    public int getImpUA() {
        return this.impUA;
    }

    public String getImpressionURL() {
    L6:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    L9:
        return this.impressionURL;
    L3:
        if (s0.a().a("v_a_d_p", false) == false) goto L9;
        String r3 = v0.a(this.impressionURL, "&tun=", m0.A() + "");     // Catch: Exception -> L6
        this.impressionURL = r3;     // Catch: Exception -> L6
        return r3;
    }

    public String getInteractiveCache() {
        return this.interactiveCache;
    }

    public int getIsAddSuccesful() {
        return this.isAddSuccesful;
    }

    public int getIsClick() {
        return this.isClick;
    }

    public int getIsDeleted() {
        return this.isDeleted;
    }

    public int getIsDownLoadZip() {
        return this.isDownLoadZip;
    }

    public int getIsTimeoutCheckVideoStatus() {
        return this.isTimeoutCheckVideoStatus;
    }

    public int getJmPd() {
        return this.jmPd;
    }

    public JumpLoaderResult getJumpResult() {
        return this.jumpResult;
    }

    public String getK() {
        return this.f53548k;
    }

    public String getKeyIaIcon() {
        return this.keyIaIcon;
    }

    public int getKeyIaOri() {
        return this.keyIaOri;
    }

    public int getKeyIaRst() {
        return this.keyIaRst;
    }

    public String getKeyIaUrl() {
        return this.keyIaUrl;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLandingType() {
        return this.landingType;
    }

    public int getLinkType() {
        return this.linkType;
    }

    public int getLoadTimeoutState() {
        return this.loadTimeoutState;
    }

    public int getLocalAllowTrackClick() {
        return this.localAllowTrackClick;
    }

    public int getLocalCheckShow() {
        return this.localCheckShow;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public int getMaitve() {
        return this.maitve;
    }

    public String getMaitve_src() {
        return this.maitve_src;
    }

    public b getMediaViewHolder() {
        return this.mediaViewHolder;
    }

    public String getMof_template_url() {
        return this.mof_template_url;
    }

    public int getMof_tplid() {
        return this.mof_tplid;
    }

    public String getMoreOfferJsonData() {
        return this.moreOfferJsonData;
    }

    public String getMp() {
        return this.mp;
    }

    public String getMraid() {
        return this.mraid;
    }

    public String getNLRid() {
        return this.n_lrid;
    }

    public String getNRid() {
        return this.n_rid;
    }

    public j getNativeVideoTracking() {
        return this.nativeVideoTracking;
    }

    public String getNativeVideoTrackingString() {
        return this.nativeVideoTrackingString;
    }

    public String getNetAddress() {
        return this.netAddress;
    }

    public String getNoticeUrl() {
    L6:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    L9:
        return this.noticeUrl;
    L3:
        if (s0.a().a("v_a_d_p", false) == false) goto L9;
        String r3 = v0.a(this.noticeUrl, "&tun=", m0.A() + "");     // Catch: Exception -> L6
        this.noticeUrl = r3;     // Catch: Exception -> L6
        return r3;
    }

    public int getNscpt() {
        return this.nscpt;
    }

    public int getNvT2() {
        return this.nvT2;
    }

    public int getOc_time() {
        return this.oc_time;
    }

    public int getOc_type() {
        return this.oc_type;
    }

    public int getOfferType() {
        return this.offerType;
    }

    public String getOmid() {
        return this.omid;
    }

    public String getOnlyImpressionURL() {
    L6:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    L9:
        return this.onlyImpressionURL;
    L3:
        if (s0.a().a("v_a_d_p", false) == false) goto L9;
        String r3 = v0.a(this.onlyImpressionURL, "&tun=", m0.A() + "");     // Catch: Exception -> L6
        this.onlyImpressionURL = r3;     // Catch: Exception -> L6
        return r3;
    }

    public String getPkgSource() {
        return this.pkgSource;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public int getPlayable_ads_without_video() {
        return this.playable_ads_without_video;
    }

    public long getPlct() {
        return this.plct;
    }

    public long getPlctb() {
        return this.plctb;
    }

    public int getPrivacyButtonTemplateVisibility() {
        return this.privacyButtonTemplateVisibility;
    }

    public String getPrivacyUrl() {
        return this.privacyUrl;
    }

    public int getProgressBarShow() {
        return this.progressBarShow;
    }

    public List<String> getPv_urls() {
        return this.pv_urls;
    }

    public String getQ() {
        return this.f53549q;
    }

    public String getR() {
        return this.f53550r;
    }

    public int getReadyState() {
        return this.readyState;
    }

    public int getReady_rate() {
        return this.ready_rate;
    }

    public String getReasond() {
        return this.reasond;
    }

    public String getReq_ext_data() {
        return this.req_ext_data;
    }

    public String getRequestId() {
        if (TextUtils.isEmpty(this.requestId) == true) goto L7;
        return this.requestId;
    L7:
        if (TextUtils.isEmpty(this.onlyImpressionURL) == true) goto L13;
        Uri r3 = Uri.parse(this.onlyImpressionURL);     // Catch: Exception -> L15
        if (r3 == null) goto L12;
        String r4 = r3.getQueryParameter(JSON_KEY_AD_K);     // Catch: Exception -> L15
        this.requestId = r4;     // Catch: Exception -> L15
        setRequestId(r4);     // Catch: Exception -> L15
    L12:
        return this.requestId;
    L13:
        return null;
    L17:
        return null;
    }

    public String getRequestIdNotice() {
        if (TextUtils.isEmpty(this.requestIdNotice) == true) goto L7;
        return this.requestIdNotice;
    L7:
        if (TextUtils.isEmpty(this.noticeUrl) == true) goto L13;
        Uri r3 = Uri.parse(this.noticeUrl);     // Catch: Exception -> L15
        if (r3 == null) goto L12;
        String r4 = r3.getQueryParameter(JSON_KEY_AD_K);     // Catch: Exception -> L15
        this.requestIdNotice = r4;     // Catch: Exception -> L15
        setRequestIdNotice(r4);     // Catch: Exception -> L15
    L12:
        return this.requestIdNotice;
    L13:
        return "";
    L17:
        return "";
    }

    public int getRetarget_offer() {
        return this.retarget_offer;
    }

    public int getRewardAmount() {
        return this.rewardAmount;
    }

    public String getRewardName() {
        return this.reward_name;
    }

    public int getRewardPlayStatus() {
        return this.rewardPlayStatus;
    }

    public RewardPlus getRewardPlus() {
        return this.rewardPlus;
    }

    public c getRewardTemplateMode() {
        return this.rewardTemplateMode;
    }

    public ArrayList<Integer> getRsIgnoreCheckRule() {
        return this.rsIgnoreCheckRule;
    }

    public String getRsIgnoreCheckRuleString() {
        if (getRsIgnoreCheckRule() != null) goto L5;
        return "";
    L5:
        if (getRsIgnoreCheckRule().size() <= 0) goto L27;
        StringBuilder r3 = new StringBuilder();
        Iterator<Integer> r4 = getRsIgnoreCheckRule().iterator();     // Catch: Throwable -> L11
    L9:
        if (r4.hasNext() == false) goto L14;
        r3.append(r4.next());     // Catch: Throwable -> L11
        r3.append(",");     // Catch: Throwable -> L11
        goto L9
    L14:
        if (r3.length() <= 0) goto L17;
        r3.delete(r3.length() - 1, r3.length());     // Catch: Throwable -> L11
    L17:
        if (TextUtils.isEmpty(r3) == true) goto L28;
        return r3.toString();
    L28:
        return "";
    L11:
        th = move-exception;
        q0.b(TAG, th.getMessage());
        return "";
    L27:
        return "";
    }

    public int getRtinsType() {
        return this.rtinsType;
    }

    public int getSecondRequestIndex() {
        return this.secondRequestIndex;
    }

    public int getSecondShowIndex() {
        return this.secondShowIndex;
    }

    public int getShowCount() {
        return this.showCount;
    }

    public int getShowIndex() {
        return this.showIndex;
    }

    public int getShowStoreMiniCardDelayTime() {
        return this.showStoreMiniCardDelayTime;
    }

    public int getShowType() {
        return this.showType;
    }

    public int getSpareOfferFlag() {
        return this.spareOfferFlag;
    }

    public int getTImp() {
        return this.t_imp;
    }

    public String getT_list() {
        return this.t_list;
    }

    public int getTab() {
        return this.tab;
    }

    public int getTemplate() {
        return this.template;
    }

    public int getTokenRule() {
        int r3 = this.tokenRule;
        if (r3 != 1) goto L5;
        return r3;
    L5:
        return 0;
    }

    public int getTpOffer() {
        return this.tpOffer;
    }

    public int getTrackingTcpPort() {
        return this.trackingTcpPort;
    }

    public int getTriggerClickSource() {
        return this.triggerClickSource;
    }

    public long getTs() {
        return this.ts;
    }

    public int getTyped() {
        return this.typed;
    }

    public int getUseSkipTime() {
        return this.useSkipTime;
    }

    public boolean getUserActivation() {
        return this.userActivation;
    }

    public int getVcn() {
        int r3 = this.vcn;
        if (r3 <= 0) goto L5;
        return r3;
    L5:
        return 1;
    }

    public long getVidCrtvId() {
        return this.vidCrtvId;
    }

    public int getVideoCheckType() {
        return this.videoCheckType;
    }

    public int getVideoCompleteTime() {
        return this.videoCompleteTime;
    }

    public int getVideoCtnType() {
        return this.videoCtnType;
    }

    public String getVideoMD5Value() {
        return this.videoMD5Value;
    }

    public int getVideoPlayProgress() {
        return this.videoPlayProgress;
    }

    public String getVideoResolution() {
        return this.videoResolution;
    }

    public int getVideoSize() {
        return this.videoSize;
    }

    public String getVideoUrlEncode() {
        return this.videoUrlEncode;
    }

    public int getVideo_end_type() {
        return this.video_end_type;
    }

    public int getVst() {
        return this.vst;
    }

    public int getWatchMile() {
        return this.watchMile;
    }

    public int getWtick() {
        return this.wtick;
    }

    public int getcUA() {
        return this.cUA;
    }

    public long getcVersionCode() {
        return this.cVersionCode;
    }

    public String getendcard_url() {
        return this.endcard_url;
    }

    public boolean isActiveOm() {
        if (TextUtils.isEmpty(this.omid) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_URL) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isBidCampaign() {
        return this.isBidCampaign;
    }

    public boolean isCallBackImpression() {
        return this.isCallBackImpression;
    }

    public boolean isCallbacked() {
        return this.isCallbacked;
    }

    public boolean isCampaignIsFiltered() {
        return this.campaignIsFiltered;
    }

    public boolean isDynamicView() {
        return this.isDynamicView;
    }

    public boolean isECTemplateRenderSucc() {
        return this.isECTemplateRenderSucc;
    }

    public boolean isEffectiveOffer(long r10) {
        long r3 = System.currentTimeMillis();
        if (getPlct() <= 0) goto L9;
        if ((getTimestamp() + (getPlct() * 1000)) < r3) goto L7;
        return true;
    L7:
        return false;
    L9:
        if ((getTimestamp() + r10) < r3) goto L11;
        return true;
    L11:
        return false;
    }

    public boolean isHasMBTplMark() {
        return this.hasMBTplMark;
    }

    public boolean isHasReportAdTrackPause() {
        return this.hasReportAdTrackPause;
    }

    public boolean isMraid() {
        return this.isMraid;
    }

    public boolean isReady() {
        return this.isReady;
    }

    public boolean isReport() {
        return this.isReport;
    }

    public boolean isReportClick() {
        return this.isReportClick;
    }

    public boolean isSpareOffer(long r8, long r10) {
        if (isEffectiveOffer(r8) == false) goto L5;
        return false;
    L5:
        long r3 = System.currentTimeMillis();
        if (getPlctb() <= 0) goto L12;
        if ((getTimestamp() + (getPlctb() * 1000)) < r3) goto L10;
        return true;
    L10:
        return false;
    L12:
        if ((getTimestamp() + r10) < r3) goto L14;
        return true;
    L14:
        return false;
    }

    public boolean isTemplateRenderSucc() {
        return this.isTemplateRenderSucc;
    }

    public boolean needShowIDialog() {
        return super.needShowIDialog(this);
    }

    public void setAabEntity(AabEntity r3) {
        this.aabEntity = r3;
    }

    public void setAc(String r3) {
        this.ac = r3;
    }

    public void setAc_s(int r3) {
        this.ac_s = r3;
    }

    @Override // com.mbridge.msdk.out.Campaign, com.mbridge.msdk.out.BaseCampaign
    public void setAdCall(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
    L8:
        super.setAdCall(r3);
        return;
    L5:
        if (this.linkType == 2) goto L7;
        r3 = "Learn more";
        goto L8
    L7:
        r3 = "Install";
        goto L8
    }

    public void setAdHtml(String r3) {
        this.adHtml = r3;
    }

    public void setAdSpaceT(int r3) {
        this.adSpaceT = r3;
    }

    public void setAdType(int r3) {
        this.adType = r3;
    }

    public void setAdZip(String r3) {
        this.adZip = r3;
        boolean r4 = v0.i(r3);
        int r5 = v0.b(r3);
        if (r4 == false) goto L6;
        setDynamicView(true);
        setDynamicTempCode(r5);
        return;
    }

    public void setAd_url_list(String r3) {
        this.ad_url_list = r3;
    }

    public void setAdchoice(a r3) {
        this.adchoice = r3;
    }

    public void setAdvImp(String r3) {
        this.advImp = r3;
    }

    public void setAks(HashMap<String, String> r3) {
        this.aks = r3;
    }

    public void setAl(String r3) {
        this.al = r3;
    }

    public void setAutoShowStoreMiniCard(int r3) {
        this.autoShowStoreMiniCard = r3;
    }

    public void setBannerHtml(String r3) {
        this.bannerHtml = r3;
    }

    public void setBannerUrl(String r3) {
        this.bannerUrl = r3;
    }

    public void setBidToken(String r3) {
        this.bidToken = r3;
    }

    public void setBty(int r3) {
        this.bty = r3;
    }

    public void setCMPTEntryUrl(String r3) {
        this.CMPTEntryUrl = r3;
    }

    public void setCacheLevel(int r3) {
        this.cacheLevel = r3;
    }

    public void setCallBackImpression(boolean r3) {
        this.isCallBackImpression = r3;
    }

    public void setCallbacked(boolean r3) {
        this.isCallbacked = r3;
    }

    public void setCampaignIsFiltered(boolean r3) {
        this.campaignIsFiltered = r3;
    }

    public void setCampaignUnitId(String r3) {
        this.campaignUnitId = r3;
    }

    public void setCanStart2C1Anim(boolean r3) {
        this.canStart2C1Anim = r3;
    }

    public void setCanStartMoreOfferAnim(boolean r3) {
        this.canStartMoreOfferAnim = r3;
    }

    public void setCandidateCacheTime(long r3) {
        this.candidateCacheTime = r3;
    }

    public void setCbd(int r3) {
        this.cbd = r3;
    }

    public void setCbt(int r3) {
        this.cbt = r3;
    }

    public void setClickInterval(int r3) {
        this.clickInterval = r3;
    }

    public void setClickTempSource(int r3) {
        this.clickTempSource = r3;
    }

    public void setClickTimeOutInterval(int r3) {
        this.clickTimeOutInterval = r3;
    }

    public void setClickType(int r3) {
        this.clickType = r3;
    }

    public void setClickURL(String r3) {
        this.clickURL = r3;
    }

    public void setClick_mode(String r3) {
        this.click_mode = r3;
    }

    @Override // com.mbridge.msdk.out.Campaign, com.mbridge.msdk.out.BaseCampaign
    public void setCreativeId(long r3) {
        this.creativeId = r3;
    }

    public void setDeepLinkUrl(String r3) {
        this.deepLinkUrl = r3;
    }

    public void setDynamicTempCode(int r3) {
        this.dynamicTempCode = v0.a(r3);
    }

    public void setDynamicView(boolean r3) {
        this.isDynamicView = r3;
    }

    public void setECTemplateRenderSucc(boolean r3) {
        this.isECTemplateRenderSucc = r3;
    }

    public void setEcCrtvId(long r3) {
        this.ecCrtvId = r3;
    }

    public void setEcTemplateId(long r3) {
        this.ecTemplateId = r3;
    }

    public void setEcppv(String r3) {
        this.ecppv = r3;
    }

    public void setEncryptPrice(String r3) {
        this.encryptPrice = r3;
    }

    public void setEndScreenUrl(String r3) {
        this.endScreenUrl = r3;
    }

    public void setEndcard_click_result(int r3) {
        this.endcard_click_result = r3;
    }

    public void setExpIds(String r3) {
        this.expIds = r3;
    }

    public void setExt_data(String r3) {
        this.ext_data = r3;
    }

    public void setFac(int r3) {
        this.fac = r3;
    }

    public void setFca(int r3) {
        this.fca = r3;
    }

    public void setFcb(int r3) {
        this.fcb = r3;
    }

    public void setFilterAdsShowCallState(int r3) {
        this.filterAdsShowCallState = r3;
    }

    public void setFilterAdsVideoCallState(int r3) {
        if (r3 == 2) goto L5;
    L8:
        this.filterAdsVideoCallState = r3;
        return;
    L5:
        if (this.retarget_offer != 1) goto L7;
        r3 = 1;
        goto L8
    L7:
        r3 = 0;
        goto L8
    }

    public void setFilterCallBackState(int r3) {
        if (r3 == 2) goto L5;
    L8:
        this.filterCallBackState = r3;
        return;
    L5:
        if (this.retarget_offer != 1) goto L7;
        r3 = 1;
        goto L8
    L7:
        r3 = 0;
        goto L8
    }

    public void setFlb(int r3) {
        this.flb = r3;
    }

    public void setFlbSkipTime(int r3) {
        this.flbSkipTime = r3;
    }

    public void setGifUrl(String r3) {
        this.gifUrl = r3;
    }

    public void setGuidelines(String r3) {
        this.guidelines = r3;
    }

    public void setHasMBTplMark(boolean r3) {
        this.hasMBTplMark = r3;
    }

    public void setHasReportAdTrackPause(boolean r3) {
        this.hasReportAdTrackPause = r3;
    }

    public void setHtmlUrl(String r3) {
        this.htmlUrl = r3;
    }

    public void setIa_ext1(String r3) {
        this.ia_ext1 = r3;
    }

    public void setIa_ext2(String r3) {
        this.ia_ext2 = r3;
    }

    public void setIex(int r3) {
        this.iex = r3;
    }

    public void setImageSize(String r3) {
        this.imageSize = r3;
    }

    public void setImpReportType(int r6) {
        this.impReportType = r6;
        if (r6 != 1) goto L19;
        int r3 = this.adType;
        if (r3 != 296) goto L7;
    L8:
        String r4 = getImpressionURL();
        String r5 = getOnlyImpressionURL();
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (r4.contains(JSON_KEY_IMP_REPORT_TYPE) == true) goto L14;
        setImpressionURL(r4 + "&imp_report_type=" + r6);
    L14:
        if (TextUtils.isEmpty(r5) == false) goto L16;
        return;
    L16:
        if (r5.contains(JSON_KEY_IMP_REPORT_TYPE) == true) goto L22;
        setOnlyImpressionURL(r5 + "&imp_report_type=" + r6);
        return;
    L22:
        return;
    L7:
        if (r3 == 42) goto L8;
        return;
    }

    public void setImpUA(int r3) {
        this.impUA = r3;
    }

    public void setImpressionURL(String r3) {
        this.impressionURL = r3;
    }

    public void setInteractiveCache(String r3) {
        this.interactiveCache = r3;
    }

    public void setIsAddSuccesful(int r3) {
        this.isAddSuccesful = r3;
    }

    public void setIsBidCampaign(boolean r3) {
        this.isBidCampaign = r3;
    }

    public void setIsClick(int r3) {
        this.isClick = r3;
    }

    public void setIsDeleted(int r3) {
        this.isDeleted = r3;
    }

    public void setIsDownLoadZip(int r3) {
        this.isDownLoadZip = r3;
    }

    public void setIsMraid(boolean r3) {
        this.isMraid = r3;
    }

    public void setIsTimeoutCheckVideoStatus(int r3) {
        this.isTimeoutCheckVideoStatus = r3;
    }

    public void setJmPd(int r3) {
        this.jmPd = r3;
    }

    public void setJumpResult(JumpLoaderResult r3) {
        this.jumpResult = r3;
    }

    public void setK(String r3) {
        this.f53548k = r3;
    }

    public void setKeyIaIcon(String r3) {
        this.keyIaIcon = r3;
    }

    public void setKeyIaOri(int r3) {
        this.keyIaOri = r3;
    }

    public void setKeyIaRst(int r3) {
        this.keyIaRst = r3;
    }

    public void setKeyIaUrl(String r3) {
        this.keyIaUrl = r3;
    }

    public void setLabel(String r3) {
        this.label = r3;
    }

    public void setLandingType(String r3) {
        this.landingType = r3;
    }

    public void setLinkType(int r3) {
        this.linkType = r3;
    }

    public void setLoadTimeoutState(int r3) {
        this.loadTimeoutState = r3;
    }

    public void setLocalAllowTrackClick(int r3) {
        this.localAllowTrackClick = r3;
    }

    public void setLocalCheckShow(int r3) {
        this.localCheckShow = r3;
    }

    public void setLocalRequestId(String r3) {
        this.localRequestId = r3;
    }

    public void setMaitve(int r3) {
        this.maitve = r3;
    }

    public void setMaitve_src(String r3) {
        this.maitve_src = r3;
    }

    public void setMediaViewHolder(b r3) {
        this.mediaViewHolder = r3;
    }

    public void setMof_template_url(String r3) {
        this.mof_template_url = r3;
        if (TextUtils.isEmpty(r3) == true) goto L9;
        setCMPTEntryUrl(r3);
        boolean r4 = v0.i(r3);
        int r5 = v0.b(r3);
        if (r4 == false) goto L7;
        setDynamicView(true);
        setDynamicTempCode(r5);
    L7:
        setCanStart2C1Anim(v0.h(r3));
        return;
    }

    public void setMof_tplid(int r3) {
        this.mof_tplid = r3;
    }

    public void setMp(String r3) {
        this.mp = r3;
    }

    public void setMraid(String r3) {
        this.mraid = r3;
    }

    public void setNLRid(String r3) {
        this.n_lrid = r3;
    }

    public void setNRid(String r3) {
        this.n_rid = r3;
    }

    public void setNativeVideoTracking(j r3) {
        this.nativeVideoTracking = r3;
    }

    public void setNativeVideoTrackingString(String r3) {
        this.nativeVideoTrackingString = r3;
    }

    public void setNetAddress(String r3) {
        this.netAddress = r3;
    }

    public void setNoticeUrl(String r3) {
        this.noticeUrl = r3;
    }

    public void setNscpt(int r3) {
        this.nscpt = r3;
    }

    public void setNvT2(int r3) {
        this.nvT2 = r3;
    }

    public void setOc_time(int r3) {
        this.oc_time = r3;
    }

    public void setOc_type(int r3) {
        this.oc_type = r3;
    }

    public void setOfferType(int r3) {
        this.offerType = r3;
    }

    public void setOmid(String r3) {
        this.omid = r3;
    }

    public void setOnlyImpressionURL(String r3) {
        this.onlyImpressionURL = r3;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L21;
        e.printStackTrace();
        return;
    L21:
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L18;
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L11
        if (r4 == null) goto L19;
        String r5 = r4.getQueryParameter(URL_KEY_EXP_IDS);     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r5) == true) goto L20;
        setExpIds(r5);     // Catch: Exception -> L11
        return;
    L20:
        return;
    L19:
        return;
    }

    public void setPkgSource(String r3) {
        this.pkgSource = r3;
    }

    public void setPlacementId(String r3) {
        this.placementId = r3;
    }

    public void setPlayable_ads_without_video(int r3) {
        this.playable_ads_without_video = r3;
    }

    public void setPlct(long r3) {
        this.plct = r3;
    }

    public void setPlctb(long r3) {
        this.plctb = r3;
    }

    public void setPrivacyButtonTemplateVisibility(int r3) {
        this.privacyButtonTemplateVisibility = r3;
    }

    public void setPrivacyUrl(String r3) {
        this.privacyUrl = r3;
    }

    public void setProgressBarShow(int r3) {
        this.progressBarShow = r3;
    }

    public void setPv_urls(List<String> r3) {
        this.pv_urls = r3;
    }

    public void setQ(String r3) {
        this.f53549q = r3;
    }

    public void setR(String r3) {
        this.f53550r = r3;
    }

    public void setReady(boolean r3) {
        this.isReady = r3;
    }

    public void setReadyState(int r3) {
        this.readyState = r3;
    }

    public void setReady_rate(int r3) {
        this.ready_rate = r3;
    }

    public void setReasond(String r3) {
        this.reasond = r3;
    }

    public void setReport(boolean r3) {
        this.isReport = r3;
    }

    public void setReportClick(boolean r3) {
        this.isReportClick = r3;
    }

    public void setReq_ext_data(String r3) {
        this.req_ext_data = r3;
    }

    public void setRequestId(String r3) {
        this.requestId = r3;
    }

    public void setRequestIdNotice(String r3) {
        this.requestIdNotice = r3;
    }

    public void setRetarget_offer(int r3) {
        this.retarget_offer = r3;
    }

    public void setRewardAmount(int r3) {
        this.rewardAmount = r3;
    }

    public void setRewardName(String r3) {
        this.reward_name = r3;
    }

    public void setRewardPlayStatus(int r3) {
        this.rewardPlayStatus = r3;
    }

    public void setRewardPlus(RewardPlus r3) {
        this.rewardPlus = r3;
    }

    public void setRewardTemplateMode(c r3) {
        this.rewardTemplateMode = r3;
        if (r3 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3.j()) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(this.mof_template_url) == true) goto L9;
    L11:
        boolean r4 = v0.i(r3.j());
        int r5 = v0.b(r3.j());
        if (r4 == false) goto L14;
        setDynamicView(true);
        setDynamicTempCode(r5);
    L14:
        setMoreOfferAdControl(r3.j(), "template_url");
        return;
    L9:
        if (r3.j().contains(KEY_IS_CMPT_ENTRY) == false) goto L11;
        setCMPTEntryUrl(r3.j());
        goto L11
    }

    public void setRsIgnoreCheckRule(ArrayList<Integer> r3) {
        this.rsIgnoreCheckRule = r3;
    }

    public void setRsIgnoreCheckRuleByString(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L12;
        String[] r6 = r5.split(",");
        if (r6.length <= 0) goto L13;
        ArrayList<Integer> r3 = new ArrayList();
        int r4 = r6.length;
        int r7 = 0;
    L7:
        if (r7 >= r4) goto L9;
        r3.add(Integer.valueOf(Integer.parseInt(r6[r7])));
        r7 = r7 + 1;
        goto L7
    L9:
        setRsIgnoreCheckRule(r3);
        return;
    L13:
        return;
    }

    public void setRtinsType(int r3) {
        this.rtinsType = r3;
    }

    public void setSecondRequestIndex(int r3) {
        this.secondRequestIndex = r3;
    }

    public void setSecondShowIndex(int r3) {
        this.secondShowIndex = r3;
    }

    public void setShowCount(int r3) {
        this.showCount = r3;
    }

    public void setShowIndex(int r3) {
        this.showIndex = r3;
    }

    public void setShowStoreMiniCardDelayTime(int r3) {
        this.showStoreMiniCardDelayTime = r3;
    }

    public void setShowType(int r3) {
        this.showType = r3;
    }

    public void setSpareOfferFlag(int r3) {
        this.spareOfferFlag = r3;
    }

    public void setTImp(int r3) {
        this.t_imp = r3;
    }

    public void setT_list(String r3) {
        this.t_list = r3;
    }

    public void setTab(int r3) {
        this.tab = r3;
    }

    public void setTemplate(int r3) {
        this.template = r3;
    }

    public void setTemplateRenderSucc(boolean r3) {
        this.isTemplateRenderSucc = r3;
    }

    public void setTokenRule(int r3) {
        this.tokenRule = r3;
    }

    public void setTpOffer(int r3) {
        this.tpOffer = r3;
    }

    public void setTrackingTcpPort(int r3) {
        this.trackingTcpPort = r3;
    }

    public void setTriggerClickSource(int r3) {
        this.triggerClickSource = r3;
    }

    public void setTs(long r3) {
        this.ts = r3;
    }

    public void setTyped(int r3) {
        this.typed = r3;
    }

    public void setUseSkipTime(int r3) {
        this.useSkipTime = r3;
    }

    public void setUserActivation(boolean r3) {
        this.userActivation = r3;
    }

    public void setVcn(int r3) {
        this.vcn = r3;
    }

    public void setVidCrtvId(long r3) {
        this.vidCrtvId = r3;
    }

    public void setVideoCheckType(int r3) {
        if (r3 <= 2) goto L5;
    L9:
        this.videoCheckType = 2;
        return;
    L5:
        if (r3 < 1) goto L9;
        this.videoCheckType = r3;
    }

    public void setVideoCompleteTime(int r3) {
        this.videoCompleteTime = r3;
    }

    public void setVideoCtnType(int r3) {
        if (r3 > 2) goto L8;
        if (r3 < 1) goto L8;
        this.videoCtnType = r3;
        return;
    L8:
        this.videoCtnType = 1;
    }

    public void setVideoMD5Value(String r3) {
        this.videoMD5Value = r3;
    }

    public void setVideoPlayProgress(int r3) {
        this.videoPlayProgress = r3;
    }

    public void setVideoResolution(String r3) {
        this.videoResolution = r3;
    }

    public void setVideoSize(int r3) {
        this.videoSize = r3;
    }

    public void setVideoUrlEncode(String r3) {
        this.videoUrlEncode = r3;
    }

    public void setVideo_end_type(int r3) {
        this.video_end_type = r3;
    }

    public void setVst(int r3) {
        this.vst = r3;
    }

    public void setWatchMile(int r3) {
        this.watchMile = r3;
    }

    public void setWtick(int r3) {
        this.wtick = r3;
    }

    public void setcUA(int r3) {
        this.cUA = r3;
    }

    public void setcVersionCode(long r3) {
        this.cVersionCode = r3;
    }

    public void setendcard_url(String r3) {
        this.endcard_url = r3;
        if (TextUtils.isEmpty(this.mof_template_url) == false) goto L13;
        c r4 = this.rewardTemplateMode;
        if (r4 == null) goto L9;
        if (TextUtils.isEmpty(c.a(r4)) == false) goto L13;
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (r3.contains(KEY_IS_CMPT_ENTRY) == false) goto L13;
        setCMPTEntryUrl(r3);
    L13:
        setCanStartMoreOfferAnim(v0.h(r3));
        setMoreOfferAdControl(r3, ENDCARD_URL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.mbridge.msdk.foundation.entity.CampaignEx] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14, types: [com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.out.Campaign] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.out.Campaign] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    public static CampaignEx parseCampaign(JSONObject r18, String r19, String r20, String r21, boolean r22, CampaignUnit r23, String r24, String r25) {
        String r3 = JSON_KEY_AAB;
        JSONObject r11 = dealV5Temp(r18);
        if (r11 != null) goto L157;
        return null;
    L157:
        ?? r13 = new CampaignEx();     // Catch: Exception -> L130
        String r14 = r11.optString(JSON_KEY_AD_AKS);     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r14) == true) goto L15;
        JSONObject r15 = new JSONObject(r14);     // Catch: Exception -> L12
        Iterator<String> r16 = r15.keys();     // Catch: Exception -> L12
        CampaignEx r110 = null;
        HashMap r12 = new HashMap();     // Catch: Exception -> L12
    L8:
        if (r16 == null) goto L14;
        if (r16.hasNext() == false) goto L14;
        Iterator<String> r17 = r16;
        String r111 = r16.next();     // Catch: Exception -> L12
        String r112 = r3;
        r12.put(r111, r15.optString(r111));     // Catch: Exception -> L12
        r3 = r112;
        r16 = r17;
    L14:
        String r113 = r3;
        r13.setAks(r12);     // Catch: Exception -> L12
    L17:
        if (TextUtils.isEmpty(r24) == true) goto L141;
        r13.setBidToken(r24);     // Catch: Exception -> L12
        r13.setIsBidCampaign(true);     // Catch: Exception -> L12
    L141:
        r13.setReady_rate(r11.optInt(JSON_KEY_READY_RATE, -1));     // Catch: Exception -> L136
        JSONObject r114 = r11.optJSONObject(JSON_KEY_EXT_DATA);     // Catch: Exception -> L136
        if (r114 == null) goto L22;
        r13.setExt_data(r114.toString());     // Catch: Exception -> L136
    L22:
        r13.setMof_tplid(r11.optInt(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID));     // Catch: Exception -> L136
        r13.setMof_template_url(r11.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL));     // Catch: Exception -> L136
        r13.setNscpt(r11.optInt(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT));     // Catch: Exception -> L136
        new JSONArray();     // Catch: Exception -> L136
        JSONArray r115 = r11.optJSONArray("pv_urls");     // Catch: Exception -> L136
        if (r115 != null) goto L25;
    L30:
        ?? r116 = r110;
    L31:
        r13.setPv_urls(r116);     // Catch: Exception -> L136
        JSONObject r4 = r11.optJSONObject(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA);     // Catch: Exception -> L136
        if (r4 == null) goto L34;
        r13.setReq_ext_data(r4.toString());     // Catch: Exception -> L136
        goto L34
    L25:
        if (r115.length() <= 0) goto L30;
        r116 = new ArrayList(r115.length());     // Catch: Exception -> L136
        int r117 = 0;
    L28:
        if (r117 >= r115.length()) goto L31;
        r116.add(r115.optString(r117));     // Catch: Exception -> L136
        r117 = r117 + 1;     // Catch: Exception -> L136
    L34:
        r13.setId(r11.optString("id"));     // Catch: Exception -> L12
        r13.setAppName(r11.optString("title"));     // Catch: Exception -> L12
        r13.setCampaignUnitId(r11.optString("unitId", ""));     // Catch: Exception -> L12
        r13.setAppDesc(r11.optString(JSON_KEY_DESC));     // Catch: Exception -> L12
        r13.setPackageName(r11.optString("package_name"));     // Catch: Exception -> L12
        r13.setRtinsType(r11.optInt(JSON_KEY_RETARGET_TYPE));     // Catch: Exception -> L12
        r13.setIconUrl(r11.optString(JSON_KEY_ICON_URL));     // Catch: Exception -> L12
        r13.setImageUrl(r11.optString(JSON_KEY_IMAGE_URL));     // Catch: Exception -> L12
        r13.setSize(r11.optString(JSON_KEY_APP_SIZE));     // Catch: Exception -> L12
        r13.setImageSize(r11.optString(JSON_KEY_IMAGE_SIZE));     // Catch: Exception -> L12
        r13.setImpressionURL(DomainCampaignEx.replaceValueByKey(r23, r13, r11.optString(JSON_KEY_IMPRESSION_URL)));     // Catch: Exception -> L12
        r13.setClickURL(DomainCampaignEx.replaceValueByKey(r23, r13, r11.optString(JSON_KEY_CLICK_URL)));     // Catch: Exception -> L12
        r13.setRewardPlus(RewardPlus.parseByString(r11.optString(JSON_KEY_REWARD_PLUS)));     // Catch: Exception -> L12
        r13.setWtick(r11.optInt(JSON_KEY_WITHOUT_INSTALL_CHECK));     // Catch: Exception -> L12
        r13.setDeepLinkUrl(DomainCampaignEx.replaceValueByKey(r23, r13, r11.optString(JSON_KEY_DEEP_LINK_URL)));     // Catch: Exception -> L12
        r13.setUserActivation(r11.optBoolean(JSON_KEY_USER_ACTIVATION, false));     // Catch: Exception -> L12
        r13.setNoticeUrl(DomainCampaignEx.replaceValueByKey(r23, r13, r11.optString(JSON_KEY_NOTICE_URL)));     // Catch: Exception -> L12
        r13.setTemplate(r11.optInt("template"));     // Catch: Exception -> L12
        r13.setType(r11.optInt(JSON_KEY_AD_SOURCE_ID, 1));     // Catch: Exception -> L12
        r13.setFca(r11.optInt(JSON_KEY_FCA));     // Catch: Exception -> L12
        r13.setFcb(r11.optInt(JSON_KEY_FCB));     // Catch: Exception -> L12
        r13.setEndcard_click_result(r11.optInt(JSON_KEY_ENDCARD_CLICK));     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r11.optString("rating")) == true) goto L38;
        r13.setRating(Double.parseDouble(r11.optString("rating", "0")));     // Catch: Exception -> L12
    L38:
        if (TextUtils.isEmpty(r11.optString(JSON_KEY_NUMBER_RATING)) == true) goto L40;
        r13.setNumberRating(r11.optInt(JSON_KEY_NUMBER_RATING, 333333));     // Catch: Exception -> L12
    L40:
        r13.setClick_mode(r11.optString(JSON_KEY_CLICK_MODE));     // Catch: Exception -> L12
        r13.setLandingType(r11.optString(JSON_KEY_LANDING_TYPE));     // Catch: Exception -> L12
        r13.setLinkType(r11.optInt(JSON_KEY_LINK_TYPE, 4));     // Catch: Exception -> L12
        r13.setClickInterval(r11.optInt(JSON_KEY_CLICK_INTERVAL));     // Catch: Exception -> L12
        r13.setAdCall(r11.optString(JSON_KEY_CTA_TEXT));     // Catch: Exception -> L12
        r13.setAd_url_list(r11.optString(JSON_KEY_AD_URL_LIST));     // Catch: Exception -> L12
        r13.setRetarget_offer(r11.optInt(JSON_KEY_RETARGET_OFFER, 2));     // Catch: Exception -> L12
        String r5 = r11.optString(JSON_KEY_VIDEO_URL);     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r5) == true) goto L45;
        if (r22 == false) goto L44;
        r13.setVideoUrlEncode(r5);     // Catch: Exception -> L12
        goto L45
    L44:
        r13.setVideoUrlEncode(k0.a(r5));     // Catch: Exception -> L12
    L45:
        r13.setVideoCompleteTime(r11.optInt(JSON_KEY_VIDEO_COMPLETE_TIME));     // Catch: Exception -> L12
        r13.setVideoLength(r11.optInt(JSON_KEY_VIDEO_LENGTHL));     // Catch: Exception -> L12
        r13.setVideoSize(r11.optInt(JSON_KEY_VIDEO_SIZE));     // Catch: Exception -> L12
        r13.setVideoResolution(r11.optString(JSON_KEY_VIDEO_RESOLUTION));     // Catch: Exception -> L12
        r13.setWatchMile(r11.optInt(JSON_KEY_WATCH_MILE));     // Catch: Exception -> L12
        r13.setTimestamp(System.currentTimeMillis());     // Catch: Exception -> L12
        r13.setOnlyImpressionURL(DomainCampaignEx.replaceValueByKey(r23, r13, r19));     // Catch: Exception -> L12
    L49:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L12
    L54:
        r13.setBty(r11.optInt(JSON_KEY_BTY));     // Catch: Exception -> L12
        r13.setAdvImp(r11.optString(JSON_KEY_ADVIMP));     // Catch: Exception -> L12
        r13.setTImp(r11.optInt(JSON_KEY_T_IMP));     // Catch: Exception -> L12
        r13.setHtmlUrl(r20);     // Catch: Exception -> L12
        r13.setEndScreenUrl(r21);     // Catch: Exception -> L12
        r13.setGuidelines(r11.optString(JSON_KEY_GUIDELINES));     // Catch: Exception -> L12
        r13.setOfferType(r11.optInt(JSON_KEY_OFFER_TYPE));     // Catch: Exception -> L12
        r13.setRewardName(r11.optString(JSON_KEY_REWARD_NAME));     // Catch: Exception -> L12
        r13.setRewardAmount(r11.optInt(JSON_KEY_REWARD_AMOUNT));     // Catch: Exception -> L12
        String r6 = DomainCampaignEx.replaceValueByKey(r23, r13, r11.optString(JSON_NATIVE_VIDEO_AD_TRACKING));     // Catch: Exception -> L137
        if (TextUtils.isEmpty(r6) == true) goto L58;
        r13.setNativeVideoTrackingString(r6);     // Catch: Exception -> L137
        r13.setNativeVideoTracking(TrackingStr2Object(r6));     // Catch: Exception -> L137
    L58:
        r13.setVideo_end_type(r11.optInt(VIDEO_END_TYPE, 2));     // Catch: Exception -> L12
        if (isBreakCampainOrSetItByEndCard(r13, r11.optString(ENDCARD_URL)) == false) goto L61;
        return r110;
    L61:
        r13.setPlayable_ads_without_video(r11.optInt(PLAYABLE_ADS_WITHOUT_VIDEO, 1));     // Catch: Exception -> L12
        r13.setVideoMD5Value("");     // Catch: Exception -> L12
        if (r11.has(JSON_KEY_NV_T2) == false) goto L65;
        r13.setNvT2(r11.optInt(JSON_KEY_NV_T2));     // Catch: Exception -> L12
    L65:
        if (r11.has(JSON_KEY_GIF_URL) == false) goto L67;
        r13.setGifUrl(r11.optString(JSON_KEY_GIF_URL));     // Catch: Exception -> L12
    L67:
        r13.setRewardTemplateMode(c.a(r11.optJSONObject(JSON_KEY_REWARD_TEMPLATE)));     // Catch: Exception -> L12
        r13.setClickTimeOutInterval(r11.optInt(JSON_KEY_CLICK_TIMEOUT_INTERVAL, 2));     // Catch: Exception -> L12
        r13.setImpUA(r11.optInt(JSON_KEY_IMP_UA, 1));     // Catch: Exception -> L12
        r13.setcUA(r11.optInt(JSON_KEY_C_UA, 1));     // Catch: Exception -> L12
        r13.setJmPd(r11.optInt(JSON_KEY_JM_PD));     // Catch: Exception -> L12
        r13.setKeyIaIcon(r11.optString("ia_icon"));     // Catch: Exception -> L12
        r13.setKeyIaRst(r11.optInt("ia_rst"));     // Catch: Exception -> L12
        r13.setKeyIaUrl(r11.optString("ia_url"));     // Catch: Exception -> L12
        r13.setKeyIaOri(r11.optInt("ia_ori"));     // Catch: Exception -> L12
        r13.setAdType(r23.getAdType());     // Catch: Exception -> L12
        r13.setTpOffer(r11.optInt(JSON_KEY_TP_OFFER));     // Catch: Exception -> L12
        r13.setFac(r11.optInt(JSON_KEY_FAC));     // Catch: Exception -> L12
        r13.setIa_ext1(r11.optString(KEY_IA_EXT1));     // Catch: Exception -> L12
        r13.setIa_ext2(r11.optString(KEY_IA_EXT2));     // Catch: Exception -> L12
        r13.setIsDownLoadZip(r11.optInt(KEY_IS_DOWNLOAD));     // Catch: Exception -> L12
        r13.setInteractiveCache(r11.optString(KEY_IA_CACHE));     // Catch: Exception -> L12
        r13.setOc_time(r11.optInt(KEY_OC_TIME));     // Catch: Exception -> L12
        r13.setOc_type(r11.optInt(KEY_OC_TYPE));     // Catch: Exception -> L12
        r13.setT_list(r11.optString(KEY_T_LIST));     // Catch: Exception -> L12
        r13.setAdchoice(a.c(r11.optString(KEY_ADCHOICE, "")));     // Catch: Exception -> L12
        r13.setPlct(r11.optLong(JSON_KEY_PLCT));     // Catch: Exception -> L12
        r13.setCandidateCacheTime(r11.optLong(JSON_KEY_C_C_TIME));     // Catch: Exception -> L12
        r13.setPlctb(r11.optLong(JSON_KEY_PLCTB));     // Catch: Exception -> L12
        r13.setCreativeId(r11.optLong(JSON_KEY_CREATIVE_ID));     // Catch: Exception -> L12
        r13.setVidCrtvId(r11.optLong(JSON_KEY_VIDEO_CREATIVE_ID));     // Catch: Exception -> L12
        r13.setEcCrtvId(r11.optLong(JSON_KEY_EC_CREATIVE_ID));     // Catch: Exception -> L12
        r13.setEcTemplateId(r11.optLong(JSON_KEY_EC_TEMP_ID));     // Catch: Exception -> L12
        String r7 = r11.optString("cam_tpl_url");     // Catch: Exception -> L12
        Uri r8 = Uri.parse(r7);     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r8.getPath()) == false) goto L70;
    L74:
        r13.setBannerUrl(r7);     // Catch: Exception -> L12
    L75:
        r13.setBannerHtml(r11.optString("cam_html"));     // Catch: Exception -> L12
        r13.setAdHtml(r11.optString("cam_html"));     // Catch: Exception -> L12
        String r9 = r11.optString(JSON_KEY_MRAID);     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r9) == true) goto L79;
        ?? r118 = 1;
        r13.setIsMraid(true);     // Catch: Exception -> L12
        r13.setMraid(r9);     // Catch: Exception -> L12
    L84:
        JSONArray r10 = r11.optJSONArray(KEY_OMID);     // Catch: Exception -> L12
        if (r10 == null) goto L87;
        r13.setOmid(r10.toString());     // Catch: Exception -> L12
    L153:
        r13.setPlacementId(r11.optString(MBridgeConstans.PLACEMENT_ID));     // Catch: Exception -> L12
        r13.setMaitve(r11.optInt(JSON_KEY_MAITVE));     // Catch: Exception -> L12
        r13.setMaitve_src(r11.optString(JSON_KEY_MAITVESRC));     // Catch: Exception -> L12
        r13.setFlb(r11.optInt(JSON_KEY_FLB));     // Catch: Exception -> L12
        r13.setCbd(r11.optInt(JSON_KEY_NEW_INTERSTITIAL_CBD, -2));     // Catch: Exception -> L12
        r13.setVst(r11.optInt(JSON_KEY_NEW_INTERSTITIAL_VST, -2));     // Catch: Exception -> L12
        r13.setUseSkipTime(r11.optInt(JSON_KEY_USE_SKIP_TIME, 0));     // Catch: Exception -> L12
        r13.setProgressBarShow(r11.optInt(JSON_KEY_PROG_BAR, 0));     // Catch: Exception -> L12
        r13.setAdSpaceT(r11.optInt(JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, 1));     // Catch: Exception -> L12
        r13.setFlbSkipTime(r11.optInt(JSON_KEY_FLB_SKIP_TIME));     // Catch: Exception -> L12
        r118 = DomainCampaignEx.parseCampaign(r11, r13);     // Catch: Exception -> L12
        r118.setImpressionURL(v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), r118.getPackageName(), r118.getImpressionURL()));     // Catch: Exception -> L94
    L96:
        r118.setVideoCheckType(r11.optInt(JSON_KEY_VIDEO_CHECK_TYPE, 2));     // Catch: Exception -> L102
        r118.setVideoCtnType(r11.optInt(JSON_KEY_VIDEO_CTN_TYPE, 1));     // Catch: Exception -> L102
        JSONArray r26 = r11.optJSONArray(JSON_KEY_RS_IGNORE_CHECK_RULE);     // Catch: Exception -> L102
        if (r26 != null) goto L104;
        String r27 = r11.optString(JSON_KEY_RS_IGNORE_CHECK_RULE);     // Catch: Exception -> L102
        if (TextUtils.isEmpty(r27) == true) goto L104;
        r26 = new JSONArray(r27);     // Catch: Exception -> L102 JSONException -> L138
    L104:
        if (r26 != null) goto L106;
    L114:
        String r28 = r113;
        if (r11.has(r28) == false) goto L145;
        r118.setAabEntity(AabEntity.parser(r11.getString(r28)));     // Catch: Exception -> L102
    L145:
        r118.setPrivacyUrl(r11.optString(JSON_KEY_PRIVACY_URL, ""));     // Catch: Exception -> L119
        r118.setPrivacyButtonTemplateVisibility(r11.optInt(PRIVACY_BUTTON_VIDEO_TEMPLATE_SWITCH, 0));     // Catch: Exception -> L119
    L121:
        r118.setImpReportType(r11.optInt(JSON_KEY_IMP_REPORT_TYPE, 0));     // Catch: Exception -> L102
        r118.setAutoShowStoreMiniCard(r11.optInt(JSON_KEY_AUTO_SHOW_MINI_CARD, 0));     // Catch: Exception -> L102
        r118.setShowStoreMiniCardDelayTime(r11.optInt(JSON_KEY_SHOW_MINI_CARD_DELAY_TIME, 0));     // Catch: Exception -> L102
        String r29 = r11.optString(KEY_ACTIVITY_PATH_AND_NAME);     // Catch: Exception -> L102
        if (TextUtils.isEmpty(r29) == false) goto L139;
    L127:
        r118.setSecondRequestIndex(r23.getSecondRequestIndex());     // Catch: Exception -> L102
        r118.setSecondShowIndex(r23.getSecondShowIndex());     // Catch: Exception -> L102
        r118.setFilterCallBackState(r11.optInt(KEY_SECOND_REQUEST_CALLBACK_STATE, 2));     // Catch: Exception -> L102
        r118.setFilterAdsShowCallState(r11.optInt(KEY_SECOND_FILTER_AD_SHOW_CALL_STATE, 0));     // Catch: Exception -> L102
        r118.setFilterAdsVideoCallState(r11.optInt(KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE, 2));     // Catch: Exception -> L102
        r118.setLocalCheckShow(r11.optInt(KEY_LOCAL_CHECK_STATE));     // Catch: Exception -> L102
        r118.setLocalAllowTrackClick(r11.optInt(KEY_LOCAL_ALLOW_TRACK_CLICK));     // Catch: Exception -> L102
        return r118;
    L139:
        r118.setAc(r29);     // Catch: Exception -> L125
    L125:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L102
        goto L127
    L119:
        e = move-exception;
        q0.b(MBInterstitialActivity.INTENT_CAMAPIGN, e.getMessage());     // Catch: Exception -> L102
        goto L121
    L106:
        if (r26.length() <= 0) goto L114;
        ArrayList r30 = new ArrayList();     // Catch: Exception -> L102
        int r31 = 0;
    L109:
        if (r31 >= r26.length()) goto L112;
        r30.add(Integer.valueOf(r26.optInt(r31)));     // Catch: Exception -> L102
        r31 = r31 + 1;     // Catch: Exception -> L102
        goto L109
    L112:
        if (r30.size() <= 0) goto L114;
        r118.setRsIgnoreCheckRule(r30);     // Catch: Exception -> L102
        goto L114
    L94:
        e = move-exception;
        q0.b(MBInterstitialActivity.INTENT_CAMAPIGN, e.getMessage());     // Catch: Exception -> L102
    L102:
        e = e;
    L132:
        e.printStackTrace();
        return r118;
    L87:
        if (TextUtils.isEmpty(r11.optString(KEY_OMID)) == true) goto L89;
        r13.setOmid(r11.optString(KEY_OMID));     // Catch: Exception -> L12
        goto L153
    L89:
        r13.setOmid(r110);     // Catch: Exception -> L12
        goto L153
    L79:
        if (TextUtils.isEmpty(r13.getAdHtml()) == false) goto L81;
    L83:
        r118 = 0;
        r13.setIsMraid(false);     // Catch: Exception -> L12
        goto L84
    L81:
        if (r13.getAdHtml().contains("<MBTPLMARK>") == true) goto L83;
        r118 = 1;
        r13.setIsMraid(true);     // Catch: Exception -> L12
        goto L84
    L70:
        if (r8.getPath().endsWith(".zip") == false) goto L72;
    L73:
        r13.setAdZip(r7);     // Catch: Exception -> L12
        goto L75
    L72:
        if (r8.getPath().endsWith(".ZIP") == false) goto L74;
    L47:
        if (TextUtils.isEmpty(r25) == true) goto L51;
        r13.setEcppv(r25);     // Catch: Exception -> L49
    L51:
        r13.setAc_s(r11.optInt(KEY_ACTIVITY_CHECK_SWITCH, 1));     // Catch: Exception -> L49
    L15:
        r113 = JSON_KEY_AAB;
        r110 = null;
    L12:
        e = e;
        r118 = r13;
    L130:
        e = e;
        r118 = 0;
        goto L132
    }

    public static JSONObject campaignToJsonObject(CampaignEx r4) throws JSONException {
        JSONObject r3 = new JSONObject();
        r3.put("id", r4.getId());
        r3.put(JSON_KEY_FLB, r4.getFlb());
        r3.put(JSON_KEY_FLB_SKIP_TIME, r4.getFlbSkipTime());
        r3.put(JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, r4.getAdSpaceT());
        r3.put(JSON_KEY_NEW_INTERSTITIAL_VST, r4.getVst());
        r3.put(JSON_KEY_USE_SKIP_TIME, r4.getUseSkipTime());
        r3.put(JSON_KEY_PROG_BAR, r4.getProgressBarShow());
        r3.put(JSON_KEY_NEW_INTERSTITIAL_CBD, r4.getCbd());
        if (TextUtils.isEmpty(r4.getCampaignUnitId()) == true) goto L6;
        r3.put("unitId", r4.getCampaignUnitId());
    L6:
        if (TextUtils.isEmpty(r4.getExt_data()) == true) goto L12;
        r3.put(JSON_KEY_EXT_DATA, new JSONObject(r4.getExt_data()));     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
    L12:
        if (TextUtils.isEmpty(r4.getReq_ext_data()) == true) goto L18;
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA, new JSONObject(r4.getReq_ext_data()));     // Catch: JSONException -> L15
    L15:
        e = move-exception;
        e.printStackTrace();
    L18:
        if (r4.getPv_urls() == null) goto L31;
        if (r4.getPv_urls().size() <= 0) goto L31;
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L25
        Iterator<String> r6 = r4.getPv_urls().iterator();     // Catch: JSONException -> L25
    L23:
        if (r6.hasNext() == false) goto L27;
        r5.put(r6.next());     // Catch: JSONException -> L25
        goto L23
    L27:
        r3.put("pv_urls", r5);     // Catch: JSONException -> L25
    L25:
        e = move-exception;
        e.printStackTrace();
    L31:
        if (TextUtils.isEmpty(r4.getMof_template_url()) == true) goto L33;
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID, r4.getMof_tplid());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL, r4.getMof_template_url());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT, r4.getNscpt());
    L33:
        r3.put(JSON_KEY_READY_RATE, r4.getReady_rate());
        r3.put("title", r4.getAppName());
        r3.put(JSON_KEY_DESC, r4.getAppDesc());
        r3.put("package_name", r4.getPackageName());
        r3.put(JSON_KEY_RETARGET_TYPE, r4.getRtinsType());
        r3.put(JSON_KEY_ICON_URL, r4.getIconUrl());
        r3.put(JSON_KEY_IMAGE_URL, r4.getImageUrl());
        r3.put(JSON_KEY_APP_SIZE, r4.getSize());
        r3.put(JSON_KEY_IMAGE_SIZE, r4.getImageSize());
        r3.put(JSON_KEY_IMPRESSION_URL, r4.getImpressionURL());
        r3.put(JSON_KEY_CLICK_URL, r4.getClickURL());
        if (r4.getRewardPlus() == null) goto L36;
        r3.put(JSON_KEY_REWARD_PLUS, r4.getRewardPlus().toJsonObject());
    L36:
        r3.put(JSON_KEY_WITHOUT_INSTALL_CHECK, r4.getWtick());
        r3.put(JSON_KEY_DEEP_LINK_URL, r4.getDeepLinkURL());
        r3.put(JSON_KEY_USER_ACTIVATION, r4.getUserActivation());
        r3.put(JSON_KEY_NOTICE_URL, r4.getNoticeUrl());
        r3.put("template", r4.getTemplate());
        r3.put(JSON_KEY_AD_SOURCE_ID, r4.getType());
        r3.put(JSON_KEY_FCA, r4.getFca());
        r3.put(JSON_KEY_FCB, r4.getFcb());
        r3.put("rating", r4.getRating() + "");
        r3.put(JSON_KEY_NUMBER_RATING, r4.getNumberRating());
        r3.put(JSON_KEY_CLICK_MODE, r4.getClick_mode());
        r3.put(JSON_KEY_LANDING_TYPE, r4.getLandingType());
        r3.put(JSON_KEY_LINK_TYPE, r4.getLinkType());
        r3.put(JSON_KEY_CLICK_INTERVAL, r4.getClickInterval());
        r3.put(JSON_KEY_CTA_TEXT, r4.getAdCall());
        r3.put(JSON_KEY_ENDCARD_CLICK, r4.getEndcard_click_result());
        r3.put(JSON_KEY_RETARGET_OFFER, r4.getRetarget_offer());
        r3.put(JSON_KEY_VIDEO_URL, r4.getVideoUrlEncode());
        r3.put(JSON_KEY_VIDEO_LENGTHL, r4.getVideoLength());
        r3.put(JSON_KEY_VIDEO_SIZE, r4.getVideoSize());
        r3.put(JSON_KEY_VIDEO_RESOLUTION, r4.getVideoResolution());
        r3.put(JSON_KEY_WATCH_MILE, r4.getWatchMile());
        r3.put(JSON_KEY_AD_URL_LIST, r4.getAd_url_list());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ONLY_IMPRESSION_URL, r4.getOnlyImpressionURL());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I, r4.getNetAddress());
        r3.put(KEY_ACTIVITY_CHECK_SWITCH, r4.getAc_s());
        r3.put(JSON_KEY_ECPPV, r4.getEcppv());
        r3.put(JSON_KEY_BTY, r4.getBty());
        r3.put(JSON_KEY_T_IMP, r4.getTImp());
        r3.put(JSON_KEY_ADVIMP, r4.getAdvImp());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL, r4.getHtmlUrl());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL, r4.getEndScreenUrl());
        r3.put(JSON_KEY_GUIDELINES, r4.getGuidelines());
        r3.put(JSON_KEY_OFFER_TYPE, r4.getOfferType());
        r3.put(JSON_KEY_REWARD_AMOUNT, r4.getRewardAmount());
        r3.put(JSON_KEY_REWARD_NAME, r4.getRewardName());
        r3.put(JSON_KEY_GIF_URL, r4.getGifUrl());
        if (a1.b(r4.getNativeVideoTrackingString()) == false) goto L39;
        r3.put(JSON_NATIVE_VIDEO_AD_TRACKING, new JSONObject(r4.getNativeVideoTrackingString()));
    L39:
        r3.put(VIDEO_END_TYPE, r4.getVideo_end_type());
        r3.put(ENDCARD_URL, r4.getendcard_url());
        r3.put(PLAYABLE_ADS_WITHOUT_VIDEO, r4.getPlayable_ads_without_video());
        if (r4.getRewardTemplateMode() != null) goto L42;
    L44:
        r3.put(JSON_KEY_REWARD_VIDEO_MD5, r4.getVideoMD5Value());
        r3.put(JSON_KEY_CLICK_TIMEOUT_INTERVAL, r4.getClickTimeOutInterval());
        r3.put(JSON_KEY_C_UA, r4.getcUA());
        r3.put(JSON_KEY_IMP_UA, r4.getImpUA());
        r3.put(JSON_KEY_JM_PD, r4.getJmPd());
        r3.put("ia_icon", r4.getKeyIaIcon());
        r3.put("ia_rst", r4.getKeyIaRst());
        r3.put("ia_url", r4.getKeyIaUrl());
        r3.put("ia_ori", r4.getKeyIaOri());
        r3.put("ad_type", r4.getAdType());
        r3.put(KEY_IA_EXT1, r4.getIa_ext1());
        r3.put(KEY_IA_EXT2, r4.getIa_ext2());
        r3.put(KEY_IS_DOWNLOAD, r4.getIsDownLoadZip());
        r3.put(KEY_IA_CACHE, r4.getInteractiveCache());
        r3.put(KEY_OC_TYPE, r4.getOc_type());
        r3.put(KEY_OC_TIME, r4.getOc_time());
        r3.put(KEY_T_LIST, r4.getT_list());
        a r7 = r4.getAdchoice();
        if (r7 == null) goto L47;
        r3.put(KEY_ADCHOICE, new JSONObject(r7.d()));
    L47:
        r3.put(JSON_KEY_PLCT, r4.getPlct());
        r3.put(JSON_KEY_PLCTB, r4.getPlctb());
        r3.put(JSON_KEY_C_C_TIME, r4.getCandidateCacheTime());
        r3.put(KEY_OMID, r4.getOmid());
        r3.put(JSON_KEY_CREATIVE_ID, r4.getCreativeId());
        r3.put("cam_html", r4.getBannerHtml());
        if (r4.getBannerUrl() == null) goto L50;
        String r8 = r4.getBannerUrl();
    L51:
        r3.put("cam_tpl_url", r8);
        r3.put(JSON_KEY_MRAID, r4.getMraid());
        r3.put(JSON_KEY_MRAIDFORH5, r4.getMraid());
        r3.put(JSON_KEY_TIMESTAMP, r4.getTimestamp());
        r3.put(JSON_KEY_HB, r4.isBidCampaign);
        r3.put(MBridgeConstans.PLACEMENT_ID, r4.getPlacementId());
        r3.put(JSON_KEY_MAITVE, r4.getMaitve());
        r3.put(JSON_KEY_MAITVESRC, r4.getMaitve_src());
        r3.put("vcn", r4.getVcn());
        r3.put("token_r", r4.getTokenRule());
        r3.put("encrypt_p", r4.getEncryptPrice());
        r3.put(JSON_KEY_VIDEO_COMPLETE_TIME, r4.getVideoCompleteTime());
        r3.put(JSON_KEY_RS_IGNORE_CHECK_RULE, r4.getRsIgnoreCheckRule());
        r3.put(JSON_KEY_VIDEO_CHECK_TYPE, r4.getVideoCheckType());
        r3.put(JSON_KEY_VIDEO_CTN_TYPE, r4.getVideoCtnType());
        r3.put(JSON_KEY_TP_OFFER, r4.getTpOffer());
        r3.put(JSON_KEY_FAC, r4.getFac());
        r3.put(JSON_KEY_LOCAL_REQUEST_ID, r4.getLocalRequestId());
        r3.put(JSON_KEY_PRIVACY_URL, r4.getPrivacyUrl());
        r3.put(PRIVACY_BUTTON_VIDEO_TEMPLATE_SWITCH, r4.getPrivacyButtonTemplateVisibility());
        r3.put("misk_spt", v0.a());     // Catch: JSONException -> L58
        r3.put("misk_spt_det", v0.c());     // Catch: JSONException -> L58
    L54:
        if (r4.getAabEntity() == null) goto L56;
        r3.put(JSON_KEY_AAB, r4.getAabEntity().toJson());
    L56:
        r3.put(JSON_KEY_VIDEO_CREATIVE_ID, r4.getVidCrtvId());
        r3.put(JSON_KEY_EC_CREATIVE_ID, r4.getEcCrtvId());
        r3.put(JSON_KEY_EC_TEMP_ID, r4.getEcTemplateId());
        r3.put(JSON_KEY_IMP_REPORT_TYPE, r4.getImpReportType());
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_TK_TCP_PORT, r4.getTrackingTcpPort());
        r3.put(JSON_KEY_AUTO_SHOW_MINI_CARD, r4.getAutoShowStoreMiniCard());
        r3.put(JSON_KEY_SHOW_MINI_CARD_DELAY_TIME, r4.getShowStoreMiniCardDelayTime());
        r3.put(KEY_SHOW_INDEX, r4.getShowIndex());
        r3.put(KEY_SHOW_TYPE, r4.getShowType());
        r3.put(KEY_CLICK_TEMP_SOURCE, r4.getClickTempSource());
        r3.put(KEY_PLAY_TEMP_DISPLAY_TYPE, r4.isTemplateRenderSucc());
        r3.put(KEY_EC_TEMP_DISPLAY_TYPE, r4.isECTemplateRenderSucc());
        r3.put(KEY_TRIGGER_CLICK_SOURCE, r4.getTriggerClickSource());
        r3.put(KEY_ACTIVITY_PATH_AND_NAME, r4.getAc());
        r3.put(KEY_SECOND_REQUEST_CALLBACK_STATE, r4.getFilterCallBackState());
        r3.put("s_show_index", r4.getSecondShowIndex());
        r3.put("r_index", r4.getSecondRequestIndex());
        r3.put(KEY_SECOND_FILTER_AD_SHOW_CALL_STATE, r4.getFilterAdsShowCallState());
        r3.put(KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE, r4.getFilterAdsVideoCallState());
        r3.put(KEY_LOCAL_CHECK_STATE, r4.getLocalCheckShow());
        r3.put(KEY_LOCAL_ALLOW_TRACK_CLICK, r4.getLocalAllowTrackClick());
        return DomainCampaignEx.campaignToJsonObject(r3, r4);
    L50:
        r8 = r4.getAdZip();
        goto L51
    L42:
        if (a1.b(r4.getRewardTemplateMode().i()) == false) goto L44;
        r3.put(JSON_KEY_REWARD_TEMPLATE, new JSONObject(r4.getRewardTemplateMode().i()));
        goto L44
    }
}
