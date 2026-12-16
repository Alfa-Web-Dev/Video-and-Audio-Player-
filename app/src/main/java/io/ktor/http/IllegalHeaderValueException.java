package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/ktor/http/IllegalHeaderValueException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "", "headerValue", "", "position", "<init>", "(Ljava/lang/String;I)V", "a", "Ljava/lang/String;", "getHeaderValue", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getPosition", "()I", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class IllegalHeaderValueException extends IllegalArgumentException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83626b;

    public IllegalHeaderValueException(String r3, int r4) {
        Intrinsics.h(r3, "headerValue");
        super("Header value '" + r3 + "' contains illegal character '" + r3.charAt(r4) + "' (code " + (r3.charAt(r4) & 255) + ')');
        this.f83625a = r3;
        this.f83626b = r4;
    }
}
