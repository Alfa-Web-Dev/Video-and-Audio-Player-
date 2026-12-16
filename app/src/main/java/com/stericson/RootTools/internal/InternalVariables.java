package com.stericson.RootTools.internal;

import com.stericson.RootTools.containers.Permissions;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class InternalVariables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static boolean f79705a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static boolean f79706b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static String[] f79707c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static String f79708d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static String f79709e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static ArrayList f79710f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static ArrayList f79711g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static String f79712h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static Permissions f79713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static Pattern f79714j;

    static {
        f79714j = Pattern.compile("^\\S+\\s+([0-9]+).*$");
    }
}
