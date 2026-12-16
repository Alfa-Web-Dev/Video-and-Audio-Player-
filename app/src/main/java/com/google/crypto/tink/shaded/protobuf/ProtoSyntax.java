package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final enum ProtoSyntax extends java.lang.Enum<ProtoSyntax> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProtoSyntax f40618a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ProtoSyntax f40619b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ProtoSyntax f40620c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ProtoSyntax[] f40621d = null;

    static {
        f40618a = new ProtoSyntax("PROTO2", 0);
        f40619b = new ProtoSyntax("PROTO3", 1);
        f40620c = new ProtoSyntax("EDITIONS", 2);
        f40621d = d();
    }

    private ProtoSyntax(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ProtoSyntax[] d() {
        return new ProtoSyntax[]{f40618a, f40619b, f40620c};
    }

    public static ProtoSyntax valueOf(String r3) {
        return (ProtoSyntax) java.lang.Enum.valueOf(ProtoSyntax.class, r3);
    }

    public static ProtoSyntax[] values() {
        return (ProtoSyntax[]) f40621d.clone();
    }
}
