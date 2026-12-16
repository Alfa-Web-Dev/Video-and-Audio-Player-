package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultUserAgentPublisher implements UserAgentPublisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GlobalLibraryVersionRegistrar f44438b;

    DefaultUserAgentPublisher(Set r3, GlobalLibraryVersionRegistrar r4) {
        this.f44437a = d(r3);
        this.f44438b = r4;
    }

    public static /* synthetic */ UserAgentPublisher b(ComponentContainer r3) {
        return new DefaultUserAgentPublisher(r3.b(LibraryVersion.class), GlobalLibraryVersionRegistrar.a());
    }

    public static Component c() {
        return Component.e(UserAgentPublisher.class).b(Dependency.o(LibraryVersion.class)).f(new a()).d();
    }

    private static String d(Set r3) {
        StringBuilder r4 = new StringBuilder();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        LibraryVersion r6 = (LibraryVersion) r5.next();
        r4.append(r6.b());
        r4.append('/');
        r4.append(r6.c());
        if (r5.hasNext() == false) goto L4;
        r4.append(TokenParser.SP);
        goto L4
    L9:
        return r4.toString();
    }

    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public String a() {
        if (this.f44438b.b().isEmpty() == false) goto L7;
        return this.f44437a;
    L7:
        return this.f44437a + TokenParser.SP + d(this.f44438b.b());
    }
}
