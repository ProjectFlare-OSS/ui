package defpackage;

import android.view.View;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zy3 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy3(int i, ee0 ee0Var, pd2 pd2Var, yl3 yl3Var) {
        super(2, ee0Var);
        this.t = 0;
        this.v = yl3Var;
        this.w = pd2Var;
        this.u = i;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.w;
        switch (i) {
            case 0:
                yl3 yl3Var = (yl3) this.v;
                return new zy3(this.u, ee0Var, (pd2) obj2, yl3Var);
            case 1:
                return new zy3((n34) this.v, (o81) obj2, ee0Var, 1);
            case 2:
                zy3 zy3Var = new zy3((j31) obj2, ee0Var);
                zy3Var.v = obj;
                return zy3Var;
            case 3:
                return new zy3((p70) this.v, (o81) obj2, ee0Var, 3);
            case 4:
                return new zy3((jc4) this.v, (dt) obj2, ee0Var, 4);
            case 5:
                return new zy3((d23) this.v, (View) obj2, ee0Var, 5);
            default:
                return new zy3((xq3) this.v, (ga2) obj2, ee0Var, 6);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                ((zy3) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 1:
                return ((zy3) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 2:
                return ((zy3) create(obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 3:
                return ((zy3) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 4:
                return ((zy3) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 5:
                return ((zy3) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            default:
                ((zy3) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return lf0.a;
        }
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        o81 o81Var;
        int i = this.t;
        y44 y44Var = y44.a;
        lf0 lf0Var = lf0.a;
        Object obj2 = this.w;
        ee0 ee0Var = null;
        int i2 = 1;
        switch (i) {
            case 0:
                wx4.L(obj);
                it3 it3Var = (it3) ((yl3) this.v).m;
                if (it3Var != null) {
                    it3Var.d0((pd2) obj2, this.u);
                }
                return y44Var;
            case 1:
                o81Var = (o81) obj2;
                int i3 = this.u;
                try {
                    if (i3 == 0) {
                        wx4.L(obj);
                        n34 n34Var = (n34) this.v;
                        this.u = 1;
                        obj = n34.b(n34Var, this);
                        if (obj == lf0Var) {
                            return lf0Var;
                        }
                    } else {
                        if (i3 != 1) {
                            xw.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wx4.L(obj);
                    }
                    return y44Var;
                } finally {
                    o81Var.invoke();
                }
            case 2:
                int i4 = this.u;
                if (i4 == 0) {
                    wx4.L(obj);
                    Object obj3 = this.v;
                    this.u = 1;
                    return ((j31) obj2).emit(obj3, this) == lf0Var ? lf0Var : y44Var;
                }
                if (i4 == 1) {
                    wx4.L(obj);
                    return y44Var;
                }
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i5 = this.u;
                if (i5 == 0) {
                    wx4.L(obj);
                    p70 p70Var = (p70) this.v;
                    this.u = 1;
                    if (p70Var.d(this) == lf0Var) {
                        return lf0Var;
                    }
                } else {
                    if (i5 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                }
                o81Var = (o81) obj2;
                return y44Var;
            case 4:
                dt dtVar = (dt) obj2;
                jc4 jc4Var = (jc4) this.v;
                int i6 = this.u;
                if (i6 != 0) {
                    if (i6 == 1) {
                        wx4.L(obj);
                        return y44Var;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
                Object obj4 = ((st) jc4Var.a.b).h.get(dtVar.a);
                obj4.getClass();
                w31 w31Var = new w31(4, dtVar, jc4Var);
                this.u = 1;
                Object objCollect = ((i31) obj4).collect(new jt(w31Var, i2), this);
                if (objCollect != lf0Var) {
                    objCollect = y44Var;
                }
                return objCollect == lf0Var ? lf0Var : y44Var;
            case 5:
                d23 d23Var = (d23) this.v;
                View view = (View) obj2;
                int i7 = this.u;
                try {
                    if (i7 == 0) {
                        wx4.L(obj);
                        this.u = 1;
                        Object objQ = ow.q(d23Var.u, new rk0(2, ee0Var, i2), this);
                        if (objQ != lf0Var) {
                            objQ = y44Var;
                        }
                        if (objQ == lf0Var) {
                            return lf0Var;
                        }
                    } else {
                        if (i7 != 1) {
                            xw.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wx4.L(obj);
                    }
                    if (jf4.b(view) != d23Var) {
                        return y44Var;
                    }
                    view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    return y44Var;
                } finally {
                    if (jf4.b(view) == d23Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                }
            default:
                int i8 = this.u;
                if (i8 == 0) {
                    wx4.L(obj);
                    xq3 xq3Var = (xq3) this.v;
                    xk0 xk0Var = new xk0(3, (ga2) obj2);
                    this.u = 1;
                    if (xq3Var.collect(xk0Var, this) == lf0Var) {
                        return lf0Var;
                    }
                } else {
                    if (i8 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wx4.L(obj);
                }
                throw new x70();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy3(j31 j31Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.t = 2;
        this.w = j31Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy3(Object obj, Object obj2, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = obj;
        this.w = obj2;
    }
}
