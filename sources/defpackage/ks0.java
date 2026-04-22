package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ks0 extends xy2 {
    public final lo3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(o81 o81Var) {
        super(o81Var);
        ke1 ke1Var = ke1.s;
        this.b = ke1Var;
    }

    @Override // defpackage.xy2
    public final zh a(Object obj) {
        return new zh(this, obj, obj == null, this.b, true);
    }
}
