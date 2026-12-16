package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/firebase/crashlytics/internal/CrashlyticsRemoteConfigListener;", "Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;", "Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;", "userMetadata", "<init>", "(Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;)V", "Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;", "rolloutsState", "", "a", "(Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsState;)V", "Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class CrashlyticsRemoteConfigListener implements RolloutsStateSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UserMetadata f41985a;

    public CrashlyticsRemoteConfigListener(UserMetadata r3) {
        Intrinsics.h(r3, "userMetadata");
        this.f41985a = r3;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber
    public void a(RolloutsState r10) {
        Intrinsics.h(r10, "rolloutsState");
        UserMetadata r3 = this.f41985a;
        Set r11 = r10.b();
        Intrinsics.g(r11, "getRolloutAssignments(...)");
        Set r12 = r11;
        ArrayList r4 = new ArrayList(CollectionsKt.y(r12, 10));
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        RolloutAssignment r5 = (RolloutAssignment) r13.next();
        r4.add(com.google.firebase.crashlytics.internal.metadata.RolloutAssignment.b(r5.d(), r5.b(), r5.c(), r5.f(), r5.e()));
        goto L4
    L6:
        r3.n(r4);
        Logger.f().b("Updated Crashlytics Rollout State");
    }
}
