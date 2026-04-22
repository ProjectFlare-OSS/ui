package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fh1 extends gh1 {
    public final yy d;
    public final boolean e;

    public fh1(g63 g63Var, sh2 sh2Var, je0 je0Var, yy yyVar, boolean z) {
        super(g63Var, sh2Var, je0Var);
        this.d = yyVar;
        this.e = z;
    }

    @Override // defpackage.gh1
    public final Object a(qh2 qh2Var, Object[] objArr) throws Throwable {
        vy vyVar = (vy) this.d.h(qh2Var);
        ee0 ee0Var = (ee0) objArr[objArr.length - 1];
        try {
            try {
                if (!this.e) {
                    return qg0.g(vyVar, ee0Var);
                }
                try {
                    vyVar.getClass();
                    return qg0.h(vyVar, ee0Var);
                } catch (LinkageError e) {
                    throw e;
                } catch (ThreadDeath e2) {
                    throw e2;
                }
            } catch (LinkageError | ThreadDeath | VirtualMachineError e3) {
                throw e3;
            }
        } catch (Throwable th) {
            qg0.M(th, ee0Var);
            return lf0.a;
        }
    }
}
