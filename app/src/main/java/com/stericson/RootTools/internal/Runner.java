package com.stericson.RootTools.internal;

import android.content.Context;
import android.util.Log;
import com.stericson.RootShell.execution.Command;
import com.stericson.RootShell.execution.Shell;
import com.stericson.RootTools.RootTools;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class Runner extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f79734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f79735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f79736c;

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
        throw new UnsupportedOperationException("Method not decompiled: com.stericson.RootTools.internal.Runner.a(com.stericson.RootShell.execution.Command):void");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        String r3 = this.f79734a.getFilesDir().getCanonicalPath();     // Catch: IOException -> L4
    L9:
        if (r3 == null) goto L17;
        Command r4 = new Command(0, false, new String[]{r3 + "/" + this.f79735b + " " + this.f79736c});     // Catch: Exception -> L12
        Shell.L().w(r4);     // Catch: Exception -> L12
        a(r4);     // Catch: Exception -> L12
        return;
    L18:
        return;
    L17:
        return;
    L4:
        e = move-exception;
        if (RootTools.f79677b == false) goto L8;
        Log.e("RootTools::Runner", "Problem occured while trying to locate private files directory!");
    L8:
        e.printStackTrace();
        r3 = null;
        goto L9
    }
}
