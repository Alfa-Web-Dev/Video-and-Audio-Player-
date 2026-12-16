package com.bykv.vk.openvk.qam.qam.nf.lej;

import android.media.PlaybackParams;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public interface lej {

    public interface jdl {
        void nf(lej r3);
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.qam.qam.nf.lej.lej$lej, reason: collision with other inner class name */
    public interface InterfaceC0031lej {
        boolean qam(lej r3, int r4, int r5);
    }

    public interface nf {
        void qam(lej r3);
    }

    public interface no {
        void qam(lej r3, int r4, int r5, int r6, int r7);
    }

    public interface qam {
        void qam(lej r3, int r4);
    }

    public interface sh {
        boolean nf(lej r3, int r4, int r5);
    }

    public interface wc {
        void lej(lej r3);
    }

    void a(nf r3);

    void b(InterfaceC0031lej r3);

    void c(wc r3);

    int cd();

    void d(com.bykv.vk.openvk.qam.qam.qam.nf r3);

    long dvi();

    void e(jdl r3);

    void f(qam r3);

    void g(Surface r3);

    void h(sh r3);

    void i(FileDescriptor r3);

    void j(no r3);

    PlaybackParams jdl();

    void lej(boolean r3);

    void mug();

    void nf(boolean r3);

    long nih();

    void no();

    void oe();

    void qam(long r3, int r4);

    void qam(SurfaceHolder r3);

    void qam(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3);

    void qam(String r3);

    void qam(boolean r3);

    void qgq();

    int qi();

    void sh(boolean r3);

    void wc();

    void xi();
}
