package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.tm4;
import defpackage.xv4;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cb2 implements defpackage.j31 {
    public final /* synthetic */ ye0 a;
    public final /* synthetic */ xv4 b;

    public cb2(ye0 ye0Var, xv4 xv4Var) {
        this.a = ye0Var;
        this.b = xv4Var;
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, defpackage.ee0 ee0Var) throws Throwable {
        Object objP0;
        tm4 tm4Var = (tm4) obj;
        boolean z = tm4Var instanceof fb2;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        y44 y44Var = y44.a;
        if (!z) {
            return ((tm4Var instanceof eb2) && (objP0 = mk5.p0(this.a, new bb2(this.b, tm4Var, null), ee0Var)) == lf0Var) ? objP0 : y44Var;
        }
        Object objP02 = mk5.p0(this.a, new za2(this.b, tm4Var, null), ee0Var);
        return objP02 == lf0Var ? objP02 : y44Var;
    }
}
