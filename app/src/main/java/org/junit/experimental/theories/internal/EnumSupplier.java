package org.junit.experimental.theories.internal;

import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.experimental.theories.ParameterSupplier;
import org.junit.experimental.theories.PotentialAssignment;

/* JADX INFO: loaded from: classes6.dex */
public class EnumSupplier extends ParameterSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f99305a;

    public EnumSupplier(Class r3) {
        this.f99305a = r3;
    }

    @Override // org.junit.experimental.theories.ParameterSupplier
    public List a(ParameterSignature r6) {
        Object[] r7 = this.f99305a.getEnumConstants();
        ArrayList r3 = new ArrayList();
        int r4 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        Object r8 = r7[r5];
        r3.add(PotentialAssignment.a(r8.toString(), r8));
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }
}
