package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/client/engine/ProxyType;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum ProxyType extends Enum<ProxyType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProxyType f82531a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ProxyType f82532b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ProxyType f82533c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ProxyType[] f82534d = null;

    static {
        f82531a = new ProxyType("SOCKS", 0);
        f82532b = new ProxyType("HTTP", 1);
        f82533c = new ProxyType("UNKNOWN", 2);
        f82534d = d();
    }

    private ProxyType(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ ProxyType[] d() {
        return new ProxyType[]{f82531a, f82532b, f82533c};
    }

    public static ProxyType valueOf(String r3) {
        return (ProxyType) Enum.valueOf(ProxyType.class, r3);
    }

    public static ProxyType[] values() {
        return (ProxyType[]) f82534d.clone();
    }
}
