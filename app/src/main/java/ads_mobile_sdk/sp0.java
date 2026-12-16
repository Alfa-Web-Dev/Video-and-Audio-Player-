package ads_mobile_sdk;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class sp0 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f14675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f14676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f14677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final np0 f14678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pp0 f14679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f14680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f14681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f14682h;

    public sp0(Handler r3, Context r4, np0 r5, li2 r6) {
        super(r3);
        this.f14680f = new AtomicReference(Float.valueOf(-1.0f));
        this.f14681g = new AtomicBoolean(false);
        this.f14682h = Executors.newSingleThreadExecutor();
        this.f14675a = r3;
        this.f14676b = r4;
        this.f14677c = (AudioManager) r4.getSystemService("audio");
        this.f14678d = r5;
        this.f14679e = r6;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r3) {
        if (this.f14681g.getAndSet(true) == false) goto L5;
        return;
    L5:
        this.f14682h.submit(new rp0(this));
    }
}
