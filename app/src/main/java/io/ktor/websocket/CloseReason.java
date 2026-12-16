package io.ktor.websocket;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001c"}, d2 = {"Lio/ktor/websocket/CloseReason;", "", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "<init>", "(SLjava/lang/String;)V", "Lio/ktor/websocket/CloseReason$Codes;", "(Lio/ktor/websocket/CloseReason$Codes;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", ExifInterface.LATITUDE_SOUTH, "()S", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Lio/ktor/websocket/CloseReason$Codes;", "knownReason", "Codes", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CloseReason {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f85025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85026b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\n\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/websocket/CloseReason$Codes;", "", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "<init>", "(Ljava/lang/String;IS)V", "a", ExifInterface.LATITUDE_SOUTH, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()S", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "p", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final enum Codes extends Enum<Codes> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f85027b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Map f85028c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Codes f85029d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Codes f85030e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Codes f85031f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Codes f85032g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Codes f85033h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Codes f85034i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Codes f85035j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Codes f85036k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final Codes f85037l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Codes f85038m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final Codes f85039n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final Codes f85040o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Codes f85041p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ Codes[] f85042q = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short f85043a;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/websocket/CloseReason$Codes$Companion;", "", "<init>", "()V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "Lio/ktor/websocket/CloseReason$Codes;", "a", "(S)Lio/ktor/websocket/CloseReason$Codes;", "", "byCodeMap", "Ljava/util/Map;", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            public final Codes a(short r3) {
                return (Codes) Codes.h().get(Short.valueOf(r3));
            }

            private Companion() {
            }
        }

        static {
            int r3 = 0;
            f85030e = new Codes("NORMAL", 0, 1000);
            f85031f = new Codes("GOING_AWAY", 1, 1001);
            f85032g = new Codes("PROTOCOL_ERROR", 2, 1002);
            f85033h = new Codes("CANNOT_ACCEPT", 3, 1003);
            f85034i = new Codes("CLOSED_ABNORMALLY", 4, 1006);
            f85035j = new Codes("NOT_CONSISTENT", 5, 1007);
            f85036k = new Codes("VIOLATED_POLICY", 6, 1008);
            f85037l = new Codes("TOO_BIG", 7, 1009);
            f85038m = new Codes("NO_EXTENSION", 8, 1010);
            f85039n = new Codes("INTERNAL_ERROR", 9, 1011);
            f85040o = new Codes("SERVICE_RESTART", 10, 1012);
            f85041p = new Codes("TRY_AGAIN_LATER", 11, 1013);
            f85042q = d();
            f85027b = new Companion(null);
            Codes[] r4 = values();
            LinkedHashMap r5 = new LinkedHashMap(RangesKt.e(MapsKt.e(r4.length), 16));
            int r6 = r4.length;
        L3:
            if (r3 >= r6) goto L5;
            Codes r7 = r4[r3];
            r5.put(Short.valueOf(r7.f85043a), r7);
            r3 = r3 + 1;
            goto L3
        L5:
            f85028c = r5;
            f85029d = f85039n;
        }

        private Codes(String r3, int r4, short r5) {
            super(r3, r4);
            this.f85043a = r5;
        }

        private static final /* synthetic */ Codes[] d() {
            return new Codes[]{f85030e, f85031f, f85032g, f85033h, f85034i, f85035j, f85036k, f85037l, f85038m, f85039n, f85040o, f85041p};
        }

        public static final /* synthetic */ Map h() {
            return f85028c;
        }

        public static Codes valueOf(String r3) {
            return (Codes) Enum.valueOf(Codes.class, r3);
        }

        public static Codes[] values() {
            return (Codes[]) f85042q.clone();
        }

        public final short i() {
            return this.f85043a;
        }
    }

    public CloseReason(short r3, String r4) {
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        this.f85025a = r3;
        this.f85026b = r4;
    }

    public final short a() {
        return this.f85025a;
    }

    public final Codes b() {
        return Codes.f85027b.a(this.f85025a);
    }

    public final String c() {
        return this.f85026b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CloseReason) == true) goto L8;
        return false;
    L8:
        CloseReason r6 = (CloseReason) r5;
        if (this.f85025a == r6.f85025a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f85026b, r6.f85026b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (Short.hashCode(this.f85025a) * 31) + this.f85026b.hashCode();
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("CloseReason(reason=");
        Object r4 = b();
        if (r4 != null) goto L5;
        r4 = Short.valueOf(this.f85025a);
    L5:
        r3.append(r4);
        r3.append(", message=");
        r3.append(this.f85026b);
        r3.append(')');
        return r3.toString();
    }

    public CloseReason(Codes r3, String r4) {
        Intrinsics.h(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        this(r3.i(), r4);
    }
}
