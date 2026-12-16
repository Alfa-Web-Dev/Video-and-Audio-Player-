package com.example.asd_cleaner.cleaner.recommend;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0002j\b\u0012\u0004\u0012\u00020\n`\u0004\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0002j\b\u0012\u0004\u0012\u00020\f`\u0004\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0002j\b\u0012\u0004\u0012\u00020\u000e`\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR'\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR'\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0002j\b\u0012\u0004\u0012\u00020\n`\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b \u0010\u001fR'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0002j\b\u0012\u0004\u0012\u00020\f`\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\"\u0010\u001fR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0002j\b\u0012\u0004\u0012\u00020\u000e`\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/OldSentMedia;", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Image;", "Lkotlin/collections/ArrayList;", "photos", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Video;", "videos", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Audio;", "audios", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Document;", "documents", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Gif;", "gifs", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Sticker;", "stickers", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/ArrayList;", "d", "()Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", "e", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OldSentMedia {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f27250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f27251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f27252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f27253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f27254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f27255f;

    public OldSentMedia(ArrayList r3, ArrayList r4, ArrayList r5, ArrayList r6, ArrayList r7, ArrayList r8) {
        Intrinsics.h(r3, "photos");
        Intrinsics.h(r4, "videos");
        Intrinsics.h(r5, "audios");
        Intrinsics.h(r6, "documents");
        Intrinsics.h(r7, "gifs");
        Intrinsics.h(r8, "stickers");
        this.f27250a = r3;
        this.f27251b = r4;
        this.f27252c = r5;
        this.f27253d = r6;
        this.f27254e = r7;
        this.f27255f = r8;
    }

    public final ArrayList a() {
        return this.f27252c;
    }

    public final ArrayList b() {
        return this.f27253d;
    }

    public final ArrayList c() {
        return this.f27254e;
    }

    public final ArrayList d() {
        return this.f27250a;
    }

    public final ArrayList e() {
        return this.f27255f;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof OldSentMedia) == true) goto L8;
        return false;
    L8:
        OldSentMedia r6 = (OldSentMedia) r5;
        if (Intrinsics.c(this.f27250a, r6.f27250a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f27251b, r6.f27251b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f27252c, r6.f27252c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f27253d, r6.f27253d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f27254e, r6.f27254e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f27255f, r6.f27255f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final ArrayList f() {
        return this.f27251b;
    }

    public int hashCode() {
        return (((((((((this.f27250a.hashCode() * 31) + this.f27251b.hashCode()) * 31) + this.f27252c.hashCode()) * 31) + this.f27253d.hashCode()) * 31) + this.f27254e.hashCode()) * 31) + this.f27255f.hashCode();
    }

    public String toString() {
        return "OldSentMedia(photos=" + this.f27250a + ", videos=" + this.f27251b + ", audios=" + this.f27252c + ", documents=" + this.f27253d + ", gifs=" + this.f27254e + ", stickers=" + this.f27255f + ")";
    }
}
