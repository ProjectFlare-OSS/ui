package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as implements kr, wr1, jr0 {
    public final u12 e;
    public final pr f;
    public final float[] h;
    public final kt1 i;
    public final w21 j;
    public final x50 k;
    public final ArrayList l;
    public final w21 m;
    public v74 n;
    public or o;
    public float p;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public as(u12 u12Var, pr prVar, Paint.Cap cap, Paint.Join join, float f, cg cgVar, dg dgVar, ArrayList arrayList, dg dgVar2) {
        kt1 kt1Var = new kt1(1, 0);
        this.i = kt1Var;
        this.p = 0.0f;
        this.e = u12Var;
        this.f = prVar;
        kt1Var.setStyle(Paint.Style.STROKE);
        kt1Var.setStrokeCap(cap);
        kt1Var.setStrokeJoin(join);
        kt1Var.setStrokeMiter(f);
        this.k = (x50) cgVar.g();
        this.j = dgVar.g();
        if (dgVar2 == null) {
            this.m = null;
        } else {
            this.m = dgVar2.g();
        }
        this.l = new ArrayList(arrayList.size());
        this.h = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            this.l.add(((dg) arrayList.get(i)).g());
        }
        prVar.f(this.k);
        prVar.f(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            prVar.f((or) this.l.get(i2));
        }
        w21 w21Var = this.m;
        if (w21Var != null) {
            prVar.f(w21Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((or) this.l.get(i3)).a(this);
        }
        w21 w21Var2 = this.m;
        if (w21Var2 != null) {
            w21Var2.a(this);
        }
        if (prVar.l() != null) {
            w21 w21VarG = ((dg) prVar.l().b).g();
            this.o = w21VarG;
            w21VarG.a(this);
            prVar.f(this.o);
        }
    }

    @Override // defpackage.kr
    public final void a() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // defpackage.md0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        La:
            r3 = 2
            if (r0 < 0) goto L21
            java.lang.Object r4 = r8.get(r0)
            md0 r4 = (defpackage.md0) r4
            boolean r5 = r4 instanceof defpackage.o34
            if (r5 == 0) goto L1e
            o34 r4 = (defpackage.o34) r4
            int r5 = r4.c
            if (r5 != r3) goto L1e
            r2 = r4
        L1e:
            int r0 = r0 + (-1)
            goto La
        L21:
            if (r2 == 0) goto L26
            r2.c(r7)
        L26:
            int r8 = r9.size()
            int r8 = r8 + (-1)
        L2c:
            java.util.ArrayList r0 = r7.g
            if (r8 < 0) goto L65
            java.lang.Object r4 = r9.get(r8)
            md0 r4 = (defpackage.md0) r4
            boolean r5 = r4 instanceof defpackage.o34
            if (r5 == 0) goto L50
            r5 = r4
            o34 r5 = (defpackage.o34) r5
            int r6 = r5.c
            if (r6 != r3) goto L50
            if (r1 == 0) goto L46
            r0.add(r1)
        L46:
            zr r0 = new zr
            r0.<init>(r5)
            r5.c(r7)
            r1 = r0
            goto L62
        L50:
            boolean r0 = r4 instanceof defpackage.yq2
            if (r0 == 0) goto L62
            if (r1 != 0) goto L5b
            zr r1 = new zr
            r1.<init>(r2)
        L5b:
            java.util.ArrayList r0 = r1.a
            yq2 r4 = (defpackage.yq2) r4
            r0.add(r4)
        L62:
            int r8 = r8 + (-1)
            goto L2c
        L65:
            if (r1 == 0) goto L6a
            r0.add(r1)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as.b(java.util.List, java.util.List):void");
    }

    @Override // defpackage.vr1
    public void c(xg0 xg0Var, Object obj) {
        PointF pointF = z12.a;
        if (obj == 4) {
            this.k.j(xg0Var);
            return;
        }
        if (obj == z12.q) {
            this.j.j(xg0Var);
            return;
        }
        ColorFilter colorFilter = z12.I;
        pr prVar = this.f;
        if (obj == colorFilter) {
            v74 v74Var = this.n;
            if (v74Var != null) {
                prVar.o(v74Var);
            }
            v74 v74Var2 = new v74(xg0Var, null);
            this.n = v74Var2;
            v74Var2.a(this);
            prVar.f(this.n);
            return;
        }
        if (obj == z12.e) {
            or orVar = this.o;
            if (orVar != null) {
                orVar.j(xg0Var);
                return;
            }
            v74 v74Var3 = new v74(xg0Var, null);
            this.o = v74Var3;
            v74Var3.a(this);
            prVar.f(this.o);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
    }

    @Override // defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fL = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - fL, rectF2.top - fL, rectF2.right + fL, rectF2.bottom + fL);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            zr zrVar = (zr) arrayList.get(i);
            for (int i2 = 0; i2 < zrVar.a.size(); i2++) {
                path.addPath(((yq2) zrVar.a.get(i2)).g(), matrix);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01f0  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.jr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(android.graphics.Canvas r21, android.graphics.Matrix r22, int r23, defpackage.wr0 r24) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as.h(android.graphics.Canvas, android.graphics.Matrix, int, wr0):void");
    }
}
