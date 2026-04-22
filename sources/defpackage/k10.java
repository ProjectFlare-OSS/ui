package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k10 extends l10 {
    private volatile /* synthetic */ int consumed$volatile;
    public final j10 d;

    static {
        AtomicIntegerFieldUpdater.newUpdater(k10.class, "consumed$volatile");
    }

    public /* synthetic */ k10(j10 j10Var) {
        this(j10Var, zv0.a, -3, gx.a);
    }

    @Override // defpackage.l10
    public final String b() {
        return "channel=" + this.d;
    }

    @Override // defpackage.l10, defpackage.i31
    public final Object collect(j31 j31Var, ee0 ee0Var) throws Throwable {
        int i = this.b;
        lf0 lf0Var = lf0.a;
        if (i == -3) {
            Object objU = rx.u(j31Var, this.d, false, ee0Var);
            if (objU == lf0Var) {
                return objU;
            }
        } else {
            Object objCollect = super.collect(j31Var, ee0Var);
            if (objCollect == lf0Var) {
                return objCollect;
            }
        }
        return y44.a;
    }

    @Override // defpackage.l10
    public final Object e(tx2 tx2Var, i5 i5Var) throws Throwable {
        Object objU = rx.u(new gg3(tx2Var), this.d, false, i5Var);
        return objU == lf0.a ? objU : y44.a;
    }

    @Override // defpackage.l10
    public final l10 f(ye0 ye0Var, int i, gx gxVar) {
        return new k10(this.d, ye0Var, i, gxVar);
    }

    @Override // defpackage.l10
    public final i31 g() {
        return new k10(this.d);
    }

    @Override // defpackage.l10
    public final j10 h(kf0 kf0Var) {
        return this.b == -3 ? this.d : super.h(kf0Var);
    }

    public k10(j10 j10Var, ye0 ye0Var, int i, gx gxVar) {
        super(ye0Var, i, gxVar);
        this.d = j10Var;
    }
}
