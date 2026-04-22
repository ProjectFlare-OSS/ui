package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class uz1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(uz1.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(uz1.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(uz1.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean e(uz1 uz1Var, int i) {
        while (true) {
            uz1 uz1VarF = f();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            if (uz1VarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    uz1VarF = (uz1) obj;
                    if (!uz1VarF.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(uz1VarF);
                }
            }
            if (uz1VarF instanceof nx1) {
                return (((nx1) uz1VarF).d & i) == 0 && uz1VarF.e(uz1Var, i);
            }
            atomicReferenceFieldUpdater.set(uz1Var, uz1VarF);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
            atomicReferenceFieldUpdater2.set(uz1Var, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(uz1VarF, this, uz1Var)) {
                if (atomicReferenceFieldUpdater2.get(uz1VarF) != this) {
                    break;
                }
            }
            uz1Var.g(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r6 = ((defpackage.i53) r6).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.uz1 f() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.uz1.b
            java.lang.Object r1 = r0.get(r9)
            uz1 r1 = (defpackage.uz1) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.uz1.a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            goto L1c
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
        L1c:
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.i()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof defpackage.i53
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            i53 r6 = (defpackage.i53) r6
            uz1 r6 = r6.a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            uz1 r3 = (defpackage.uz1) r3
            goto Lb
        L4b:
            r6.getClass()
            r4 = r6
            uz1 r4 = (defpackage.uz1) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz1.f():uz1");
    }

    public final void g(uz1 uz1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            uz1 uz1Var2 = (uz1) atomicReferenceFieldUpdater.get(uz1Var);
            if (a.get(this) != uz1Var) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(uz1Var, uz1Var2, this)) {
                if (atomicReferenceFieldUpdater.get(uz1Var) != uz1Var2) {
                    break;
                }
            }
            if (i()) {
                uz1Var.f();
                return;
            }
            return;
        }
    }

    public final uz1 h() {
        Object obj = a.get(this);
        i53 i53Var = obj instanceof i53 ? (i53) obj : null;
        if (i53Var != null) {
            return i53Var.a;
        }
        obj.getClass();
        return (uz1) obj;
    }

    public boolean i() {
        return a.get(this) instanceof i53;
    }

    public String toString() {
        return new tz1(this, ll0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ll0.w(this);
    }
}
