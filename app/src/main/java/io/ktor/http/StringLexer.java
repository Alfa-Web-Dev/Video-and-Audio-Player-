package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\r\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lio/ktor/http/StringLexer;", "", "", "source", "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "", "", "predicate", "f", "(Lkotlin/jvm/functions/Function1;)Z", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "", "I", "d", "()I", "setIndex", "(I)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "c", "()Z", "hasRemaining", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StringLexer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83646b;

    public StringLexer(String r3) {
        Intrinsics.h(r3, "source");
        this.f83645a = r3;
    }

    public final boolean a(Function1 r3) {
        Intrinsics.h(r3, "predicate");
        boolean r4 = f(r3);
        if (r4 == false) goto L5;
        this.f83646b++;
    L5:
        return r4;
    }

    public final boolean b(Function1 r3) {
        Intrinsics.h(r3, "predicate");
        if (f(r3) == true) goto L7;
        return false;
    L7:
        if (f(r3) == false) goto L9;
        this.f83646b++;
        goto L7
    L9:
        return true;
    }

    public final boolean c() {
        if (this.f83646b >= this.f83645a.length()) goto L6;
        return true;
    L6:
        return false;
    }

    public final int d() {
        return this.f83646b;
    }

    public final String e() {
        return this.f83645a;
    }

    public final boolean f(Function1 r3) {
        Intrinsics.h(r3, "predicate");
        if (this.f83646b < this.f83645a.length()) goto L5;
        return false;
    L5:
        if (((Boolean) r3.invoke(Character.valueOf(this.f83645a.charAt(this.f83646b)))).booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
