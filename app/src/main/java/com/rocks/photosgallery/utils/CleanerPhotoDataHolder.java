package com.rocks.photosgallery.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/rocks/photosgallery/utils/CleanerPhotoDataHolder;", "", "<init>", "(Ljava/lang/String;I)V", "", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", "a", "Ljava/util/List;", "mObjectList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "photosgallery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CleanerPhotoDataHolder extends Enum<CleanerPhotoDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f73105b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CleanerPhotoDataHolder f73106c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ CleanerPhotoDataHolder[] f73107d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f73108e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f73109a;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/rocks/photosgallery/utils/CleanerPhotoDataHolder$Companion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", "objectList", "", "c", "(Ljava/util/List;)V", "a", "()Ljava/util/List;", "photosgallery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final List a() {
            return CleanerPhotoDataHolder.f(CleanerPhotoDataHolder.f73106c);
        }

        public final boolean b() {
            if (CleanerPhotoDataHolder.f(CleanerPhotoDataHolder.f73106c) == null) goto L6;
            return true;
        L6:
            return false;
        }

        public final void c(List r3) {
            Intrinsics.h(r3, "objectList");
            CleanerPhotoDataHolder.h(CleanerPhotoDataHolder.f73106c, r3);
        }

        private Companion() {
        }
    }

    static {
        f73106c = new CleanerPhotoDataHolder("INSTANCE", 0);
        CleanerPhotoDataHolder[] r3 = d();
        f73107d = r3;
        f73108e = EnumEntriesKt.a(r3);
        f73105b = new Companion(null);
    }

    private CleanerPhotoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ CleanerPhotoDataHolder[] d() {
        return new CleanerPhotoDataHolder[]{f73106c};
    }

    public static final /* synthetic */ List f(CleanerPhotoDataHolder r3) {
        return r3.f73109a;
    }

    public static final /* synthetic */ void h(CleanerPhotoDataHolder r3, List r4) {
        r3.f73109a = r4;
    }

    public static CleanerPhotoDataHolder valueOf(String r3) {
        return (CleanerPhotoDataHolder) Enum.valueOf(CleanerPhotoDataHolder.class, r3);
    }

    public static CleanerPhotoDataHolder[] values() {
        return (CleanerPhotoDataHolder[]) f73107d.clone();
    }
}
