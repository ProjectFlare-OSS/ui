package ads_mobile_sdk;

import defpackage.sn4;
import defpackage.ud2;
import defpackage.wm4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ia0 implements wm4 {
    public final b80 a;
    public defpackage.h6 b;
    public defpackage.rr c;
    public rh2 d;
    public Boolean e;
    public Boolean f;
    public ud2 g;
    public defpackage.xd2 h;
    public Integer i;

    public ia0(b80 b80Var) {
        this.a = b80Var;
    }

    @Override // defpackage.wm4
    public final sn4 a() {
        defpackage.cf1.d(defpackage.h6.class, this.b);
        defpackage.cf1.d(defpackage.rr.class, this.c);
        defpackage.cf1.d(rh2.class, this.d);
        defpackage.cf1.d(Boolean.class, this.e);
        defpackage.cf1.d(Boolean.class, this.f);
        defpackage.cf1.d(ud2.class, this.g);
        defpackage.cf1.d(defpackage.xd2.class, this.h);
        defpackage.cf1.d(Integer.class, this.i);
        return new ja0(this.a, this.c, this.d, this.e, this.f, this.g, this.i);
    }

    @Override // defpackage.qo4
    public final Object b(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.qo4
    public final Object a(defpackage.h6 h6Var) {
        h6Var.getClass();
        this.b = h6Var;
        return this;
    }

    @Override // defpackage.qo4
    public final Object a(defpackage.rr rrVar) {
        rrVar.getClass();
        this.c = rrVar;
        return this;
    }

    @Override // defpackage.qo4
    public final Object a(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.wm4
    public final wm4 a(ud2 ud2Var) {
        ud2Var.getClass();
        this.g = ud2Var;
        return this;
    }

    @Override // defpackage.wm4
    public final wm4 a(defpackage.xd2 xd2Var) {
        xd2Var.getClass();
        this.h = xd2Var;
        return this;
    }

    @Override // defpackage.wm4
    public final wm4 a(int i) {
        this.i = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.qo4
    public final Object a(rh2 rh2Var) {
        this.d = rh2Var;
        return this;
    }
}
