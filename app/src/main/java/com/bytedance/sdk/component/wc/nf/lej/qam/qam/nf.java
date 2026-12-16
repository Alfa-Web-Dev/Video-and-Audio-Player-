package com.bytedance.sdk.component.wc.nf.lej.qam.qam;

import com.bytedance.sdk.component.utils.nih;
import com.bytedance.sdk.component.wc.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements lej {
    private qam nf;
    private int qam;

    public nf(File r3, long r4) {
        int r5 = (int) r4;
        this.qam = r5;
        this.nf = qam.qam(r5, r3);
    }

    public boolean lej(String r7) {
        boolean r3 = false;
        InputStream r8 = this.nf.qam(r7);     // Catch: Throwable -> L8
        if (r8 == null) goto L6;
        r3 = true;
    L6:
        nih.qam(r8);
        return r3;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8quRGpSsiVRMN5hQKrC1rtJZA=", "WOEjgQK1Z9Q=", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);     // Catch: Throwable -> L13
        th.getMessage();     // Catch: Throwable -> L13
        nih.qam(null);
        return false;
    L13:
        th = move-exception;
        nih.qam(null);
        throw th;
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* synthetic */ boolean nf(String r3) {
        return lej(r3);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* synthetic */ byte[] qam(String r3) {
        return nf2(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: nf, reason: avoid collision after fix types in other method */
    public byte[] nf2(String r9) {
        qam r3 = this.nf;
        if (r3 != null) goto L38;
    L37:
        return null;
    L38:
        if (r9 == null) goto L37;
        InputStream r10 = r3.qam(r9);     // Catch: Throwable -> L28 IOException -> L30
        if (r10 != null) goto L43;
        ByteArrayOutputStream r4 = null;
    L23:
        if (r4 == null) goto L27;
        byte[] r5 = r4.toByteArray();     // Catch: Throwable -> L14 IOException -> L16
        nih.qam(r10);
        nih.qam(r4);
        return r5;
    L16:
        e = e;
        r10 = r10;
    L32:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8quRGpSsiVRMN5hQKrC1rtJZA=", "XOs5", 103);     // Catch: Throwable -> L14
    L27:
        nih.qam(r10);
        nih.qam(r4);
        return null;
    L43:
        r4 = new ByteArrayOutputStream();     // Catch: Throwable -> L18 IOException -> L20
    L39:
        byte[] r6 = new byte[1024];     // Catch: Throwable -> L14 IOException -> L16
    L11:
        int r7 = r10.read(r6);     // Catch: Throwable -> L14 IOException -> L16
        if (r7 == (-1)) goto L23;
        r4.write(r6, 0, r7);     // Catch: Throwable -> L14 IOException -> L16
    L20:
        e = e;
        r4 = null;
        r10 = r10;
    L18:
        th = move-exception;
        th = th;
        ?? r8 = 0;
        ?? r11 = r10;
    L35:
        nih.qam(r11);
        nih.qam(r8);
        throw th;
    L30:
        e = e;
        r10 = null;
        r4 = null;
    L28:
        th = move-exception;
        r8 = 0;
        th = th;
        r11 = 0;
    L14:
        th = th;
        r8 = r3;
        r11 = r9;
        goto L35
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean qam(String r3, byte[] r4) {
        return qam2(r3, r4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.wc.lej
    public InputStream qam(String r3) {
        qam r4 = this.nf;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.qam(r3);
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public boolean qam2(String r3, byte[] r4) {
        qam r5 = this.nf;
        if (r5 == null) goto L9;
        if (r4 == null) goto L11;
        if (r3 != null) goto L8;
        return false;
    L8:
        return r5.qam(r3, r4);
    L11:
        return false;
    L9:
        return false;
    }
}
