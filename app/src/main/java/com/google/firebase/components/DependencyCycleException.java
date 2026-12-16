package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DependencyCycleException extends DependencyException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f41840a;

    public DependencyCycleException(List r3) {
        super("Dependency cycle detected: " + Arrays.toString(r3.toArray()));
        this.f41840a = r3;
    }
}
