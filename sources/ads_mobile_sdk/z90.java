package ads_mobile_sdk;

import defpackage.qo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z90 implements qo4 {
    public final b80 a;
    public defpackage.h6 b;
    public defpackage.rr c;
    public rh2 d;
    public Boolean e;
    public Boolean f;
    public defpackage.mq g;
    public defpackage.lq h;

    public z90(b80 b80Var) {
        this.a = b80Var;
    }

    @Override // defpackage.qo4
    public final Object a(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    public final aa0 b() {
        defpackage.cf1.d(defpackage.h6.class, this.b);
        defpackage.cf1.d(defpackage.rr.class, this.c);
        defpackage.cf1.d(rh2.class, this.d);
        defpackage.cf1.d(Boolean.class, this.e);
        defpackage.cf1.d(Boolean.class, this.f);
        defpackage.cf1.d(defpackage.mq.class, this.g);
        defpackage.cf1.d(defpackage.lq.class, this.h);
        return new aa0(this.a, this.c, this.d, this.e, this.f, this.h);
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
    public final Object a(rh2 rh2Var) {
        throw null;
    }

    @Override // defpackage.qo4
    public final Object b(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }
}
