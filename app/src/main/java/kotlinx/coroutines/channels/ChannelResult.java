package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087@\u0018\u0000 \u001c*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u001d\u001e\u001fB\u0013\b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002¨\u0006 "}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult;", "T", "", "holder", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "", "e", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "j", "(Ljava/lang/Object;)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getHolder$annotations", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isSuccess", CmcdData.STREAMING_FORMAT_HLS, "isClosed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED, "Closed", "Companion", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension
public final class ChannelResult<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f91323b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Failed f91324c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f91325a;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Closed;", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Closed extends Failed {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f91326a;

        public Closed(Throwable r3) {
            this.f91326a = r3;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof Closed) == true) goto L5;
            return false;
        L5:
            if (Intrinsics.c(this.f91326a, ((Closed) r3).f91326a) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            Throwable r3 = this.f91326a;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.hashCode();
        }

        @Override // kotlinx.coroutines.channels.ChannelResult.Failed
        public String toString() {
            return "Closed(" + this.f91326a + ')';
        }
    }

    @InternalCoroutinesApi
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0001\u0010\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0001\u0010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Companion;", "", "<init>", "()V", ExifInterface.LONGITUDE_EAST, "value", "Lkotlinx/coroutines/channels/ChannelResult;", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "", "cause", "a", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "failed", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Object a(Throwable r3) {
            return ChannelResult.c(new Closed(r3));
        }

        public final Object b() {
            return ChannelResult.c(ChannelResult.a());
        }

        public final Object c(Object r3) {
            return ChannelResult.c(r3);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Failed;", "", "<init>", "()V", InAppPurchaseConstants.METHOD_TO_STRING, "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class Failed {
        public Failed() {
        }

        public String toString() {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED;
        }
    }

    static {
        f91323b = new Companion(null);
        f91324c = new Failed();
    }

    private /* synthetic */ ChannelResult(Object r3) {
        this.f91325a = r3;
    }

    public static final /* synthetic */ Failed a() {
        return f91324c;
    }

    public static final /* synthetic */ ChannelResult b(Object r3) {
        return new ChannelResult(r3);
    }

    public static Object c(Object r3) {
        return r3;
    }

    public static boolean d(Object r3, Object r4) {
        if ((r4 instanceof ChannelResult) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3, ((ChannelResult) r4).k()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static final Throwable e(Object r3) {
        if ((r3 instanceof Closed) == false) goto L5;
        Closed r4 = (Closed) r3;
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.f91326a;
    L5:
        r4 = null;
        goto L6
    }

    public static final Object f(Object r3) {
        if ((r3 instanceof Failed) == true) goto L5;
        return r3;
    L5:
        return null;
    }

    public static int g(Object r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.hashCode();
    }

    public static final boolean h(Object r3) {
        return r3 instanceof Closed;
    }

    public static final boolean i(Object r3) {
        return !(r3 instanceof Failed);
    }

    public static String j(Object r3) {
        if ((r3 instanceof Closed) == false) goto L7;
        return ((Closed) r3).toString();
    L7:
        return "Value(" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return d(this.f91325a, r3);
    }

    public int hashCode() {
        return g(this.f91325a);
    }

    public final /* synthetic */ Object k() {
        return this.f91325a;
    }

    public String toString() {
        return j(this.f91325a);
    }
}
