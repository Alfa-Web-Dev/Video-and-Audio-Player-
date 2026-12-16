package ads_mobile_sdk;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class cf3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cf3 f1969d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList f1971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImmutableList f1972c;

    static {
        ImmutableList.Builder r3 = ImmutableList.u();
        ImmutableList.Builder r4 = ImmutableList.u();
        Preconditions.A(true, "A SourcePolicy can only set internal() or external() once.");
        Boolean r5 = Boolean.FALSE;
        Preconditions.u(r5, "Must call internal() or external() when building a SourcePolicy.");
        f1969d = new cf3(false, r3.m(), r4.m());
        ImmutableList.Builder r6 = ImmutableList.u();
        ImmutableList.Builder r7 = ImmutableList.u();
        Preconditions.A(true, "A SourcePolicy can only set internal() or external() once.");
        bf3 r8 = new bf3();
        Preconditions.u(r5, "Must call internal() or external() before appending rules.");
        r6.i(r8);
        Preconditions.u(r5, "Must call internal() or external() when building a SourcePolicy.");
        r6.m();
        r7.m();
        ImmutableList.Builder r9 = ImmutableList.u();
        ImmutableList.Builder r10 = ImmutableList.u();
        Preconditions.A(true, "A SourcePolicy can only set internal() or external() once.");
        Preconditions.u(Boolean.TRUE, "Must call internal() or external() when building a SourcePolicy.");
        r9.m();
        r10.m();
    }

    public cf3(boolean r3, ImmutableList r4, ImmutableList r5) {
        this.f1970a = r3;
        this.f1971b = r4;
        this.f1972c = r5;
    }
}
