package io.ktor.utils.io.core;

import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lio/ktor/utils/io/core/ByteOrder;", "", "Ljava/nio/ByteOrder;", "nioOrder", "<init>", "(Ljava/lang/String;ILjava/nio/ByteOrder;)V", "a", "Ljava/nio/ByteOrder;", "getNioOrder", "()Ljava/nio/ByteOrder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "d", "e", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum ByteOrder extends Enum<ByteOrder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f84785b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ByteOrder f84786c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteOrder f84787d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteOrder f84788e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ ByteOrder[] f84789f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final java.nio.ByteOrder f84790a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/core/ByteOrder$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/core/ByteOrder;", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "Lio/ktor/utils/io/core/ByteOrder;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN;
        Intrinsics.g(r3, "BIG_ENDIAN");
        f84787d = new ByteOrder("BIG_ENDIAN", 0, r3);
        java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN;
        Intrinsics.g(r4, "LITTLE_ENDIAN");
        f84788e = new ByteOrder("LITTLE_ENDIAN", 1, r4);
        f84789f = d();
        f84785b = new Companion(null);
        java.nio.ByteOrder r5 = java.nio.ByteOrder.nativeOrder();
        Intrinsics.g(r5, "nativeOrder()");
        f84786c = ByteOrderJVMKt.a(r5);
    }

    private ByteOrder(String r3, int r4, java.nio.ByteOrder r5) {
        super(r3, r4);
        this.f84790a = r5;
    }

    private static final /* synthetic */ ByteOrder[] d() {
        return new ByteOrder[]{f84787d, f84788e};
    }

    public static ByteOrder valueOf(String r3) {
        return (ByteOrder) Enum.valueOf(ByteOrder.class, r3);
    }

    public static ByteOrder[] values() {
        return (ByteOrder[]) f84789f.clone();
    }
}
