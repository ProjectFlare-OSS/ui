package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ml2 extends jg0 {
    public final e93 f;
    public final bf g;

    public ml2(e93 e93Var) {
        bf bfVarA;
        this.f = e93Var;
        if (vk5.u(e93Var)) {
            bfVarA = null;
        } else {
            bfVarA = cf.a();
            bf.a(bfVarA, e93Var);
        }
        this.g = bfVarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ml2) {
            return this.f.equals(((ml2) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // defpackage.jg0
    public final f23 o() {
        e93 e93Var = this.f;
        return new f23(e93Var.a, e93Var.b, e93Var.c, e93Var.d);
    }
}
