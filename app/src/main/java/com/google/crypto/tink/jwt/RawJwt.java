package com.google.crypto.tink.jwt;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.errorprone.annotations.Immutable;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RawJwt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonObject f39409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Optional f39410b;

    public static final class Builder {
    }

    public String toString() {
        JsonObject r3 = new JsonObject();
        if (this.f39410b.isPresent() == false) goto L6;
        r3.add(ClientData.KEY_TYPE, new JsonPrimitive((String) this.f39410b.get()));
    L6:
        return String.valueOf(r3) + "." + String.valueOf(this.f39409a);
    }
}
