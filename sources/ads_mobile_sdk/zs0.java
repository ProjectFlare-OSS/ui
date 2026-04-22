package ads_mobile_sdk;

import defpackage.a94;
import defpackage.mk5;
import defpackage.y44;
import defpackage.y84;
import defpackage.z84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zs0 implements z84 {
    public final defpackage.kf0 a;
    public final bs0 b;
    public float c;
    public final boolean d;
    public final defpackage.p70 e;
    public final Object f;
    public float g;
    public float h;
    public ts0 i;
    public boolean j;
    public boolean k;
    public y84 l;
    public boolean m;

    public zs0(defpackage.kf0 kf0Var, bs0 bs0Var, float f, boolean z) {
        kf0Var.getClass();
        bs0Var.getClass();
        this.a = kf0Var;
        this.b = bs0Var;
        this.c = f;
        this.d = z;
        this.e = new defpackage.q70();
        this.f = new Object();
        this.i = ts0.UNKNOWN;
        this.m = true;
    }

    public final Object a(a94 a94Var, defpackage.ge0 ge0Var) throws Throwable {
        y44 y44Var;
        synchronized (this.f) {
            this.j = a94Var.b;
            y44Var = y44.a;
        }
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.w("muteStart", a94Var.a ? "1" : "0");
        fq1Var.w("customControlsRequested", a94Var.b ? "1" : "0");
        fq1Var.w("clickToExpandRequested", a94Var.c ? "1" : "0");
        Object objA = a(fq1Var, "initialState", ge0Var);
        return objA == defpackage.lf0.a ? objA : y44Var;
    }

    @Override // defpackage.z84
    public final y84 getVideoLifecycleCallbacks() {
        y84 y84Var;
        synchronized (this.f) {
            y84Var = this.l;
        }
        return y84Var;
    }

    public final boolean isMuted() {
        boolean z;
        synchronized (this.f) {
            z = this.m;
        }
        return z;
    }

    public final Object a(defpackage.fq1 fq1Var, String str, defpackage.ee0 ee0Var) throws Throwable {
        if (fq1Var == null) {
            fq1Var = new defpackage.fq1();
        }
        fq1Var.w("action", str);
        Object objA = this.b.a(fq1Var, "pubVideoCmd", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public final float a() {
        float f;
        synchronized (this.f) {
            f = this.h;
        }
        return f;
    }

    public final void a(float f, ts0 ts0Var, boolean z, float f2) {
        ts0Var.getClass();
        synchronized (this.f) {
            try {
                this.c = f;
                boolean zIsMuted = isMuted();
                a(z);
                ts0 ts0Var2 = this.i;
                this.i = ts0Var;
                float f3 = this.h;
                this.h = f2;
                if (Math.abs(f2 - f3) > 1.0E-4f) {
                    this.b.invalidate();
                }
                mk5.T(this.a, null, new us0(this, ts0Var2, ts0Var, zIsMuted, z, null), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(String str) {
        ((defpackage.q70) this.e).N(str);
    }

    public final void a(float f) {
        synchronized (this.f) {
            this.g = f;
        }
    }

    public final void a(boolean z) {
        synchronized (this.f) {
            this.m = z;
        }
    }
}
