package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public interface DescriptorRendererOptions {

    public static final class DefaultImpls {
        public static boolean a(DescriptorRendererOptions r3) {
            return r3.d().h();
        }

        public static boolean b(DescriptorRendererOptions r3) {
            return r3.d().i();
        }
    }

    void a(ParameterNameRenderingPolicy r3);

    boolean b();

    Set c();

    AnnotationArgumentsRenderingPolicy d();

    void e(Set r3);

    void f(Set r3);

    void g(boolean r3);

    boolean getDebugMode();

    void h(boolean r3);

    void i(boolean r3);

    void j(boolean r3);

    void k(boolean r3);

    void l(boolean r3);

    void m(RenderingFormat r3);

    void n(AnnotationArgumentsRenderingPolicy r3);

    void o(ClassifierNamePolicy r3);

    void p(boolean r3);

    void setDebugMode(boolean r3);
}
