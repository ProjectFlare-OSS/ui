package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp extends hp1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(jp.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;
    public final rz e;
    public vp0 f;
    public final /* synthetic */ lp g;

    public jp(lp lpVar, rz rzVar) {
        this.g = lpVar;
        this.e = rzVar;
    }

    @Override // defpackage.hp1
    public final boolean k() {
        return false;
    }

    @Override // defpackage.hp1
    public final void l(Throwable th) throws jp0 {
        rz rzVar = this.e;
        if (th != null) {
            n9 n9VarE = rzVar.E(new w70(th, false), null);
            if (n9VarE != null) {
                rzVar.m(n9VarE);
                kp kpVar = (kp) h.get(this);
                if (kpVar != null) {
                    kpVar.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = lp.b;
        lp lpVar = this.g;
        if (atomicIntegerFieldUpdater.decrementAndGet(lpVar) == 0) {
            ym0[] ym0VarArr = lpVar.a;
            ArrayList arrayList = new ArrayList(ym0VarArr.length);
            for (ym0 ym0Var : ym0VarArr) {
                arrayList.add(ym0Var.e());
            }
            rzVar.resumeWith(arrayList);
        }
    }
}
