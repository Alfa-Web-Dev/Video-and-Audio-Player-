package com.rocks.videostudio.data;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.videostudio.engine.SlotType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u0000 \u00152\u00020\u0001:\u00011Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b \u0010(R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b)\u0010#R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u001c\u0010#R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048F¢\u0006\u0006\u001a\u0004\b$\u0010#¨\u00062"}, d2 = {"Lcom/rocks/videostudio/data/StudioCatalog;", "", "", "version", "", "Lcom/rocks/videostudio/data/StudioCategory;", "categories", "Lcom/rocks/videostudio/data/StudioItem;", "items", "", "", "Lcom/rocks/videostudio/engine/EffectSpec;", "effects", "Lcom/rocks/videostudio/data/MusicTrack;", "music", "filterToolIds", "Lcom/rocks/videostudio/data/UrlResolver;", "urls", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lcom/rocks/videostudio/data/UrlResolver;)V", "id", "j", "(Ljava/lang/String;)Lcom/rocks/videostudio/data/StudioItem;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Lcom/rocks/videostudio/data/MusicTrack;", "chipId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/util/List;", "a", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "c", "e", "d", "Ljava/util/Map;", "()Ljava/util/Map;", "f", "g", "Lcom/rocks/videostudio/data/UrlResolver;", "()Lcom/rocks/videostudio/data/UrlResolver;", "itemsById", "musicById", "chips", "featured", "Companion", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class StudioCatalog {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Companion f77223j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f77225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f77226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f77227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f77228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f77229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final UrlResolver f77230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f77231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f77232i;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/rocks/videostudio/data/StudioCatalog$Companion;", "", "<init>", "()V", "CHIP_TRENDING", "", "CHIP_ALL", "CHIP_PHOTO", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f77223j = new Companion(null);
    }

    public StudioCatalog(int r3, List r4, List r5, Map r6, List r7, List r8, UrlResolver r9) {
        Intrinsics.h(r4, "categories");
        Intrinsics.h(r5, "items");
        Intrinsics.h(r6, "effects");
        Intrinsics.h(r7, "music");
        Intrinsics.h(r8, "filterToolIds");
        Intrinsics.h(r9, "urls");
        this.f77224a = r3;
        this.f77225b = r4;
        this.f77226c = r5;
        this.f77227d = r6;
        this.f77228e = r7;
        this.f77229f = r8;
        this.f77230g = r9;
        List r10 = r5;
        LinkedHashMap r11 = new LinkedHashMap(RangesKt.e(MapsKt.e(CollectionsKt.y(r10, 10)), 16));
        Iterator r12 = r10.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        Object r13 = r12.next();
        r11.put(((StudioItem) r13).c(), r13);
        goto L4
    L6:
        this.f77231h = r11;
        List r14 = this.f77228e;
        LinkedHashMap r15 = new LinkedHashMap(RangesKt.e(MapsKt.e(CollectionsKt.y(r14, 10)), 16));
        Iterator r16 = r14.iterator();
    L8:
        if (r16.hasNext() == false) goto L10;
        Object r17 = r16.next();
        r15.put(((MusicTrack) r17).b(), r17);
        goto L8
    L10:
        this.f77232i = r15;
    }

    public final List a() {
        List r3 = this.f77226c;
        ArrayList r4 = new ArrayList(CollectionsKt.y(r3, 10));
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(((StudioItem) r5.next()).b());
        goto L4
    L6:
        Set r6 = CollectionsKt.o1(r4);
        ArrayList r7 = new ArrayList();
        List r8 = this.f77226c;
        if ((r8 instanceof Collection) == true) goto L9;
    L11:
        Iterator r9 = r8.iterator();
    L13:
        if (r9.hasNext() == false) goto L17;
        if (((StudioItem) r9.next()).m() == false) goto L13;
        r7.add(new StudioCategory("_trending", ""));
    L17:
        r7.add(new StudioCategory("_all", ""));
        List r10 = this.f77226c;
        if ((r10 instanceof Collection) == true) goto L20;
    L22:
        Iterator r11 = r10.iterator();
    L24:
        if (r11.hasNext() == false) goto L41;
        StudioItem r12 = (StudioItem) r11.next();
        if (r12.i() != ItemType.f77214a) goto L24;
        if (r12.g().getSlots().getType() != SlotType.PHOTO) goto L24;
        List r13 = this.f77225b;
        if ((r13 instanceof Collection) == true) goto L32;
    L34:
        Iterator r14 = r13.iterator();
    L36:
        if (r14.hasNext() == false) goto L40;
        if (Intrinsics.c(((StudioCategory) r14.next()).a(), AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO) == false) goto L36;
    L40:
        r7.add(new StudioCategory(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, ""));
        goto L41
    L32:
        if (r13.isEmpty() == false) goto L34;
    L41:
        List r15 = this.f77225b;
        ArrayList r16 = new ArrayList();
        Iterator r17 = r15.iterator();
    L43:
        if (r17.hasNext() == false) goto L49;
        Object r18 = r17.next();
        StudioCategory r19 = (StudioCategory) r18;
        if (r6.contains(r19.a()) == true) goto L48;
        if (Intrinsics.c(r19.a(), AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO) == false) goto L43;
    L48:
        r16.add(r18);
        goto L43
    L49:
        CollectionsKt.D(r7, r16);
        return r7;
    L20:
        if (r10.isEmpty() == false) goto L22;
    L9:
        if (r8.isEmpty() == false) goto L11;
        goto L11
    }

    public final Map b() {
        return this.f77227d;
    }

    public final List c() {
        List r3 = this.f77226c;
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L13;
        Object r6 = r5.next();
        StudioItem r7 = (StudioItem) r6;
        if (r7.m() == false) goto L4;
        if (r7.f() != null) goto L11;
        if (r7.a() == null) goto L4;
    L11:
        r4.add(r6);
        goto L4
    L13:
        return CollectionsKt.b1(CollectionsKt.X0(r4, new StudioCatalog$special$$inlined$sortedBy$1()), 6);
    }

    public final List d() {
        return this.f77229f;
    }

    public final List e() {
        return this.f77226c;
    }

    public final List f() {
        return this.f77228e;
    }

    public final UrlResolver g() {
        return this.f77230g;
    }

    public final int h() {
        return this.f77224a;
    }

    public final List i(String r6) {
        Intrinsics.h(r6, "chipId");
        int r3 = r6.hashCode();
        if (r3 == 2926818) goto L32;
        if (r3 == 106642994) goto L20;
        if (r3 == 1485473412) goto L10;
    L33:
        List r4 = this.f77226c;
        ArrayList r5 = new ArrayList();
        Iterator r7 = r4.iterator();
    L35:
        if (r7.hasNext() == false) goto L39;
        Object r8 = r7.next();
        if (Intrinsics.c(((StudioItem) r8).b(), r6) == false) goto L35;
        r5.add(r8);
        goto L35
    L39:
        return r5;
    L10:
        if (r6.equals("_trending") == false) goto L33;
        List r9 = this.f77226c;
        ArrayList r10 = new ArrayList();
        Iterator r11 = r9.iterator();
    L14:
        if (r11.hasNext() == false) goto L18;
        Object r12 = r11.next();
        if (((StudioItem) r12).m() == false) goto L14;
        r10.add(r12);
        goto L14
    L18:
        return r10;
    L20:
        if (r6.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO) == false) goto L33;
        List r13 = this.f77226c;
        ArrayList r14 = new ArrayList();
        Iterator r15 = r13.iterator();
    L24:
        if (r15.hasNext() == false) goto L30;
        Object r16 = r15.next();
        StudioItem r17 = (StudioItem) r16;
        if (r17.l() == true) goto L29;
        if (Intrinsics.c(r17.b(), AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO) == false) goto L24;
    L29:
        r14.add(r16);
        goto L24
    L30:
        return r14;
    L32:
        if (r6.equals("_all") == false) goto L33;
        return this.f77226c;
    }

    public final StudioItem j(String r3) {
        Intrinsics.h(r3, "id");
        return (StudioItem) this.f77231h.get(r3);
    }

    public final MusicTrack k(String r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return (MusicTrack) this.f77232i.get(r3);
    }
}
