package com.rocks.video.downloader.extractKit;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0000*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0011\u001a\u00020\u0005*\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lorg/json/JSONObject;", "", "name", "d", "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "c", "(Lorg/json/JSONArray;I)Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;", "e", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "a", "g", "(Ljava/lang/String;)Lorg/json/JSONObject;", "f", "(Ljava/lang/String;)Lorg/json/JSONArray;", CmcdData.STREAMING_FORMAT_HLS, "videoDownloader_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JsonExtKt {
    public static final String a(JSONObject r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "name");
        return r3.get(r4).toString();
    L5:
        return null;
    }

    public static final JSONArray b(JSONObject r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "name");
        return r3.getJSONArray(r4);
    L5:
        return null;
    }

    public static final JSONObject c(JSONArray r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return r3.getJSONObject(r4);
    L5:
        return null;
    }

    public static final JSONObject d(JSONObject r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "name");
        return r3.getJSONObject(r4);
    L5:
        return null;
    }

    public static final String e(JSONObject r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "name");
        return r3.getString(r4);
    L5:
        return null;
    }

    public static final JSONArray f(String r3) {
        Intrinsics.h(r3, "<this>");
        return new JSONArray(r3);
    }

    public static final JSONObject g(String r7) {
        Intrinsics.h(r7, "<this>");
        return new JSONObject(StringsKt.U(r7, "\\x3C", "<", false, 4, null));
    }

    public static final JSONObject h(String r3) {
        Intrinsics.h(r3, "<this>");
        return g(r3);
    L5:
        return null;
    }
}
