package org.junit.internal.runners.rules;

import org.junit.runners.model.FrameworkMember;

/* JADX INFO: loaded from: classes7.dex */
class ValidationError extends Exception {
    private static final long serialVersionUID = 3176511008672645574L;

    public ValidationError(FrameworkMember r3, Class r4, String r5) {
        super(String.format("The @%s '%s' %s", new Object[]{r4.getSimpleName(), r3.c(), r5}));
    }
}
