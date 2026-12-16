package io.ktor.util.debug.plugins;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lio/ktor/util/debug/plugins/PluginTraceElement;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPluginName", "pluginName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getHandler", "handler", "Lio/ktor/util/debug/plugins/PluginTraceElement$PluginEvent;", "c", "Lio/ktor/util/debug/plugins/PluginTraceElement$PluginEvent;", "getEvent", "()Lio/ktor/util/debug/plugins/PluginTraceElement$PluginEvent;", NotificationCompat.CATEGORY_EVENT, "PluginEvent", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PluginTraceElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f84041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PluginEvent f84042c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/util/debug/plugins/PluginTraceElement$PluginEvent;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final enum PluginEvent extends Enum<PluginEvent> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PluginEvent f84043a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PluginEvent f84044b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ PluginEvent[] f84045c = null;

        static {
            f84043a = new PluginEvent("STARTED", 0);
            f84044b = new PluginEvent("FINISHED", 1);
            f84045c = d();
        }

        private PluginEvent(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ PluginEvent[] d() {
            return new PluginEvent[]{f84043a, f84044b};
        }

        public static PluginEvent valueOf(String r3) {
            return (PluginEvent) Enum.valueOf(PluginEvent.class, r3);
        }

        public static PluginEvent[] values() {
            return (PluginEvent[]) f84045c.clone();
        }
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PluginTraceElement) == true) goto L8;
        return false;
    L8:
        PluginTraceElement r6 = (PluginTraceElement) r5;
        if (Intrinsics.c(this.f84040a, r6.f84040a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f84041b, r6.f84041b) == true) goto L15;
        return false;
    L15:
        if (this.f84042c == r6.f84042c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f84040a.hashCode() * 31) + this.f84041b.hashCode()) * 31) + this.f84042c.hashCode();
    }

    public String toString() {
        return "PluginTraceElement(pluginName=" + this.f84040a + ", handler=" + this.f84041b + ", event=" + this.f84042c + ')';
    }
}
