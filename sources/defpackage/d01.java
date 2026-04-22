package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d01 implements jr0, kr, wr1 {
    public final Path a;
    public final kt1 b;
    public final pr c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final x50 g;
    public final x50 h;
    public v74 i;
    public final u12 j;
    public or k;
    public float l;

    public d01(u12 u12Var, pr prVar, ui3 ui3Var) {
        Path path = new Path();
        this.a = path;
        this.b = new kt1(1, 0);
        this.f = new ArrayList();
        this.c = prVar;
        String str = ui3Var.c;
        cg cgVar = ui3Var.e;
        cg cgVar2 = ui3Var.d;
        this.d = str;
        this.e = ui3Var.f;
        this.j = u12Var;
        if (prVar.l() != null) {
            w21 w21VarG = ((dg) prVar.l().b).g();
            this.k = w21VarG;
            w21VarG.a(this);
            prVar.f(this.k);
        }
        if (cgVar2 == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(ui3Var.b);
        or orVarG = cgVar2.g();
        this.g = (x50) orVarG;
        orVarG.a(this);
        prVar.f(orVarG);
        or orVarG2 = cgVar.g();
        this.h = (x50) orVarG2;
        orVarG2.a(this);
        prVar.f(orVarG2);
    }

    @Override // defpackage.kr
    public final void a() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            md0 md0Var = (md0) list2.get(i);
            if (md0Var instanceof yq2) {
                this.f.add((yq2) md0Var);
            }
        }
    }

    @Override // defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        PointF pointF = z12.a;
        if (obj == 1) {
            this.g.j(xg0Var);
            return;
        }
        if (obj == 4) {
            this.h.j(xg0Var);
            return;
        }
        ColorFilter colorFilter = z12.I;
        pr prVar = this.c;
        if (obj == colorFilter) {
            v74 v74Var = this.i;
            if (v74Var != null) {
                prVar.o(v74Var);
            }
            v74 v74Var2 = new v74(xg0Var, null);
            this.i = v74Var2;
            v74Var2.a(this);
            prVar.f(this.i);
            return;
        }
        if (obj == z12.e) {
            or orVar = this.k;
            if (orVar != null) {
                orVar.j(xg0Var);
                return;
            }
            v74 v74Var3 = new v74(xg0Var, null);
            this.k = v74Var3;
            v74Var3.a(this);
            prVar.f(this.k);
        }
    }

    @Override // defpackage.vr1
    public final void d(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2) {
        r92.g(ur1Var, i, arrayList, ur1Var2, this);
    }

    @Override // defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((yq2) arrayList.get(i)).g(), matrix);
                i++;
            }
        }
    }

    @Override // defpackage.md0
    public final String getName() {
        return this.d;
    }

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
    public final void h(Canvas canvas, Matrix matrix, int i, wr0 wr0Var) {
        MaskFilter maskFilter;
        if (this.e) {
            return;
        }
        x50 x50Var = this.g;
        float fIntValue = ((Integer) this.h.e()).intValue() / 100.0f;
        int iC = (r92.c((int) (i * fIntValue)) << 24) | (x50Var.l(x50Var.c.f(), x50Var.c()) & 16777215);
        kt1 kt1Var = this.b;
        kt1Var.setColor(iC);
        v74 v74Var = this.i;
        if (v74Var != null) {
            kt1Var.setColorFilter((ColorFilter) v74Var.e());
        }
        or orVar = this.k;
        if (orVar != null) {
            float fFloatValue = ((Float) orVar.e()).floatValue();
            if (fFloatValue == 0.0f) {
                kt1Var.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                pr prVar = this.c;
                if (prVar.A == fFloatValue) {
                    maskFilter = prVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    prVar.B = blurMaskFilter;
                    prVar.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                kt1Var.setMaskFilter(maskFilter);
            }
            this.l = fFloatValue;
        }
        if (wr0Var != null) {
            wr0Var.a((int) (fIntValue * 255.0f), kt1Var);
        } else {
            kt1Var.clearShadowLayer();
        }
        Path path = this.a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                canvas.drawPath(path, kt1Var);
                return;
            } else {
                path.addPath(((yq2) arrayList.get(i2)).g(), matrix);
                i2++;
            }
        }
    }
}
