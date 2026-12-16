package com.google.common.eventbus;

import androidx.core.app.NotificationCompat;
import com.google.common.base.MoreObjects;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public class DeadEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f37272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f37273b;

    public String toString() {
        return MoreObjects.c(this).d("source", this.f37272a).d(NotificationCompat.CATEGORY_EVENT, this.f37273b).toString();
    }
}
