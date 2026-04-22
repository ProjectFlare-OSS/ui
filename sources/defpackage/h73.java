package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h73 extends g73 implements o91 {
    public final int t;

    public h73(int i, ee0 ee0Var) {
        super(ee0Var);
        this.t = i;
    }

    @Override // defpackage.o91
    public final int getArity() {
        return this.t;
    }

    @Override // defpackage.yq
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x33.a.getClass();
        return y33.a(this);
    }
}
