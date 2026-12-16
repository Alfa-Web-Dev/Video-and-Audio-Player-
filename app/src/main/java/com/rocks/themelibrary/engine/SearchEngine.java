package com.rocks.themelibrary.engine;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.themelibrary.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\fj\u0002\b\u0015j\u0002\b\u0019j\u0002\b\u0010¨\u0006\u001a"}, d2 = {"Lcom/rocks/themelibrary/engine/SearchEngine;", "", "", "engineName", "", "src", "title", "iconBgColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;I)V", "a", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", CampaignEx.JSON_KEY_AD_K, "()I", "c", "o", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "f", "g", "j", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SearchEngine extends Enum<SearchEngine> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SearchEngine f75997e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SearchEngine f75998f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SearchEngine f75999g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SearchEngine f76000h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SearchEngine f76001i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SearchEngine f76002j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final SearchEngine f76003k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ SearchEngine[] f76004l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f76005m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f76008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f76009d;

    static {
        f75997e = new SearchEngine("GOOGLE", 0, "google.com", R.drawable.google_svg_setting, "Google", R.color.engine_bg_google);
        f75998f = new SearchEngine("YAHOO", 1, "in.search.yahoo.com", R.drawable.yahoo_svg, "Yahoo", R.color.engine_bg_yahoo);
        f75999g = new SearchEngine("BING", 2, "www.bing.com", R.drawable.bing_svg, "Bing", R.color.engine_bg_bing);
        f76000h = new SearchEngine("DUCK_DUCK_GO", 3, "duckduckgo.com", R.drawable.duckduckgo_svg, "DuckDuckGo", R.color.engine_bg_duckduckgo);
        f76001i = new SearchEngine("YANDEX", 4, "yandex.com", R.drawable.yandex_svg, "Yandex", R.color.engine_bg_yandex);
        f76002j = new SearchEngine("BAIDU", 5, "www.baidu.com", R.drawable.baidu_svg, "Baidu", R.color.engine_bg_baidu);
        f76003k = new SearchEngine("COCO_COCO", 6, "coccoc.com", R.drawable.coco_svg, "CocCoc", R.color.engine_bg_coccoc);
        SearchEngine[] r3 = d();
        f76004l = r3;
        f76005m = EnumEntriesKt.a(r3);
    }

    private SearchEngine(String r3, int r4, String r5, int r6, String r7, int r8) {
        super(r3, r4);
        this.f76006a = r5;
        this.f76007b = r6;
        this.f76008c = r7;
        this.f76009d = r8;
    }

    private static final /* synthetic */ SearchEngine[] d() {
        return new SearchEngine[]{f75997e, f75998f, f75999g, f76000h, f76001i, f76002j, f76003k};
    }

    public static SearchEngine valueOf(String r3) {
        return (SearchEngine) Enum.valueOf(SearchEngine.class, r3);
    }

    public static SearchEngine[] values() {
        return (SearchEngine[]) f76004l.clone();
    }

    public final String h() {
        return this.f76006a;
    }

    public final int i() {
        return this.f76009d;
    }

    public final int k() {
        return this.f76007b;
    }

    public final String o() {
        return this.f76008c;
    }
}
