package com.github.kittinunf.fuel.core;

import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/github/kittinunf/fuel/core/DefaultEnvironment;", "Lcom/github/kittinunf/fuel/core/Environment;", "<init>", "()V", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "setCallbackExecutor", "(Ljava/util/concurrent/Executor;)V", "callbackExecutor", "fuel"}, k = 1, mv = {1, 4, 0})
public final class DefaultEnvironment implements Environment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f32168a;

    public DefaultEnvironment() {
        this.f32168a = DefaultEnvironment$callbackExecutor$1.f32169a;
    }

    @Override // com.github.kittinunf.fuel.core.Environment
    public Executor a() {
        return this.f32168a;
    }
}
