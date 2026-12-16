package org.jacoco.agent.rt.internal_8ff85ea.core.internal.flow;

import androidx.profileinstaller.ProfileVerifier;
import org.jacoco.agent.rt.internal_8ff85ea.asm.MethodVisitor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MethodProbesVisitor extends MethodVisitor {
    public MethodProbesVisitor() {
        this(null);
    }

    public MethodProbesVisitor(MethodVisitor r3) {
        super(ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED, r3);
    }
}
