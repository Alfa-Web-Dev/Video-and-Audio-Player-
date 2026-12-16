package androidx.collection;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0011\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0086\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0003J\u0006\u0010\u001a\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0003J\u0006\u0010\u001e\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/collection/CircularIntArray;", "", "minCapacity", "", "(I)V", "capacityBitmask", "elements", "", "first", "getFirst", "()I", "head", "last", "getLast", "tail", "addFirst", "", "element", "addLast", "clear", "doubleCapacity", "get", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "isEmpty", "", "popFirst", "popLast", "removeFromEnd", "count", "removeFromStart", "size", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class CircularIntArray {
    private int capacityBitmask;

    @NotNull
    private int[] elements;
    private int head;
    private int tail;

    @JvmOverloads
    public CircularIntArray() {
        int r3 = 0;
        this(r3, 1, null);
    }

    private final void doubleCapacity() {
        int[] r3 = this.elements;
        int r4 = r3.length;
        int r5 = this.head;
        int r6 = r4 - r5;
        int r7 = r4 << 1;
        if (r7 < 0) goto L7;
        int[] r8 = new int[r7];
        ArraysKt.l(r3, r8, 0, r5, r4);
        ArraysKt.l(this.elements, r8, r6, 0, this.head);
        this.elements = r8;
        this.head = 0;
        this.tail = r4;
        this.capacityBitmask = r7 - 1;
        return;
    L7:
        throw new RuntimeException("Max array capacity exceeded");
    }

    public final void addFirst(int r3) {
        int r4 = (this.head - 1) & this.capacityBitmask;
        this.head = r4;
        this.elements[r4] = r3;
        if (r4 != this.tail) goto L6;
        doubleCapacity();
        return;
    }

    public final void addLast(int r3) {
        int[] r4 = this.elements;
        int r5 = this.tail;
        r4[r5] = r3;
        int r6 = this.capacityBitmask;
        int r7 = r6 & (r5 + 1);
        this.tail = r7;
        if (r7 != this.head) goto L6;
        doubleCapacity();
        return;
    }

    public final void clear() {
        this.tail = this.head;
    }

    public final int get(int r3) {
        if (r3 >= 0) goto L4;
    L7:
        CollectionPlatformUtils r4 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    L4:
        if (r3 >= size()) goto L7;
        int[] r5 = this.elements;
        int r6 = this.head + r3;
        return r5[this.capacityBitmask & r6];
    }

    public final int getFirst() {
        int r3 = this.head;
        if (r3 != this.tail) goto L5;
        CollectionPlatformUtils r4 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    L5:
        return this.elements[r3];
    }

    public final int getLast() {
        int r3 = this.head;
        int r4 = this.tail;
        if (r3 != r4) goto L5;
        CollectionPlatformUtils r5 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    L5:
        return this.elements[(r4 - 1) & this.capacityBitmask];
    }

    public final boolean isEmpty() {
        if (this.head != this.tail) goto L6;
        return true;
    L6:
        return false;
    }

    public final int popFirst() {
        int r3 = this.head;
        if (r3 == this.tail) goto L6;
        int r4 = this.elements[r3];
        this.head = (r3 + 1) & this.capacityBitmask;
        return r4;
    L6:
        CollectionPlatformUtils r5 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int popLast() {
        int r3 = this.head;
        int r4 = this.tail;
        if (r3 == r4) goto L6;
        int r5 = this.capacityBitmask & (r4 - 1);
        int r6 = this.elements[r5];
        this.tail = r5;
        return r6;
    L6:
        CollectionPlatformUtils r7 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void removeFromEnd(int r3) {
        if (r3 > 0) goto L5;
        return;
    L5:
        if (r3 > size()) goto L8;
        int r4 = this.tail - r3;
        this.tail = this.capacityBitmask & r4;
        return;
    L8:
        CollectionPlatformUtils r5 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void removeFromStart(int r3) {
        if (r3 > 0) goto L5;
        return;
    L5:
        if (r3 > size()) goto L8;
        int r4 = this.head + r3;
        this.head = this.capacityBitmask & r4;
        return;
    L8:
        CollectionPlatformUtils r5 = CollectionPlatformUtils.INSTANCE;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int size() {
        return (this.tail - this.head) & this.capacityBitmask;
    }

    @JvmOverloads
    public CircularIntArray(int r3) {
        if (r3 < 1) goto L14;
        if (r3 > 1073741824) goto L12;
        if (Integer.bitCount(r3) == 1) goto L9;
        r3 = Integer.highestOneBit(r3 - 1) << 1;
    L9:
        this.capacityBitmask = r3 - 1;
        this.elements = new int[r3];
        return;
    L12:
        throw new IllegalArgumentException("capacity must be <= 2^30");
    L14:
        throw new IllegalArgumentException("capacity must be >= 1");
    }

    public /* synthetic */ CircularIntArray(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 8;
    L5:
        this(r3);
    }
}
