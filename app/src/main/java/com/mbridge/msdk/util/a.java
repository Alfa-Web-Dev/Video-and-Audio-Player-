package com.mbridge.msdk.util;

import android.text.TextUtils;
import com.tiktok.util.UrlConst;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static int a(int r17, String r18) {
    L12:
        e = move-exception;
        e.printStackTrace();
    L155:
        return r17;
    L4:
        if (TextUtils.isEmpty(r18) == true) goto L155;
        int r3 = 15;
        if (r18.startsWith("errorCode: ") == false) goto L15;
        if (r18.length() <= 16) goto L15;
        return Integer.parseInt(r18.substring(11, 15));
    L15:
        if (r18.equals("do not have sorceList") == false) goto L19;
        int r4 = r17 + 600;     // Catch: Exception -> L12
    L17:
        r3 = 1;
    L153:
        return r4 + r3;
    L19:
        if (r18.equals("Network error,UnknownHostException") == false) goto L23;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L21:
        r3 = 2;
        goto L153
    L23:
        if (r18.equals("v3 is timeout") == false) goto L27;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L25:
        r3 = 3;
        goto L153
    L27:
        if (r18.equals("Current unit is loading!") == false) goto L29;
    L151:
        r4 = r17 + 600;
    L92:
        r3 = 4;
        goto L153
    L29:
        if (r18.equals("current unit is loading") == true) goto L151;
        if (r18.equals("Network error,I/O exception response null") == false) goto L36;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L34:
        r3 = 5;
        goto L153
    L36:
        if (r18.equals("Network error,ConnectException") == false) goto L40;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L38:
        r3 = 6;
        goto L153
    L40:
        if (r18.equals("Network error,socket timeout exception") == false) goto L44;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L42:
        r3 = 7;
        goto L153
    L44:
        if (r18.equals("Network error,disconnected network exception") == false) goto L48;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L46:
        r3 = 8;
        goto L153
    L48:
        if (r18.equals("Network error,timeout exception") == false) goto L52;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L50:
        r3 = 9;
        goto L153
    L52:
        if (r18.startsWith("Network error,please check state code") == false) goto L56;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L54:
        r3 = 10;
        goto L153
    L56:
        if (r18.equals("Network error,I/O exception contents null") == false) goto L60;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L58:
        r3 = 11;
        goto L153
    L60:
        if (r18.equals("Network unknown error") == false) goto L64;
        r4 = r17 + 600;     // Catch: Exception -> L12
    L62:
        r3 = 12;
        goto L153
    L64:
        if (r18.equals("Network error,I/O exception") == false) goto L67;
        r4 = r17 + 600;     // Catch: Exception -> L12
        r3 = 13;
        goto L153
    L67:
        if (r18.equals("web env is not support") == false) goto L70;
        r4 = r17 + 600;     // Catch: Exception -> L12
        r3 = 14;
        goto L153
    L70:
        if (r18.equals("Network error,unknown") == false) goto L73;
        r4 = r17 + 600;     // Catch: Exception -> L12
        goto L153
    L73:
        if (r18.equals("Network error，sslp exception") == false) goto L76;
        r4 = r17 + 600;     // Catch: Exception -> L12
        r3 = 16;
        goto L153
    L76:
        if (r18.startsWith("Cast exception, return data") == false) goto L79;
        r4 = r17 + 600;     // Catch: Exception -> L12
        r3 = 17;
        goto L153
    L79:
        if (r18.equals("REQUEST_TIMEOUT") == false) goto L82;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L17
    L82:
        if (r18.startsWith("The server returns an exception") == false) goto L85;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L21
    L85:
        if (r18.equals("APP ALREADY INSTALLED") == false) goto L87;
    L150:
        r4 = r17 + 700;
        goto L25
    L87:
        if (r18.equals("Need show campaign list is NULL!") == true) goto L150;
        if (r18.startsWith("load no ad") == false) goto L94;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L92
    L94:
        if (r18.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP") == false) goto L97;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L34
    L97:
        if (r18.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR") == false) goto L100;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L38
    L100:
        if (r18.equals("No video campaign") == false) goto L103;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L42
    L103:
        if (r18.equals("EXCEPTION_RETURN_EMPTY") == false) goto L106;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L46
    L106:
        if (r18.equals("EXCEPTION_APP_PLATFORM_ERROR") == false) goto L109;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L50
    L109:
        if (r18.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED") == false) goto L112;
        r4 = r17 + 700;     // Catch: Exception -> L12
        goto L54
    L112:
        if (r18.equals("banner res load failed") == false) goto L115;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L17
    L115:
        if (r18.equals("resource load timeout is tpl: false") == false) goto L118;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L21
    L118:
        if (r18.startsWith("resource download failed") == false) goto L121;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L25
    L121:
        if (r18.equals("temp preload success but isReady false") == false) goto L124;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L92
    L124:
        if (r18.equals("temp resource download failed") == false) goto L127;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L34
    L127:
        if (r18.equals("tpl temp resource download failed") == false) goto L130;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L38
    L130:
        if (r18.equals("resource load timeout is tpl: true") == false) goto L133;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L42
    L133:
        if (r18.startsWith(UrlConst.HTTPS) == false) goto L135;
    L149:
        r4 = r17 + 800;
        goto L46
    L135:
        if (r18.startsWith("http://") == true) goto L149;
        if (r18.equals("mraid resource write fail") == false) goto L141;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L50
    L141:
        if (r18.startsWith("data save failed:") == false) goto L144;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L54
    L144:
        if (r18.equals("resource load timeout") == false) goto L147;
        r4 = r17 + 800;     // Catch: Exception -> L12
        goto L58
    L147:
        if (r18.startsWith("tpl temp preload failed") == false) goto L155;
        r4 = r17 + 800;
        goto L62
    }

    public static int b(int r3, String r4) {
        return r3 + 900;
    }
}
