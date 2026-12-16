package org.jaudiotagger.audio.generic;

import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.UserPrincipal;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ UserPrincipal a(AclFileAttributeView r3) {
        return r3.getOwner();
    }
}
