package com.stericson.RootTools.containers;

import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class Mount {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final File f79693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final File f79694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f79695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Set f79696d;

    public Mount(File r3, File r4, String r5, String r6) {
        this.f79693a = r3;
        this.f79694b = r4;
        this.f79695c = r5;
        this.f79696d = new LinkedHashSet(Arrays.asList(r6.split(",")));
    }

    public File a() {
        return this.f79693a;
    }

    public Set b() {
        return this.f79696d;
    }

    public File c() {
        return this.f79694b;
    }

    public String toString() {
        return String.format("%s on %s type %s %s", new Object[]{this.f79693a, this.f79694b, this.f79695c, this.f79696d});
    }
}
