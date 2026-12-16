package io.ktor.utils.io.core.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/ktor/utils/io/core/internal/CharArraySequence;", "", "", "array", "", "offset", "length", "<init>", "([CII)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Void;", "", "a", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "[C", "I", "c", "getLength", "()I", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CharArraySequence implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f84823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f84825c;

    public CharArraySequence(char[] r3, int r4, int r5) {
        Intrinsics.h(r3, "array");
        this.f84823a = r3;
        this.f84824b = r4;
        this.f84825c = r5;
    }

    private final Void b(int r4) {
        throw new IndexOutOfBoundsException("String index out of bounds: " + r4 + " > " + this.f84825c);
    }

    public final char a(int r3) {
        if (r3 < this.f84825c) goto L5;
        b(r3);
        throw new KotlinNothingValueException();
    L5:
        return this.f84823a[r3 + this.f84824b];
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int r3) {
        return a(r3);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.f84825c;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int r4, int r5) {
        if (r4 < 0) goto L17;
        int r3 = this.f84825c;
        if (r4 > r3) goto L15;
        if ((r4 + r5) > r3) goto L13;
        if (r5 < r4) goto L11;
        return new CharArraySequence(this.f84823a, this.f84824b + r4, r5 - r4);
    L11:
        throw new IllegalArgumentException(("endIndex should be greater or equal to startIndex: " + r4 + " > " + r5).toString());
    L13:
        throw new IllegalArgumentException(("endIndex is too large: " + r5 + " > " + this.f84825c).toString());
    L15:
        throw new IllegalArgumentException(("startIndex is too large: " + r4 + " > " + this.f84825c).toString());
    L17:
        throw new IllegalArgumentException(("startIndex shouldn't be negative: " + r4).toString());
    }
}
