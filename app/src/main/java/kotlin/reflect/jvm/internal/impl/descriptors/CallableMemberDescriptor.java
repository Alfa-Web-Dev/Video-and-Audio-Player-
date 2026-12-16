package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public interface CallableMemberDescriptor extends CallableDescriptor, MemberDescriptor {

    public static final enum Kind extends Enum<Kind> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kind f87344a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Kind f87345b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Kind f87346c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Kind f87347d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Kind[] f87348e = null;

        static {
            Kind r3 = new Kind("DECLARATION", 0);
            f87344a = r3;
            Kind r4 = new Kind("FAKE_OVERRIDE", 1);
            f87345b = r4;
            Kind r5 = new Kind("DELEGATION", 2);
            f87346c = r5;
            Kind r6 = new Kind("SYNTHESIZED", 3);
            f87347d = r6;
            f87348e = new Kind[]{r3, r4, r5, r6};
        }

        private Kind(String r3, int r4) {
            super(r3, r4);
        }

        public static Kind valueOf(String r3) {
            return (Kind) Enum.valueOf(Kind.class, r3);
        }

        public static Kind[] values() {
            return (Kind[]) f87348e.clone();
        }

        public boolean d() {
            if (this == f87345b) goto L6;
            return true;
        L6:
            return false;
        }
    }

    void O(Collection r3);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    CallableMemberDescriptor a();

    CallableMemberDescriptor b0(DeclarationDescriptor r3, Modality r4, DescriptorVisibility r5, Kind r6, boolean r7);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    Collection e();

    Kind getKind();
}
