package com.vungle.ads.internal.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    @NotNull
    public static final r Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f80887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80888d;

    static {
        Companion = new r();
    }

    public /* synthetic */ s(int r3, String r4, String r5, List r6, String r7) {
        if ((r3 & 1) != 0) goto L5;
        this.f80885a = null;
    L7:
        if ((r3 & 2) != 0) goto L9;
        this.f80886b = null;
    L11:
        if ((r3 & 4) != 0) goto L13;
        this.f80887c = null;
    L15:
        if ((r3 & 8) != 0) goto L18;
        this.f80888d = null;
        return;
    L18:
        this.f80888d = r7;
        return;
    L13:
        this.f80887c = r6;
        goto L15
    L9:
        this.f80886b = r5;
        goto L11
    L5:
        this.f80885a = r4;
        goto L7
    }

    public static final void a(s r3, CompositeEncoder r4, PluginGeneratedSerialDescriptor r5) {
        Intrinsics.h(r3, "self");
        Intrinsics.h(r4, "output");
        Intrinsics.h(r5, "serialDesc");
        if (r4.shouldEncodeElementDefault(r5, 0) == false) goto L6;
    L7:
        r4.encodeNullableSerializableElement(r5, 0, StringSerializer.f93097a, r3.f80885a);
    L9:
        if (r4.shouldEncodeElementDefault(r5, 1) == false) goto L12;
    L13:
        r4.encodeNullableSerializableElement(r5, 1, StringSerializer.f93097a, r3.f80886b);
    L15:
        if (r4.shouldEncodeElementDefault(r5, 2) == false) goto L18;
    L19:
        r4.encodeNullableSerializableElement(r5, 2, new ArrayListSerializer(StringSerializer.f93097a), r3.f80887c);
    L21:
        if (r4.shouldEncodeElementDefault(r5, 3) == false) goto L24;
    L25:
        r4.encodeNullableSerializableElement(r5, 3, StringSerializer.f93097a, r3.f80888d);
        return;
    L24:
        if (r3.f80888d != null) goto L25;
        return;
    L18:
        if (r3.f80887c == null) goto L21;
    L12:
        if (r3.f80886b == null) goto L15;
    L6:
        if (r3.f80885a == null) goto L9;
        goto L7
    }

    public final String b() {
        return this.f80886b;
    }

    public final List c() {
        return this.f80887c;
    }

    public final String d() {
        return this.f80885a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s) == true) goto L8;
        return false;
    L8:
        s r6 = (s) r5;
        if (Intrinsics.c(this.f80885a, r6.f80885a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80886b, r6.f80886b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80887c, r6.f80887c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80888d, r6.f80888d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f80885a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80886b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        List r10 = this.f80887c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f80888d;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("EmbeddedBrowserConfig(storeViewPattern=");
        r3.append(this.f80885a);
        r3.append(", iiUrl=");
        r3.append(this.f80886b);
        r3.append(", schemeWhitelist=");
        r3.append(this.f80887c);
        r3.append(", appStoreUrlPattern=");
        r3.append(this.f80888d);
        r3.append(')');
        return r3.toString();
    }

    public final String a() {
        return this.f80888d;
    }
}
