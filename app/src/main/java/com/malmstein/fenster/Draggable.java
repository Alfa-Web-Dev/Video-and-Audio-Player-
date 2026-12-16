package com.malmstein.fenster;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/malmstein/fenster/Draggable;", "", "<init>", "()V", "STICKY", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Draggable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Draggable f50281a = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/malmstein/fenster/Draggable$STICKY;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public static final enum STICKY extends Enum<STICKY> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final STICKY f50282a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final STICKY f50283b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final STICKY f50284c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final STICKY f50285d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ STICKY[] f50286e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f50287f = null;

        static {
            f50282a = new STICKY(ListAdTypeShortCode.NONE, 0);
            f50283b = new STICKY("AXIS_X", 1);
            f50284c = new STICKY("AXIS_Y", 2);
            f50285d = new STICKY("AXIS_XY", 3);
            STICKY[] r3 = d();
            f50286e = r3;
            f50287f = EnumEntriesKt.a(r3);
        }

        private STICKY(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ STICKY[] d() {
            return new STICKY[]{f50282a, f50283b, f50284c, f50285d};
        }

        public static STICKY valueOf(String r3) {
            return (STICKY) Enum.valueOf(STICKY.class, r3);
        }

        public static STICKY[] values() {
            return (STICKY[]) f50286e.clone();
        }
    }

    static {
        f50281a = new Draggable();
    }

    private Draggable() {
    }
}
