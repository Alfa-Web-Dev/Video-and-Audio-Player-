package com.stericson.RootTools.internal;

import android.util.Log;
import com.stericson.RootShell.RootShell;
import com.stericson.RootShell.execution.Command;
import com.stericson.RootShell.execution.Shell;
import com.stericson.RootTools.RootTools;
import com.stericson.RootTools.containers.Permissions;
import com.stericson.RootTools.containers.Symlink;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes6.dex */
public final class RootToolsInternalMethods {

    /* JADX INFO: renamed from: com.stericson.RootTools.internal.RootToolsInternalMethods$10, reason: invalid class name */
    class AnonymousClass10 extends Command {
        @Override // com.stericson.RootShell.execution.Command
        public void c(int r7, String r8) {
            if (r7 != 9) goto L5;
            RootTools.u(r8);
            String[] r3 = r8.split(" ");
            InternalVariables.f79711g.add(new Symlink(new File(r3[r3.length - 3]), new File(r3[r3.length - 1])));
        L5:
            super.c(r7, r8);
        }
    }

    /* JADX INFO: renamed from: com.stericson.RootTools.internal.RootToolsInternalMethods$12, reason: invalid class name */
    class AnonymousClass12 extends Command {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f79720p;

        @Override // com.stericson.RootShell.execution.Command
        public void c(int r3, String r4) {
            if (r4.contains(this.f79720p) == false) goto L5;
            InternalVariables.f79706b = true;
        L5:
            super.c(r3, r4);
        }
    }

    /* JADX INFO: renamed from: com.stericson.RootTools.internal.RootToolsInternalMethods$13, reason: invalid class name */
    class AnonymousClass13 extends Command {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f79721p;

        @Override // com.stericson.RootShell.execution.Command
        public void c(int r4, String r5) {
            if (r5.contains(this.f79721p) == false) goto L13;
            Matcher r3 = InternalVariables.f79714j.matcher(r5);
        L8:
            e = move-exception;
            RootTools.u("Error with regex!");
            e.printStackTrace();
            goto L13
        L6:
            if (r3.find() == false) goto L10;
            String r6 = r3.group(1);     // Catch: Exception -> L8
            String r7 = InternalVariables.f79709e + " " + r6;     // Catch: Exception -> L8
            InternalVariables.f79709e = r7;     // Catch: Exception -> L8
            InternalVariables.f79709e = r7.trim();     // Catch: Exception -> L8
            RootTools.u("Found pid: " + r6);     // Catch: Exception -> L8
        L15:
            goto L13
        L10:
            RootTools.u("Matching in ps command failed!");     // Catch: Exception -> L8
        L13:
            super.c(r4, r5);
        }
    }

    protected RootToolsInternalMethods() {
    }

    private void b(Shell r4, Command r5) {
    L3:
        if (r5.i() == true) goto L31;
        RootTools.v("RootTools v5.1", r4.G(r5));
        RootTools.v("RootTools v5.1", "Processed " + r5.f79617d + " of " + r5.f79616c + " output from command.");
        monitor-enter(r5);
        if (r5.i() == true) goto L14;
        r5.wait(2000);     // Catch: Throwable -> L10 InterruptedException -> L12
    L14:
        monitor-exit(r5);     // Catch: Throwable -> L10
        if (r5.h() == true) goto L3;
        if (r5.i() == true) goto L3;
        boolean r3 = r4.f79647l;
        if (r3 == true) goto L24;
        if (r4.f79648m == true) goto L24;
        Log.e("RootTools v5.1", "Waiting for a command to be executed in a shell that is not executing and not reading! \n\n Command: " + r5.g());
        Exception r6 = new Exception();
        r6.setStackTrace(Thread.currentThread().getStackTrace());
        r6.printStackTrace();
    L24:
        if (r3 == false) goto L28;
        if (r4.f79648m == true) goto L28;
        Log.e("RootTools v5.1", "Waiting for a command to be executed in a shell that is executing but not reading! \n\n Command: " + r5.g());
        Exception r7 = new Exception();
        r7.setStackTrace(Thread.currentThread().getStackTrace());
        r7.printStackTrace();
    L28:
        Log.e("RootTools v5.1", "Waiting for a command to be executed in a shell that is not reading! \n\n Command: " + r5.g());
        Exception r8 = new Exception();
        r8.setStackTrace(Thread.currentThread().getStackTrace());
        r8.printStackTrace();
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static void j() {
        RootTools.y(new RootToolsInternalMethods());
    }

    public boolean a(String r8) {
        List r3 = RootShell.f(r8, true);
        if (r3.size() <= 0) goto L21;
        Iterator r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L31;
        String r5 = (String) r4.next();
        Permissions r6 = RootTools.h(r5 + "/" + r8);
        if (r6 == null) goto L6;
        if (Integer.toString(r6.c()).length() <= 3) goto L12;
        String r7 = Integer.toString(r6.c()).substring(1);
    L14:
        if (r7.equals("755") == true) goto L19;
        if (r7.equals("777") == true) goto L19;
        if (r7.equals("775") == false) goto L6;
    L19:
        RootTools.f79678c = r5 + "/" + r8;
        return true;
    L12:
        r7 = Integer.toString(r6.c());
        goto L14
    L31:
        return false;
    L21:
        return false;
    }

    public void c(String r9, String r10) {
        RootTools.x("/system", "rw");     // Catch: Exception -> L12
        List r3 = RootShell.f(r9, true);     // Catch: Exception -> L12
        if (r3.size() <= 0) goto L10;
        Iterator r4 = r3.iterator();     // Catch: Exception -> L12
    L7:
        if (r4.hasNext() == false) goto L9;
        Command r5 = new Command(0, false, new String[]{r10 + " rm " + ((String) r4.next()) + "/" + r9});     // Catch: Exception -> L12
        RootShell.h(true).w(r5);     // Catch: Exception -> L12
        b(RootShell.h(true), r5);     // Catch: Exception -> L12
        goto L7
    L9:
        Command r6 = new Command(0, false, new String[]{r10 + " ln -s " + r10 + " /system/bin/" + r9, r10 + " chmod 0755 /system/bin/" + r9});     // Catch: Exception -> L12
        RootShell.h(true).w(r6);     // Catch: Exception -> L12
        b(RootShell.h(true), r6);     // Catch: Exception -> L12
    L10:
        RootTools.x("/system", "ro");     // Catch: Exception -> L12
        return;
    }

    public boolean d(String[] r7) {
        int r3 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L18;
        String r5 = r7[r4];
        if (a(r5) == true) goto L17;
        if (a("busybox") == false) goto L12;
        if (o(r5, "busybox") == false) goto L17;
        c(r5, RootTools.f79678c);
        goto L17
    L12:
        if (a("toolbox") == false) goto L16;
        if (o(r5, "toolbox") == false) goto L17;
        c(r5, RootTools.f79678c);
        goto L17
    L16:
        return false;
    L17:
        r4 = r4 + 1;
        goto L3
    L18:
        return true;
    }

    public List e(String r8) {
        if (r8 != null) goto L4;
    L8:
        if (r8 == null) goto L14;
    L9:
        final ArrayList r5 = new ArrayList();
        final String[] r4 = {r8 + "busybox --list"};
        final int r3 = 3;
        final boolean r6 = false;
        Command r7 = new AnonymousClass1(this, r3, r6, r4, r5);
        RootShell.h(false).w(r7);
        b(RootShell.h(false), r7);
        if (r5.size() > 0) goto L12;
        final String[] r9 = {r8 + "busybox --list"};
        final int r10 = 3;
        final boolean r11 = false;
        Command r12 = new AnonymousClass2(this, r10, r11, r9, r5);
        RootShell.h(true).w(r12);
        b(RootShell.h(true), r12);
    L12:
        return r5;
    L14:
        throw new Exception("Path is null, please specifiy a path");
    L4:
        if (r8.endsWith("/") == true) goto L8;
        if (r8.equals("") == true) goto L8;
        r8 = r8 + "/";
        goto L9
    }

    public String f(String r9) {
        final StringBuilder r6 = new StringBuilder();
        if (r9.equals("") == false) goto L5;
    L20:
        final String[] r5 = {r9 + "busybox"};     // Catch: Exception -> L14
        final int r3 = 4;
        final boolean r4 = false;
        Command r7 = new AnonymousClass3(this, r3, r4, r5, r6);     // Catch: Exception -> L17
        RootTools.u("Getting BusyBox Version without root");     // Catch: Exception -> L17
        Shell r8 = RootTools.m(false);     // Catch: Exception -> L17
        r8.w(r7);     // Catch: Exception -> L17
        b(r8, r7);     // Catch: Exception -> L17
        if (r6.length() > 0) goto L12;
        final String[] r10 = {r9 + "busybox"};     // Catch: Exception -> L17
        final int r11 = 4;
        final boolean r12 = false;
        Command r13 = new AnonymousClass4(this, r11, r12, r10, r6);     // Catch: Exception -> L17
        RootTools.u("Getting BusyBox Version with root");     // Catch: Exception -> L17
        Shell r14 = RootTools.m(true);     // Catch: Exception -> L17
        r14.w(r13);     // Catch: Exception -> L17
        b(r14, r13);     // Catch: Exception -> L17
    L12:
        RootTools.u("Returning found version: " + r6.toString());
        return r6.toString();
    L15:
        RootTools.u("BusyBox was not found, more information MAY be available with Debugging on.");
        return "";
    L5:
        if (r9.endsWith("/") == true) goto L20;
        r9 = r9 + "/";
        goto L20
    }

    public long g(String r6) {
        StringBuffer r3 = new StringBuffer();     // Catch: Exception -> L25
        int r4 = 0;
    L4:
        if (r4 >= r6.length()) goto L21;
        char r5 = r6.charAt(r4);     // Catch: Exception -> L25
        if (Character.isDigit(r5) == true) goto L20;
        if (r5 == '.') goto L20;
        if (r5 != 'm') goto L12;
    L19:
        double r7 = 1024.0d;
    L22:
        return (long) Math.ceil(Double.valueOf(r3.toString()).doubleValue() * r7);
    L12:
        if (r5 == 'M') goto L19;
        if (r5 != 'g') goto L17;
    L18:
        r7 = 1048576.0d;
        goto L22
    L17:
        if (r5 != 'G') goto L21;
    L20:
        r3.append(r6.charAt(r4));     // Catch: Exception -> L25
        r4 = r4 + 1;     // Catch: Exception -> L25
    L21:
        r7 = 1.0d;
    L25:
        return -1;
    }

    public Permissions h(String r8) {
        RootTools.u("Checking permissions for " + r8);
        if (RootTools.c(r8) == false) goto L9;
        RootTools.u(r8 + " was found.");
        final String[] r9 = {"ls -l " + r8, "busybox ls -l " + r8, "/system/bin/failsafe/toolbox ls -l " + r8, "toolbox ls -l " + r8};     // Catch: Exception -> L7
        final int r3 = 1;
        final boolean r4 = false;
        Command r5 = new AnonymousClass6(this, r3, r4, r9);     // Catch: Exception -> L7
        RootShell.h(true).w(r5);     // Catch: Exception -> L7
        b(RootShell.h(true), r5);     // Catch: Exception -> L7
        return InternalVariables.f79713i;
    L7:
        e = move-exception;
        RootTools.u(e.getMessage());
    L9:
        return null;
    }

    public String i(String r4) {
        final String[] r5 = {"/data/local/ls -i " + r4};     // Catch: Exception -> L4
        final int r3 = 5;
        final boolean r6 = false;
        Command r7 = new AnonymousClass5(this, r3, r6, r5);     // Catch: Exception -> L4
        Shell.L().w(r7);     // Catch: Exception -> L4
        b(Shell.L(), r7);     // Catch: Exception -> L4
        return InternalVariables.f79712h;
    L4:
        return "";
    }

    public ArrayList k() {
        ArrayList r3 = new ArrayList();
        InternalVariables.f79710f = r3;
        if (r3.isEmpty() == false) goto L6;
        Shell r4 = RootTools.m(true);
        final String[] r5 = {"cat /proc/mounts"};
        final int r6 = 8;
        final boolean r7 = false;
        Command r8 = new AnonymousClass7(this, r6, r7, r5);
        r4.w(r8);
        b(r4, r8);
    L6:
        return InternalVariables.f79710f;
    }

    public Permissions l(String r7) {
        String r8 = r7.split(" ")[0];
        if (r8.length() == 10) goto L5;
        return null;
    L5:
        if (r8.charAt(0) == '-') goto L11;
        if (r8.charAt(0) == 'd') goto L11;
        if (r8.charAt(0) == 'l') goto L11;
        return null;
    L11:
        if (r8.charAt(1) == '-') goto L15;
        if (r8.charAt(1) == 'r') goto L15;
        return null;
    L15:
        if (r8.charAt(2) != '-') goto L17;
    L18:
        RootTools.u(r8);
        Permissions r3 = new Permissions();
        r3.k(r8.substring(0, 1));
        RootTools.u(r3.e());
        r3.l(r8.substring(1, 4));
        RootTools.u(r3.f());
        r3.g(r8.substring(4, 7));
        RootTools.u(r3.a());
        r3.h(r8.substring(7, 10));
        RootTools.u(r3.b());
        StringBuilder r4 = new StringBuilder();
        r4.append(q(r8));
        r4.append(p(r3.f()));
        r4.append(p(r3.a()));
        r4.append(p(r3.b()));
        r3.i(Integer.parseInt(r4.toString()));
        return r3;
    L17:
        if (r8.charAt(2) == 'w') goto L18;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long m(String r8) {
        InternalVariables.f79708d = r8;
        RootTools.u("Looking for Space");
        int r3 = 0;
        final String[] r9 = {"df " + r8};     // Catch: Exception -> L32
        final int r4 = 6;
        final Object[] r5 = 0 == true ? 1 : 0;
        Command r6 = new AnonymousClass8(this, r4, r5, r9);     // Catch: Exception -> L32
        Shell.L().w(r6);     // Catch: Exception -> L32
        b(Shell.L(), r6);     // Catch: Exception -> L32
    L5:
        if (InternalVariables.f79707c == null) goto L30;
        RootTools.u("First Method");
        String[] r10 = InternalVariables.f79707c;
        int r7 = r10.length;
        int r11 = 0;
        boolean r12 = false;
    L7:
        if (r11 >= r7) goto L16;
        String r13 = r10[r11];
        RootTools.u(r13);
        if (r12 == true) goto L11;
        if (r13.equals("used,") == false) goto L15;
        r12 = true;
    L15:
        r11 = r11 + 1;
        goto L7
    L11:
        return g(r13);
    L16:
        RootTools.u("Second Method");
        if (InternalVariables.f79707c[0].length() > 5) goto L19;
        int r14 = 2;
    L20:
        String[] r15 = InternalVariables.f79707c;
        int r16 = r15.length;
        int r17 = 0;
    L21:
        if (r3 >= r16) goto L30;
        String r18 = r15[r3];
        RootTools.u(r18);
        if (r18.length() <= 0) goto L29;
        RootTools.u(r18 + "Valid");
        if (r17 == r14) goto L27;
        r17 = r17 + 1;
        goto L29
    L27:
        return g(r18);
    L29:
        r3 = r3 + 1;
        goto L21
    L19:
        r14 = 3;
    L30:
        RootTools.u("Returning -1, space could not be determined.");
        return -1;
    }

    public String n(String r9) {
        RootTools.u("Looking for Symlink for " + r9);
        final ArrayList r7 = new ArrayList();     // Catch: Exception -> L23
        final String[] r6 = {"ls -l " + r9};     // Catch: Exception -> L23
        final int r4 = 7;
        final boolean r5 = false;
        Command r3 = new AnonymousClass9(this, r4, r5, r6, r7);     // Catch: Exception -> L17
        Shell.L().w(r3);     // Catch: Exception -> L17
        b(Shell.L(), r3);     // Catch: Exception -> L17
        String[] r8 = ((String) r7.get(0)).split(" ");     // Catch: Exception -> L17
        if (r8.length > 2) goto L8;
    L28:
        RootTools.u("Symlink not found");
        return "";
    L8:
        if (r8[r8.length - 2].equals("->") == false) goto L28;
        RootTools.u("Symlink found.");     // Catch: Exception -> L17
        if (r8[r8.length - 1].equals("") == true) goto L22;
        if (r8[r8.length - 1].contains("/") == true) goto L22;
        List r10 = RootShell.f(r8[r8.length - 1], true);     // Catch: Exception -> L17
        if (r10.size() <= 0) goto L20;
        return ((String) r10.get(0)) + r8[r8.length - 1];
    L20:
        return r8[r8.length - 1];
    L22:
        return r8[r8.length - 1];
    L17:
        e = e;
    L18:
        Exception r11 = e;
        if (RootTools.f79677b == false) goto L28;
        r11.printStackTrace();
    L23:
        e = e;
        goto L18
    }

    public boolean o(final String r11, final String r12) {
        InternalVariables.f79705a = false;
        if (r12.endsWith("toolbox") == false) goto L5;
    L30:
    L25:
        e = e;
    L22:
        Exception r13 = e;
    L27:
        RootTools.u(r13.getMessage());
        return false;
    L8:
        if (r12.endsWith("toolbox") == true) goto L32;
        String r3 = r12 + " --list";     // Catch: Exception -> L25
    L14:
        final String[] r7 = {r3};     // Catch: Exception -> L25
        final int r5 = 0;
        final boolean r6 = false;
        Command r4 = new AnonymousClass11(this, r5, r6, r7, r12, r11);     // Catch: Exception -> L21
        RootTools.m(true).w(r4);     // Catch: Exception -> L21
        b(RootTools.m(true), r4);     // Catch: Exception -> L21
        if (InternalVariables.f79705a == false) goto L23;
        RootTools.u("Box contains " + r11 + " util!");     // Catch: Exception -> L21
        return true;
    L23:
        RootTools.u("Box does not contain " + r11 + " util!");     // Catch: Exception -> L21
        return false;
    L21:
        e = e;
        goto L22
    L32:
        r3 = r12 + " " + r11;     // Catch: Exception -> L11
    L11:
        e = move-exception;
        r13 = e;
        goto L27
    L5:
        if (r12.endsWith("busybox") == true) goto L30;
        return false;
    }

    public int p(String r7) {
        String r8 = r7.toLowerCase(Locale.US);
        if (r8.charAt(0) != 'r') goto L5;
        int r3 = 4;
    L6:
        RootTools.u("permission " + r3);
        RootTools.u("character " + r8.charAt(0));
        if (r8.charAt(1) != 'w') goto L9;
        r3 = r3 + 2;
    L9:
        RootTools.u("permission " + r3);
        RootTools.u("character " + r8.charAt(1));
        if (r8.charAt(2) != 'x') goto L12;
    L15:
        r3 = r3 + 1;
    L16:
        RootTools.u("permission " + r3);
        RootTools.u("character " + r8.charAt(2));
        return r3;
    L12:
        if (r8.charAt(2) == 's') goto L15;
        if (r8.charAt(2) != 't') goto L16;
    L5:
        r3 = 0;
        goto L6
    }

    public int q(String r4) {
        if (r4.charAt(2) != 's') goto L5;
        int r3 = 4;
    L7:
        if (r4.charAt(5) != 's') goto L10;
        r3 = r3 + 2;
    L10:
        if (r4.charAt(8) != 't') goto L12;
        r3 = r3 + 1;
    L12:
        RootTools.u("special permissions " + r3);
        return r3;
    L5:
        r3 = 0;
        goto L7
    }
}
