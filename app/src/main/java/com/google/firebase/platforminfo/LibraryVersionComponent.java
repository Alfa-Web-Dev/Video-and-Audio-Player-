package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;

/* JADX INFO: loaded from: classes4.dex */
public class LibraryVersionComponent {

    public interface VersionExtractor<T> {
        String a(Object r3);
    }

    public static /* synthetic */ LibraryVersion a(String r3, VersionExtractor r4, ComponentContainer r5) {
        return LibraryVersion.a(r3, r4.a((Context) r5.a(Context.class)));
    }

    public static Component b(String r3, String r4) {
        return Component.l(LibraryVersion.a(r3, r4), LibraryVersion.class);
    }

    public static Component c(final String r3, final VersionExtractor r4) {
        return Component.m(LibraryVersion.class).b(Dependency.l(Context.class)).f(new b(r3, r4)).d();
    }
}
