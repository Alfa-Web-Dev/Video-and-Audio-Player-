package org.junit.experimental.theories.internal;

import java.util.Arrays;
import java.util.List;
import org.junit.experimental.theories.ParameterSignature;
import org.junit.experimental.theories.ParameterSupplier;
import org.junit.experimental.theories.PotentialAssignment;

/* JADX INFO: loaded from: classes6.dex */
public class BooleanSupplier extends ParameterSupplier {
    public BooleanSupplier() {
    }

    @Override // org.junit.experimental.theories.ParameterSupplier
    public List a(ParameterSignature r3) {
        return Arrays.asList(new PotentialAssignment[]{PotentialAssignment.a("true", Boolean.TRUE), PotentialAssignment.a("false", Boolean.FALSE)});
    }
}
