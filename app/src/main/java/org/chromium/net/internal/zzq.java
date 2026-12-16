package org.chromium.net.internal;

import androidx.annotation.VisibleForTesting;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
final class zzq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f98636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f98637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Object f98638c;

    zzq(String r3, String r4, Object r5) {
        Objects.requireNonNull(r3, "sectionName cannot be null");
        this.f98636a = r3;
        Objects.requireNonNull(r4, "optionName cannot be null");
        this.f98637b = r4;
        Objects.requireNonNull(r5, "value cannot be null");
        this.f98638c = r5;
    }
}
