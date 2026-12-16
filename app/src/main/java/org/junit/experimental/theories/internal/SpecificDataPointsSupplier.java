package org.junit.experimental.theories.internal;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import org.junit.experimental.theories.DataPoint;
import org.junit.experimental.theories.DataPoints;
import org.junit.experimental.theories.FromDataPoints;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.runners.model.FrameworkMethod;

/* JADX INFO: loaded from: classes6.dex */
public class SpecificDataPointsSupplier extends AllMembersSupplier {
    @Override // org.junit.experimental.theories.internal.AllMembersSupplier
    protected Collection j(ParameterSignature r5) {
        Collection r3 = super.j(r5);
        String r6 = ((FromDataPoints) r5.g(FromDataPoints.class)).value();
        ArrayList r4 = new ArrayList();
        Iterator r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        Field r8 = (Field) r7.next();
        if (Arrays.asList(((DataPoints) r8.getAnnotation(DataPoints.class)).value()).contains(r6) == false) goto L4;
        r4.add(r8);
        goto L4
    L8:
        return r4;
    }

    @Override // org.junit.experimental.theories.internal.AllMembersSupplier
    protected Collection k(ParameterSignature r5) {
        Collection r3 = super.k(r5);
        String r6 = ((FromDataPoints) r5.g(FromDataPoints.class)).value();
        ArrayList r4 = new ArrayList();
        Iterator r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        FrameworkMethod r8 = (FrameworkMethod) r7.next();
        if (Arrays.asList(((DataPoints) r8.getAnnotation(DataPoints.class)).value()).contains(r6) == false) goto L4;
        r4.add(r8);
        goto L4
    L8:
        return r4;
    }

    @Override // org.junit.experimental.theories.internal.AllMembersSupplier
    protected Collection l(ParameterSignature r5) {
        Collection r3 = super.l(r5);
        String r6 = ((FromDataPoints) r5.g(FromDataPoints.class)).value();
        ArrayList r4 = new ArrayList();
        Iterator r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        Field r8 = (Field) r7.next();
        if (Arrays.asList(((DataPoint) r8.getAnnotation(DataPoint.class)).value()).contains(r6) == false) goto L4;
        r4.add(r8);
        goto L4
    L8:
        return r4;
    }

    @Override // org.junit.experimental.theories.internal.AllMembersSupplier
    protected Collection m(ParameterSignature r5) {
        Collection r3 = super.m(r5);
        String r6 = ((FromDataPoints) r5.g(FromDataPoints.class)).value();
        ArrayList r4 = new ArrayList();
        Iterator r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        FrameworkMethod r8 = (FrameworkMethod) r7.next();
        if (Arrays.asList(((DataPoint) r8.getAnnotation(DataPoint.class)).value()).contains(r6) == false) goto L4;
        r4.add(r8);
        goto L4
    L8:
        return r4;
    }
}
