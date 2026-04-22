package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class na4 extends h73 implements e91 {
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ View w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na4(View view, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = view;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        na4 na4Var = new na4(this.w, ee0Var);
        na4Var.v = obj;
        return na4Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((na4) create((ig3) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        int i = this.u;
        View view = this.w;
        lf0 lf0Var = lf0.a;
        if (i == 0) {
            wx4.L(obj);
            ig3 ig3Var = (ig3) this.v;
            this.v = ig3Var;
            this.u = 1;
            ig3Var.d(view, this);
            return lf0Var;
        }
        y44 y44Var = y44.a;
        if (i != 1) {
            if (i == 2) {
                wx4.L(obj);
                return y44Var;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ig3 ig3Var2 = (ig3) this.v;
        wx4.L(obj);
        if (view instanceof ViewGroup) {
            this.v = null;
            this.u = 2;
            ig3Var2.getClass();
            y14 y14Var = new y14(new p1(3, (ViewGroup) view));
            if (y14Var.b.hasNext()) {
                ig3Var2.c = y14Var;
                ig3Var2.a = 2;
                ig3Var2.d = this;
                obj2 = lf0Var;
            } else {
                obj2 = y44Var;
            }
            if (obj2 != lf0Var) {
                obj2 = y44Var;
            }
            if (obj2 == lf0Var) {
                return lf0Var;
            }
        }
        return y44Var;
    }
}
