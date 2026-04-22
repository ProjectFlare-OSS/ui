package ads_mobile_sdk;

import android.content.Context;
import defpackage.aw3;
import defpackage.gr4;
import defpackage.mk5;
import defpackage.ow4;
import defpackage.tu4;
import defpackage.y44;
import defpackage.ye0;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tm0 extends vn0 {
    public final rh2 D;
    public final ow4 E;
    public ss0 F;
    public final defpackage.ku1 G;
    public final boolean H;
    public int I;
    public final boolean J;
    public final boolean K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm0(Context context, defpackage.kf0 kf0Var, ye0 ye0Var, defpackage.kf0 kf0Var2, cm0 cm0Var, tu4 tu4Var, String str, rh2 rh2Var, h1 h1Var, ow4 ow4Var, dr0 dr0Var, gr4 gr4Var, Optional optional) {
        super(context, kf0Var, ye0Var, kf0Var2, cm0Var, tu4Var, str, dr0Var, gr4Var, optional);
        context.getClass();
        kf0Var.getClass();
        ye0Var.getClass();
        kf0Var2.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        str.getClass();
        rh2Var.getClass();
        h1Var.getClass();
        ow4Var.getClass();
        dr0Var.getClass();
        gr4Var.getClass();
        optional.getClass();
        this.D = rh2Var;
        this.E = ow4Var;
        this.G = new aw3(new qm0(this));
        this.H = h1Var.D;
        this.I = h1Var.J;
        this.J = h1Var.M;
        this.K = h1Var.K;
    }

    @Override // ads_mobile_sdk.vn0
    public final void a(rr rrVar) {
        rrVar.getClass();
        defpackage.kf0 kf0Var = this.d;
        rm0 rm0Var = new rm0(this, rrVar, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(rm0Var, null), 2);
    }

    @Override // ads_mobile_sdk.vn0
    public final boolean f() {
        return this.K;
    }

    @Override // ads_mobile_sdk.vn0
    public final boolean h() {
        return this.J;
    }

    @Override // ads_mobile_sdk.vn0
    public final boolean i() {
        return this.H;
    }

    @Override // ads_mobile_sdk.vn0
    public final bs0 j() {
        return (bs0) this.G.getValue();
    }

    @Override // ads_mobile_sdk.vn0
    public final int k() {
        return this.I;
    }

    @Override // defpackage.dx4
    public final Object a(boolean z, tc0 tc0Var) throws Throwable {
        Object objA = a(z, (defpackage.ee0) tc0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public final void a(ss0 ss0Var) {
        ss0Var.getClass();
        this.F = ss0Var;
    }

    @Override // ads_mobile_sdk.vn0
    public final void a(int i) {
        this.I = i;
    }
}
