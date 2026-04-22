package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class gp1 extends lp1 implements t70 {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp1(ep1 ep1Var) {
        super(true);
        boolean z = true;
        I(ep1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lp1.b;
        p20 p20Var = (p20) atomicReferenceFieldUpdater.get(this);
        q20 q20Var = p20Var instanceof q20 ? (q20) p20Var : null;
        if (q20Var == null) {
            z = false;
            break;
        }
        lp1 lp1VarJ = q20Var.j();
        while (!lp1VarJ.D()) {
            p20 p20Var2 = (p20) atomicReferenceFieldUpdater.get(lp1VarJ);
            q20 q20Var2 = p20Var2 instanceof q20 ? (q20) p20Var2 : null;
            if (q20Var2 == null) {
                z = false;
                break;
            }
            lp1VarJ = q20Var2.j();
        }
        this.c = z;
    }

    @Override // defpackage.lp1
    public final boolean D() {
        return this.c;
    }

    @Override // defpackage.lp1
    public final boolean E() {
        return true;
    }

    public final boolean a0() {
        return N(y44.a);
    }
}
