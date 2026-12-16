package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class ArgumentList extends ArrayList<TypeArgumentMarker> implements TypeArgumentListMarker {
    public ArgumentList(int r3) {
        super(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof TypeArgumentMarker) == true) goto L7;
        return false;
    L7:
        return f((TypeArgumentMarker) r3);
    }

    public /* bridge */ boolean f(TypeArgumentMarker r3) {
        return super.contains(r3);
    }

    public /* bridge */ int g() {
        return super.size();
    }

    public /* bridge */ int h(TypeArgumentMarker r3) {
        return super.indexOf(r3);
    }

    public /* bridge */ int i(TypeArgumentMarker r3) {
        return super.lastIndexOf(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object r3) {
        if ((r3 instanceof TypeArgumentMarker) == true) goto L7;
        return -1;
    L7:
        return h((TypeArgumentMarker) r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object r3) {
        if ((r3 instanceof TypeArgumentMarker) == true) goto L7;
        return -1;
    L7:
        return i((TypeArgumentMarker) r3);
    }

    public /* bridge */ boolean o(TypeArgumentMarker r3) {
        return super.remove(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object r3) {
        if ((r3 instanceof TypeArgumentMarker) == true) goto L7;
        return false;
    L7:
        return o((TypeArgumentMarker) r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return g();
    }
}
