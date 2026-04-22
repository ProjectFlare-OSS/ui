package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.q81;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class am {
    public final cm0 a;
    public final ye0 b;

    public am(cm0 cm0Var, ye0 ye0Var) {
        cm0Var.getClass();
        ye0Var.getClass();
        this.a = cm0Var;
        this.b = ye0Var;
    }

    public final Object a(q81 q81Var, defpackage.ge0 ge0Var) {
        cm0 cm0Var = this.a;
        cm0Var.getClass();
        return ((Boolean) cm0Var.a("gads:call_all_methods_on_ui_thread:enabled", Boolean.FALSE, vl.b)).booleanValue() ? mk5.p0(this.b, new zl(q81Var, null), ge0Var) : q81Var.invoke(ge0Var);
    }
}
