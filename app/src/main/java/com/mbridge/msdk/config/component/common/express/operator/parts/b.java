package com.mbridge.msdk.config.component.common.express.operator.parts;

import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.component.common.express.e;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f51909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f51910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.express.node.d f51911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a f51912d;

    public b(d r3, e r4, com.mbridge.msdk.config.component.common.express.node.d r5, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r6) {
        this.f51911c = r5;
        this.f51909a = r3;
        this.f51910b = r4;
        this.f51912d = r6;
    }

    public void a(Object r3) {
        this.f51912d.a("this", r3);
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Exception {
        return this.f51911c.a(this.f51909a, this.f51910b, this.f51912d);
    }
}
