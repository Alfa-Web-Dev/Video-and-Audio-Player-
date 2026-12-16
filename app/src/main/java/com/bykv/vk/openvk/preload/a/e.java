package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes2.dex */
public interface e {

    public static class a implements e {
        public a() {
        }

        @Override // com.bykv.vk.openvk.preload.a.e
        public final <T> T a(Class<T> r3) {
            return r3.newInstance();
        L4:
            e = move-exception;
            throw new RuntimeException(e);
        }
    }

    <T> T a(Class<T> r3);
}
