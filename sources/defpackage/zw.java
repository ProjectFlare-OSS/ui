package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zw implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zw(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        long j;
        switch (this.a) {
            case 0:
                ((sz) this.b).cancel();
                return y44.a;
            case 1:
                do3 do3Var = (do3) obj;
                synchronized (fo3.c) {
                    j = fo3.e;
                    fo3.e = 1 + j;
                }
                return new j13(j, do3Var, (q81) this.b);
            default:
                rz rzVar = (rz) this.b;
                y44 y44Var = y44.a;
                rzVar.resumeWith(y44Var);
                return y44Var;
        }
    }
}
