package org.objectweb.asm.tree.analysis;

import androidx.exifinterface.media.ExifInterface;
import org.objectweb.asm.Type;

/* JADX INFO: loaded from: classes4.dex */
public class BasicValue implements Value {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BasicValue f99641b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BasicValue f99642c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BasicValue f99643d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BasicValue f99644e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BasicValue f99645f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BasicValue f99646g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BasicValue f99647h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f99648a;

    static {
        f99641b = new BasicValue(null);
        f99642c = new BasicValue(Type.f99582j);
        f99643d = new BasicValue(Type.f99583k);
        f99644e = new BasicValue(Type.f99584l);
        f99645f = new BasicValue(Type.f99585m);
        f99646g = new BasicValue(Type.b("java/lang/Object"));
        f99647h = new BasicValue(Type.f99577e);
    }

    public BasicValue(Type r3) {
        this.f99648a = r3;
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof BasicValue) == false) goto L15;
        Type r3 = this.f99648a;
        if (r3 != null) goto L14;
        if (((BasicValue) r4).f99648a != null) goto L12;
        return true;
    L12:
        return false;
    L14:
        return r3.equals(((BasicValue) r4).f99648a);
    L15:
        return false;
    }

    public int hashCode() {
        Type r3 = this.f99648a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public String toString() {
        if (this != f99641b) goto L7;
        return ".";
    L7:
        if (this != f99647h) goto L11;
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
    L11:
        if (this != f99646g) goto L15;
        return "R";
    L15:
        return this.f99648a.a();
    }
}
