package com.example.common_player.sync;

import android.graphics.Rect;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u000fJ\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR0\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0!j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R0\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0!j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001c¨\u0006-"}, d2 = {"Lcom/example/common_player/sync/SyncVideoMover;", "", "Landroid/view/View;", TtmlNode.RUBY_CONTAINER, "Lkotlin/Function0;", "Landroid/graphics/Rect;", "contentRectOnScreen", "", "subtitleViews", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Ljava/util/List;)V", "", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)V", "freeArea", "", "subtitleGapPx", "", "c", "(Landroid/graphics/Rect;I)Z", "a", "d", "()V", "Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", "Ljava/util/List;", "F", "scale", "e", "containerTx", "containerTy", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "subtitleExtraTy", CmcdData.STREAMING_FORMAT_HLS, "subtitleAppliedTy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "prepared", "j", "fraction", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class SyncVideoMover {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f30151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f30152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f30153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f30154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f30155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f30156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f30157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f30158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f30159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f30160j;

    public SyncVideoMover(View r3, Function0 r4, List r5) {
        Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
        Intrinsics.h(r4, "contentRectOnScreen");
        Intrinsics.h(r5, "subtitleViews");
        this.f30151a = r3;
        this.f30152b = r4;
        this.f30153c = r5;
        this.f30154d = 1.0f;
        this.f30157g = new HashMap();
        this.f30158h = new HashMap();
    }

    private final void b(float r7) {
        this.f30160j = r7;
        this.f30151a.setPivotX(0.0f);     // Catch: Throwable -> L24
        this.f30151a.setPivotY(0.0f);     // Catch: Throwable -> L24
        float r3 = ((this.f30154d - 1.0f) * r7) + 1.0f;     // Catch: Throwable -> L24
        this.f30151a.setScaleX(r3);     // Catch: Throwable -> L24
        this.f30151a.setScaleY(r3);     // Catch: Throwable -> L24
        this.f30151a.setTranslationX(this.f30155e * r7);     // Catch: Throwable -> L24
        this.f30151a.setTranslationY(this.f30156f * r7);     // Catch: Throwable -> L24
        Set r4 = this.f30158h.keySet();     // Catch: Throwable -> L24
        Intrinsics.g(r4, "<get-keys>(...)");     // Catch: Throwable -> L24
        Set r5 = this.f30157g.keySet();     // Catch: Throwable -> L24
        Intrinsics.g(r5, "<get-keys>(...)");     // Catch: Throwable -> L24
        Iterator r6 = SetsKt.m(r4, r5).iterator();     // Catch: Throwable -> L24
    L4:
        if (r6.hasNext() == false) goto L33;
        View r8 = (View) r6.next();     // Catch: Throwable -> L24
        Float r9 = (Float) this.f30157g.get(r8);     // Catch: Throwable -> L24
        if (r9 == null) goto L9;
        float r10 = r9.floatValue();     // Catch: Throwable -> L24
    L10:
        float r11 = r10 * r7;     // Catch: Throwable -> L24
        Float r12 = (Float) this.f30158h.get(r8);     // Catch: Throwable -> L24
        if (r12 == null) goto L13;
        float r13 = r12.floatValue();     // Catch: Throwable -> L24
    L15:
        if (r11 == r13) goto L19;
        r8.setTranslationY(r8.getTranslationY() + (r11 - r13));     // Catch: Throwable -> L24
    L19:
        if (r11 == 0.0f) goto L20;
        this.f30158h.put(r8, Float.valueOf(r11));     // Catch: Throwable -> L24
        goto L4
    L20:
        this.f30158h.remove(r8);     // Catch: Throwable -> L24
        goto L4
    L13:
        r13 = 0.0f;
        goto L15
    L9:
        r10 = 0.0f;
        goto L10
    L33:
        return;
    }

    public final void a(float r3) {
        if (this.f30159i == true) goto L5;
        return;
    L5:
        b(RangesKt.k(r3, 0.0f, 1.0f));
    }

    public final boolean c(Rect r12, int r13) {
        Intrinsics.h(r12, "freeArea");
        b(0.0f);     // Catch: Throwable -> L42
        int[] r3 = new int[2];     // Catch: Throwable -> L42
        this.f30151a.getLocationOnScreen(r3);     // Catch: Throwable -> L42
        if (this.f30151a.getWidth() > 0) goto L6;
    L40:
        this.f30159i = false;     // Catch: Throwable -> L42
        return false;
    L6:
        if (this.f30151a.getHeight() <= 0) goto L40;
        if (r12.width() <= 0) goto L40;
        if (r12.height() <= 0) goto L40;
        int r5 = r3[0];     // Catch: Throwable -> L42
        Rect r4 = new Rect(r5, r3[1], this.f30151a.getWidth() + r5, r3[1] + this.f30151a.getHeight());     // Catch: Throwable -> L42
        Rect r6 = (Rect) this.f30152b.invoke();     // Catch: Throwable -> L42
        if (r6 != null) goto L15;
    L25:
        this.f30154d = Math.min(1.0f, Math.min(r12.width() / r4.width(), r12.height() / r4.height()));     // Catch: Throwable -> L42
        float r7 = r12.exactCenterX() - (this.f30154d * r4.exactCenterX());     // Catch: Throwable -> L42
        float r8 = r12.exactCenterY() - (this.f30154d * r4.exactCenterY());     // Catch: Throwable -> L42
        float r9 = this.f30154d;     // Catch: Throwable -> L42
        int r10 = r3[0];     // Catch: Throwable -> L42
        this.f30155e = ((r10 * r9) + r7) - r10;     // Catch: Throwable -> L42
        int r11 = r3[1];     // Catch: Throwable -> L42
        this.f30156f = ((r9 * r11) + r8) - r11;     // Catch: Throwable -> L42
        this.f30157g.clear();     // Catch: Throwable -> L42
        int r14 = r12.bottom - r13;     // Catch: Throwable -> L42
        Iterator r15 = this.f30153c.iterator();     // Catch: Throwable -> L42
    L27:
        if (r15.hasNext() == false) goto L38;
        View r16 = (View) r15.next();     // Catch: Throwable -> L42
        if (r16.getVisibility() != 0) goto L27;
        if (r16.getHeight() <= 0) goto L27;
        int[] r17 = new int[2];     // Catch: Throwable -> L42
        r16.getLocationOnScreen(r17);     // Catch: Throwable -> L42
        float r18 = ((this.f30154d * (r17[1] + r16.getHeight())) + r8) - r14;     // Catch: Throwable -> L42
        HashMap r19 = this.f30157g;     // Catch: Throwable -> L42
        if (r18 <= 0.0f) goto L36;
        float r20 = (-r18) / this.f30154d;     // Catch: Throwable -> L42
    L37:
        r19.put(r16, Float.valueOf(r20));     // Catch: Throwable -> L42
        goto L27
    L36:
        r20 = 0.0f;
        goto L37
    L38:
        this.f30159i = true;     // Catch: Throwable -> L42
        return true;
    L15:
        if (r6.width() > 0) goto L17;
    L21:
        r6 = null;
    L22:
        if (r6 == null) goto L25;
        r4 = r6;
        goto L25
    L17:
        if (r6.height() <= 0) goto L21;
        if (r6.intersect(r4) == false) goto L21;
    L42:
        this.f30159i = false;
        return false;
    }

    public final void d() {
        if (this.f30159i == false) goto L5;
    L7:
        b(0.0f);
        this.f30159i = false;
        return;
    L5:
        if (this.f30160j != 0.0f) goto L7;
    }
}
