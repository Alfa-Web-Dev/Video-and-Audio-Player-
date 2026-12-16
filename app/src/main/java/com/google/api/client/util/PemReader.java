package com.google.api.client.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class PemReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f35604a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f35605b = null;

    public static final class Section {
    }

    static {
        f35604a = Pattern.compile("-----BEGIN ([A-Z ]+)-----");
        f35605b = Pattern.compile("-----END ([A-Z ]+)-----");
    }
}
