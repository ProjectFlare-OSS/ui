package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u12 extends Drawable implements Drawable.Callback, Animatable {
    public static final boolean S;
    public static final List T;
    public static final ThreadPoolExecutor U;
    public Rect A;
    public RectF B;
    public kt1 C;
    public Rect D;
    public Rect E;
    public RectF F;
    public RectF G;
    public Matrix H;
    public final float[] I;
    public Matrix J;
    public boolean K;
    public om L;
    public final Semaphore M;
    public Handler N;
    public r12 O;
    public final r12 P;
    public float Q;
    public int R;
    public f12 a;
    public final e22 b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public final ArrayList f;
    public s15 g;
    public String h;
    public jg i;
    public Map j;
    public String k;
    public final b93 l;
    public boolean m;
    public boolean n;
    public da0 o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public j53 v;
    public boolean w;
    public final Matrix x;
    public Bitmap y;
    public Canvas z;

    static {
        S = Build.VERSION.SDK_INT <= 25;
        T = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        U = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new d22());
    }

    public u12() {
        e22 e22Var = new e22();
        this.b = e22Var;
        this.c = true;
        this.d = false;
        this.e = false;
        this.R = 1;
        this.f = new ArrayList();
        this.l = new b93(28);
        this.m = false;
        this.n = true;
        this.p = 255;
        this.u = false;
        this.v = j53.a;
        this.w = false;
        this.x = new Matrix();
        this.I = new float[9];
        this.K = false;
        tb tbVar = new tb(5, this);
        this.M = new Semaphore(1);
        this.P = new r12(this, 1);
        this.Q = -3.4028235E38f;
        e22Var.addUpdateListener(tbVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean j(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public final void a(final ur1 ur1Var, final Object obj, final xg0 xg0Var) {
        da0 da0Var = this.o;
        if (da0Var == null) {
            this.f.add(new t12() { // from class: o12
                @Override // defpackage.t12
                public final void run() {
                    this.a.a(ur1Var, obj, xg0Var);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (ur1Var == ur1.c) {
            da0Var.c(xg0Var, obj);
        } else {
            vr1 vr1Var = ur1Var.b;
            if (vr1Var != null) {
                vr1Var.c(xg0Var, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.o.d(ur1Var, 0, arrayList, new ur1(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ur1) arrayList.get(i)).b.c(xg0Var, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == z12.C) {
                u(this.b.a());
            }
        }
    }

    public final boolean b(Context context) {
        if (this.d) {
            return true;
        }
        if (!this.c) {
            return false;
        }
        if (context == null) {
            return true;
        }
        Matrix matrix = r74.a;
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void c() {
        f12 f12Var = this.a;
        if (f12Var == null) {
            return;
        }
        xg0 xg0Var = qt1.a;
        Rect rect = f12Var.k;
        List list = Collections.EMPTY_LIST;
        da0 da0Var = new da0(this, new pt1(list, f12Var, "__container", -1L, 1, -1L, null, list, new kg(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, 1, null, false, null, null, 1), f12Var.j, f12Var);
        this.o = da0Var;
        if (this.r) {
            da0Var.q(true);
        }
        this.o.L = this.n;
    }

    public final void d() {
        e22 e22Var = this.b;
        if (e22Var.m) {
            e22Var.cancel();
            if (!isVisible()) {
                this.R = 1;
            }
        }
        this.a = null;
        this.o = null;
        this.g = null;
        this.Q = -3.4028235E38f;
        e22Var.l = null;
        e22Var.j = -2.1474836E9f;
        e22Var.k = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f12 f12Var;
        da0 da0Var = this.o;
        if (da0Var == null) {
            return;
        }
        om omVar = this.L;
        if (omVar == null) {
            omVar = om.a;
        }
        boolean z = omVar == om.b;
        r12 r12Var = this.P;
        ThreadPoolExecutor threadPoolExecutor = U;
        Semaphore semaphore = this.M;
        e22 e22Var = this.b;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                if (!z) {
                    return;
                }
                semaphore.release();
                if (da0Var.K == e22Var.a()) {
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    semaphore.release();
                    if (da0Var.K != e22Var.a()) {
                        threadPoolExecutor.execute(r12Var);
                    }
                }
                throw th;
            }
        }
        if (z && (f12Var = this.a) != null) {
            float f = this.Q;
            float fA = e22Var.a();
            this.Q = fA;
            if (Math.abs(fA - f) * f12Var.b() >= 50.0f) {
                u(e22Var.a());
            }
        }
        boolean z2 = this.e;
        boolean z3 = this.w;
        if (z2) {
            try {
                if (z3) {
                    m(canvas, da0Var);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                h02.a.getClass();
            }
        } else if (z3) {
            m(canvas, da0Var);
        } else {
            g(canvas);
        }
        this.K = false;
        if (z) {
            semaphore.release();
            if (da0Var.K == e22Var.a()) {
                return;
            }
            threadPoolExecutor.execute(r12Var);
        }
    }

    public final void e() {
        f12 f12Var = this.a;
        if (f12Var == null) {
            return;
        }
        j53 j53Var = this.v;
        int i = Build.VERSION.SDK_INT;
        boolean z = f12Var.o;
        int i2 = f12Var.p;
        int iOrdinal = j53Var.ordinal();
        boolean z2 = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || ((z && i < 28) || i2 > 4 || i <= 25))) {
            z2 = true;
        }
        this.w = z2;
    }

    public final void g(Canvas canvas) {
        da0 da0Var = this.o;
        f12 f12Var = this.a;
        if (da0Var == null || f12Var == null) {
            return;
        }
        Matrix matrix = this.x;
        matrix.reset();
        if (!getBounds().isEmpty()) {
            matrix.preTranslate(r3.left, r3.top);
            matrix.preScale(r3.width() / f12Var.k.width(), r3.height() / f12Var.k.height());
        }
        da0Var.h(canvas, matrix, this.p, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        f12 f12Var = this.a;
        if (f12Var == null) {
            return -1;
        }
        return f12Var.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        f12 f12Var = this.a;
        if (f12Var == null) {
            return -1;
        }
        return f12Var.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final jg i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.i == null) {
            jg jgVar = new jg(getCallback());
            this.i = jgVar;
            String str = this.k;
            if (str != null) {
                jgVar.f = str;
            }
        }
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (this.K) {
            return;
        }
        this.K = true;
        if ((!S || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        e22 e22Var = this.b;
        if (e22Var == null) {
            return false;
        }
        return e22Var.m;
    }

    public final void k() {
        this.f.clear();
        e22 e22Var = this.b;
        e22Var.i(true);
        Iterator it = e22Var.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(e22Var);
        }
        if (isVisible()) {
            return;
        }
        this.R = 1;
    }

    public final void l() {
        if (this.o == null) {
            this.f.add(new s12(this, 1));
            return;
        }
        e();
        boolean zB = b(h());
        e22 e22Var = this.b;
        if (zB || e22Var.getRepeatCount() == 0) {
            if (isVisible()) {
                e22Var.m = true;
                boolean zF = e22Var.f();
                for (Animator.AnimatorListener animatorListener : e22Var.b) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        animatorListener.onAnimationStart(e22Var, zF);
                    } else {
                        animatorListener.onAnimationStart(e22Var);
                    }
                }
                e22Var.j((int) (e22Var.f() ? e22Var.c() : e22Var.e()));
                e22Var.f = 0L;
                e22Var.i = 0;
                if (e22Var.m) {
                    e22Var.i(false);
                    Choreographer.getInstance().postFrameCallback(e22Var);
                }
                this.R = 1;
            } else {
                this.R = 2;
            }
        }
        if (b(h())) {
            return;
        }
        Iterator it = T.iterator();
        z32 z32VarD = null;
        while (it.hasNext()) {
            z32VarD = this.a.d((String) it.next());
            if (z32VarD != null) {
                break;
            }
        }
        if (z32VarD != null) {
            o((int) z32VarD.b);
        } else {
            o((int) (e22Var.d < 0.0f ? e22Var.e() : e22Var.c()));
        }
        e22Var.i(true);
        e22Var.g(e22Var.f());
        if (isVisible()) {
            return;
        }
        this.R = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(android.graphics.Canvas r12, defpackage.da0 r13) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u12.m(android.graphics.Canvas, da0):void");
    }

    public final void n() {
        if (this.o == null) {
            this.f.add(new s12(this, 0));
            return;
        }
        e();
        boolean zB = b(h());
        e22 e22Var = this.b;
        if (zB || e22Var.getRepeatCount() == 0) {
            if (isVisible()) {
                e22Var.m = true;
                e22Var.i(false);
                Choreographer.getInstance().postFrameCallback(e22Var);
                e22Var.f = 0L;
                if (e22Var.f() && e22Var.h == e22Var.e()) {
                    e22Var.j(e22Var.c());
                } else if (!e22Var.f() && e22Var.h == e22Var.c()) {
                    e22Var.j(e22Var.e());
                }
                Iterator it = e22Var.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(e22Var);
                }
                this.R = 1;
            } else {
                this.R = 3;
            }
        }
        if (b(h())) {
            return;
        }
        o((int) (e22Var.d < 0.0f ? e22Var.e() : e22Var.c()));
        e22Var.i(true);
        e22Var.g(e22Var.f());
        if (isVisible()) {
            return;
        }
        this.R = 1;
    }

    public final void o(int i) {
        if (this.a != null) {
            this.b.j(i);
        } else {
            this.f.add(new n12(this, i, 2));
        }
    }

    public final void p(int i) {
        if (this.a == null) {
            this.f.add(new n12(this, i, 0));
        } else {
            e22 e22Var = this.b;
            e22Var.k(e22Var.j, i + 0.99f);
        }
    }

    public final void q(String str) {
        f12 f12Var = this.a;
        if (f12Var == null) {
            this.f.add(new m12(this, str, 1));
            return;
        }
        z32 z32VarD = f12Var.d(str);
        if (z32VarD != null) {
            p((int) (z32VarD.b + z32VarD.c));
        } else {
            xw.l(s82.q("Cannot find marker with name ", str, "."));
        }
    }

    public final void r(String str) {
        f12 f12Var = this.a;
        ArrayList arrayList = this.f;
        if (f12Var == null) {
            arrayList.add(new m12(this, str, 0));
            return;
        }
        z32 z32VarD = f12Var.d(str);
        if (z32VarD == null) {
            xw.l(s82.q("Cannot find marker with name ", str, "."));
            return;
        }
        int i = (int) z32VarD.b;
        int i2 = ((int) z32VarD.c) + i;
        if (this.a == null) {
            arrayList.add(new q12(this, i, i2));
        } else {
            this.b.k(i, i2 + 0.99f);
        }
    }

    public final void s(int i) {
        if (this.a == null) {
            this.f.add(new n12(this, i, 1));
        } else {
            this.b.k(i, (int) r2.k);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.p = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        h02.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            int i = this.R;
            if (i == 2) {
                l();
                return visible;
            }
            if (i == 3) {
                n();
                return visible;
            }
        } else {
            if (this.b.m) {
                k();
                this.R = 3;
                return visible;
            }
            if (zIsVisible) {
                this.R = 1;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        l();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f.clear();
        e22 e22Var = this.b;
        e22Var.i(true);
        e22Var.g(e22Var.f());
        if (isVisible()) {
            return;
        }
        this.R = 1;
    }

    public final void t(String str) {
        f12 f12Var = this.a;
        if (f12Var == null) {
            this.f.add(new m12(this, str, 2));
            return;
        }
        z32 z32VarD = f12Var.d(str);
        if (z32VarD != null) {
            s((int) z32VarD.b);
        } else {
            xw.l(s82.q("Cannot find marker with name ", str, "."));
        }
    }

    public final void u(float f) {
        f12 f12Var = this.a;
        if (f12Var == null) {
            this.f.add(new p12(this, f, 2));
        } else {
            this.b.j(r92.f(f12Var.l, f12Var.m, f));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
