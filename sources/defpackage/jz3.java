package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jz3 {
    public static final ThreadLocal a = new ThreadLocal();

    public static kx0 a() {
        ThreadLocal threadLocal = a;
        kx0 kx0Var = (kx0) threadLocal.get();
        if (kx0Var != null) {
            return kx0Var;
        }
        gu guVar = new gu(Thread.currentThread());
        threadLocal.set(guVar);
        return guVar;
    }
}
