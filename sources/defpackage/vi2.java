package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vi2 extends q91 implements f91 {
    public static final vi2 a = new vi2(3, wi2.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        wi2 wi2Var = (wi2) obj;
        hf3 hf3Var = (hf3) obj2;
        long j = wi2Var.a;
        y44 y44Var = y44.a;
        if (j <= 0) {
            hf3Var.e = y44Var;
            return y44Var;
        }
        ma maVar = new ma(24, hf3Var, wi2Var);
        hf3Var.getClass();
        ye0 ye0Var = hf3Var.a;
        hf3Var.c = rx.x(ye0Var).u(j, maVar, ye0Var);
        return y44Var;
    }
}
