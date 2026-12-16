package io.ktor.http;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 \n2\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/ktor/http/HeaderValueWithParameters;", "", "", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "", "Lio/ktor/http/HeaderValueParam;", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "name", "c", "(Ljava/lang/String;)Ljava/lang/String;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class HeaderValueWithParameters {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f83509c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f83511b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/HeaderValueWithParameters$Companion;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f83509c = new Companion(null);
    }

    public HeaderValueWithParameters(String r3, List r4) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
        Intrinsics.h(r4, "parameters");
        this.f83510a = r3;
        this.f83511b = r4;
    }

    protected final String a() {
        return this.f83510a;
    }

    public final List b() {
        return this.f83511b;
    }

    public final String c(String r6) {
        Intrinsics.h(r6, "name");
        int r3 = CollectionsKt.p(this.f83511b);
        if (r3 < 0) goto L11;
        int r4 = 0;
    L5:
        HeaderValueParam r5 = (HeaderValueParam) this.f83511b.get(r4);
        if (StringsKt.L(r5.c(), r6, true) == true) goto L8;
        if (r4 == r3) goto L15;
        r4 = r4 + 1;
        goto L5
    L15:
        return null;
    L8:
        return r5.d();
    L11:
        return null;
    }

    public String toString() {
        if (this.f83511b.isEmpty() == true) goto L5;
        int r3 = this.f83510a.length();
        Iterator r4 = this.f83511b.iterator();
        int r5 = 0;
        int r6 = 0;
    L8:
        if (r4.hasNext() == false) goto L10;
        HeaderValueParam r7 = (HeaderValueParam) r4.next();
        r6 = r6 + ((r7.c().length() + r7.d().length()) + 3);
        goto L8
    L10:
        StringBuilder r8 = new StringBuilder(r3 + r6);
        r8.append(this.f83510a);
        int r9 = CollectionsKt.p(this.f83511b);
        if (r9 < 0) goto L18;
    L12:
        HeaderValueParam r10 = (HeaderValueParam) this.f83511b.get(r5);
        r8.append("; ");
        r8.append(r10.c());
        r8.append("=");
        String r11 = r10.d();
        if (HeaderValueWithParametersKt.a(r11) == false) goto L15;
        r8.append(HeaderValueWithParametersKt.e(r11));
    L16:
        if (r5 == r9) goto L18;
        r5 = r5 + 1;
        goto L12
    L15:
        r8.append(r11);
    L18:
        String r12 = r8.toString();
        Intrinsics.g(r12, "{\n            val size =…   }.toString()\n        }");
        return r12;
    L5:
        return this.f83510a;
    }
}
