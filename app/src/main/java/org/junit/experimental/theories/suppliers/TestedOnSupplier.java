package org.junit.experimental.theories.suppliers;

import java.util.ArrayList;
import java.util.List;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.experimental.theories.ParameterSupplier;
import org.junit.experimental.theories.PotentialAssignment;

/* JADX INFO: loaded from: classes6.dex */
public class TestedOnSupplier extends ParameterSupplier {
    @Override // org.junit.experimental.theories.ParameterSupplier
    public List a(ParameterSignature r6) {
        ArrayList r3 = new ArrayList();
        int[] r7 = ((TestedOn) r6.g(TestedOn.class)).ints();
        int r4 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3.add(PotentialAssignment.a("ints", Integer.valueOf(r7[r5])));
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }
}
