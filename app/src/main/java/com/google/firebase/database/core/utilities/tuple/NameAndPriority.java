package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;

/* JADX INFO: loaded from: classes4.dex */
public class NameAndPriority implements Comparable<NameAndPriority> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ChildKey f43528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Node f43529b;

    public int a(NameAndPriority r4) {
        return NodeUtilities.c(this.f43528a, this.f43529b, r4.f43528a, r4.f43529b);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(NameAndPriority r3) {
        return a(r3);
    }
}
