package com.rocks.music.statussaver;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\rJ\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001aR\u0014\u0010 \u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\n¨\u0006!"}, d2 = {"Lcom/rocks/music/statussaver/StatusAdPositions;", "", "Lkotlin/Function0;", "", "hasAd", "", "itemCount", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "g", "()I", "count", "a", "(I)I", "position", "f", "(I)Z", "c", "d", "dataIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function0;", "I", "getItemsBeforeFirstAd", "setItemsBeforeFirstAd", "(I)V", "itemsBeforeFirstAd", "getFrequency", CmcdData.STREAMING_FORMAT_HLS, "frequency", "e", "gap", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatusAdPositions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f68146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f68147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68149d;

    public StatusAdPositions(Function0 r3, Function0 r4) {
        Intrinsics.h(r3, "hasAd");
        Intrinsics.h(r4, "itemCount");
        this.f68146a = r3;
        this.f68147b = r4;
        this.f68148c = 3;
    }

    private final int a(int r3) {
        int r4 = g();
        if (r3 > r4) goto L6;
        return 1;
    L6:
        return (((r3 - r4) - 1) / RangesKt.e(e() - 1, 1)) + 1;
    }

    private final int e() {
        return RangesKt.e(this.f68149d, 1);
    }

    private final int g() {
        return Math.min(this.f68148c, ((Number) this.f68147b.invoke()).intValue());
    }

    public final int b(int r4) {
        if (((Boolean) this.f68146a.invoke()).booleanValue() == false) goto L11;
        if (r4 < 0) goto L11;
        int r3 = g();
        if (r4 < r3) goto L11;
        int r5 = r4 + 1;
        int r6 = r4 - r3;
        return r5 + (r6 / RangesKt.e(e() - 1, 1));
    L11:
        return r4;
    }

    public final int c(int r3) {
        if (((Boolean) this.f68146a.invoke()).booleanValue() == true) goto L5;
        return 0;
    L5:
        int r4 = g();
        if (r3 > r4) goto L9;
        return 0;
    L9:
        return (((r3 - r4) - 1) / e()) + 1;
    }

    public final int d(int r3) {
        return r3 - c(r3);
    }

    public final boolean f(int r3) {
        if (((Boolean) this.f68146a.invoke()).booleanValue() == true) goto L5;
        return false;
    L5:
        int r4 = g();
        if (r3 >= r4) goto L8;
    L11:
        return false;
    L8:
        if (((r3 - r4) % e()) != 0) goto L11;
        return true;
    }

    public final void h(int r3) {
        this.f68149d = r3;
    }

    public final int i() {
        int r3 = ((Number) this.f68147b.invoke()).intValue();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        if (((Boolean) this.f68146a.invoke()).booleanValue() == true) goto L10;
        return r3;
    L10:
        return r3 + a(r3);
    }
}
