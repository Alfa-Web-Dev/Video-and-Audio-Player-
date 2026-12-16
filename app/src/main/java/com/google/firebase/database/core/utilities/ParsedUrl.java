package com.google.firebase.database.core.utilities;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.RepoInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class ParsedUrl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RepoInfo f43501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f43502b;

    public ParsedUrl() {
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L15:
        return false;
    L8:
        if (ParsedUrl.class != r4.getClass()) goto L15;
        ParsedUrl r5 = (ParsedUrl) r4;
        if (this.f43501a.equals(r5.f43501a) == true) goto L14;
        return false;
    L14:
        return this.f43502b.equals(r5.f43502b);
    }

    public int hashCode() {
        return (this.f43501a.hashCode() * 31) + this.f43502b.hashCode();
    }
}
