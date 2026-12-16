package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final enum ProtoSyntax extends java.lang.Enum<ProtoSyntax> {
    private static final /* synthetic */ ProtoSyntax[] $VALUES = null;
    public static final ProtoSyntax EDITIONS = null;
    public static final ProtoSyntax PROTO2 = null;
    public static final ProtoSyntax PROTO3 = null;

    static {
        ProtoSyntax r3 = new ProtoSyntax("PROTO2", 0);
        PROTO2 = r3;
        ProtoSyntax r4 = new ProtoSyntax("PROTO3", 1);
        PROTO3 = r4;
        ProtoSyntax r5 = new ProtoSyntax("EDITIONS", 2);
        EDITIONS = r5;
        $VALUES = new ProtoSyntax[]{r3, r4, r5};
    }

    private ProtoSyntax(String r3, int r4) {
        super(r3, r4);
    }

    public static ProtoSyntax valueOf(String r3) {
        return (ProtoSyntax) java.lang.Enum.valueOf(ProtoSyntax.class, r3);
    }

    public static ProtoSyntax[] values() {
        return (ProtoSyntax[]) $VALUES.clone();
    }
}
