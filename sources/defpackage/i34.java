package defpackage;

import android.database.SQLException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i34 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ n34 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i34(n34 n34Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.w = n34Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        n34 n34Var = this.w;
        switch (i) {
            case 0:
                i34 i34Var = new i34(n34Var, ee0Var, 0);
                i34Var.v = obj;
                return i34Var;
            default:
                i34 i34Var2 = new i34(n34Var, ee0Var, 1);
                i34Var2.v = obj;
                return i34Var2;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return ((i34) create((oq2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            default:
                return ((i34) create((s14) obj, (ee0) obj2)).invokeSuspend(y44Var);
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        s14 s14Var;
        int i = this.t;
        n34 n34Var = this.w;
        lf0 lf0Var = lf0.a;
        ee0 ee0Var = null;
        switch (i) {
            case 0:
                int i2 = this.u;
                if (i2 != 0) {
                    if (i2 == 1) {
                        wx4.L(obj);
                        return obj;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
                oq2 oq2Var = (oq2) this.v;
                this.u = 1;
                Object objA = n34.a(n34Var, oq2Var, this);
                return objA == lf0Var ? lf0Var : objA;
            default:
                int i3 = this.u;
                try {
                    if (i3 == 0) {
                        wx4.L(obj);
                        s14Var = (s14) this.v;
                        this.v = s14Var;
                        this.u = 1;
                        obj = s14Var.b(this);
                        if (obj == lf0Var) {
                            return lf0Var;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                wx4.L(obj);
                                return (Set) obj;
                            }
                            xw.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        s14Var = (s14) this.v;
                        wx4.L(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        r14 r14Var = r14.b;
                        i34 i34Var = new i34(n34Var, ee0Var, 0);
                        this.v = null;
                        this.u = 2;
                        obj = s14Var.a(r14Var, i34Var, this);
                        if (obj == lf0Var) {
                            return lf0Var;
                        }
                        return (Set) obj;
                    }
                } catch (SQLException unused) {
                }
                return gw0.a;
        }
    }
}
