package ads_mobile_sdk;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class cd {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f1907e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f1909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f1910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f1911d;

    static {
        Duration.Companion r3 = Duration.f90994b;
        f1907e = DurationKt.s(-1, DurationUnit.f91003d);
    }

    public cd() {
        this.f1908a = new Object();
        this.f1909b = new ConcurrentHashMap();
        this.f1910c = new ConcurrentHashMap();
        this.f1911d = new ConcurrentHashMap();
    }
}
