package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d35 extends k35 {
    public final transient k35 e;

    public d35(k35 k35Var) {
        super(0);
        this.e = k35Var;
    }

    @Override // defpackage.k35, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.e.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        k35 k35Var = this.e;
        w22.C(i, k35Var.size());
        return k35Var.get((k35Var.size() - 1) - i);
    }

    @Override // defpackage.k35, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.e.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (r1.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.k35, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.e.indexOf(obj);
        if (iIndexOf >= 0) {
            return (r1.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // defpackage.k35
    public final k35 p() {
        return this.e;
    }

    @Override // defpackage.k35, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final k35 subList(int i, int i2) {
        k35 k35Var = this.e;
        w22.E(i, i2, k35Var.size());
        return k35Var.subList(k35Var.size() - i2, k35Var.size() - i).p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e.size();
    }
}
