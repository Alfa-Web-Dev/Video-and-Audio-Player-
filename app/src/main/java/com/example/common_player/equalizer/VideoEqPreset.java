package com.example.common_player.equalizer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001c\u0010\u001b¨\u0006 "}, d2 = {"Lcom/example/common_player/equalizer/VideoEqPreset;", "", "", "id", "name", "", "gainsMb", "", "bassStrength", "virtualizerStrength", "nameRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;[IILjava/lang/Integer;I)V", "centerFreqsHz", "minMb", "maxMb", "a", "([III)[I", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "[I", "getGainsMb", "()[I", "I", "()I", "e", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoEqPreset {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f29494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f29496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f29497f;

    public VideoEqPreset(String r3, String r4, int[] r5, int r6, Integer r7, int r8) {
        Intrinsics.h(r3, "id");
        Intrinsics.h(r4, "name");
        Intrinsics.h(r5, "gainsMb");
        this.f29492a = r3;
        this.f29493b = r4;
        this.f29494c = r5;
        this.f29495d = r6;
        this.f29496e = r7;
        this.f29497f = r8;
    }

    public final int[] a(int[] r7, int r8, int r9) {
        Intrinsics.h(r7, "centerFreqsHz");
        int r3 = r7.length;
        int[] r4 = new int[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = RangesKt.l(VideoEqPresetsKt.b(VideoEqPresetsKt.a(), this.f29494c, r7[r5]), r8, r9);
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public final int b() {
        return this.f29495d;
    }

    public final String c() {
        return this.f29492a;
    }

    public final String d() {
        return this.f29493b;
    }

    public final int e() {
        return this.f29497f;
    }

    public final Integer f() {
        return this.f29496e;
    }

    public /* synthetic */ VideoEqPreset(String r8, String r9, int[] r10, int r11, Integer r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 16) == 0) goto L5;
        r12 = null;
    L5:
        Integer r5 = r12;
        if ((r14 & 32) == 0) goto L8;
        r13 = 0;
    L8:
        this(r8, r9, r10, r11, r5, r13);
    }
}
