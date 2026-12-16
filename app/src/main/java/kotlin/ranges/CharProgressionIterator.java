package kotlin.ranges;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CharIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, d2 = {"Lkotlin/ranges/CharProgressionIterator;", "Lkotlin/collections/CharIterator;", "", "first", "last", "", "step", "<init>", "(CCI)V", "", "hasNext", "()Z", "c", "()C", "a", "I", "getStep", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "finalElement", "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CharProgressionIterator extends CharIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86684d;

    public CharProgressionIterator(char r3, char r4, int r5) {
        this.f86681a = r5;
        this.f86682b = r4;
        boolean r6 = false;
        if (r5 <= 0) goto L8;
        if (Intrinsics.j(r3, r4) > 0) goto L10;
    L6:
        r6 = true;
    L10:
        this.f86683c = r6;
        if (r6 == true) goto L14;
        r3 = r4;
    L14:
        this.f86684d = r3;
        return;
    L8:
        if (Intrinsics.j(r3, r4) < 0) goto L10;
        goto L10
    }

    @Override // kotlin.collections.CharIterator
    public char c() {
        int r3 = this.f86684d;
        if (r3 == this.f86682b) goto L5;
        this.f86684d = this.f86681a + r3;
    L11:
        return (char) r3;
    L5:
        if (this.f86683c == false) goto L8;
        this.f86683c = false;
        goto L11
    L8:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f86683c;
    }
}
