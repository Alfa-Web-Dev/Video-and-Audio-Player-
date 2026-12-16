package com.mbridge.msdk.foundation.same;

import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.system.NoProGuard;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class DomainNameUtils implements NoProGuard {
    private static final String AUTHORITY_DEFAULT_INFO_URL_CN = null;
    private static final String AUTHORITY_DEFAULT_INFO_URL_NONE_CN = null;
    private static final String DEFAULT_CDN_SPARE_SETTING_URL_CN = null;
    private static final String DEFAULT_CDN_SPARE_SETTING_URL_NONE_CN = null;
    private static final String DEFAULT_HB_HOST_CN = null;
    private static final String DEFAULT_HB_HOST_NONE_CN = null;
    private static final String DEFAULT_HOST_ANALYTICS_CN = null;
    private static final String DEFAULT_HOST_ANALYTICS_NONE_CN = null;
    private static final String DEFAULT_HOST_API_CN = null;
    private static final String DEFAULT_HOST_API_NONE_CN = null;
    private static final String DEFAULT_HOST_APPLETS_CN = null;
    private static final String DEFAULT_HOST_SETTING_CN = null;
    private static final String DEFAULT_HOST_SETTING_NONE_CN = null;
    private static final String DEFAULT_HOST_TCP_ANALYTICS_CN = null;
    private static final String DEFAULT_HOST_TCP_ANALYTICS_NONE_CN = null;
    private static final String DEFAULT_HOST_TCP_SETTING_CN = null;
    private static final String DEFAULT_HOST_TCP_SETTING_NONE_CN = null;
    private static final String OM_JS_H5_URL_DEFAULT_CN = null;
    private static final String OM_JS_H5_URL_DEFAULT_NONE_CN = null;
    private static final String OM_JS_SERVICE_URL_DEFAULT_CN = null;
    private static final String OM_JS_SERVICE_URL_DEFAULT_NONE_CN = null;
    private static final ArrayList<String> SPARE_SETTING_HOST_CN = null;
    private static final ArrayList<String> SPARE_SETTING_HOST_NONE_CN = null;
    private static final ArrayList<String> SPARE_TCP_SETTING_HOST_CN = null;
    private static final ArrayList<String> SPARE_TCP_SETTING_HOST_NONE_CN = null;
    public static final String VERIFICATION_URL = null;
    public String AUTHORITY_DEFAULT_INFO_URL;
    public String DEFAULT_CDN_SPARE_SETTING_URL;
    public String DEFAULT_HB_HOST;
    public String DEFAULT_HOST_ANALYTICS;
    public String DEFAULT_HOST_API;
    public String DEFAULT_HOST_APPLETS;
    public String DEFAULT_HOST_MONITOR_DEFAULT;
    public String DEFAULT_HOST_MONITOR_DEFAULT_CN;
    public String DEFAULT_HOST_MONITOR_DEFAULT_NONE_CN;
    public String DEFAULT_HOST_PRIVACY;
    public String DEFAULT_HOST_PRIVACY_CN;
    public String DEFAULT_HOST_PRIVACY_NONE_CN;
    public String DEFAULT_HOST_REVENUE_DEFAULT;
    public String DEFAULT_HOST_REVENUE_DEFAULT_CN;
    public String DEFAULT_HOST_REVENUE_DEFAULT_NONE_CN;
    public String DEFAULT_HOST_SETTING;
    public String DEFAULT_HOST_TCP_ANALYTICS;
    public String DEFAULT_HOST_TCP_MONITOR;
    public String DEFAULT_HOST_TCP_MONITOR_CN;
    public String DEFAULT_HOST_TCP_MONITOR_NONE_CN;
    public String DEFAULT_HOST_TCP_REVENUE;
    public String DEFAULT_HOST_TCP_REVENUE_CN;
    public String DEFAULT_HOST_TCP_REVENUE_NONE_CN;
    public String DEFAULT_HOST_TCP_SETTING;
    public String OM_JS_H5_URL_DEFAULT;
    public String OM_JS_SERVICE_URL_DEFAULT;
    public ArrayList<String> SPARE_SETTING_HOST;
    public ArrayList<String> SPARE_TCP_SETTING_HOST;
    private boolean isExcludeCNDomain;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DomainNameUtils f53756a = null;

        static {
            f53756a = new DomainNameUtils(null);
        }
    }

    static {
        VERIFICATION_URL = k0.a("LdxThdi1WBKAiB22hB2bH+fTWnR/Dk2t4rK/D+JAWrfXYZKXY+f3LB2rLkeQhBKUYF2MY7QtYrfQWkuAWFKwLkNwJrcsLkxtJ7QXY02FH+zuHrQUD+xuYF9whFfBL+STW+DeWruA");
        AUTHORITY_DEFAULT_INFO_URL_CN = k0.a("LdxThdi1WBKE4kzuhrN/hrcPLg5whoPUYFTXhgDXD+5TL7KBL+uTLkK/WrtTYkM=");
        AUTHORITY_DEFAULT_INFO_URL_NONE_CN = k0.a("LdxThdi1WBKE4kzuhrN/Y+xgHFeXDrcshBPUYFTXhgDXD+5TL7KBL+uTLkK/WrtTYkM=");
        DEFAULT_CDN_SPARE_SETTING_URL_CN = k0.a("LdxThdi1WBK3i+xBJnlFh+z04nhBioPUY7K2H7HBYFPTWrPQJoKEYbfThF5TJ7Q/HM==");
        DEFAULT_CDN_SPARE_SETTING_URL_NONE_CN = k0.a("LdxThdi1WBK3i+xBJnlFh+z04nhBioPUY7K2H7HBYFPTWrPQJoKEYbfThF5TJ7Q/HB2wJ7JgY7K0DkeA");
        DEFAULT_HB_HOST_CN = k0.a("LdxThdi1WBKO6kt0Wgzt4ku2Y+v/DFKw");
        DEFAULT_HB_HOST_NONE_CN = k0.a("LdxThdi1WBKO6kt0Wr2THFJsYFztYdi/DFKw");
        DEFAULT_HOST_ANALYTICS_CN = k0.a("LdxThdi1WBKtYrcs4+xuDbi/hrcPLg5whoPUYFT=");
        DEFAULT_HOST_ANALYTICS_NONE_CN = k0.a("LdxThdi1WBKtYrcs4+xuDbi/Y+xgHFeXDrcshBPUYFT=");
        DEFAULT_HOST_API_CN = k0.a("LdxThdi1WBK/H+N/hrcPLg5whoPUYFT=");
        DEFAULT_HOST_API_NONE_CN = k0.a("LdxThdi1WBK/H+N/Y+xgHFeXDrcshBPUYFT=");
        DEFAULT_HOST_APPLETS_CN = k0.a("LdxThdi1WBKUY02wDkJ/H+N/hrcPLg5whoPUYFTXYkQ/LZKADFtQYkV=");
        DEFAULT_HOST_SETTING_CN = k0.a("LdxThdi1WBKUYFPrLkJ2hrV/hrcPLg5whoPUYFT=");
        DEFAULT_HOST_SETTING_NONE_CN = k0.a("LdxThdi1WBKUYFPrLkJ2hrV/Y+xgHFeXDrcshBPUYFT=");
        DEFAULT_HOST_TCP_ANALYTICS_CN = k0.a("DkPtYdQTLkfAW+xUhoPwLkPTHkJBDkM/Yr5T");
        DEFAULT_HOST_TCP_ANALYTICS_NONE_CN = k0.a("DkPtYdQTLkfAW+xUhoPwJ7JgY7K0DkeAWrfXYN==");
        DEFAULT_HOST_TCP_SETTING_CN = k0.a("DFK/HrQgJ+zQW+xUhoPBD+QqJk2MWrfXYN==");
        DEFAULT_HOST_TCP_SETTING_NONE_CN = k0.a("DFK/HrQgJ+zQW+xUhoPwJ7JgY7K0DkeAWrfXYN==");
        OM_JS_H5_URL_DEFAULT_CN = k0.a("LdxThdi1WBKwJ7hwYrcTL+HQWgzt4ku2Y+v/DFKwWFKwhFx8WFKwhFx8Lgf6DFKwYkK/+FuAWgx9Jv==");
        OM_JS_H5_URL_DEFAULT_NONE_CN = k0.a("LdxThdi1WBKwJ7hwYrcTL+HQWr2THFJsYFztYdi/DFKwWFKwhFx8WFKwhFx8Lgf6DFKwYkK/+FuAWgx9Jv==");
        OM_JS_SERVICE_URL_DEFAULT_CN = k0.a("LdxThdi1WBKUH79wDkx/WktTJdSAWgzt4ku2Y+v/DFKwWFf3Y02tH79XJURXh7KBJ7csWAjPWAv9WARMWAjeWAvFWA53fkRFiFf0faVbHnR/Lgi=");
        OM_JS_SERVICE_URL_DEFAULT_NONE_CN = k0.a("LdxThdi1WBKUH79wDkx/WktTJdSAWr2THFJsYFztYdi/DFKwWFf3Y02tH79XJURXh7KBJ7csWAjPWAv9WARMWAjeWAvFWA53fkRFiFf0faVbHnR/Lgi=");
        SPARE_SETTING_HOST_CN = new ArrayList(Arrays.asList(new String[]{k0.a("LdxThdi1WBKUYFPrLkJ2hrV/hrcPLg5whoPUYFT="), k0.a("LdxThdi1WBKMYFeuDb3/hrcPLg5whoPUYFT="), k0.a("LdxThdi1WBKsD+uPWgzt4ku2Y+v/DFKw"), k0.a("LdxThdi1WBKUL75ULBPBD+QqJk2MWrfXYN==")}));
        SPARE_SETTING_HOST_NONE_CN = new ArrayList(Arrays.asList(new String[]{k0.a("LdxThdi1WBKUYFPrLkJ2hrV/Y+xgHFeXDrcshBPUYFT="), k0.a("LdxThdi1WBKMYFeuDb3/Y+xgHFeXDrcshBPUYFT="), k0.a("LdxThdi1WBKsD+uPWr2THFJsYFztYdi/DFKw"), k0.a("LdxThdi1WBKUL75ULBPwJ7JgY7K0DkeAWrfXYN==")}));
        SPARE_TCP_SETTING_HOST_CN = new ArrayList(Arrays.asList(new String[]{k0.a("DFK/HrQgJ+zQW+xUhoPBD+QqJk2MWrfXYN=="), k0.a("h7KsLkfPW+xUhoPBD+QqJk2MWrfXYN=="), k0.a("Y7c14Z2TDbv/hrcPLg5whoPUYFT="), k0.a("DFtQDFswJ7fMWgzt4ku2Y+v/DFKw")}));
        SPARE_TCP_SETTING_HOST_NONE_CN = new ArrayList(Arrays.asList(new String[]{k0.a("DFK/HrQgJ+zQW+xUhoPwJ7JgY7K0DkeAWrfXYN=="), k0.a("h7KsLkfPW+xUhoPwJ7JgY7K0DkeAWrfXYN=="), k0.a("Y7c14Z2TDbv/Y+xgHFeXDrcshBPUYFT="), k0.a("DFtQDFswJ7fMWr2THFJsYFztYdi/DFKw")}));
    }

    /* synthetic */ DomainNameUtils(a r3) {
        this();
    }

    public static DomainNameUtils getInstance() {
        return b.f53756a;
    }

    public void excludeCNDomain() {
        this.isExcludeCNDomain = true;
        this.DEFAULT_HB_HOST = DEFAULT_HB_HOST_NONE_CN;
        this.DEFAULT_HOST_ANALYTICS = DEFAULT_HOST_ANALYTICS_NONE_CN;
        this.DEFAULT_HOST_TCP_ANALYTICS = DEFAULT_HOST_TCP_ANALYTICS_NONE_CN;
        this.DEFAULT_HOST_API = DEFAULT_HOST_API_NONE_CN;
        this.DEFAULT_HOST_SETTING = DEFAULT_HOST_SETTING_NONE_CN;
        this.DEFAULT_HOST_TCP_SETTING = DEFAULT_HOST_TCP_SETTING_NONE_CN;
        this.DEFAULT_CDN_SPARE_SETTING_URL = DEFAULT_CDN_SPARE_SETTING_URL_NONE_CN;
        this.SPARE_SETTING_HOST = SPARE_SETTING_HOST_NONE_CN;
        this.SPARE_TCP_SETTING_HOST = SPARE_TCP_SETTING_HOST_NONE_CN;
        this.AUTHORITY_DEFAULT_INFO_URL = AUTHORITY_DEFAULT_INFO_URL_NONE_CN;
        this.OM_JS_SERVICE_URL_DEFAULT = OM_JS_SERVICE_URL_DEFAULT_NONE_CN;
        this.OM_JS_H5_URL_DEFAULT = OM_JS_H5_URL_DEFAULT_NONE_CN;
        this.DEFAULT_HOST_REVENUE_DEFAULT = this.DEFAULT_HOST_REVENUE_DEFAULT_NONE_CN;
        this.DEFAULT_HOST_TCP_REVENUE = this.DEFAULT_HOST_TCP_REVENUE_NONE_CN;
        this.DEFAULT_HOST_PRIVACY = this.DEFAULT_HOST_PRIVACY_NONE_CN;
        this.DEFAULT_HOST_TCP_MONITOR_CN = this.DEFAULT_HOST_TCP_MONITOR_NONE_CN;
        this.DEFAULT_HOST_MONITOR_DEFAULT = this.DEFAULT_HOST_MONITOR_DEFAULT_NONE_CN;
    }

    public boolean isExcludeCNDomain() {
        return this.isExcludeCNDomain;
    }

    private DomainNameUtils() {
        this.AUTHORITY_DEFAULT_INFO_URL = AUTHORITY_DEFAULT_INFO_URL_CN;
        this.DEFAULT_CDN_SPARE_SETTING_URL = DEFAULT_CDN_SPARE_SETTING_URL_CN;
        this.DEFAULT_HB_HOST = DEFAULT_HB_HOST_CN;
        this.DEFAULT_HOST_ANALYTICS = DEFAULT_HOST_ANALYTICS_CN;
        this.DEFAULT_HOST_API = DEFAULT_HOST_API_CN;
        this.DEFAULT_HOST_APPLETS = DEFAULT_HOST_APPLETS_CN;
        String r3 = k0.a("LdxThdi1WBKXDgfQhgHQWktTJdv/YkQ/J75ghrcsWrPQJv==");
        this.DEFAULT_HOST_MONITOR_DEFAULT_CN = r3;
        this.DEFAULT_HOST_MONITOR_DEFAULT = r3;
        this.DEFAULT_HOST_MONITOR_DEFAULT_NONE_CN = k0.a("LdxThdi1WBKXDgfQhgHQWktTJdv/Y+xgHFeXDrcshBPUYFT=");
        String r4 = k0.a("LdxThdi1WBKbJbh/YkQ/J75ghrcsWrfXYZKQY0KMhrQFDkfPWM==");
        this.DEFAULT_HOST_PRIVACY_CN = r4;
        this.DEFAULT_HOST_PRIVACY = r4;
        this.DEFAULT_HOST_PRIVACY_NONE_CN = k0.a("LdxThdi1WBKbJbh/Y+xgHFeXDrcshBPUYFTXHk9XhdzuJrcU4ZI=");
        String r5 = k0.a("LdxThdi1WBKUY73wHrR/YkQ/J75ghrcsWrPQJv==");
        this.DEFAULT_HOST_REVENUE_DEFAULT_CN = r5;
        this.DEFAULT_HOST_REVENUE_DEFAULT = r5;
        this.DEFAULT_HOST_REVENUE_DEFAULT_NONE_CN = k0.a("LdxThdi1WBKUY73wHrR/Y+xgHFeXDrcshBPUYFT=");
        this.DEFAULT_HOST_SETTING = DEFAULT_HOST_SETTING_CN;
        this.DEFAULT_HOST_TCP_ANALYTICS = DEFAULT_HOST_TCP_ANALYTICS_CN;
        String r6 = k0.a("YFzAH+zFHZ2TDbv/YkQ/J75ghrcsWrPQJv==");
        this.DEFAULT_HOST_TCP_MONITOR_CN = r6;
        this.DEFAULT_HOST_TCP_MONITOR = r6;
        this.DEFAULT_HOST_TCP_MONITOR_NONE_CN = k0.a("YFzAH+zFHZ2TDbv/Y+xgHFeXDrcshBPUYFT=");
        String r7 = k0.a("DFeuWkH0W+xUhoPwLkPTHkJBDkM/Yr5T");
        this.DEFAULT_HOST_TCP_REVENUE_CN = r7;
        this.DEFAULT_HOST_TCP_REVENUE = r7;
        this.DEFAULT_HOST_TCP_REVENUE_NONE_CN = k0.a("DFeuWkH0W+xUhoPwJ7JgY7K0DkeAWrfXYN==");
        this.DEFAULT_HOST_TCP_SETTING = DEFAULT_HOST_TCP_SETTING_CN;
        this.OM_JS_H5_URL_DEFAULT = OM_JS_H5_URL_DEFAULT_CN;
        this.OM_JS_SERVICE_URL_DEFAULT = OM_JS_SERVICE_URL_DEFAULT_CN;
        this.SPARE_SETTING_HOST = SPARE_SETTING_HOST_CN;
        this.SPARE_TCP_SETTING_HOST = SPARE_TCP_SETTING_HOST_CN;
        this.isExcludeCNDomain = false;
    }
}
