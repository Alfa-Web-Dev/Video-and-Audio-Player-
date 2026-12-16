package com.rocks.edit;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/rocks/edit/ImageSongListDataHolder;", "", "<init>", "()V", "a", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageSongListDataHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f60995a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f60996b;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rRB\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/rocks/edit/ImageSongListDataHolder$Companion;", "", "<init>", "()V", "", "key", "Lcom/rocks/edit/ImageModal;", "value", "", "c", "(JLcom/rocks/edit/ImageModal;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "data", "Ljava/util/HashMap;", "a", "()Ljava/util/HashMap;", "d", "(Ljava/util/HashMap;)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final HashMap a() {
            return ImageSongListDataHolder.a();
        }

        public final boolean b() {
            if (a() == null) goto L6;
            return true;
        L6:
            return false;
        }

        public final void c(long r3, ImageModal r4) {
            Intrinsics.h(r4, "value");
            HashMap r5 = a();
            if (r5 == null) goto L6;
            r5.put(Long.valueOf(r3), r4);
            return;
        }

        public final void d(HashMap r3) {
            ImageSongListDataHolder.b(r3);
        }

        private Companion() {
        }
    }

    static {
        f60995a = new Companion(null);
    }

    public ImageSongListDataHolder() {
    }

    public static final /* synthetic */ HashMap a() {
        return f60996b;
    }

    public static final /* synthetic */ void b(HashMap r3) {
        f60996b = r3;
    }
}
