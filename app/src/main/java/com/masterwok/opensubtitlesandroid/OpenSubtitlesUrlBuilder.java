package com.masterwok.opensubtitlesandroid;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\rR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/masterwok/opensubtitlesandroid/OpenSubtitlesUrlBuilder;", "", "", "basePath", "<init>", "(Ljava/lang/String;)V", "query", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/masterwok/opensubtitlesandroid/OpenSubtitlesUrlBuilder;", "subLanguageId", "c", "a", "()Ljava/lang/String;", "Ljava/lang/String;", "", "Ljava/lang/Integer;", "episode", "imdbId", "", "d", "Ljava/lang/Long;", "movieByteSize", "e", "movieHash", "f", "g", "season", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, ViewHierarchyConstants.TAG_KEY, "opensubtitlesandroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenSubtitlesUrlBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f51358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f51360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f51362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f51363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f51364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f51365i;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenSubtitlesUrlBuilder() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final String a() {
        String r3 = this.f51357a;
        Integer r4 = this.f51358b;
        if (r4 == null) goto L5;
        r3 = r3 + "/episode-" + r4;
    L5:
        String r5 = this.f51359c;
        if (r5 == null) goto L8;
        r3 = r3 + "/imdbid-" + r5;
    L8:
        Long r6 = this.f51360d;
        if (r6 == null) goto L11;
        r3 = r3 + "/moviebytesize-" + r6;
    L11:
        String r7 = this.f51361e;
        if (r7 == null) goto L14;
        r3 = r3 + "/moviehash-" + r7;
    L14:
        String r8 = this.f51362f;
        if (r8 == null) goto L17;
        r3 = r3 + "/query-" + r8;
    L17:
        Integer r9 = this.f51363g;
        if (r9 == null) goto L20;
        r3 = r3 + "/season-" + r9;
    L20:
        String r10 = this.f51364h;
        if (r10 == null) goto L23;
        r3 = r3 + "/sublanguageid-" + r10;
    L23:
        String r11 = this.f51365i;
        if (r11 != null) goto L26;
        return r3;
    L26:
        return r3 + "/tag-" + r11;
    }

    public final OpenSubtitlesUrlBuilder b(String r3) {
        Intrinsics.h(r3, "query");
        this.f51362f = URLEncoder.encode(r3, "utf-8");
        return this;
    }

    public final OpenSubtitlesUrlBuilder c(String r3) {
        Intrinsics.h(r3, "subLanguageId");
        this.f51364h = r3;
        return this;
    }

    public OpenSubtitlesUrlBuilder(String r3) {
        Intrinsics.h(r3, "basePath");
        this.f51357a = r3;
    }

    public /* synthetic */ OpenSubtitlesUrlBuilder(String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = "https://rest.opensubtitles.org/search";
    L5:
        this(r3);
    }
}
