package com.malmstein.fenster.subtitle.parser;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/malmstein/fenster/subtitle/parser/SubtitleCue;", "", "", "startMs", "endMs", "", "text", "<init>", "(JJLjava/lang/String;)V", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/lang/String;", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubtitleCue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f51166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51168c;

    public SubtitleCue(long r3, long r4, String r6) {
        Intrinsics.h(r6, "text");
        this.f51166a = r3;
        this.f51167b = r4;
        this.f51168c = r6;
    }
}
