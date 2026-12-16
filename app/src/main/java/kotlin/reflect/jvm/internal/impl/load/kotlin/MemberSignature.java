package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;

/* JADX INFO: loaded from: classes7.dex */
public final class MemberSignature {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f88497b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88498a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final MemberSignature a(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, CampaignEx.JSON_KEY_DESC);
            return new MemberSignature(r3 + '#' + r4, null);
        }

        public final MemberSignature b(JvmMemberSignature r3) {
            Intrinsics.h(r3, InAppPurchaseMetaData.KEY_SIGNATURE);
            if ((r3 instanceof JvmMemberSignature.Method) == false) goto L7;
            return d(r3.c(), r3.b());
        L7:
            if ((r3 instanceof JvmMemberSignature.Field) == false) goto L11;
            return a(r3.c(), r3.b());
        L11:
            throw new NoWhenBranchMatchedException();
        }

        public final MemberSignature c(NameResolver r3, JvmProtoBuf.JvmMethodSignature r4) {
            Intrinsics.h(r3, "nameResolver");
            Intrinsics.h(r4, InAppPurchaseMetaData.KEY_SIGNATURE);
            return d(r3.getString(r4.v()), r3.getString(r4.u()));
        }

        public final MemberSignature d(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, CampaignEx.JSON_KEY_DESC);
            return new MemberSignature(r3 + r4, null);
        }

        public final MemberSignature e(MemberSignature r3, int r4) {
            Intrinsics.h(r3, InAppPurchaseMetaData.KEY_SIGNATURE);
            return new MemberSignature(r3.a() + '@' + r4, null);
        }

        private Companion() {
        }
    }

    static {
        f88497b = new Companion(null);
    }

    public /* synthetic */ MemberSignature(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public final String a() {
        return this.f88498a;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof MemberSignature) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f88498a, ((MemberSignature) r4).f88498a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.f88498a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f88498a + ')';
    }

    private MemberSignature(String r3) {
        this.f88498a = r3;
    }
}
