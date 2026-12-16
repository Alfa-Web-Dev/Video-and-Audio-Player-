package com.google.firebase.iid;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class Registrar$$Lambda$1 implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ComponentFactory f44039a = null;

    static {
        f44039a = new Registrar$$Lambda$1();
    }

    private Registrar$$Lambda$1() {
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object create(ComponentContainer r3) {
        return Registrar.lambda$getComponents$1$Registrar(r3);
    }
}
