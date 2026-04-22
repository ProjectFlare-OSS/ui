package ads_mobile_sdk;

import defpackage.aq4;
import defpackage.lt4;
import defpackage.m81;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e2 extends yg0 implements lt4, aq4 {
    public final h1 c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(defpackage.kf0 kf0Var, Map map, h1 h1Var) {
        super(kf0Var, map);
        kf0Var.getClass();
        map.getClass();
        h1Var.getClass();
        this.c = h1Var;
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
    }

    @Override // defpackage.lt4
    public final Object a(defpackage.ee0 ee0Var) {
        if (!this.f.getAndSet(true)) {
            for (Map.Entry entry : this.b.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                defpackage.kf0 kf0Var = this.a;
                q1 q1Var = new q1("onAdDestroyed", str, value, null);
                kf0Var.getClass();
                mk5.T(kf0Var, defpackage.zv0.a, new q33(q1Var, null), 2);
            }
        }
        return y44.a;
    }

    @Override // defpackage.aq4
    public final y44 d(defpackage.ee0 ee0Var) {
        y44 y44VarO = o(ee0Var);
        return y44VarO == defpackage.lf0.a ? y44VarO : y44.a;
    }

    @Override // defpackage.lt4
    public final y44 e(defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            y1 y1Var = new y1("onAdSwipeGestureClicked", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(y1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 g(defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            s1 s1Var = new s1("onAdDismissedFullscreenContent", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(s1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.aq4
    public final y44 h(defpackage.ee0 ee0Var) {
        y44 y44VarG = g(ee0Var);
        return y44VarG == defpackage.lf0.a ? y44VarG : y44.a;
    }

    @Override // defpackage.lt4
    public final Object i(defpackage.ee0 ee0Var) {
        Object objU = wx4.u(new a2(this, "onAdWillBeReturned", null), ee0Var);
        return objU == defpackage.lf0.a ? objU : y44.a;
    }

    @Override // defpackage.lt4
    public final Object j(defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            w1 w1Var = new w1("onAdPresentation", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(w1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final Object n(defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            p1 p1Var = new p1("onAdClicked", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(p1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 o(defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            x1 x1Var = new x1("onAdShowedFullscreenContent", str, value, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(x1Var, null), 2);
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final Object q(defpackage.ee0 ee0Var) {
        y44 y44VarA;
        if (!this.d.getAndSet(true)) {
            for (Map.Entry entry : this.b.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                defpackage.kf0 kf0Var = this.a;
                u1 u1Var = new u1("onAdImpression", str, value, null);
                kf0Var.getClass();
                mk5.T(kf0Var, defpackage.zv0.a, new q33(u1Var, null), 2);
            }
            k7 k7Var = this.c.m;
            if (k7Var != null && k7Var.a == m7.ONE_PIXEL && !this.e.getAndSet(true) && (y44VarA = a(new defpackage.q6(k7Var.c, k7Var.b, k7Var.d), ee0Var)) == defpackage.lf0.a) {
                return y44VarA;
            }
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final Object a(m81 m81Var, defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            m81 m81Var2 = m81Var;
            t1 t1Var = new t1("onAdFailedToShowFullScreenContent", str, value, null, m81Var2);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(t1Var, null), 2);
            m81Var = m81Var2;
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 a(defpackage.q6 q6Var, defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            defpackage.q6 q6Var2 = q6Var;
            v1 v1Var = new v1("onAdPaid", str, value, null, q6Var2);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(v1Var, null), 2);
            q6Var = q6Var2;
        }
        return y44.a;
    }

    public final y44 a(defpackage.q6 q6Var, di2 di2Var) {
        y44 y44VarA;
        boolean andSet = this.e.getAndSet(true);
        y44 y44Var = y44.a;
        return (!andSet && (y44VarA = a(q6Var, (defpackage.ee0) di2Var)) == defpackage.lf0.a) ? y44VarA : y44Var;
    }

    @Override // defpackage.lt4
    public final y44 a(String str, String str2, defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            String str4 = str;
            String str5 = str2;
            b2 b2Var = new b2("onAppEvent", str3, value, null, str4, str5);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(b2Var, null), 2);
            str = str4;
            str2 = str5;
        }
        return y44.a;
    }

    @Override // defpackage.lt4
    public final y44 a(String str, defpackage.ee0 ee0Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            defpackage.kf0 kf0Var = this.a;
            String str3 = str;
            c2 c2Var = new c2("onCustomClick", str2, value, null, str3);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(c2Var, null), 2);
            str = str3;
        }
        return y44.a;
    }
}
