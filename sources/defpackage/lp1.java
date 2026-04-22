package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class lp1 implements ep1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(lp1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(lp1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public lp1(boolean z) {
        this._state$volatile = z ? jw.h : jw.g;
    }

    public static q20 Q(uz1 uz1Var) {
        while (uz1Var.i()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = uz1.b;
            uz1 uz1VarF = uz1Var.f();
            if (uz1VarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(uz1Var);
                while (true) {
                    uz1Var = (uz1) obj;
                    if (!uz1Var.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(uz1Var);
                }
            } else {
                uz1Var = uz1VarF;
            }
        }
        while (true) {
            uz1Var = uz1Var.h();
            if (!uz1Var.i()) {
                if (uz1Var instanceof q20) {
                    return (q20) uz1Var;
                }
                if (uz1Var instanceof ag2) {
                    return null;
                }
            }
        }
    }

    public static String X(Object obj) {
        if (!(obj instanceof kp1)) {
            return obj instanceof yj1 ? ((yj1) obj).b() ? "Active" : "New" : obj instanceof w70 ? "Cancelled" : "Completed";
        }
        kp1 kp1Var = (kp1) obj;
        return kp1Var.e() ? "Cancelling" : kp1.b.get(kp1Var) == 1 ? "Completing" : "Active";
    }

    public final Object A(kp1 kp1Var, Object obj) {
        Throwable thC;
        w70 w70Var = obj instanceof w70 ? (w70) obj : null;
        Throwable th = w70Var != null ? w70Var.a : null;
        synchronized (kp1Var) {
            kp1Var.e();
            ArrayList arrayListF = kp1Var.f(th);
            thC = C(kp1Var, arrayListF);
            if (thC != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                int size = arrayListF.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListF.get(i);
                    i++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thC && th2 != thC && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        sg0.f(thC, th2);
                    }
                }
            }
        }
        if (thC != null && thC != th) {
            obj = new w70(thC, false);
        }
        if (thC != null && (v(thC) || G(thC))) {
            obj.getClass();
            w70.b.compareAndSet((w70) obj, 0, 1);
        }
        S(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object zj1Var = obj instanceof yj1 ? new zj1((yj1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, kp1Var, zj1Var) && atomicReferenceFieldUpdater.get(this) == kp1Var) {
        }
        y(kp1Var, obj);
        return obj;
    }

    public final Object B() throws Throwable {
        Object obj = a.get(this);
        if (obj instanceof yj1) {
            xw.p("This job has not completed yet");
            return null;
        }
        if (obj instanceof w70) {
            throw ((w70) obj).a;
        }
        return jw.C(obj);
    }

    public final Throwable C(kp1 kp1Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (kp1Var.e()) {
                return new fp1(w(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof i04) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof i04)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean D() {
        return true;
    }

    public boolean E() {
        return this instanceof q70;
    }

    public final ag2 F(yj1 yj1Var) {
        ag2 ag2VarD = yj1Var.d();
        if (ag2VarD != null) {
            return ag2VarD;
        }
        if (yj1Var instanceof wv0) {
            return new ag2();
        }
        if (yj1Var instanceof hp1) {
            V((hp1) yj1Var);
            return null;
        }
        zz0.r(yj1Var, "State should have list: ");
        return null;
    }

    public boolean G(Throwable th) {
        return false;
    }

    public void H(x70 x70Var) {
        throw x70Var;
    }

    public final void I(ep1 ep1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        dg2 dg2Var = dg2.a;
        if (ep1Var == null) {
            atomicReferenceFieldUpdater.set(this, dg2Var);
            return;
        }
        ep1Var.start();
        p20 p20VarN = ep1Var.n(this);
        atomicReferenceFieldUpdater.set(this, p20VarN);
        if (K()) {
            p20VarN.a();
            atomicReferenceFieldUpdater.set(this, dg2Var);
        }
    }

    public final vp0 J(boolean z, hp1 hp1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        dg2 dg2Var;
        boolean z2;
        boolean zE;
        hp1Var.d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof wv0;
            dg2Var = dg2.a;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof yj1)) {
                    z2 = false;
                    break;
                }
                yj1 yj1Var = (yj1) obj;
                ag2 ag2VarD = yj1Var.d();
                if (ag2VarD == null) {
                    V((hp1) obj);
                } else {
                    if (hp1Var.k()) {
                        kp1 kp1Var = yj1Var instanceof kp1 ? (kp1) yj1Var : null;
                        Throwable thC = kp1Var != null ? kp1Var.c() : null;
                        if (thC == null) {
                            zE = ag2VarD.e(hp1Var, 5);
                        } else if (z) {
                            hp1Var.l(thC);
                            return dg2Var;
                        }
                    } else {
                        zE = ag2VarD.e(hp1Var, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                wv0 wv0Var = (wv0) obj;
                if (wv0Var.a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, hp1Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                U(wv0Var);
            }
        }
        if (z2) {
            return hp1Var;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            w70 w70Var = obj2 instanceof w70 ? (w70) obj2 : null;
            hp1Var.l(w70Var != null ? w70Var.a : null);
        }
        return dg2Var;
    }

    @Override // defpackage.ep1
    public final boolean K() {
        return !(a.get(this) instanceof yj1);
    }

    public boolean L() {
        return this instanceof fu;
    }

    @Override // defpackage.ep1
    public final vp0 M(q81 q81Var) {
        return J(true, new yp0(1, q81Var));
    }

    public final boolean N(Object obj) {
        Object objY;
        do {
            objY = Y(a.get(this), obj);
            if (objY == jw.b) {
                return false;
            }
            if (objY == jw.c) {
                return true;
            }
        } while (objY == jw.d);
        o(objY);
        return true;
    }

    public final Object O(Object obj) {
        Object objY;
        do {
            objY = Y(a.get(this), obj);
            if (objY == jw.b) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                w70 w70Var = obj instanceof w70 ? (w70) obj : null;
                throw new IllegalStateException(str, w70Var != null ? w70Var.a : null);
            }
        } while (objY == jw.d);
        return objY;
    }

    public String P() {
        return getClass().getSimpleName();
    }

    public final void R(ag2 ag2Var, Throwable th) {
        ag2Var.e(new nx1(4), 4);
        Object obj = uz1.a.get(ag2Var);
        obj.getClass();
        x70 x70Var = null;
        for (uz1 uz1VarH = (uz1) obj; !uz1VarH.equals(ag2Var); uz1VarH = uz1VarH.h()) {
            if ((uz1VarH instanceof hp1) && ((hp1) uz1VarH).k()) {
                try {
                    ((hp1) uz1VarH).l(th);
                } catch (Throwable th2) {
                    if (x70Var != null) {
                        sg0.f(x70Var, th2);
                    } else {
                        x70Var = new x70("Exception in completion handler " + uz1VarH + " for " + this, th2);
                    }
                }
            }
        }
        if (x70Var != null) {
            H(x70Var);
        }
        v(th);
    }

    public void S(Object obj) {
    }

    public void T() {
    }

    public final void U(wv0 wv0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ag2 ag2Var = new ag2();
        Object xj1Var = ag2Var;
        if (!wv0Var.a) {
            xj1Var = new xj1(ag2Var);
        }
        do {
            atomicReferenceFieldUpdater = a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, wv0Var, xj1Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == wv0Var);
    }

    public final void V(hp1 hp1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ag2 ag2Var = new ag2();
        hp1Var.getClass();
        uz1.b.set(ag2Var, hp1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = uz1.a;
        atomicReferenceFieldUpdater2.set(ag2Var, hp1Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(hp1Var) == hp1Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(hp1Var, hp1Var, ag2Var)) {
                    if (atomicReferenceFieldUpdater2.get(hp1Var) != hp1Var) {
                        break;
                    }
                }
                ag2Var.g(hp1Var);
                break loop0;
            }
            break;
        }
        uz1 uz1VarH = hp1Var.h();
        do {
            atomicReferenceFieldUpdater = a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, hp1Var, uz1VarH)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == hp1Var);
    }

    public final int W(Object obj) {
        boolean z = obj instanceof wv0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (z) {
            if (((wv0) obj).a) {
                return 0;
            }
            wv0 wv0Var = jw.h;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, wv0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            T();
            return 1;
        }
        if (!(obj instanceof xj1)) {
            return 0;
        }
        ag2 ag2Var = ((xj1) obj).a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ag2Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        T();
        return 1;
    }

    public final Object Y(Object obj, Object obj2) {
        if (!(obj instanceof yj1)) {
            return jw.b;
        }
        if (((obj instanceof wv0) || (obj instanceof hp1)) && !(obj instanceof q20) && !(obj2 instanceof w70)) {
            yj1 yj1Var = (yj1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            Object zj1Var = obj2 instanceof yj1 ? new zj1((yj1) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, yj1Var, zj1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != yj1Var) {
                    return jw.d;
                }
            }
            S(obj2);
            y(yj1Var, obj2);
            return obj2;
        }
        yj1 yj1Var2 = (yj1) obj;
        ag2 ag2VarF = F(yj1Var2);
        if (ag2VarF == null) {
            return jw.d;
        }
        kp1 kp1Var = yj1Var2 instanceof kp1 ? (kp1) yj1Var2 : null;
        if (kp1Var == null) {
            kp1Var = new kp1(ag2VarF, null);
        }
        synchronized (kp1Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = kp1.b;
            if (atomicIntegerFieldUpdater.get(kp1Var) == 1) {
                return jw.b;
            }
            atomicIntegerFieldUpdater.set(kp1Var, 1);
            if (kp1Var != yj1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, yj1Var2, kp1Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != yj1Var2) {
                        return jw.d;
                    }
                }
            }
            boolean zE = kp1Var.e();
            w70 w70Var = obj2 instanceof w70 ? (w70) obj2 : null;
            if (w70Var != null) {
                kp1Var.a(w70Var.a);
            }
            Throwable thC = zE ? null : kp1Var.c();
            if (thC != null) {
                R(ag2VarF, thC);
            }
            q20 q20VarQ = Q(ag2VarF);
            if (q20VarQ != null && Z(kp1Var, q20VarQ, obj2)) {
                return jw.c;
            }
            ag2VarF.e(new nx1(2), 2);
            q20 q20VarQ2 = Q(ag2VarF);
            return (q20VarQ2 == null || !Z(kp1Var, q20VarQ2, obj2)) ? A(kp1Var, obj2) : jw.c;
        }
    }

    public final boolean Z(kp1 kp1Var, q20 q20Var, Object obj) {
        while (vl5.y(q20Var.e, false, new jp1(this, kp1Var, q20Var, obj)) == dg2.a) {
            q20Var = Q(q20Var);
            if (q20Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ep1
    public boolean b() {
        Object obj = a.get(this);
        return (obj instanceof yj1) && ((yj1) obj).b();
    }

    @Override // defpackage.ep1
    public void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new fp1(w(), null, this);
        }
        u(cancellationException);
    }

    public Object d(ge0 ge0Var) {
        return s(ge0Var);
    }

    public Object e() {
        return B();
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        return tx.y;
    }

    @Override // defpackage.ep1
    public final vp0 h(boolean z, boolean z2, jn1 jn1Var) {
        return J(z2, z ? new mn1(jn1Var) : new yp0(1, jn1Var));
    }

    @Override // defpackage.ep1
    public final boolean isCancelled() {
        Object obj = a.get(this);
        if (obj instanceof w70) {
            return true;
        }
        return (obj instanceof kp1) && ((kp1) obj).e();
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ep1
    public final p20 n(lp1 lp1Var) {
        q20 q20Var = new q20(lp1Var);
        q20Var.d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof wv0) {
                wv0 wv0Var = (wv0) obj;
                if (wv0Var.a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, q20Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                U(wv0Var);
            } else {
                boolean z = obj instanceof yj1;
                dg2 dg2Var = dg2.a;
                if (!z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    w70 w70Var = obj2 instanceof w70 ? (w70) obj2 : null;
                    q20Var.l(w70Var != null ? w70Var.a : null);
                    return dg2Var;
                }
                ag2 ag2VarD = ((yj1) obj).d();
                if (ag2VarD == null) {
                    V((hp1) obj);
                } else if (!ag2VarD.e(q20Var, 7)) {
                    boolean zE = ag2VarD.e(q20Var, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof kp1) {
                        thC = ((kp1) obj3).c();
                    } else {
                        w70 w70Var2 = obj3 instanceof w70 ? (w70) obj3 : null;
                        if (w70Var2 != null) {
                            thC = w70Var2.a;
                        }
                    }
                    q20Var.l(thC);
                    if (zE) {
                        break loop0;
                    }
                    return dg2Var;
                }
            }
        }
        return q20Var;
    }

    public void o(Object obj) {
    }

    @Override // defpackage.ep1
    public final Object p(ee0 ee0Var) {
        Object obj;
        y44 y44Var;
        do {
            obj = a.get(this);
            boolean z = obj instanceof yj1;
            y44Var = y44.a;
            if (!z) {
                vl5.n(ee0Var.getContext());
                return y44Var;
            }
        } while (W(obj) < 0);
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        rzVar.w(new hz(2, vl5.y(this, true, new n20(rzVar, 1))));
        Object objS = rzVar.s();
        lf0 lf0Var = lf0.a;
        if (objS != lf0Var) {
            objS = y44Var;
        }
        return objS == lf0Var ? objS : y44Var;
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }

    @Override // defpackage.ep1
    public final CancellationException q() {
        CancellationException cancellationException;
        Object obj = a.get(this);
        if (obj instanceof kp1) {
            Throwable thC = ((kp1) obj).c();
            if (thC == null) {
                zz0.r(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
            return cancellationException == null ? new fp1(strConcat, thC, this) : cancellationException;
        }
        if (obj instanceof yj1) {
            zz0.r(this, "Job is still new or active: ");
            return null;
        }
        if (!(obj instanceof w70)) {
            return new fp1(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((w70) obj).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new fp1(w(), th, this) : cancellationException;
    }

    public void r(Object obj) {
        o(obj);
    }

    public final Object s(ee0 ee0Var) throws Throwable {
        Object obj;
        do {
            obj = a.get(this);
            if (!(obj instanceof yj1)) {
                if (obj instanceof w70) {
                    throw ((w70) obj).a;
                }
                return jw.C(obj);
            }
        } while (W(obj) < 0);
        ip1 ip1Var = new ip1(y25.t(ee0Var), this);
        ip1Var.t();
        int i = 2;
        ip1Var.w(new hz(i, vl5.y(this, true, new yp0(i, ip1Var))));
        return ip1Var.s();
    }

    @Override // defpackage.ep1
    public final boolean start() {
        int iW;
        do {
            iW = W(a.get(this));
            if (iW == 0) {
                return false;
            }
        } while (iW != 1);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r0
      0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp1.t(java.lang.Object):boolean");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(P() + '{' + X(a.get(this)) + '}');
        sb.append('@');
        sb.append(ll0.w(this));
        return sb.toString();
    }

    public void u(CancellationException cancellationException) {
        t(cancellationException);
    }

    public final boolean v(Throwable th) {
        if (L()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        p20 p20Var = (p20) b.get(this);
        return (p20Var == null || p20Var == dg2.a) ? z : p20Var.c(th) || z;
    }

    public String w() {
        return "Job was cancelled";
    }

    public boolean x(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return t(th) && D();
    }

    public final void y(yj1 yj1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        p20 p20Var = (p20) atomicReferenceFieldUpdater.get(this);
        if (p20Var != null) {
            p20Var.a();
            atomicReferenceFieldUpdater.set(this, dg2.a);
        }
        x70 x70Var = null;
        w70 w70Var = obj instanceof w70 ? (w70) obj : null;
        Throwable th = w70Var != null ? w70Var.a : null;
        if (yj1Var instanceof hp1) {
            try {
                ((hp1) yj1Var).l(th);
                return;
            } catch (Throwable th2) {
                H(new x70("Exception in completion handler " + yj1Var + " for " + this, th2));
                return;
            }
        }
        ag2 ag2VarD = yj1Var.d();
        if (ag2VarD != null) {
            ag2VarD.e(new nx1(1), 1);
            Object obj2 = uz1.a.get(ag2VarD);
            obj2.getClass();
            for (uz1 uz1VarH = (uz1) obj2; !uz1VarH.equals(ag2VarD); uz1VarH = uz1VarH.h()) {
                if (uz1VarH instanceof hp1) {
                    try {
                        ((hp1) uz1VarH).l(th);
                    } catch (Throwable th3) {
                        if (x70Var != null) {
                            sg0.f(x70Var, th3);
                        } else {
                            x70Var = new x70("Exception in completion handler " + uz1VarH + " for " + this, th3);
                        }
                    }
                }
            }
            if (x70Var != null) {
                H(x70Var);
            }
        }
    }

    public final Throwable z(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        lp1 lp1Var = (lp1) obj;
        Object obj2 = a.get(lp1Var);
        if (obj2 instanceof kp1) {
            thC = ((kp1) obj2).c();
        } else if (obj2 instanceof w70) {
            thC = ((w70) obj2).a;
        } else {
            if (obj2 instanceof yj1) {
                zz0.r(obj2, "Cannot be cancelling child in this state: ");
                return null;
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new fp1("Parent job is ".concat(X(obj2)), thC, lp1Var) : cancellationException;
    }
}
