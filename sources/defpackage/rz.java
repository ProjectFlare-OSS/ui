package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class rz extends mp0 implements pz, mf0, kc4 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(rz.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(rz.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(rz.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final ee0 d;
    public final ye0 e;

    public rz(int i, ee0 ee0Var) {
        super(i);
        this.d = ee0Var;
        this.e = ee0Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = g5.a;
    }

    public static Object D(gg2 gg2Var, Object obj, int i, f91 f91Var) {
        if (obj instanceof w70) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (f91Var != null || (gg2Var instanceof iz)) {
            return new u70(obj, gg2Var instanceof iz ? (iz) gg2Var : null, f91Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(gg2 gg2Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + gg2Var + ", already has " + obj).toString());
    }

    public final void A() {
        ee0 ee0Var = this.d;
        Throwable th = null;
        kp0 kp0Var = ee0Var instanceof kp0 ? (kp0) ee0Var : null;
        if (kp0Var != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kp0.h;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(kp0Var);
                n9 n9Var = z34.b;
                if (obj == n9Var) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(kp0Var, n9Var, this)) {
                        if (atomicReferenceFieldUpdater.get(kp0Var) != n9Var) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        zz0.r(obj, "Inconsistent state ");
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(kp0Var, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(kp0Var) != obj) {
                            xw.l("Failed requirement.");
                            return;
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            p();
            o(th);
        }
    }

    public final void B(Object obj, int i, f91 f91Var) throws jp0 {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof gg2) {
                Object objD = D((gg2) obj2, obj, i, f91Var);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!x()) {
                    p();
                }
                q(i);
                return;
            }
            if (obj2 instanceof wz) {
                wz wzVar = (wz) obj2;
                if (wz.c.compareAndSet(wzVar, 0, 1)) {
                    if (f91Var != null) {
                        l(f91Var, wzVar.a, obj);
                        return;
                    }
                    return;
                }
            }
            zz0.r(obj, "Already resumed, but proposed with update ");
            return;
        }
    }

    public final void C(bf0 bf0Var) throws jp0 {
        ee0 ee0Var = this.d;
        kp0 kp0Var = ee0Var instanceof kp0 ? (kp0) ee0Var : null;
        B(y44.a, (kp0Var != null ? kp0Var.d : null) == bf0Var ? 4 : this.c, null);
    }

    public final n9 E(Object obj, f91 f91Var) {
        n9 n9Var = jg0.a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof gg2)) {
                return null;
            }
            Object objD = D((gg2) obj2, obj, this.c, f91Var);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!x()) {
                p();
            }
            return n9Var;
        }
    }

    @Override // defpackage.kc4
    public final void a(cf3 cf3Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                xw.p("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        w(cf3Var);
    }

    @Override // defpackage.pz
    public final boolean b() {
        return g.get(this) instanceof gg2;
    }

    @Override // defpackage.mp0
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof gg2) {
                xw.p("Not completed");
                return;
            }
            if (obj instanceof w70) {
                return;
            }
            if (!(obj instanceof u70)) {
                cancellationException2 = cancellationException;
                u70 u70Var = new u70(obj, (iz) null, (f91) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, u70Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            u70 u70Var2 = (u70) obj;
            if (u70Var2.e != null) {
                xw.p("Must be called at most once");
                return;
            }
            u70 u70VarA = u70.a(u70Var2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, u70VarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            iz izVar = u70Var2.b;
            if (izVar != null) {
                j(izVar, cancellationException);
            }
            f91 f91Var = u70Var2.c;
            if (f91Var != null) {
                l(f91Var, cancellationException, u70Var2.a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // defpackage.mp0
    public final ee0 d() {
        return this.d;
    }

    @Override // defpackage.mp0
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // defpackage.mp0
    public final Object f(Object obj) {
        return obj instanceof u70 ? ((u70) obj).a : obj;
    }

    @Override // defpackage.pz
    public final n9 g(Object obj, f91 f91Var) {
        return E(obj, f91Var);
    }

    @Override // defpackage.mf0
    public final mf0 getCallerFrame() {
        ee0 ee0Var = this.d;
        if (ee0Var instanceof mf0) {
            return (mf0) ee0Var;
        }
        return null;
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        return this.e;
    }

    @Override // defpackage.mp0
    public final Object i() {
        return g.get(this);
    }

    public final void j(iz izVar, Throwable th) {
        try {
            izVar.b(th);
        } catch (Throwable th2) {
            as4.B(this.e, new x70("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.pz
    public final void k(Object obj, f91 f91Var) throws jp0 {
        B(obj, this.c, f91Var);
    }

    public final void l(f91 f91Var, Throwable th, Object obj) {
        ye0 ye0Var = this.e;
        try {
            f91Var.invoke(th, obj, ye0Var);
        } catch (Throwable th2) {
            as4.B(ye0Var, new x70("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.pz
    public final void m(Object obj) throws jp0 {
        q(this.c);
    }

    public final void n(cf3 cf3Var, Throwable th) {
        ye0 ye0Var = this.e;
        int i = f.get(this) & 536870911;
        if (i == 536870911) {
            xw.p("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            cf3Var.h(i, ye0Var);
        } catch (Throwable th2) {
            as4.B(ye0Var, new x70("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean o(Throwable th) {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof gg2)) {
                return false;
            }
            boolean z = (obj instanceof iz) || (obj instanceof cf3);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            wz wzVar = new wz(cancellationException, z);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, wzVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            gg2 gg2Var = (gg2) obj;
            if (gg2Var instanceof iz) {
                j((iz) obj, th);
            } else if (gg2Var instanceof cf3) {
                n((cf3) obj, th);
            }
            if (!x()) {
                p();
            }
            q(this.c);
            return true;
        }
    }

    public final void p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        vp0 vp0Var = (vp0) atomicReferenceFieldUpdater.get(this);
        if (vp0Var == null) {
            return;
        }
        vp0Var.a();
        atomicReferenceFieldUpdater.set(this, dg2.a);
    }

    public final void q(int i) throws jp0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    xw.p("Already resumed");
                    return;
                }
                boolean z = i == 4;
                ee0 ee0Var = this.d;
                if (!z && (ee0Var instanceof kp0)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.c;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        kp0 kp0Var = (kp0) ee0Var;
                        bf0 bf0Var = kp0Var.d;
                        ye0 context = kp0Var.e.getContext();
                        if (z34.O(bf0Var, context)) {
                            z34.N(bf0Var, context, this);
                            return;
                        }
                        kx0 kx0VarA = jz3.a();
                        if (kx0VarA.c >= 4294967296L) {
                            kx0VarA.Z(this);
                            return;
                        }
                        kx0VarA.a0(true);
                        try {
                            yi1.v(this, ee0Var, true);
                            do {
                            } while (kx0VarA.c0());
                        } finally {
                            try {
                            } finally {
                            }
                        }
                        return;
                    }
                }
                yi1.v(this, ee0Var, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable r(lp1 lp1Var) {
        return lp1Var.q();
    }

    @Override // defpackage.ee0
    public final void resumeWith(Object obj) {
        Throwable thA = j73.a(obj);
        if (thA != null) {
            obj = new w70(thA, false);
        }
        B(obj, this.c, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        ep1 ep1Var;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = f;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    xw.p("Already suspended");
                    return null;
                }
                if (zX) {
                    A();
                }
                Object obj = g.get(this);
                if (obj instanceof w70) {
                    throw ((w70) obj).a;
                }
                int i3 = this.c;
                if ((i3 != 1 && i3 != 2) || (ep1Var = (ep1) this.e.get(tx.y)) == null || ep1Var.b()) {
                    return f(obj);
                }
                CancellationException cancellationExceptionQ = ep1Var.q();
                c(cancellationExceptionQ);
                throw cancellationExceptionQ;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((vp0) h.get(this)) == null) {
            u();
        }
        if (zX) {
            A();
        }
        return lf0.a;
    }

    public final void t() {
        vp0 vp0VarU = u();
        if (vp0VarU == null || (g.get(this) instanceof gg2)) {
            return;
        }
        vp0VarU.a();
        h.set(this, dg2.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(z());
        sb.append('(');
        sb.append(ll0.O(this.d));
        sb.append("){");
        Object obj = g.get(this);
        sb.append(obj instanceof gg2 ? "Active" : obj instanceof wz ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(ll0.w(this));
        return sb.toString();
    }

    public final vp0 u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ep1 ep1Var = (ep1) this.e.get(tx.y);
        if (ep1Var == null) {
            return null;
        }
        vp0 vp0VarY = vl5.y(ep1Var, true, new n20(this, 0));
        do {
            atomicReferenceFieldUpdater = h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, vp0VarY)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return vp0VarY;
    }

    public final void v(q81 q81Var) {
        w(new hz(1, q81Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a0, code lost:
    
        y(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a3, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(defpackage.gg2 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.rz.g
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof defpackage.g5
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto L97
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof defpackage.iz
            r3 = 0
            if (r1 != 0) goto La0
            boolean r1 = r2 instanceof defpackage.cf3
            if (r1 != 0) goto La0
            boolean r1 = r2 instanceof defpackage.w70
            if (r1 == 0) goto L4d
            r0 = r2
            w70 r0 = (defpackage.w70) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = defpackage.w70.b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L49
            boolean r1 = r2 instanceof defpackage.wz
            if (r1 == 0) goto L97
            java.lang.Throwable r0 = r0.a
            boolean r1 = r8 instanceof defpackage.iz
            if (r1 == 0) goto L43
            iz r8 = (defpackage.iz) r8
            r7.j(r8, r0)
            return
        L43:
            cf3 r8 = (defpackage.cf3) r8
            r7.n(r8, r0)
            return
        L49:
            y(r8, r2)
            throw r3
        L4d:
            boolean r1 = r2 instanceof defpackage.u70
            if (r1 == 0) goto L80
            r1 = r2
            u70 r1 = (defpackage.u70) r1
            iz r4 = r1.b
            if (r4 != 0) goto L7c
            boolean r4 = r8 instanceof defpackage.cf3
            if (r4 == 0) goto L5d
            goto L97
        L5d:
            r4 = r8
            iz r4 = (defpackage.iz) r4
            java.lang.Throwable r5 = r1.e
            if (r5 == 0) goto L68
            r7.j(r4, r5)
            return
        L68:
            r5 = 29
            u70 r1 = defpackage.u70.a(r1, r4, r3, r5)
        L6e:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L75
            goto L97
        L75:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L6e
            goto L0
        L7c:
            y(r8, r2)
            throw r3
        L80:
            boolean r1 = r8 instanceof defpackage.cf3
            if (r1 == 0) goto L85
            goto L97
        L85:
            r3 = r8
            iz r3 = (defpackage.iz) r3
            u70 r1 = new u70
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        L91:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L98
        L97:
            return
        L98:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L91
            goto L0
        La0:
            y(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.w(gg2):void");
    }

    public final boolean x() {
        if (this.c == 2) {
            return kp0.h.get((kp0) this.d) != null;
        }
        return false;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
