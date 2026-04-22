package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class my3 extends pr {
    public final StringBuilder D;
    public final StringBuilder E;
    public final StringBuilder F;
    public final StringBuilder G;
    public final RectF H;
    public final Matrix I;
    public final kt1 J;
    public final kt1 K;
    public final HashMap L;
    public final p02 M;
    public final ArrayList N;
    public final ArrayList O;
    public final x50 P;
    public final u12 Q;
    public final f12 R;
    public final int S;
    public final x50 T;
    public v74 U;
    public final x50 V;
    public v74 W;
    public final w21 X;
    public v74 Y;
    public final w21 Z;
    public v74 a0;
    public final x50 b0;
    public v74 c0;
    public v74 d0;
    public final x50 e0;
    public final x50 f0;
    public final x50 g0;

    public my3(u12 u12Var, pt1 pt1Var) {
        ig igVar;
        ig igVar2;
        cg cgVar;
        ig igVar3;
        cg cgVar2;
        ig igVar4;
        cg cgVar3;
        jg jgVar;
        cg cgVar4;
        jg jgVar2;
        dg dgVar;
        jg jgVar3;
        dg dgVar2;
        jg jgVar4;
        cg cgVar5;
        jg jgVar5;
        cg cgVar6;
        super(u12Var, pt1Var);
        this.D = new StringBuilder(2);
        this.E = new StringBuilder(0);
        this.F = new StringBuilder(0);
        this.G = new StringBuilder(0);
        this.H = new RectF();
        this.I = new Matrix();
        kt1 kt1Var = new kt1(1, 1);
        kt1Var.setStyle(Paint.Style.FILL);
        this.J = kt1Var;
        kt1 kt1Var2 = new kt1(1, 2);
        kt1Var2.setStyle(Paint.Style.STROKE);
        this.K = kt1Var2;
        this.L = new HashMap();
        this.M = new p02((Object) null);
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.S = 2;
        this.Q = u12Var;
        this.R = pt1Var.b;
        x50 x50Var = new x50(2, (List) pt1Var.q.b);
        this.P = x50Var;
        x50Var.a(this);
        f(x50Var);
        ly2 ly2Var = pt1Var.r;
        if (ly2Var != null && (jgVar5 = (jg) ly2Var.b) != null && (cgVar6 = (cg) jgVar5.b) != null) {
            or orVarG = cgVar6.g();
            this.T = (x50) orVarG;
            orVarG.a(this);
            f(orVarG);
        }
        if (ly2Var != null && (jgVar4 = (jg) ly2Var.b) != null && (cgVar5 = (cg) jgVar4.c) != null) {
            or orVarG2 = cgVar5.g();
            this.V = (x50) orVarG2;
            orVarG2.a(this);
            f(orVarG2);
        }
        if (ly2Var != null && (jgVar3 = (jg) ly2Var.b) != null && (dgVar2 = (dg) jgVar3.d) != null) {
            w21 w21VarG = dgVar2.g();
            this.X = w21VarG;
            w21VarG.a(this);
            f(w21VarG);
        }
        if (ly2Var != null && (jgVar2 = (jg) ly2Var.b) != null && (dgVar = (dg) jgVar2.e) != null) {
            w21 w21VarG2 = dgVar.g();
            this.Z = w21VarG2;
            w21VarG2.a(this);
            f(w21VarG2);
        }
        if (ly2Var != null && (jgVar = (jg) ly2Var.b) != null && (cgVar4 = (cg) jgVar.f) != null) {
            or orVarG3 = cgVar4.g();
            this.b0 = (x50) orVarG3;
            orVarG3.a(this);
            f(orVarG3);
        }
        if (ly2Var != null && (igVar4 = (ig) ly2Var.c) != null && (cgVar3 = (cg) igVar4.b) != null) {
            or orVarG4 = cgVar3.g();
            this.e0 = (x50) orVarG4;
            orVarG4.a(this);
            f(orVarG4);
        }
        if (ly2Var != null && (igVar3 = (ig) ly2Var.c) != null && (cgVar2 = (cg) igVar3.c) != null) {
            or orVarG5 = cgVar2.g();
            this.f0 = (x50) orVarG5;
            orVarG5.a(this);
            f(orVarG5);
        }
        if (ly2Var != null && (igVar2 = (ig) ly2Var.c) != null && (cgVar = (cg) igVar2.d) != null) {
            or orVarG6 = cgVar.g();
            this.g0 = (x50) orVarG6;
            orVarG6.a(this);
            f(orVarG6);
        }
        if (ly2Var == null || (igVar = (ig) ly2Var.c) == null) {
            return;
        }
        this.S = igVar.a;
    }

    public static void u(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void v(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.pr, defpackage.vr1
    public final void c(xg0 xg0Var, Object obj) {
        super.c(xg0Var, obj);
        PointF pointF = z12.a;
        if (obj == 1) {
            v74 v74Var = this.U;
            if (v74Var != null) {
                o(v74Var);
            }
            v74 v74Var2 = new v74(xg0Var, null);
            this.U = v74Var2;
            v74Var2.a(this);
            f(this.U);
            return;
        }
        if (obj == 2) {
            v74 v74Var3 = this.W;
            if (v74Var3 != null) {
                o(v74Var3);
            }
            v74 v74Var4 = new v74(xg0Var, null);
            this.W = v74Var4;
            v74Var4.a(this);
            f(this.W);
            return;
        }
        if (obj == z12.q) {
            v74 v74Var5 = this.Y;
            if (v74Var5 != null) {
                o(v74Var5);
            }
            v74 v74Var6 = new v74(xg0Var, null);
            this.Y = v74Var6;
            v74Var6.a(this);
            f(this.Y);
            return;
        }
        if (obj == z12.r) {
            v74 v74Var7 = this.a0;
            if (v74Var7 != null) {
                o(v74Var7);
            }
            v74 v74Var8 = new v74(xg0Var, null);
            this.a0 = v74Var8;
            v74Var8.a(this);
            f(this.a0);
            return;
        }
        if (obj == z12.D) {
            v74 v74Var9 = this.c0;
            if (v74Var9 != null) {
                o(v74Var9);
            }
            v74 v74Var10 = new v74(xg0Var, null);
            this.c0 = v74Var10;
            v74Var10.a(this);
            f(this.c0);
            return;
        }
        if (obj != z12.K) {
            if (obj == z12.M) {
                x50 x50Var = this.P;
                x50Var.getClass();
                x50Var.j(new ky3(new w12(), xg0Var, new eq0()));
                return;
            }
            return;
        }
        v74 v74Var11 = this.d0;
        if (v74Var11 != null) {
            o(v74Var11);
        }
        v74 v74Var12 = new v74(xg0Var, null);
        this.d0 = v74Var12;
        v74Var12.a(this);
        f(this.d0);
    }

    @Override // defpackage.pr, defpackage.jr0
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        f12 f12Var = this.R;
        rectF.set(0.0f, 0.0f, f12Var.k.width(), f12Var.k.height());
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x0515, code lost:
    
        r3.insert(0, r6);
        r5 = r5 + 1;
        r1 = r23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02db  */
    @Override // defpackage.pr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(android.graphics.Canvas r31, android.graphics.Matrix r32, int r33, defpackage.wr0 r34) {
        /*
            Method dump skipped, instruction units count: 1436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my3.k(android.graphics.Canvas, android.graphics.Matrix, int, wr0):void");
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
    public final String s(int i, String str) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        p02 p02Var = this.M;
        if (p02Var.e(j) >= 0) {
            return (String) p02Var.c(j);
        }
        StringBuilder sb = this.D;
        sb.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            sb.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = sb.toString();
        p02Var.h(string, j);
        return string;
    }

    public final void t(eq0 eq0Var, int i, int i2) {
        v74 v74Var = this.U;
        kt1 kt1Var = this.J;
        if (v74Var != null) {
            kt1Var.setColor(((Integer) v74Var.e()).intValue());
        } else {
            x50 x50Var = this.T;
            if (x50Var == null || !x(i2)) {
                kt1Var.setColor(eq0Var.h);
            } else {
                kt1Var.setColor(((Integer) x50Var.e()).intValue());
            }
        }
        v74 v74Var2 = this.W;
        kt1 kt1Var2 = this.K;
        if (v74Var2 != null) {
            kt1Var2.setColor(((Integer) v74Var2.e()).intValue());
        } else {
            x50 x50Var2 = this.V;
            if (x50Var2 == null || !x(i2)) {
                kt1Var2.setColor(eq0Var.i);
            } else {
                kt1Var2.setColor(((Integer) x50Var2.e()).intValue());
            }
        }
        or orVar = this.w.p;
        int iIntValue = 100;
        int iIntValue2 = orVar == null ? 100 : ((Integer) orVar.e()).intValue();
        x50 x50Var3 = this.b0;
        if (x50Var3 != null && x(i2)) {
            iIntValue = ((Integer) x50Var3.e()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i) / 255.0f);
        kt1Var.setAlpha(iRound);
        kt1Var2.setAlpha(iRound);
        v74 v74Var3 = this.Y;
        if (v74Var3 != null) {
            kt1Var2.setStrokeWidth(((Float) v74Var3.e()).floatValue());
            return;
        }
        w21 w21Var = this.X;
        if (w21Var == null || !x(i2)) {
            kt1Var2.setStrokeWidth(r74.c() * eq0Var.j);
        } else {
            kt1Var2.setStrokeWidth(((Float) w21Var.e()).floatValue());
        }
    }

    public final ly3 w(int i) {
        ArrayList arrayList = this.O;
        for (int size = arrayList.size(); size < i; size++) {
            ly3 ly3Var = new ly3();
            ly3Var.a = "";
            ly3Var.b = 0.0f;
            arrayList.add(ly3Var);
        }
        return (ly3) arrayList.get(i - 1);
    }

    public final boolean x(int i) {
        x50 x50Var;
        int length = ((eq0) this.P.e()).a.length();
        x50 x50Var2 = this.e0;
        if (x50Var2 == null || (x50Var = this.f0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) x50Var2.e()).intValue(), ((Integer) x50Var.e()).intValue());
        int iMax = Math.max(((Integer) x50Var2.e()).intValue(), ((Integer) x50Var.e()).intValue());
        x50 x50Var3 = this.g0;
        if (x50Var3 != null) {
            int iIntValue = ((Integer) x50Var3.e()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.S == 2) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean y(Canvas canvas, eq0 eq0Var, int i, float f) {
        PointF pointF = eq0Var.l;
        PointF pointF2 = eq0Var.m;
        float fC = r74.c();
        float f2 = (i * eq0Var.f * fC) + (pointF == null ? 0.0f : (eq0Var.f * fC) + pointF.y);
        if (this.Q.u && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + eq0Var.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int iQ = nm4.q(eq0Var.d);
        if (iQ == 0) {
            canvas.translate(f3, f2);
            return true;
        }
        if (iQ == 1) {
            canvas.translate((f3 + f4) - f, f2);
            return true;
        }
        if (iQ != 2) {
            return true;
        }
        canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), f2);
        return true;
    }

    public final List z(String str, float f, z41 z41Var, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                b51 b51Var = (b51) this.R.h.c(b51.a(cCharAt, z41Var.a, z41Var.c));
                if (b51Var != null) {
                    fMeasureText = (r74.c() * ((float) b51Var.c) * f2) + f3;
                }
            } else {
                fMeasureText = this.J.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                ly3 ly3VarW = w(i);
                if (i3 == i2) {
                    ly3VarW.a = str.substring(i2, i4).trim();
                    ly3VarW.b = (f4 - fMeasureText) - ((r10.length() - r8.length()) * f6);
                    i2 = i4;
                    i3 = i2;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    ly3VarW.a = str.substring(i2, i3 - 1).trim();
                    ly3VarW.b = ((f4 - f5) - ((r8.length() - r14.length()) * f6)) - f6;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            ly3 ly3VarW2 = w(i);
            ly3VarW2.a = str.substring(i2);
            ly3VarW2.b = f4;
        }
        return this.O.subList(0, i);
    }
}
