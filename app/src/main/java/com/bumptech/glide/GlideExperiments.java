package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GlideExperiments {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24384a;

    static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f24385a;

        Builder() {
            this.f24385a = new HashMap();
        }

        static /* synthetic */ Map a(Builder r3) {
            return r3.f24385a;
        }

        GlideExperiments b() {
            return new GlideExperiments(this);
        }
    }

    interface Experiment {
    }

    GlideExperiments(Builder r3) {
        this.f24384a = Collections.unmodifiableMap(new HashMap(Builder.a(r3)));
    }

    public boolean a(Class r3) {
        return this.f24384a.containsKey(r3);
    }
}
