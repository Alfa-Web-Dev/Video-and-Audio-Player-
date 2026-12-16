package com.google.firebase.functions;

import com.google.firebase.functions.dagger.internal.DaggerGenerated;
import com.google.firebase.functions.dagger.internal.QualifierMetadata;
import com.google.firebase.functions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@QualifierMetadata
@DaggerGenerated
@ScopeMetadata
public final class FirebaseFunctions_Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f43913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f43914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f43915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f43916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f43917e;

    public FirebaseFunctions_Factory(Provider r3, Provider r4, Provider r5, Provider r6, Provider r7) {
        this.f43913a = r3;
        this.f43914b = r4;
        this.f43915c = r5;
        this.f43916d = r6;
        this.f43917e = r7;
    }

    public static FirebaseFunctions_Factory a(Provider r6, Provider r7, Provider r8, Provider r9, Provider r10) {
        return new FirebaseFunctions_Factory(r6, r7, r8, r9, r10);
    }
}
