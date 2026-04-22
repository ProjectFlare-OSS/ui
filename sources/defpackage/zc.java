package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zc extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ ed j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc(ed edVar, int i) {
        super(1);
        this.i = i;
        this.j = edVar;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.i;
        y44 y44Var = y44.a;
        ed edVar = this.j;
        switch (i) {
            case 0:
                int i2 = ((k41) obj).a;
                xa0 xa0Var = (xa0) edVar.getFocusOwner();
                ed edVar2 = (ed) xa0Var.a;
                v33 v33Var = new v33();
                v33Var.a = Boolean.FALSE;
                v41 v41VarL = xa0Var.l();
                Boolean boolK = xa0Var.k(i2, edVar2.getEmbeddedViewFocusRect(), new q41(v33Var, i2));
                if ((!um1.d(boolK, Boolean.TRUE) || v41VarL == xa0Var.l()) && boolK != null && v33Var.a != null && boolK.booleanValue()) {
                    ((Boolean) v33Var.a).getClass();
                }
                break;
            default:
                o81 o81Var = (o81) obj;
                edVar.getUncaughtExceptionHandler$ui();
                Handler handler = edVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = edVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new w5(1, o81Var));
                    }
                } else {
                    o81Var.invoke();
                }
                break;
        }
        return y44Var;
    }
}
