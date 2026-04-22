package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import defpackage.z84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c71 {
    public final cl1 a;
    public final z84 b;
    public final boolean c;

    public c71(cl1 cl1Var) {
        cl1Var.getClass();
        this.a = cl1Var;
        z84 z84Var = cl1Var.m;
        this.b = z84Var;
        this.c = z84Var != null;
    }

    public final float a() {
        Float fValueOf;
        Drawable drawable;
        int i;
        dc3 dc3VarE;
        int i2;
        cl1 cl1Var = this.a;
        float f = cl1Var.s;
        if (f != 0.0f) {
            return f;
        }
        zs0 zs0Var = cl1Var.l;
        if (zs0Var != null) {
            return zs0Var.a();
        }
        bs0 bs0Var = cl1Var.j;
        if (bs0Var != null && (i2 = (dc3VarE = bs0Var.e()).c) > 0) {
            return dc3VarE.b / i2;
        }
        a81 a81Var = this.a.f;
        if (a81Var != null) {
            int i3 = a81Var.d;
            fValueOf = Float.valueOf((i3 == -1 || (i = a81Var.e) == -1) ? 0.0f : i3 / i);
        } else {
            fValueOf = null;
        }
        if (fValueOf != null && fValueOf.floatValue() != 0.0f) {
            return fValueOf.floatValue();
        }
        a81 a81Var2 = this.a.f;
        if (a81Var2 == null || (drawable = a81Var2.a) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    public final float b() {
        float f;
        zs0 zs0Var = this.a.l;
        if (zs0Var == null) {
            return 0.0f;
        }
        synchronized (zs0Var.f) {
            f = zs0Var.g;
        }
        return f;
    }

    public final float c() {
        float f;
        zs0 zs0Var = this.a.l;
        if (zs0Var == null) {
            return 0.0f;
        }
        synchronized (zs0Var.f) {
            f = zs0Var.c;
        }
        return f;
    }

    public final boolean d() {
        return this.c;
    }

    public final Drawable e() {
        a81 a81Var = this.a.f;
        if (a81Var != null) {
            return a81Var.a;
        }
        return null;
    }

    public final z84 f() {
        return this.b;
    }
}
