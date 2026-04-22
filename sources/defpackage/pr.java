package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pr implements jr0, kr, vr1 {
    public float A;
    public BlurMaskFilter B;
    public kt1 C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final kt1 d = new kt1(1, 0);
    public final kt1 e;
    public final kt1 f;
    public final kt1 g;
    public final kt1 h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final u12 o;
    public final pt1 p;
    public final bk1 q;
    public final w21 r;
    public pr s;
    public pr t;
    public List u;
    public final ArrayList v;
    public final v14 w;
    public boolean x;
    public boolean y;
    public kt1 z;

    public pr(u12 u12Var, pt1 pt1Var) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new kt1(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new kt1(mode2);
        kt1 kt1Var = new kt1(1, 0);
        this.g = kt1Var;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        kt1 kt1Var2 = new kt1();
        kt1Var2.setXfermode(new PorterDuffXfermode(mode3));
        this.h = kt1Var2;
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.o = u12Var;
        this.p = pt1Var;
        List list = pt1Var.h;
        int i = 3;
        if (pt1Var.u == 3) {
            kt1Var.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            kt1Var.setXfermode(new PorterDuffXfermode(mode));
        }
        kg kgVar = pt1Var.i;
        kgVar.getClass();
        v14 v14Var = new v14(kgVar);
        this.w = v14Var;
        v14Var.b(this);
        if (list != null && !list.isEmpty()) {
            bk1 bk1Var = new bk1(list);
            this.q = bk1Var;
            ArrayList arrayList = (ArrayList) bk1Var.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((or) obj).a(this);
            }
            ArrayList arrayList2 = (ArrayList) this.q.c;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                or orVar = (or) obj2;
                f(orVar);
                orVar.a(this);
            }
        }
        pt1 pt1Var2 = this.p;
        if (pt1Var2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        w21 w21Var = new w21(pt1Var2.t);
        this.r = w21Var;
        w21Var.b = true;
        w21Var.a(new u14(i, this));
        boolean z = ((Float) this.r.e()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        f(this.r);
    }

    @Override // defpackage.kr
    public final void a() {
        this.o.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
    }

    public void c(xg0 xg0Var, Object obj) {
        this.w.c(xg0Var, obj);
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        pr prVar = this.s;
        pt1 pt1Var = this.p;
        if (prVar != null) {
            String str = prVar.p.c;
            ur1 ur1Var3 = new ur1(ur1Var2);
            ur1Var3.a.add(str);
            if (ur1Var.a(i, this.s.p.c)) {
                pr prVar2 = this.s;
                ur1 ur1Var4 = new ur1(ur1Var3);
                ur1Var4.b = prVar2;
                arrayList.add(ur1Var4);
            }
            if (ur1Var.c(i, this.s.p.c) && ur1Var.d(i, pt1Var.c)) {
                this.s.p(ur1Var, ur1Var.b(i, this.s.p.c) + i, arrayList, ur1Var3);
            }
        }
        String str2 = pt1Var.c;
        String str3 = pt1Var.c;
        if (ur1Var.c(i, str2)) {
            if (!"__container".equals(str3)) {
                ur1 ur1Var5 = new ur1(ur1Var2);
                ur1Var5.a.add(str3);
                if (ur1Var.a(i, str3)) {
                    ur1 ur1Var6 = new ur1(ur1Var5);
                    ur1Var6.b = this;
                    arrayList.add(ur1Var6);
                }
                ur1Var2 = ur1Var5;
            }
            if (ur1Var.d(i, str3)) {
                p(ur1Var, ur1Var.b(i, str3) + i, arrayList, ur1Var2);
            }
        }
    }

    @Override // defpackage.jr0
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((pr) this.u.get(size)).w.e());
                }
            } else {
                pr prVar = this.t;
                if (prVar != null) {
                    matrix2.preConcat(prVar.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    public final void f(or orVar) {
        if (orVar == null) {
            return;
        }
        this.v.add(orVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0116  */
    @Override // defpackage.jr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(android.graphics.Canvas r22, android.graphics.Matrix r23, int r24, defpackage.wr0 r25) {
        /*
            Method dump skipped, instruction units count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pr.h(android.graphics.Canvas, android.graphics.Matrix, int, wr0):void");
    }

    public final void i() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (pr prVar = this.t; prVar != null; prVar = prVar.t) {
            this.u.add(prVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i, wr0 wr0Var);

    public b93 l() {
        return this.p.w;
    }

    public final boolean m() {
        bk1 bk1Var = this.q;
        return (bk1Var == null || ((ArrayList) bk1Var.b).isEmpty()) ? false : true;
    }

    public final void n() {
        nr2 nr2Var = this.o.a.a;
        String str = this.p.c;
        HashMap map = nr2Var.c;
        if (nr2Var.a) {
            o52 o52Var = (o52) map.get(str);
            if (o52Var == null) {
                o52Var = new o52();
                map.put(str, o52Var);
            }
            int i = o52Var.a + 1;
            o52Var.a = i;
            if (i == Integer.MAX_VALUE) {
                o52Var.a = i / 2;
            }
            if (str.equals("__container")) {
                am amVar = nr2Var.b;
                amVar.getClass();
                tl tlVar = new tl(amVar);
                if (tlVar.hasNext()) {
                    tlVar.next().getClass();
                    ki4.p();
                }
            }
        }
    }

    public final void o(or orVar) {
        this.v.remove(orVar);
    }

    public void p(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
    }

    public void q(boolean z) {
        if (z && this.z == null) {
            this.z = new kt1();
        }
        this.y = z;
    }

    public void r(float f) {
        v14 v14Var = this.w;
        or orVar = v14Var.p;
        if (orVar != null) {
            orVar.i(f);
        }
        or orVar2 = v14Var.v;
        if (orVar2 != null) {
            orVar2.i(f);
        }
        or orVar3 = v14Var.w;
        if (orVar3 != null) {
            orVar3.i(f);
        }
        or orVar4 = v14Var.l;
        if (orVar4 != null) {
            orVar4.i(f);
        }
        or orVar5 = v14Var.m;
        if (orVar5 != null) {
            orVar5.i(f);
        }
        or orVar6 = v14Var.n;
        if (orVar6 != null) {
            orVar6.i(f);
        }
        or orVar7 = v14Var.o;
        if (orVar7 != null) {
            orVar7.i(f);
        }
        w21 w21Var = v14Var.q;
        if (w21Var != null) {
            w21Var.i(f);
        }
        w21 w21Var2 = v14Var.r;
        if (w21Var2 != null) {
            w21Var2.i(f);
        }
        w21 w21Var3 = v14Var.s;
        if (w21Var3 != null) {
            w21Var3.i(f);
        }
        w21 w21Var4 = v14Var.t;
        if (w21Var4 != null) {
            w21Var4.i(f);
        }
        w21 w21Var5 = v14Var.u;
        if (w21Var5 != null) {
            w21Var5.i(f);
        }
        int i = 0;
        bk1 bk1Var = this.q;
        if (bk1Var != null) {
            ArrayList arrayList = (ArrayList) bk1Var.b;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((or) arrayList.get(i2)).i(f);
            }
        }
        w21 w21Var6 = this.r;
        if (w21Var6 != null) {
            w21Var6.i(f);
        }
        pr prVar = this.s;
        if (prVar != null) {
            prVar.r(f);
        }
        while (true) {
            ArrayList arrayList2 = this.v;
            if (i >= arrayList2.size()) {
                return;
            }
            ((or) arrayList2.get(i)).i(f);
            i++;
        }
    }
}
