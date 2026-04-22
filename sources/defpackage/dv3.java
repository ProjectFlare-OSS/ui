package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv3 extends ge0 implements o91 {
    private final int arity;

    public dv3(int i, ee0 ee0Var) {
        super(ee0Var);
        this.arity = i;
    }

    @Override // defpackage.o91
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.yq
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x33.a.getClass();
        return y33.a(this);
    }
}
