package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CompoundTrimPathContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22547a;

    public CompoundTrimPathContent() {
        this.f22547a = new ArrayList();
    }

    void a(TrimPathContent r3) {
        this.f22547a.add(r3);
    }

    public void b(Path r3) {
        int r4 = this.f22547a.size() - 1;
    L3:
        if (r4 < 0) goto L5;
        Utils.b(r3, (TrimPathContent) this.f22547a.get(r4));
        r4 = r4 - 1;
        goto L3
    }
}
