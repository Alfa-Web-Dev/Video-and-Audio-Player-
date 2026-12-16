package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004:\u0001\u0012BC\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Lkotlin/sequences/FlatteningSequence;", "T", "R", ExifInterface.LONGITUDE_EAST, "Lkotlin/sequences/Sequence;", "sequence", "Lkotlin/Function1;", "transformer", "", "iterator", "<init>", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "()Ljava/util/Iterator;", "a", "Lkotlin/sequences/Sequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "c", "State", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FlatteningSequence<T, R, E> implements Sequence<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Sequence f90680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f90681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f90682c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/sequences/FlatteningSequence$State;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class State {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f90683a = null;

        static {
            f90683a = new State();
        }

        private State() {
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.FlatteningSequence$iterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\u0004R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"kotlin/sequences/FlatteningSequence$iterator$1", "", "", "c", "()Z", "next", "()Ljava/lang/Object;", "hasNext", "a", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getItemIterator", "setItemIterator", "(Ljava/util/Iterator;)V", "itemIterator", "", "I", "getState", "()I", "setState", "(I)V", "state", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<E>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f90684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f90685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f90686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FlatteningSequence f90687d;

        AnonymousClass1(FlatteningSequence r3) {
            this.f90687d = r3;
            this.f90684a = FlatteningSequence.d(r3).iterator();
        }

        private final boolean c() {
            Iterator r3 = this.f90685b;
            if (r3 == null) goto L9;
            if (r3.hasNext() == false) goto L9;
            this.f90686c = 1;
            return true;
        L9:
            if (this.f90684a.hasNext() == false) goto L14;
            Object r4 = this.f90684a.next();
            Iterator r5 = (Iterator) FlatteningSequence.c(this.f90687d).invoke(FlatteningSequence.e(this.f90687d).invoke(r4));
            if (r5.hasNext() == false) goto L9;
            this.f90685b = r5;
            this.f90686c = 1;
            return true;
        L14:
            this.f90686c = 2;
            this.f90685b = null;
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int r3 = this.f90686c;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 2) goto L10;
            return false;
        L10:
            return c();
        }

        @Override // java.util.Iterator
        public Object next() {
            int r3 = this.f90686c;
            if (r3 == 2) goto L13;
            if (r3 == 0) goto L6;
        L10:
            this.f90686c = 0;
            Iterator r4 = this.f90685b;
            Intrinsics.e(r4);
            return r4.next();
        L6:
            if (c() == true) goto L10;
            throw new NoSuchElementException();
        L13:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public FlatteningSequence(Sequence r3, Function1 r4, Function1 r5) {
        Intrinsics.h(r3, "sequence");
        Intrinsics.h(r4, "transformer");
        Intrinsics.h(r5, "iterator");
        this.f90680a = r3;
        this.f90681b = r4;
        this.f90682c = r5;
    }

    public static final /* synthetic */ Function1 c(FlatteningSequence r3) {
        return r3.f90682c;
    }

    public static final /* synthetic */ Sequence d(FlatteningSequence r3) {
        return r3.f90680a;
    }

    public static final /* synthetic */ Function1 e(FlatteningSequence r3) {
        return r3.f90681b;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new AnonymousClass1(this);
    }
}
