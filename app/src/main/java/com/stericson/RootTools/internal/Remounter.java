package com.stericson.RootTools.internal;

import com.stericson.RootShell.execution.Command;
import com.stericson.RootShell.execution.Shell;
import com.stericson.RootTools.RootTools;
import com.stericson.RootTools.containers.Mount;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class Remounter {
    public Remounter() {
    }

    private void a(Command r3) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r3)
            boolean r0 = r3.i()     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> Lf
            if (r0 != 0) goto L13
            r0 = 2000(0x7d0, double:9.88E-321)
            r3.wait(r0)     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> Lf
            goto L13
        Ld:
            r0 = move-exception
            goto L15
        Lf:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Ld
        L13:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld
            return
        L15:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stericson.RootTools.internal.Remounter.a(com.stericson.RootShell.execution.Command):void");
    }

    private Mount b(String r5) {
        ArrayList r3 = RootTools.k();     // Catch: Exception -> L9 IOException -> L11
        File r4 = new File(r5);     // Catch: Exception -> L9 IOException -> L11
    L3:
        Iterator r6 = r3.iterator();     // Catch: Exception -> L9 IOException -> L11
    L5:
        if (r6.hasNext() == false) goto L3;
        Mount r7 = (Mount) r6.next();     // Catch: Exception -> L9 IOException -> L11
        if (r7.c().equals(r4) == false) goto L5;
        return r7;
    L11:
        e = move-exception;
        if (RootTools.f79677b == false) goto L28;
        e.printStackTrace();
        return null;
    L28:
        return null;
    L9:
        e = move-exception;
        if (RootTools.f79677b == false) goto L26;
        e.printStackTrace();
        return null;
    L26:
        return null;
    }

    public boolean c(String r38, String r39) {
        String r3 = r38;
        if (r3.endsWith("/") == true) goto L5;
    L7:
        boolean r13 = false;
    L8:
        if (r13 == true) goto L27;
        Iterator r16 = RootTools.k().iterator();     // Catch: Exception -> L15
    L11:
        if (r16.hasNext() == false) goto L17;
        Mount r17 = (Mount) r16.next();     // Catch: Exception -> L15
        RootTools.u(r17.c().toString());     // Catch: Exception -> L15
        if (r3.equals(r17.c().toString()) == false) goto L11;
        r13 = true;
    L17:
        if (r13 == true) goto L8;
        r3 = new File(r3).getParent();     // Catch: Exception -> L20
    L20:
        e = move-exception;
        e.printStackTrace();
        return false;
    L15:
        e = move-exception;
        if (RootTools.f79677b == false) goto L26;
        e.printStackTrace();
    L26:
        return false;
    L27:
        Mount r14 = b(r3);
        if (r14 == null) goto L47;
        Mount r18 = r14;
        RootTools.v("RootTools v5.1", "Remounting " + r18.c().getAbsolutePath() + " as " + r39.toLowerCase());
        if (r18.b().contains(r39.toLowerCase()) == false) goto L52;
        String r19 = "mount is null, file was: ";
    L38:
        if (r18 == null) goto L45;
        RootTools.v("RootTools v5.1", r18.b() + " AND " + r39.toLowerCase());
        if (r18.b().contains(r39.toLowerCase()) == false) goto L43;
        RootTools.u(r18.b().toString());
        return true;
    L43:
        RootTools.u(r18.b().toString());
        return false;
    L45:
        RootTools.u(r19 + r3 + " mountType was: " + r39);
        return false;
    L52:
        StringBuilder r15 = new StringBuilder();     // Catch: Exception -> L35
        r15.append("busybox mount -o remount,");     // Catch: Exception -> L35
        r19 = "mount is null, file was: ";
        r15.append(r39.toLowerCase());     // Catch: Exception -> L49
        r15.append(" ");     // Catch: Exception -> L49
        r15.append(r18.a().getAbsolutePath());     // Catch: Exception -> L49
        r15.append(" ");     // Catch: Exception -> L49
        r15.append(r18.c().getAbsolutePath());     // Catch: Exception -> L49
        Command r4 = new Command(0, true, new String[]{r15.toString(), "busybox mount -o remount," + r39.toLowerCase() + " " + r3, "busybox mount -o " + r39.toLowerCase() + ",remount " + r18.a().getAbsolutePath(), "busybox mount -o " + r39.toLowerCase() + ",remount " + r3, "toolbox mount -o remount," + r39.toLowerCase() + " " + r18.a().getAbsolutePath() + " " + r18.c().getAbsolutePath(), "toolbox mount -o remount," + r39.toLowerCase() + " " + r3, "toybox mount -o remount," + r39.toLowerCase() + " " + r18.a().getAbsolutePath() + " " + r18.c().getAbsolutePath(), "toolbox mount -o " + r39.toLowerCase() + ",remount " + r18.a().getAbsolutePath(), "toolbox mount -o " + r39.toLowerCase() + ",remount " + r3, "mount -o remount," + r39.toLowerCase() + " " + r18.a().getAbsolutePath() + " " + r18.c().getAbsolutePath(), "mount -o remount," + r39.toLowerCase() + " " + r3, "mount -o " + r39.toLowerCase() + ",remount " + r18.a().getAbsolutePath(), "mount -o " + r39.toLowerCase() + ",remount " + r3, "toybox mount -o remount," + r39.toLowerCase() + " " + r18.a().getAbsolutePath() + " " + r18.c().getAbsolutePath(), "toybox mount -o remount," + r39.toLowerCase() + " " + r3, "toybox mount -o " + r39.toLowerCase() + ",remount " + r18.a().getAbsolutePath(), "toybox mount -o " + r39.toLowerCase() + ",remount " + r3});     // Catch: Exception -> L49
        Shell.L().w(r4);     // Catch: Exception -> L49
        a(r4);     // Catch: Exception -> L49
    L36:
        r18 = b(r3);
    L35:
        r19 = "mount is null, file was: ";
        goto L36
    L47:
        RootTools.u("mount is null, file was: " + r3 + " mountType was: " + r39);
        return false;
    L5:
        if (r3.equals("/") == true) goto L7;
        r3 = r3.substring(0, r3.lastIndexOf("/"));
        goto L7
    }
}
