package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import com.jem.rubberpicker.RubberSeekBar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vp3 {
    public static final hs0 n = new hs0(1);
    public static final hs0 o = new hs0(2);
    public static final hs0 p = new hs0(3);
    public static final hs0 q = new hs0(4);
    public static final hs0 r = new hs0(5);
    public static final hs0 s = new hs0(0);
    public float a;
    public float b;
    public boolean c;
    public final pj3 d;
    public final jw e;
    public boolean f;
    public long g;
    public final float h;
    public final ArrayList i;
    public final ArrayList j;
    public xp3 k;
    public float l;
    public boolean m;

    public vp3(pj3 pj3Var, jw jwVar) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = 0L;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.d = pj3Var;
        this.e = jwVar;
        if (jwVar == p || jwVar == q || jwVar == r) {
            this.h = 0.1f;
        } else if (jwVar == s) {
            this.h = 0.00390625f;
        } else if (jwVar == n || jwVar == o) {
            this.h = 0.002f;
        } else {
            this.h = 1.0f;
        }
        this.k = null;
        this.l = Float.MAX_VALUE;
        this.m = false;
    }

    public static vg d() {
        ThreadLocal threadLocal = vg.i;
        if (threadLocal.get() == null) {
            threadLocal.set(new vg(new ly2(10)));
        }
        return (vg) threadLocal.get();
    }

    public final void a(float f) {
        if (this.f) {
            this.l = f;
            return;
        }
        if (this.k == null) {
            this.k = new xp3(f);
        }
        this.k.i = f;
        g();
    }

    public final void b() {
        if (!d().a()) {
            throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
        }
        if (this.f) {
            c();
        }
        float f = this.l;
        if (f != Float.MAX_VALUE) {
            xp3 xp3Var = this.k;
            if (xp3Var == null) {
                this.k = new xp3(f);
            } else {
                xp3Var.i = f;
            }
            this.l = Float.MAX_VALUE;
        }
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        this.f = false;
        vg vgVarD = d();
        vgVarD.a.remove(this);
        ArrayList arrayList2 = vgVarD.b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            vgVarD.f = true;
        }
        this.g = 0L;
        this.c = false;
        while (true) {
            arrayList = this.i;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                RubberSeekBar.b(((gb3) arrayList.get(i)).a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void e(float f) {
        ArrayList arrayList;
        this.e.A(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.j;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                fb3 fb3Var = (fb3) arrayList.get(i);
                float f2 = this.b;
                RubberSeekBar rubberSeekBar = fb3Var.a;
                rubberSeekBar.e = f2;
                rubberSeekBar.invalidate();
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void f() {
        if (this.k.b <= 0.0d) {
            ki4.t("Spring animations can only come to an end when there is damping");
        } else {
            if (!d().a()) {
                throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
            }
            if (this.f) {
                this.m = true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, tg] */
    public final void g() {
        xp3 xp3Var = this.k;
        if (xp3Var == null) {
            ki4.t("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double d = (float) xp3Var.i;
        if (d > 3.4028234663852886E38d) {
            ki4.t("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d < -3.4028234663852886E38d) {
            ki4.t("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.h * 0.75f);
        xp3Var.d = dAbs;
        xp3Var.e = dAbs * 62.5d;
        if (!d().a()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.t(this.d);
        }
        float f = this.b;
        if (f > Float.MAX_VALUE || f < -3.4028235E38f) {
            xw.l("Starting value need to be in between min value and max value");
            return;
        }
        vg vgVarD = d();
        ArrayList arrayList = vgVarD.b;
        if (arrayList.size() == 0) {
            ((Choreographer) vgVarD.e.b).postFrameCallback(new ug(vgVarD.d));
            if (Build.VERSION.SDK_INT >= 33) {
                vgVarD.g = ValueAnimator.getDurationScale();
                if (vgVarD.h == null) {
                    vgVarD.h = new ly2(9, vgVarD);
                }
                final ly2 ly2Var = vgVarD.h;
                if (((tg) ly2Var.b) == null) {
                    ?? r2 = new ValueAnimator.DurationScaleChangeListener() { // from class: tg
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f2) {
                            ((vg) ly2Var.c).g = f2;
                        }
                    };
                    ly2Var.b = r2;
                    ValueAnimator.registerDurationScaleChangeListener(r2);
                }
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public vp3(y21 y21Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = 0L;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.d = null;
        this.e = new is0(y21Var);
        this.h = 1.0f;
        this.k = null;
        this.l = Float.MAX_VALUE;
        this.m = false;
    }
}
