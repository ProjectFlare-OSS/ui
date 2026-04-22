package ads_mobile_sdk;

import defpackage.bt4;
import defpackage.bu4;
import defpackage.iu4;
import defpackage.lv4;
import defpackage.mk4;
import defpackage.s82;
import defpackage.xm4;
import defpackage.xt4;
import defpackage.ym4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fh1 implements xt4 {
    public final mk4 a;
    public final bu4 b;
    public final bt4 c;

    public fh1(bu4 bu4Var, bt4 bt4Var, mk4 mk4Var) {
        this.b = bu4Var;
        bt4Var.getClass();
        this.c = bt4Var;
        this.a = mk4Var;
    }

    @Override // defpackage.xt4
    public final ro0 a() {
        mk4 mk4Var = this.a;
        if (mk4Var instanceof ro0) {
            return (ro0) ((ro0) mk4Var).a(4, (ro0) null);
        }
        po0 po0Var = (po0) ((ro0) mk4Var).a(5, (ro0) null);
        boolean zJ = po0Var.b.j();
        ro0 ro0Var = po0Var.b;
        if (!zJ) {
            return ro0Var;
        }
        ro0Var.k();
        return po0Var.b;
    }

    @Override // defpackage.xt4
    public final int b(Object obj) {
        ((lv4) this.b).getClass();
        s63 s63Var = ((ro0) obj).b;
        int i = s63Var.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < s63Var.a; i2++) {
            int i3 = s63Var.b[i2] >>> 3;
            iA += is.a((go) s63Var.c[i2]) + is.h(3) + is.i(i3) + is.h(2) + (is.h(1) * 2);
        }
        s63Var.d = iA;
        return iA;
    }

    @Override // defpackage.xt4
    public final void c(Object obj) {
        ((lv4) this.b).getClass();
        s63 s63Var = ((ro0) obj).b;
        if (s63Var.e) {
            s63Var.e = false;
        }
        ((iu4) this.c).getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.xt4
    public final int d(Object obj) {
        ((lv4) this.b).getClass();
        return ((ro0) obj).b.hashCode();
    }

    @Override // defpackage.xt4
    public final void a(Object obj, ym4 ym4Var, oh0 oh0Var) {
        bu4 bu4Var = this.b;
        bt4 bt4Var = this.c;
        bu4Var.a(obj);
        ((iu4) bt4Var).getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.xt4
    public final void a(Object obj, Object obj2) {
        rm2.a(this.b, obj, obj2);
    }

    @Override // defpackage.xt4
    public final void a(Object obj, byte[] bArr, int i, int i2, yh yhVar) {
        ro0 ro0Var = (ro0) obj;
        if (ro0Var.b == s63.f) {
            ro0Var.b = s63.b();
        }
        throw s82.n(obj);
    }

    @Override // defpackage.xt4
    public final boolean a(Object obj) {
        ((iu4) this.c).getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.xt4
    public final void a(Object obj, xm4 xm4Var) {
        ((iu4) this.c).getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.xt4
    public final boolean b(Object obj, Object obj2) {
        ((lv4) this.b).getClass();
        s63 s63Var = ((ro0) obj).b;
        ((lv4) this.b).getClass();
        return s63Var.equals(((ro0) obj2).b);
    }
}
