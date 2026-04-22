package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zc2 implements pz, kc4 {
    public final rz a;
    public final /* synthetic */ ad2 b;

    public zc2(ad2 ad2Var, rz rzVar) {
        this.b = ad2Var;
        this.a = rzVar;
    }

    @Override // defpackage.kc4
    public final void a(cf3 cf3Var, int i) {
        this.a.a(cf3Var, i);
    }

    @Override // defpackage.pz
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.pz
    public final n9 g(Object obj, f91 f91Var) {
        ad2 ad2Var = this.b;
        qz qzVar = new qz(ad2Var, this);
        n9 n9VarE = this.a.E((y44) obj, qzVar);
        if (n9VarE != null) {
            ad2.h.set(ad2Var, null);
        }
        return n9VarE;
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        return this.a.e;
    }

    @Override // defpackage.pz
    public final void k(Object obj, f91 f91Var) throws jp0 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ad2.h;
        ad2 ad2Var = this.b;
        atomicReferenceFieldUpdater.set(ad2Var, null);
        h hVar = new h(ad2Var, this);
        rz rzVar = this.a;
        rzVar.B((y44) obj, rzVar.c, new qz(0, hVar));
    }

    @Override // defpackage.pz
    public final void m(Object obj) throws jp0 {
        this.a.m(obj);
    }

    @Override // defpackage.ee0
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
