package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class td3 extends j0 implements mf0 {
    public final ee0 d;

    public td3(ee0 ee0Var, ye0 ye0Var) {
        super(ye0Var, true);
        this.d = ee0Var;
    }

    @Override // defpackage.lp1
    public final boolean L() {
        return true;
    }

    public void d0() {
    }

    @Override // defpackage.mf0
    public final mf0 getCallerFrame() {
        ee0 ee0Var = this.d;
        if (ee0Var instanceof mf0) {
            return (mf0) ee0Var;
        }
        return null;
    }

    @Override // defpackage.lp1
    public void o(Object obj) throws jp0 {
        z34.M(y25.t(this.d), a74.A(obj));
    }

    @Override // defpackage.lp1
    public void r(Object obj) {
        this.d.resumeWith(a74.A(obj));
    }
}
