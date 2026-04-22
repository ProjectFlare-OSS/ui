package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zr0 implements kr {
    public final pr a;
    public final pr b;
    public final x50 c;
    public final w21 d;
    public final w21 e;
    public final w21 f;
    public final w21 g;
    public Matrix h;

    public zr0(pr prVar, pr prVar2, jg jgVar) {
        this.b = prVar;
        this.a = prVar2;
        or orVarG = ((cg) jgVar.b).g();
        this.c = (x50) orVarG;
        orVarG.a(this);
        prVar2.f(orVarG);
        w21 w21VarG = ((dg) jgVar.d).g();
        this.d = w21VarG;
        w21VarG.a(this);
        prVar2.f(w21VarG);
        w21 w21VarG2 = ((dg) jgVar.e).g();
        this.e = w21VarG2;
        w21VarG2.a(this);
        prVar2.f(w21VarG2);
        w21 w21VarG3 = ((dg) jgVar.c).g();
        this.f = w21VarG3;
        w21VarG3.a(this);
        prVar2.f(w21VarG3);
        w21 w21VarG4 = ((dg) jgVar.f).g();
        this.g = w21VarG4;
        w21VarG4.a(this);
        prVar2.f(w21VarG4);
    }

    @Override // defpackage.kr
    public final void a() {
        this.b.a();
    }

    public final wr0 b(Matrix matrix, int i) {
        float fL = this.e.l() * 0.017453292f;
        float fFloatValue = ((Float) this.f.e()).floatValue();
        double d = fL;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.g.e()).floatValue();
        int iIntValue = ((Integer) this.c.e()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.d.e()).floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        wr0 wr0Var = new wr0();
        wr0Var.a = fFloatValue2 * 0.33f;
        wr0Var.b = fSin;
        wr0Var.c = fCos;
        wr0Var.d = iArgb;
        wr0Var.e = null;
        wr0Var.c(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.a.w.e().invert(this.h);
        wr0Var.c(this.h);
        return wr0Var;
    }

    public final void c(xg0 xg0Var) {
        this.d.j(new yr0(0, xg0Var));
    }
}
