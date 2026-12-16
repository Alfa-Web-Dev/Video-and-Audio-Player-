package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0007\u0018\u0000 R*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001UB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00028\u0000¢\u0006\u0004\b&\u0010$J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00028\u0000¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00072\u0006\u0010'\u001a\u00028\u0000¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00028\u0000¢\u0006\u0004\b+\u0010$J\u000f\u0010,\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b,\u0010$J\r\u0010-\u001a\u00028\u0000¢\u0006\u0004\b-\u0010$J\u000f\u0010.\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b.\u0010$J\u0017\u0010/\u001a\u00020 2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b/\u00100J\u001f\u0010/\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b/\u00101J\u001d\u00102\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b2\u00103J%\u00102\u001a\u00020 2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b2\u00104J\u0018\u00105\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b5\u00106J \u00107\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010'\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\u00020 2\u0006\u0010'\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b9\u00100J\u0017\u0010:\u001a\u00020\u00052\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00052\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020 2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u00100J\u0017\u0010>\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u00106J\u001d\u0010?\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b?\u00103J\u001d\u0010@\u001a\u00020 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b@\u00103J\u000f\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010\u0004J)\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00010C\"\u0004\b\u0001\u0010B2\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0CH\u0016¢\u0006\u0004\bE\u0010HJ\u001f\u0010I\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0014¢\u0006\u0004\bI\u0010\u001aR\u0016\u0010L\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR$\u0010T\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bQ\u0010K\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lkotlin/collections/ArrayDeque;", ExifInterface.LONGITUDE_EAST, "Lkotlin/collections/AbstractMutableList;", "<init>", "()V", "", "minCapacity", "", CampaignEx.JSON_KEY_AD_K, "(I)V", "newCapacity", CmcdData.STREAMING_FORMAT_HLS, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "v", "(I)I", CmcdData.STREAMING_FORMAT_SS, "p", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "internalIndex", "", "elements", "g", "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "z", "(II)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "internalFromIndex", "internalToIndex", "u", "w", "", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "o", "last", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "x", "removeLast", "y", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "f", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "a", "I", "head", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/Object;", "elementData", "value", "c", "d", "()I", "size", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f86208d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object[] f86209e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f86211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f86212c;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lkotlin/collections/ArrayDeque$Companion;", "", "<init>", "()V", "emptyElementData", "", "[Ljava/lang/Object;", "defaultMinCapacity", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86208d = new Companion(null);
        f86209e = new Object[0];
    }

    public ArrayDeque() {
        this.f86211b = f86209e;
    }

    private final void A(int r5, int r6) {
        int r3 = v(this.f86210a + r6);
        int r7 = v(this.f86210a + r5);
        int r4 = size();
    L3:
        r4 = r4 - r6;
        if (r4 <= 0) goto L6;
        Object[] r8 = this.f86211b;
        r6 = Math.min(r4, Math.min(r8.length - r3, r8.length - r7));
        Object[] r9 = this.f86211b;
        int r10 = r3 + r6;
        ArraysKt___ArraysJvmKt.n(r9, r9, r7, r3, r10);
        r3 = v(r10);
        r7 = v(r7 + r6);
        goto L3
    }

    private final void g(int r5, Collection r6) {
        Iterator<E> r3 = r6.iterator();
        int r4 = this.f86211b.length;
    L3:
        if (r5 >= r4) goto L7;
        if (r3.hasNext() == false) goto L7;
        this.f86211b[r5] = r3.next();
        r5 = r5 + 1;
    L7:
        int r7 = this.f86210a;
        int r8 = 0;
    L8:
        if (r8 >= r7) goto L12;
        if (r3.hasNext() == false) goto L12;
        this.f86211b[r8] = r3.next();
        r8 = r8 + 1;
    L12:
        this.f86212c = size() + r6.size();
    }

    private final void h(int r5) {
        Object[] r6 = new Object[r5];
        Object[] r3 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r3, r6, 0, this.f86210a, r3.length);
        Object[] r4 = this.f86211b;
        int r7 = r4.length;
        int r8 = this.f86210a;
        ArraysKt___ArraysJvmKt.n(r4, r6, r7 - r8, 0, r8);
        this.f86210a = 0;
        this.f86211b = r6;
    }

    private final int i(int r3) {
        if (r3 != 0) goto L6;
        return ArraysKt___ArraysKt.k0(this.f86211b);
    L6:
        return r3 - 1;
    }

    private final void k(int r3) {
        if (r3 < 0) goto L13;
        Object[] r4 = this.f86211b;
        if (r3 > r4.length) goto L7;
        return;
    L7:
        if (r4 != f86209e) goto L10;
        this.f86211b = new Object[RangesKt.e(r3, 10)];
        return;
    L10:
        h(AbstractList.f86191a.e(r4.length, r3));
        return;
    L13:
        throw new IllegalStateException("Deque is too big.");
    }

    private final int p(int r3) {
        if (r3 != ArraysKt___ArraysKt.k0(this.f86211b)) goto L7;
        return 0;
    L7:
        return r3 + 1;
    }

    private final int s(int r3) {
        if (r3 < 0) goto L4;
        return r3;
    L4:
        return r3 + this.f86211b.length;
    }

    private final void u(int r4, int r5) {
        if (r4 >= r5) goto L6;
        ArraysKt___ArraysJvmKt.x(this.f86211b, null, r4, r5);
        return;
    L6:
        Object[] r3 = this.f86211b;
        ArraysKt___ArraysJvmKt.x(r3, null, r4, r3.length);
        ArraysKt___ArraysJvmKt.x(this.f86211b, null, 0, r5);
    }

    private final int v(int r3) {
        Object[] r4 = this.f86211b;
        if (r3 >= r4.length) goto L5;
        return r3;
    L5:
        return r3 - r4.length;
    }

    private final void w() {
        ((java.util.AbstractList) this).modCount++;
    }

    private final void z(int r7, int r8) {
        int r3 = v(this.f86210a + (r7 - 1));
        int r9 = v(this.f86210a + (r8 - 1));
    L3:
        if (r7 <= 0) goto L5;
        int r4 = r3 + 1;
        int r5 = Math.min(r7, Math.min(r4, r9 + 1));
        Object[] r6 = this.f86211b;
        int r10 = r9 - r5;
        int r11 = r3 - r5;
        ArraysKt___ArraysJvmKt.n(r6, r6, r10 + 1, r11 + 1, r4);
        r3 = s(r11);
        r9 = s(r10);
        r7 = r7 - r5;
        goto L3
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r3) {
        addLast(r3);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        if (r3.isEmpty() == false) goto L6;
        return false;
    L6:
        w();
        k(size() + r3.size());
        g(v(this.f86210a + size()), r3);
        return true;
    }

    public final void addFirst(Object r3) {
        w();
        k(size() + 1);
        int r4 = i(this.f86210a);
        this.f86210a = r4;
        this.f86211b[r4] = r3;
        this.f86212c = size() + 1;
    }

    public final void addLast(Object r4) {
        w();
        k(size() + 1);
        this.f86211b[v(this.f86210a + size())] = r4;
        this.f86212c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (isEmpty() == true) goto L5;
        w();
        int r3 = v(this.f86210a + size());
        u(this.f86210a, r3);
    L5:
        this.f86210a = 0;
        this.f86212c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // kotlin.collections.AbstractMutableList
    public int d() {
        return this.f86212c;
    }

    @Override // kotlin.collections.AbstractMutableList
    public Object f(int r9) {
        AbstractList.f86191a.b(r9, size());
        if (r9 == CollectionsKt__CollectionsKt.p(this)) goto L5;
        if (r9 == 0) goto L8;
        w();
        int r3 = v(this.f86210a + r9);
        Object r4 = this.f86211b[r3];
        if (r9 >= (size() >> 1)) goto L16;
        int r10 = this.f86210a;
        if (r3 < r10) goto L14;
        Object[] r5 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r5, r5, r10 + 1, r10, r3);
    L15:
        Object[] r11 = this.f86211b;
        int r6 = this.f86210a;
        r11[r6] = null;
        this.f86210a = p(r6);
    L21:
        this.f86212c = size() - 1;
        return r4;
    L14:
        Object[] r12 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r12, r12, 1, 0, r3);
        Object[] r13 = this.f86211b;
        r13[0] = r13[r13.length - 1];
        int r7 = this.f86210a;
        ArraysKt___ArraysJvmKt.n(r13, r13, r7 + 1, r7, r13.length - 1);
        goto L15
    L16:
        int r14 = v(this.f86210a + CollectionsKt__CollectionsKt.p(this));
        if (r3 > r14) goto L19;
        Object[] r8 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r8, r8, r3, r3 + 1, r14 + 1);
    L20:
        this.f86211b[r14] = null;
        goto L21
    L19:
        Object[] r15 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r15, r15, r3, r3 + 1, r15.length);
        Object[] r16 = this.f86211b;
        r16[r16.length - 1] = r16[0];
        ArraysKt___ArraysJvmKt.n(r16, r16, 0, 1, r14 + 1);
        goto L20
    L8:
        return removeFirst();
    L5:
        return removeLast();
    }

    public final Object first() {
        if (isEmpty() == true) goto L7;
        return this.f86211b[this.f86210a];
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int r3) {
        AbstractList.f86191a.b(r3, size());
        return this.f86211b[v(this.f86210a + r3)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        int r3 = v(this.f86210a + size());
        int r4 = this.f86210a;
        if (r4 >= r3) goto L11;
    L4:
        if (r4 >= r3) goto L32;
        if (Intrinsics.c(r5, this.f86211b[r4]) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        int r6 = this.f86210a;
    L9:
        return r4 - r6;
    L32:
        return -1;
    L11:
        if (r4 < r3) goto L24;
        int r7 = this.f86211b.length;
    L13:
        if (r4 >= r7) goto L18;
        if (Intrinsics.c(r5, this.f86211b[r4]) == true) goto L16;
        r4 = r4 + 1;
        goto L13
    L16:
        r6 = this.f86210a;
        goto L9
    L18:
        int r8 = 0;
    L19:
        if (r8 >= r3) goto L33;
        if (Intrinsics.c(r5, this.f86211b[r8]) == true) goto L22;
        r8 = r8 + 1;
        goto L19
    L22:
        r4 = r8 + this.f86211b.length;
        r6 = this.f86210a;
        goto L9
    L33:
        return -1;
    L24:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final Object last() {
        if (isEmpty() == true) goto L7;
        return this.f86211b[v(this.f86210a + CollectionsKt__CollectionsKt.p(this))];
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object r5) {
        int r3 = v(this.f86210a + size());
        int r4 = this.f86210a;
        if (r4 >= r3) goto L13;
        int r6 = r3 - 1;
        if (r4 <= r6) goto L7;
    L27:
        return -1;
    L7:
        if (Intrinsics.c(r5, this.f86211b[r6]) == true) goto L8;
        if (r6 == r4) goto L27;
        r6 = r6 - 1;
        goto L7
    L8:
        int r7 = this.f86210a;
    L10:
        return r6 - r7;
    L13:
        if (r4 <= r3) goto L27;
        int r8 = r3 - 1;
    L15:
        if ((-1) >= r8) goto L20;
        if (Intrinsics.c(r5, this.f86211b[r8]) == true) goto L18;
        r8 = r8 - 1;
        goto L15
    L18:
        r6 = r8 + this.f86211b.length;
        r7 = this.f86210a;
        goto L10
    L20:
        r6 = ArraysKt___ArraysKt.k0(this.f86211b);
        int r9 = this.f86210a;
        if (r9 > r6) goto L27;
    L23:
        if (Intrinsics.c(r5, this.f86211b[r6]) == true) goto L24;
        if (r6 == r9) goto L27;
        r6 = r6 - 1;
        goto L23
    L24:
        r7 = this.f86210a;
        goto L10
    }

    public final Object o() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return this.f86211b[this.f86210a];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        int r4 = indexOf(r3);
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        f(r4);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection r12) {
        Intrinsics.h(r12, "elements");
        boolean r3 = false;
        r3 = false;
        int r4 = 0;
        r3 = false;
        if (isEmpty() == false) goto L5;
    L34:
        return r3;
    L5:
        if (this.f86211b.length == 0) goto L34;
        int r5 = v(this.f86210a + size());
        int r6 = this.f86210a;
        if (r6 >= r5) goto L17;
        int r7 = r6;
    L10:
        if (r6 >= r5) goto L16;
        Object r8 = this.f86211b[r6];
        if (r12.contains(r8) == true) goto L14;
        this.f86211b[r7] = r8;
        r7 = r7 + 1;
    L15:
        r6 = r6 + 1;
        goto L10
    L14:
        r3 = true;
        goto L15
    L16:
        ArraysKt___ArraysJvmKt.x(this.f86211b, null, r7, r5);
    L32:
        if (r3 == false) goto L34;
        w();
        this.f86212c = s(r7 - this.f86210a);
        goto L34
    L17:
        int r9 = this.f86211b.length;
        boolean r10 = false;
        int r11 = r6;
    L18:
        if (r6 >= r9) goto L24;
        Object[] r13 = this.f86211b;
        Object r14 = r13[r6];
        r13[r6] = null;
        if (r12.contains(r14) == true) goto L22;
        this.f86211b[r11] = r14;
        r11 = r11 + 1;
    L23:
        r6 = r6 + 1;
        goto L18
    L22:
        r10 = true;
        goto L23
    L24:
        r7 = v(r11);
    L25:
        if (r4 >= r5) goto L31;
        Object[] r15 = this.f86211b;
        Object r16 = r15[r4];
        r15[r4] = null;
        if (r12.contains(r16) == true) goto L29;
        this.f86211b[r7] = r16;
        r7 = p(r7);
    L30:
        r4 = r4 + 1;
        goto L25
    L29:
        r10 = true;
        goto L30
    L31:
        r3 = r10;
        goto L32
    }

    public final Object removeFirst() {
        if (isEmpty() == true) goto L7;
        w();
        Object[] r3 = this.f86211b;
        int r4 = this.f86210a;
        Object r5 = r3[r4];
        r3[r4] = null;
        this.f86210a = p(r4);
        this.f86212c = size() - 1;
        return r5;
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (isEmpty() == true) goto L7;
        w();
        int r3 = v(this.f86210a + CollectionsKt__CollectionsKt.p(this));
        Object[] r4 = this.f86211b;
        Object r5 = r4[r3];
        r4[r3] = null;
        this.f86212c = size() - 1;
        return r5;
    L7:
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        AbstractList.f86191a.d(r3, r4, size());
        int r5 = r4 - r3;
        if (r5 != 0) goto L6;
        return;
    L6:
        if (r5 != size()) goto L10;
        clear();
        return;
    L10:
        if (r5 != 1) goto L13;
        f(r3);
        return;
    L13:
        w();
        if (r3 >= (size() - r4)) goto L16;
        z(r3, r4);
        int r6 = v(this.f86210a + r5);
        u(this.f86210a, r6);
        this.f86210a = r6;
    L17:
        this.f86212c = size() - r5;
        return;
    L16:
        A(r3, r4);
        int r7 = v(this.f86210a + size());
        u(s(r7 - r5), r7);
        goto L17
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection r12) {
        Intrinsics.h(r12, "elements");
        boolean r3 = false;
        r3 = false;
        int r4 = 0;
        r3 = false;
        if (isEmpty() == false) goto L5;
    L34:
        return r3;
    L5:
        if (this.f86211b.length == 0) goto L34;
        int r5 = v(this.f86210a + size());
        int r6 = this.f86210a;
        if (r6 >= r5) goto L17;
        int r7 = r6;
    L10:
        if (r6 >= r5) goto L16;
        Object r8 = this.f86211b[r6];
        if (r12.contains(r8) == false) goto L14;
        this.f86211b[r7] = r8;
        r7 = r7 + 1;
    L15:
        r6 = r6 + 1;
        goto L10
    L14:
        r3 = true;
        goto L15
    L16:
        ArraysKt___ArraysJvmKt.x(this.f86211b, null, r7, r5);
    L32:
        if (r3 == false) goto L34;
        w();
        this.f86212c = s(r7 - this.f86210a);
        goto L34
    L17:
        int r9 = this.f86211b.length;
        boolean r10 = false;
        int r11 = r6;
    L18:
        if (r6 >= r9) goto L24;
        Object[] r13 = this.f86211b;
        Object r14 = r13[r6];
        r13[r6] = null;
        if (r12.contains(r14) == false) goto L22;
        this.f86211b[r11] = r14;
        r11 = r11 + 1;
    L23:
        r6 = r6 + 1;
        goto L18
    L22:
        r10 = true;
        goto L23
    L24:
        r7 = v(r11);
    L25:
        if (r4 >= r5) goto L31;
        Object[] r15 = this.f86211b;
        Object r16 = r15[r4];
        r15[r4] = null;
        if (r12.contains(r16) == false) goto L29;
        this.f86211b[r7] = r16;
        r7 = p(r7);
    L30:
        r4 = r4 + 1;
        goto L25
    L29:
        r10 = true;
        goto L30
    L31:
        r3 = r10;
        goto L32
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        AbstractList.f86191a.b(r3, size());
        int r5 = v(this.f86210a + r3);
        Object[] r6 = this.f86211b;
        Object r7 = r6[r5];
        r6[r5] = r4;
        return r7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] r8) {
        Intrinsics.h(r8, "array");
        if (r8.length < size()) goto L5;
    L4:
        Object[] r3 = r8;
        int r4 = v(this.f86210a + size());
        int r5 = this.f86210a;
        if (r5 >= r4) goto L10;
        ArraysKt___ArraysJvmKt.s(this.f86211b, r3, 0, r5, r4, 2, null);
    L13:
        return CollectionsKt__CollectionsJVMKt.h(size(), r3);
    L10:
        if (isEmpty() == true) goto L13;
        Object[] r9 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r9, r3, 0, this.f86210a, r9.length);
        Object[] r10 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r10, r3, r10.length - this.f86210a, 0, r4);
        goto L13
    L5:
        r8 = ArraysKt__ArraysJVMKt.a(r8, size());
        goto L4
    }

    public final Object x() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return removeFirst();
    }

    public final Object y() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r8, Object r9) {
        AbstractList.f86191a.c(r8, size());
        if (r8 != size()) goto L6;
        addLast(r9);
        return;
    L6:
        if (r8 != 0) goto L9;
        addFirst(r9);
        return;
    L9:
        w();
        k(size() + 1);
        int r3 = v(this.f86210a + r8);
        if (r8 >= ((size() + 1) >> 1)) goto L16;
        int r10 = i(r3);
        int r4 = i(this.f86210a);
        int r5 = this.f86210a;
        if (r10 < r5) goto L14;
        Object[] r6 = this.f86211b;
        r6[r4] = r6[r5];
        ArraysKt___ArraysJvmKt.n(r6, r6, r5, r5 + 1, r10 + 1);
    L15:
        this.f86211b[r10] = r9;
        this.f86210a = r4;
    L21:
        this.f86212c = size() + 1;
        return;
    L14:
        Object[] r7 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r7, r7, r5 - 1, r5, r7.length);
        Object[] r11 = this.f86211b;
        r11[r11.length - 1] = r11[0];
        ArraysKt___ArraysJvmKt.n(r11, r11, 0, 1, r10 + 1);
        goto L15
    L16:
        int r12 = v(this.f86210a + size());
        if (r3 >= r12) goto L19;
        Object[] r13 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r13, r13, r3 + 1, r3, r12);
    L20:
        this.f86211b[r3] = r9;
        goto L21
    L19:
        Object[] r14 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r14, r14, 1, 0, r12);
        Object[] r15 = this.f86211b;
        r15[0] = r15[r15.length - 1];
        ArraysKt___ArraysJvmKt.n(r15, r15, r3 + 1, r3, r15.length - 1);
        goto L20
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r9, Collection r10) {
        Intrinsics.h(r10, "elements");
        AbstractList.f86191a.c(r9, size());
        if (r10.isEmpty() == false) goto L6;
        return false;
    L6:
        if (r9 == size()) goto L8;
        w();
        k(size() + r10.size());
        int r3 = v(this.f86210a + size());
        int r4 = v(this.f86210a + r9);
        int r5 = r10.size();
        if (r9 >= ((size() + 1) >> 1)) goto L24;
        int r11 = this.f86210a;
        int r6 = r11 - r5;
        if (r4 < r11) goto L19;
        if (r6 < 0) goto L15;
        Object[] r7 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r7, r7, r6, r11, r4);
    L23:
        this.f86210a = r6;
        g(s(r4 - r5), r10);
    L38:
        return true;
    L15:
        Object[] r8 = this.f86211b;
        r6 = r6 + r8.length;
        int r12 = r4 - r11;
        int r13 = r8.length - r6;
        if (r13 < r12) goto L18;
        ArraysKt___ArraysJvmKt.n(r8, r8, r6, r11, r4);
        goto L23
    L18:
        ArraysKt___ArraysJvmKt.n(r8, r8, r6, r11, r11 + r13);
        Object[] r14 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r14, r14, 0, this.f86210a + r13, r4);
        goto L23
    L19:
        Object[] r15 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r15, r15, r6, r11, r15.length);
        if (r5 < r4) goto L22;
        Object[] r16 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r16, r16, r16.length - r5, 0, r4);
        goto L23
    L22:
        Object[] r17 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r17, r17, r17.length - r5, 0, r5);
        Object[] r18 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r18, r18, 0, r5, r4);
        goto L23
    L24:
        int r19 = r4 + r5;
        if (r4 >= r3) goto L33;
        int r20 = r5 + r3;
        Object[] r21 = this.f86211b;
        if (r20 > r21.length) goto L30;
        ArraysKt___ArraysJvmKt.n(r21, r21, r19, r4, r3);
    L37:
        g(r4, r10);
        goto L38
    L30:
        if (r19 < r21.length) goto L32;
        ArraysKt___ArraysJvmKt.n(r21, r21, r19 - r21.length, r4, r3);
        goto L37
    L32:
        int r22 = r3 - (r20 - r21.length);
        ArraysKt___ArraysJvmKt.n(r21, r21, 0, r22, r3);
        Object[] r23 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r23, r23, r19, r4, r22);
        goto L37
    L33:
        Object[] r24 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r24, r24, r5, 0, r3);
        Object[] r25 = this.f86211b;
        if (r19 < r25.length) goto L36;
        ArraysKt___ArraysJvmKt.n(r25, r25, r19 - r25.length, r4, r25.length);
        goto L37
    L36:
        ArraysKt___ArraysJvmKt.n(r25, r25, 0, r25.length - r5, r25.length);
        Object[] r26 = this.f86211b;
        ArraysKt___ArraysJvmKt.n(r26, r26, r19, r4, r26.length - r5);
        goto L37
    L8:
        return addAll(r10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
