package ads_mobile_sdk;

import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class lg extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mg f9388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMap f9389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mg f9391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9392e;

    public lg(mg r3, Continuation r4) {
        this.f9391d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f9390c = r3;
        this.f9392e |= Integer.MIN_VALUE;
        return this.f9391d.u(this);
    }
}
