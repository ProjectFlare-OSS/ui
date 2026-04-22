package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eu1 {
    public final fb a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public fb h;
    public final /* synthetic */ int j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public eu1(fb fbVar, int i) {
        this.j = i;
        this.a = fbVar;
    }

    public static final void a(eu1 eu1Var, vf1 vf1Var, int i, yf2 yf2Var) {
        HashMap map = eu1Var.i;
        float f = i;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f)) & 4294967295L;
        while (true) {
            long jK = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                switch (eu1Var.j) {
                    case 0:
                        tl2 tl2Var = yf2Var.L;
                        if (tl2Var != null) {
                            oc1 oc1Var = (oc1) tl2Var;
                            float[] fArrB = oc1Var.b();
                            if (!oc1Var.s) {
                                jK = sg0.J(fArrB, jK);
                            }
                        }
                        jK = q74.K(jK, yf2Var.z);
                        break;
                    default:
                        v02 v02VarX0 = yf2Var.x0();
                        v02VarX0.getClass();
                        long j = v02VarX0.p;
                        jK = hh2.c((((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32), jK);
                        break;
                }
                yf2Var = yf2Var.q;
                yf2Var.getClass();
                if (yf2Var.equals(eu1Var.a.c())) {
                    int iRound = Math.round(vf1Var instanceof vf1 ? Float.intBitsToFloat((int) (jK & 4294967295L)) : Float.intBitsToFloat((int) (jK >> 32)));
                    if (map.containsKey(vf1Var)) {
                        int iIntValue = ((Number) y32.J(vf1Var, map)).intValue();
                        int i2 = db.a;
                        iRound = ((Number) vf1Var.a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                    }
                    map.put(vf1Var, Integer.valueOf(iRound));
                    return;
                }
            } while (!eu1Var.b(yf2Var).containsKey(vf1Var));
            float fC = eu1Var.c(yf2Var, vf1Var);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fC);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fC);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(yf2 yf2Var) {
        switch (this.j) {
            case 0:
                return yf2Var.e0().a();
            default:
                v02 v02VarX0 = yf2Var.x0();
                v02VarX0.getClass();
                return v02VarX0.e0().a();
        }
    }

    public final int c(yf2 yf2Var, vf1 vf1Var) {
        switch (this.j) {
            case 0:
                return yf2Var.Y(vf1Var);
            default:
                v02 v02VarX0 = yf2Var.x0();
                v02VarX0.getClass();
                return v02VarX0.Y(vf1Var);
        }
    }

    public final boolean d() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean e() {
        h();
        return this.h != null;
    }

    public final void f() {
        this.b = true;
        fb fbVar = this.a;
        fb fbVarE = fbVar.e();
        if (fbVarE == null) {
            return;
        }
        if (this.c) {
            fbVarE.N();
        } else if (this.e || this.d) {
            fbVarE.requestLayout();
        }
        if (this.f) {
            fbVar.N();
        }
        if (this.g) {
            fbVar.requestLayout();
        }
        fbVarE.l().f();
    }

    public final void g() {
        HashMap map = this.i;
        map.clear();
        eb ebVar = new eb(0, this);
        fb fbVar = this.a;
        fbVar.t(ebVar);
        map.putAll(b(fbVar.c()));
        this.b = false;
    }

    public final void h() {
        eu1 eu1VarL;
        eu1 eu1VarL2;
        boolean zD = d();
        fb fbVar = this.a;
        if (!zD) {
            fb fbVarE = fbVar.e();
            if (fbVarE == null) {
                return;
            }
            fbVar = fbVarE.l().h;
            if (fbVar == null || !fbVar.l().d()) {
                fb fbVar2 = this.h;
                if (fbVar2 == null || fbVar2.l().d()) {
                    return;
                }
                fb fbVarE2 = fbVar2.e();
                if (fbVarE2 != null && (eu1VarL2 = fbVarE2.l()) != null) {
                    eu1VarL2.h();
                }
                fb fbVarE3 = fbVar2.e();
                fbVar = (fbVarE3 == null || (eu1VarL = fbVarE3.l()) == null) ? null : eu1VarL.h;
            }
        }
        this.h = fbVar;
    }
}
