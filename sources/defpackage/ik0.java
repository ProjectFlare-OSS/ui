package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ik0 extends dv3 implements q81 {
    public final /* synthetic */ int t;
    public int u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik0(Object obj, ee0 ee0Var, int i) {
        super(1, ee0Var);
        this.t = i;
        this.v = obj;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.t;
        y44 y44Var = y44.a;
        Object obj2 = this.v;
        ee0 ee0Var = (ee0) obj;
        switch (i) {
            case 0:
                return new ik0((yj3) obj2, ee0Var, 0).invokeSuspend(y44Var);
            default:
                return new ik0((dl0) obj2, ee0Var, 1).invokeSuspend(y44Var);
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        Context context;
        int i = this.t;
        Object obj2 = this.v;
        lf0 lf0Var = lf0.a;
        switch (i) {
            case 0:
                int i2 = this.u;
                y44 y44Var = y44.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        wx4.L(obj);
                        return y44Var;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
                yj3 yj3Var = (yj3) obj2;
                this.u = 1;
                SharedPreferences.Editor editorEdit = ((SharedPreferences) yj3Var.e.getValue()).edit();
                Set set = yj3Var.f;
                if (set == null) {
                    editorEdit.clear();
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        editorEdit.remove((String) it.next());
                    }
                }
                if (!editorEdit.commit()) {
                    zz0.j("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) yj3Var.e.getValue()).getAll().isEmpty() && (context = yj3Var.c) != null) {
                    wj3.a(context, yj3Var.d);
                }
                if (set != null) {
                    set.clear();
                }
                if (y44Var == lf0Var) {
                    return lf0Var;
                }
                return y44Var;
            default:
                int i3 = this.u;
                if (i3 == 0) {
                    wx4.L(obj);
                    this.u = 1;
                    Object objInvoke = ((dl0) obj2).invoke(this);
                    return objInvoke == lf0Var ? lf0Var : objInvoke;
                }
                if (i3 == 1) {
                    wx4.L(obj);
                    return obj;
                }
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
