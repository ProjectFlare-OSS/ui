package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.dv3;
import defpackage.q81;
import defpackage.v33;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ib1 extends dv3 implements q81 {
    public String a;
    public int b;
    public final /* synthetic */ defpackage.r33 c;
    public final /* synthetic */ tb1 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ v33 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib1(defpackage.r33 r33Var, tb1 tb1Var, String str, v33 v33Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.c = r33Var;
        this.d = tb1Var;
        this.e = str;
        this.f = v33Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new ib1(this.c, this.d, this.e, this.f, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((ib1) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        CharSequence charSequence;
        tb1 tb1Var;
        int i = this.b;
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        if (i == 0) {
            wx4.L(obj);
            if (!this.c.a) {
                long j = tb1.q;
                this.b = 1;
                if (defpackage.rx.t(j, this) != lf0Var) {
                }
            }
            return lf0Var;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = this.a;
                wx4.L(obj);
                return str2;
            }
            wx4.L(obj);
            str = (String) obj;
            if (!this.c.a && (charSequence = (CharSequence) this.f.a) != null && !bs3.U(charSequence) && str != null && !bs3.U(str)) {
                tb1Var = this.d;
                this.a = str;
                this.b = 3;
                if (tb1.a(tb1Var, str, this) != lf0Var) {
                    return lf0Var;
                }
            }
            return str;
        }
        wx4.L(obj);
        tb1 tb1Var2 = this.d;
        String str3 = this.e;
        this.b = 2;
        obj = tb1.b(tb1Var2, str3, this);
        if (obj != lf0Var) {
            str = (String) obj;
            if (!this.c.a) {
                tb1Var = this.d;
                this.a = str;
                this.b = 3;
                if (tb1.a(tb1Var, str, this) != lf0Var) {
                }
            }
            return str;
        }
        return lf0Var;
    }
}
