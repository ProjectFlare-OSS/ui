package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class de implements im0, View.OnAttachStateChangeListener {
    public final ed a;
    public final vc b;
    public ly2 c;
    public final ArrayList d = new ArrayList();
    public final long e = 100;
    public be f = be.a;
    public boolean g = true;
    public final lx h = nl1.a(1, 6, null);
    public final Handler i = new Handler(Looper.getMainLooper());
    public sb2 j;
    public long k;
    public final sb2 l;
    public pf3 m;
    public boolean n;
    public final d5 o;

    public de(ed edVar, vc vcVar) {
        this.a = edVar;
        this.b = vcVar;
        sb2 sb2Var = vl1.a;
        sb2Var.getClass();
        this.j = sb2Var;
        this.l = new sb2();
        this.m = new pf3(edVar.getSemanticsOwner().a(), sb2Var);
        this.o = new d5(4, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007c -> B:17:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.ce
            if (r0 == 0) goto L13
            r0 = r8
            ce r0 = (defpackage.ce) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            ce r0 = new ce
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.u
            int r1 = r0.w
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2c
            ix r1 = r0.t
            defpackage.wx4.L(r8)
            goto L46
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L33:
            ix r1 = r0.t
            defpackage.wx4.L(r8)
            goto L51
        L39:
            defpackage.wx4.L(r8)
            lx r8 = r7.h
            r8.getClass()
            ix r1 = new ix
            r1.<init>(r8)
        L46:
            r0.t = r1
            r0.w = r3
            java.lang.Object r8 = r1.b(r0)
            if (r8 != r4) goto L51
            goto L7e
        L51:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L7f
            r1.c()
            boolean r8 = r7.i()
            if (r8 == 0) goto L65
            r7.j()
        L65:
            boolean r8 = r7.n
            if (r8 != 0) goto L72
            r7.n = r3
            android.os.Handler r8 = r7.i
            d5 r5 = r7.o
            r8.post(r5)
        L72:
            r0.t = r1
            r0.w = r2
            long r5 = r7.e
            java.lang.Object r8 = defpackage.rx.s(r5, r0)
            if (r8 != r4) goto L46
        L7e:
            return r4
        L7f:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de.a(ge0):java.lang.Object");
    }

    @Override // defpackage.im0
    public final void b(bw1 bw1Var) {
        n(this.a.getSemanticsOwner().a());
        j();
        this.c = null;
    }

    @Override // defpackage.im0
    public final void c(bw1 bw1Var) {
        this.c = (ly2) this.b.invoke();
        m(-1, this.a.getSemanticsOwner().a());
        j();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(defpackage.ul1 r34) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de.f(ul1):void");
    }

    public final void g(of3 of3Var, e91 e91Var) {
        of3Var.getClass();
        List listI = of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listI.get(i2);
            if (h().a(((of3) obj).g)) {
                e91Var.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
    }

    public final ul1 h() {
        if (this.g) {
            this.g = false;
            this.j = mk5.E(this.a.getSemanticsOwner(), yc.l);
            this.k = System.currentTimeMillis();
        }
        return this.j;
    }

    public final boolean i() {
        return this.c != null;
    }

    public final void j() {
        ly2 ly2Var = this.c;
        if (ly2Var == null) {
            return;
        }
        Object obj = ly2Var.b;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            nd0 nd0Var = (nd0) arrayList.get(i);
            int iOrdinal = nd0Var.c.ordinal();
            if (iOrdinal == 0) {
                vm2 vm2Var = nd0Var.d;
                if (vm2Var != null) {
                    ViewStructure viewStructure = (ViewStructure) vm2Var.b;
                    if (Build.VERSION.SDK_INT >= 29) {
                        wk.f(ic.h(obj), viewStructure);
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    ki4.a();
                    return;
                }
                AutofillId autofillIdM = ly2Var.m(nd0Var.a);
                if (autofillIdM != null && Build.VERSION.SDK_INT >= 29) {
                    wk.g(ic.h(obj), autofillIdM);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSessionH = ic.h(obj);
            t3 t3VarW = qg0.w((View) ly2Var.c);
            Objects.requireNonNull(t3VarW);
            wk.i(contentCaptureSessionH, ep.f(t3VarW.a), new long[]{Long.MIN_VALUE});
        }
        arrayList.clear();
    }

    public final void k(of3 of3Var, pf3 pf3Var) {
        g(of3Var, new vd(1, pf3Var, this));
        List listI = of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            of3 of3Var2 = (of3) listI.get(i);
            ul1 ul1VarH = h();
            int i2 = of3Var2.g;
            if (ul1VarH.a(i2)) {
                sb2 sb2Var = this.l;
                if (sb2Var.a(i2)) {
                    Object objB = sb2Var.b(i2);
                    if (objB == null) {
                        throw nm4.g("node not present in pruned tree before this change");
                    }
                    k(of3Var2, (pf3) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void l(int i, String str) {
        ly2 ly2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (ly2Var = this.c) != null) {
            AutofillId autofillIdM = ly2Var.m(i);
            if (autofillIdM == null) {
                throw nm4.g("Invalid content capture ID");
            }
            if (i2 >= 29) {
                wk.h(ic.h(ly2Var.b), autofillIdM, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(int r18, defpackage.of3 r19) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de.m(int, of3):void");
    }

    public final void n(of3 of3Var) {
        if (i()) {
            this.d.add(new nd0(of3Var.g, this.k, od0.b, null));
            List listI = of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                n((of3) listI.get(i));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o() {
        /*
            r17 = this;
            r0 = r17
            sb2 r1 = r0.l
            r1.c()
            ul1 r2 = r0.h()
            int[] r3 = r2.b
            java.lang.Object[] r4 = r2.c
            long[] r2 = r2.a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L5e
            r7 = 0
        L17:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L31:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            qf3 r13 = (defpackage.qf3) r13
            pf3 r15 = new pf3
            of3 r13 = r13.a
            ul1 r6 = r0.h()
            r15.<init>(r13, r6)
            r1.g(r14, r15)
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L31
        L57:
            if (r10 != r11) goto L5e
        L59:
            if (r7 == r5) goto L5e
            int r7 = r7 + 1
            goto L17
        L5e:
            pf3 r1 = new pf3
            ed r2 = r0.a
            rf3 r2 = r2.getSemanticsOwner()
            of3 r2 = r2.a()
            ul1 r3 = r0.h()
            r1.<init>(r2, r3)
            r0.m = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de.o():void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.i.removeCallbacks(this.o);
        this.c = null;
    }
}
