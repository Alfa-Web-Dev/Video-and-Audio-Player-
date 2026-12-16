package com.mbridge.msdk.foundation.error;

import android.text.TextUtils;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<String> f53698a = null;

    static {
        SparseArray<String> r3 = new SparseArray();
        f53698a = r3;
        r3.put(880022, "exception when request");
        r3.put(880001, "v3 params invalid");
        r3.put(880002, "v3 request error");
        r3.put(880003, "v3 response error");
        r3.put(880004, "video download error");
        r3.put(880005, "big template download error");
        r3.put(880006, "template download error");
        r3.put(880007, "endcard template download error");
        r3.put(880039, "image download error");
        r3.put(880008, "big template render error");
        r3.put(880009, "template render error");
        r3.put(880010, "load time out error");
        r3.put(880012, "render half img fail");
        r3.put(880013, "write marid fail");
        r3.put(880014, "download js file fail");
        r3.put(880015, "isready false error");
        r3.put(880016, "current unit is loading");
        r3.put(880017, "adn no offer fill");
        r3.put(880018, "local return empty");
        r3.put(880021, "app already install");
        r3.put(880019, "ad over cap");
        r3.put(880020, "load exception");
        r3.put(880023, "v3 time out");
        r3.put(880024, "unknown error");
        r3.put(880025, "context is null");
        r3.put(880026, "auto refresh fail because unitId status is pause or stop");
        r3.put(880027, "download resource fail");
        r3.put(880000, "has exception happen : ");
        r3.put(880028, "view width or height is 0 or view size is too small");
        r3.put(880029, "AD display requires webView but current environment not included");
        r3.put(880030, "view is null");
        r3.put(880031, "webView was destroyed");
        r3.put(880032, "unitId is null");
        r3.put(880033, "campaign is filtered");
        r3.put(880034, "render dynamic view fail");
        r3.put(880035, "bid token is null");
        r3.put(880036, "view container is null");
        r3.put(880037, "AD parameter setting error");
        r3.put(880038, "cb is open");
        r3.put(880040, "db restore failed");
        r3.put(880041, "network no connection error");
        r3.put(880049, "load second request error");
        r3.put(880042, "Check ad init code because ad init error");
        r3.put(880043, "Ad has error because campaign is null");
        r3.put(880044, "Ad load or show environment error");
        r3.put(880045, "Ad render timeout");
        r3.put(880046, "Ad can not show because view is null");
        r3.put(880047, "Campaign image url is null");
        r3.put(880048, "Ad web resource render fail");
        r3.put(890001, "context or unitid is null");
        r3.put(890002, "load failed");
        r3.put(890003, "show fail : unexpected destroy");
        r3.put(890004, "play error");
        r3.put(890005, "no adapter_model");
        r3.put(890006, "no isReadyCampaign");
        r3.put(890007, "all campaign is loading");
        r3.put(890008, "dynamicBean parse Exception");
        r3.put(890009, "show parse Exception");
        r3.put(890010, "activityPresenter create exception");
        r3.put(890011, "network is exception");
        r3.put(990001, "build Exception");
    }

    public static String a(int r3) {
        String r4 = f53698a.get(r3);
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return "";
    L6:
        return r4;
    }

    public static int b(int r3) {
        if (r3 != 880023) goto L5;
        return 2;
    L5:
        if (r3 != 880035) goto L7;
        return 0;
    L7:
        if (r3 != 880038) goto L9;
        return 21;
    L9:
        if (r3 == 880048) goto L50;
        switch(r3) {
            case 880001: goto L59;
            case 880002: goto L48;
            case 880003: goto L46;
            case 880004: goto L44;
            case 880005: goto L42;
            case 880006: goto L40;
            case 880007: goto L38;
            case 880008: goto L36;
            case 880009: goto L58;
            case 880010: goto L34;
            default: goto L11;
        };
    L11:
        switch(r3) {
            case 880012: goto L32;
            case 880013: goto L30;
            case 880014: goto L28;
            case 880015: goto L26;
            case 880016: goto L24;
            case 880017: goto L22;
            case 880018: goto L20;
            case 880019: goto L18;
            case 880020: goto L16;
            case 880021: goto L14;
            default: goto L12;
        };
    L12:
        return 880024;
    L14:
        return 11;
    L16:
        return 20;
    L18:
        return 19;
    L20:
        return 18;
    L22:
        return 17;
    L24:
        return 16;
    L26:
        return 15;
    L28:
        return 14;
    L30:
        return 13;
    L32:
        return 12;
    L34:
        return 10;
    L36:
        return 8;
    L38:
        return 7;
    L40:
        return 6;
    L42:
        return 5;
    L44:
        return 4;
    L46:
        return 3;
    L48:
        return 1;
    L58:
        return 9;
    L59:
        return 0;
    L50:
        return 9;
    }

    public static String b(int r3, String r4) {
        return r3 + "#" + f53698a.get(r3) + "#" + r4;
    }

    public static b a(int r3, String r4) {
        return new b(r3, r4);
    }
}
