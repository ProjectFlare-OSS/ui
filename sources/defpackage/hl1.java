package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hl1 extends x40 implements Runnable, ai2, View.OnAttachStateChangeListener {
    public boolean c;
    public int d;
    public ue4 e;
    public final lc2 f;
    public final yp2 g;
    public final ec2 h;
    public final oo3 i;

    public hl1() {
        super(1);
        lc2 lc2Var = new lc2(9);
        bf4.a.getClass();
        lc2Var.l(af4.b, new kf4("caption bar"));
        lc2Var.l(af4.c, new kf4("display cutout"));
        lc2Var.l(af4.d, new kf4("ime"));
        lc2Var.l(af4.e, new kf4("mandatory system gestures"));
        lc2Var.l(af4.f, new kf4("navigation bars"));
        lc2Var.l(af4.g, new kf4("status bars"));
        lc2Var.l(af4.h, new kf4("system gestures"));
        lc2Var.l(af4.i, new kf4("tappable element"));
        lc2Var.l(af4.j, new kf4("waterfall"));
        this.f = lc2Var;
        this.g = new yp2(0);
        this.h = new ec2(4);
        this.i = new oo3();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(defpackage.ue4 r28) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl1.F(ue4):void");
    }

    @Override // defpackage.x40
    public final void d(de4 de4Var) {
        boolean z = false;
        this.c = false;
        int iD = de4Var.a.d();
        this.d &= ~iD;
        this.e = null;
        bf4 bf4Var = (bf4) df4.a.b(iD);
        if (bf4Var != null) {
            Object objG = this.f.g(bf4Var);
            objG.getClass();
            kf4 kf4Var = (kf4) objG;
            kf4Var.c.i(0.0f);
            kf4Var.e.i(1.0f);
            kf4Var.d.h(0L);
            kf4Var.c.i(0.0f);
            kf4Var.b.setValue(Boolean.FALSE);
            kf4Var.j = -1L;
            kf4Var.k = -1L;
            yp2 yp2Var = this.g;
            yp2Var.i(yp2Var.h() + 1);
            synchronized (fo3.c) {
                mc2 mc2Var = fo3.j.h;
                if (mc2Var != null) {
                    if (mc2Var.h()) {
                        z = true;
                    }
                }
            }
            if (z) {
                fo3.a();
            }
        }
    }

    @Override // defpackage.x40
    public final void e(de4 de4Var) {
        this.c = true;
    }

    @Override // defpackage.x40
    public final ue4 f(ue4 ue4Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            de4 de4Var = (de4) list.get(i);
            bf4 bf4Var = (bf4) df4.a.b(de4Var.a.d());
            if (bf4Var != null) {
                Object objG = this.f.g(bf4Var);
                objG.getClass();
                kf4 kf4Var = (kf4) objG;
                if (((Boolean) kf4Var.b.getValue()).booleanValue()) {
                    ce4 ce4Var = de4Var.a;
                    kf4Var.c.i(ce4Var.c());
                    kf4Var.e.i(ce4Var.a());
                    kf4Var.d.h(ce4Var.b());
                }
            }
        }
        F(ue4Var);
        return ue4Var;
    }

    @Override // defpackage.x40
    public final ps3 g(de4 de4Var, ps3 ps3Var) {
        ue4 ue4Var = this.e;
        boolean z = false;
        this.c = false;
        this.e = null;
        if (de4Var.a.b() > 0 && ue4Var != null) {
            int iD = de4Var.a.d();
            this.d |= iD;
            bf4 bf4Var = (bf4) df4.a.b(iD);
            if (bf4Var != null) {
                Object objG = this.f.g(bf4Var);
                objG.getClass();
                kf4 kf4Var = (kf4) objG;
                fl1 fl1VarF = ue4Var.a.f(iD);
                long j = (((long) fl1VarF.a) << 48) | (((long) fl1VarF.b) << 32) | (((long) fl1VarF.c) << 16) | ((long) fl1VarF.d);
                long j2 = kf4Var.h;
                if (!ow.o(j, j2)) {
                    kf4Var.j = j2;
                    kf4Var.k = j;
                    kf4Var.b.setValue(Boolean.TRUE);
                    ce4 ce4Var = de4Var.a;
                    kf4Var.c.i(ce4Var.c());
                    kf4Var.e.i(ce4Var.a());
                    kf4Var.d.h(ce4Var.b());
                    yp2 yp2Var = this.g;
                    yp2Var.i(yp2Var.h() + 1);
                    synchronized (fo3.c) {
                        mc2 mc2Var = fo3.j.h;
                        if (mc2Var != null) {
                            if (mc2Var.h()) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        fo3.a();
                        return ps3Var;
                    }
                }
            }
        }
        return ps3Var;
    }

    @Override // defpackage.ai2
    public final ue4 j(View view, ue4 ue4Var) {
        if (this.c) {
            this.e = ue4Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return ue4Var;
            }
        } else if (this.d == 0) {
            F(ue4Var);
        }
        return ue4Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = s94.a;
        j94.l(view, this);
        s94.p(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = s94.a;
        j94.l(view, null);
        s94.p(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c) {
            this.d = 0;
            this.c = false;
            ue4 ue4Var = this.e;
            if (ue4Var != null) {
                F(ue4Var);
                this.e = null;
            }
        }
    }
}
