package kotlin.text;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010¨\u0006\u0019"}, d2 = {"Lkotlin/text/LinesIterator;", "", "", "", TypedValues.Custom.S_STRING, "<init>", "(Ljava/lang/CharSequence;)V", "", "hasNext", "()Z", "c", "()Ljava/lang/String;", "a", "Ljava/lang/CharSequence;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "state", "tokenStartIndex", "d", "delimiterStartIndex", "e", "delimiterLength", "f", "State", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class LinesIterator implements Iterator<String>, KMappedMarker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final State f90920f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f90921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f90922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f90925e;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlin/text/LinesIterator$State;", "", "<init>", "()V", "UNKNOWN", "", "HAS_NEXT", "EXHAUSTED", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class State {
        public /* synthetic */ State(DefaultConstructorMarker r3) {
            this();
        }

        private State() {
        }
    }

    static {
        f90920f = new State(null);
    }

    public LinesIterator(CharSequence r3) {
        Intrinsics.h(r3, TypedValues.Custom.S_STRING);
        this.f90921a = r3;
    }

    public String c() {
        if (hasNext() == false) goto L7;
        this.f90922b = 0;
        int r3 = this.f90924d;
        int r4 = this.f90923c;
        this.f90923c = this.f90925e + r3;
        return this.f90921a.subSequence(r4, r3).toString();
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int r3 = this.f90922b;
        if (r3 == 0) goto L7;
        if (r3 != 1) goto L6;
        return true;
    L6:
        return false;
    L7:
        int r4 = 2;
        if (this.f90925e >= 0) goto L11;
        this.f90922b = 2;
        return false;
    L11:
        int r5 = this.f90921a.length();
        int r6 = this.f90923c;
        int r7 = this.f90921a.length();
    L12:
        if (r6 >= r7) goto L25;
        char r8 = this.f90921a.charAt(r6);
        if (r8 == '\n') goto L17;
        if (r8 == '\r') goto L17;
        r6 = r6 + 1;
    L17:
        if (r8 != '\r') goto L23;
        int r9 = r6 + 1;
        if (r9 >= this.f90921a.length()) goto L23;
        if (this.f90921a.charAt(r9) != '\n') goto L23;
    L24:
        r5 = r6;
    L26:
        this.f90922b = 1;
        this.f90925e = r4;
        this.f90924d = r5;
        return true;
    L23:
        r4 = 1;
        goto L24
    L25:
        r4 = -1;
        goto L26
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ String next() {
        return c();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
