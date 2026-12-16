package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\tj\u0002`\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lio/ktor/websocket/WebSocketExtensionsConfig;", "", "<init>", "()V", "", "Lio/ktor/websocket/WebSocketExtension;", "a", "()Ljava/util/List;", "", "Lkotlin/Function0;", "Lio/ktor/websocket/ExtensionInstaller;", "Ljava/util/List;", "installers", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/Boolean;", "rcv", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WebSocketExtensionsConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f85229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean[] f85230b;

    public WebSocketExtensionsConfig() {
        this.f85229a = new ArrayList();
        Boolean r3 = Boolean.FALSE;
        this.f85230b = new Boolean[]{r3, r3, r3};
    }

    public final List a() {
        List r3 = this.f85229a;
        ArrayList r4 = new ArrayList(CollectionsKt.y(r3, 10));
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add((WebSocketExtension) ((Function0) r5.next()).invoke());
        goto L4
    L6:
        return r4;
    }
}
