package com.malmstein.fenster.subtitle.parser;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/malmstein/fenster/subtitle/parser/ParsedSubtitle;", "", "", "Lcom/malmstein/fenster/subtitle/parser/SubtitleCue;", "cues", "Lcom/malmstein/fenster/subtitle/parser/SubtitleFormat;", IjkMediaMeta.IJKM_KEY_FORMAT, "", "frameRateUsed", "", "frameRateFromFile", "<init>", "(Ljava/util/List;Lcom/malmstein/fenster/subtitle/parser/SubtitleFormat;FZ)V", "a", "()Z", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/malmstein/fenster/subtitle/parser/SubtitleFormat;", "c", "F", "d", "Z", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParsedSubtitle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f51127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SubtitleFormat f51128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f51129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51130d;

    public ParsedSubtitle(List r3, SubtitleFormat r4, float r5, boolean r6) {
        Intrinsics.h(r3, "cues");
        Intrinsics.h(r4, IjkMediaMeta.IJKM_KEY_FORMAT);
        this.f51127a = r3;
        this.f51128b = r4;
        this.f51129c = r5;
        this.f51130d = r6;
    }

    public final boolean a() {
        if (this.f51128b == SubtitleFormat.f51173e) goto L5;
        return false;
    L5:
        if (this.f51130d == true) goto L10;
        return true;
    L10:
        return false;
    }

    public /* synthetic */ ParsedSubtitle(List r3, SubtitleFormat r4, float r5, boolean r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 4) == 0) goto L6;
        r5 = 0.0f;
    L6:
        if ((r7 & 8) == 0) goto L8;
        r6 = false;
    L8:
        this(r3, r4, r5, r6);
    }
}
