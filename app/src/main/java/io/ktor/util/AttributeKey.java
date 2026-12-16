package io.ktor.util;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lio/ktor/util/AttributeKey;", "", "T", "", "name", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "getName", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AttributeKey<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83808a;

    public AttributeKey(String r3) {
        Intrinsics.h(r3, "name");
        this.f83808a = r3;
        if (r3.length() == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Name can't be blank");
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L14:
        return false;
    L8:
        if (Intrinsics.c(Reflection.b(AttributeKey.class), Reflection.b(r5.getClass())) == false) goto L14;
        if (Intrinsics.c(this.f83808a, ((AttributeKey) r5).f83808a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public int hashCode() {
        return this.f83808a.hashCode();
    }

    public String toString() {
        return "AttributeKey: " + this.f83808a;
    }
}
