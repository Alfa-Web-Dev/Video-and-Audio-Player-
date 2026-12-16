package com.google.common.io;

import java.nio.file.attribute.UserPrincipal;
import java.nio.file.attribute.UserPrincipalLookupService;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ UserPrincipal a(UserPrincipalLookupService r3, String r4) {
        return r3.lookupPrincipalByName(r4);
    }
}
