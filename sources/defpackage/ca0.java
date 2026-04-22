package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ca0 implements u90 {
    public final v90 a;
    public final x24 b;
    public final AtomicReference c = new AtomicReference(null);
    public final Object d = new Object();
    public final pc2 e;
    public final on3 f;
    public final lc2 g;
    public final mc2 h;
    public final mc2 i;
    public final lc2 j;
    public final h10 k;
    public final h10 l;
    public final lc2 m;
    public lc2 n;
    public boolean o;
    public ca0 p;
    public int q;
    public final ye2 r;
    public final x43 s;
    public final q90 t;
    public int u;

    public ca0(v90 v90Var, x24 x24Var) {
        this.a = v90Var;
        this.b = x24Var;
        pc2 pc2Var = new pc2(new mc2());
        this.e = pc2Var;
        on3 on3Var = new on3();
        if (v90Var.c()) {
            on3Var.k = new sb2();
        }
        if (v90Var.e()) {
            on3Var.b();
        }
        this.f = on3Var;
        this.g = jg0.k();
        this.h = new mc2();
        this.i = new mc2();
        this.j = jg0.k();
        h10 h10Var = new h10();
        this.k = h10Var;
        h10 h10Var2 = new h10();
        this.l = h10Var2;
        this.m = jg0.k();
        this.n = jg0.k();
        ye2 ye2Var = new ye2(14, v90Var);
        this.r = ye2Var;
        this.s = new x43();
        this.t = new q90(x24Var, v90Var, on3Var, pc2Var, h10Var, h10Var2, ye2Var, this);
    }

    public final void a() {
        this.c.set(null);
        this.k.o.G();
        this.l.o.G();
        pc2 pc2Var = this.e;
        if (pc2Var.a.g()) {
            return;
        }
        x43 x43Var = this.s;
        try {
            x43Var.g(pc2Var, this.t.s());
            x43Var.d();
        } finally {
            x43Var.c();
        }
    }

    public final void b(Object obj, boolean z) {
        Object objG = this.g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof mc2;
        in1 in1Var = in1.a;
        mc2 mc2Var = this.h;
        mc2 mc2Var2 = this.i;
        lc2 lc2Var = this.m;
        if (!z2) {
            x13 x13Var = (x13) objG;
            if (jg0.t(lc2Var, obj, x13Var) || x13Var.b(obj) == in1Var) {
                return;
            }
            if (x13Var.g == null || z) {
                mc2Var.a(x13Var);
                return;
            } else {
                mc2Var2.a(x13Var);
                return;
            }
        }
        mc2 mc2Var3 = (mc2) objG;
        Object[] objArr = mc2Var3.b;
        long[] jArr = mc2Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        x13 x13Var2 = (x13) objArr[(i << 3) + i3];
                        if (!jg0.t(lc2Var, obj, x13Var2) && x13Var2.b(obj) != in1Var) {
                            if (x13Var2.g == null || z) {
                                mc2Var.a(x13Var2);
                            } else {
                                mc2Var2.a(x13Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0183 A[EDGE_INSN: B:73:0x0183->B:224:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.util.Set r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.c(java.util.Set, boolean):void");
    }

    public final void d() {
        synchronized (this.d) {
            try {
                e(this.k);
                k();
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        x43 x43Var = this.s;
                        try {
                            x43Var.g(this.e, this.t.s());
                            x43Var.d();
                            x43Var.c();
                        } catch (Throwable th2) {
                            x43Var.c();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ea A[Catch: all -> 0x01ee, TRY_LEAVE, TryCatch #10 {all -> 0x01ee, blocks: (B:122:0x01e2, B:124:0x01ea), top: B:150:0x01e2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.h10 r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.e(h10):void");
    }

    public final void f() {
        synchronized (this.d) {
            try {
                if (this.l.o.J()) {
                    e(this.l);
                }
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        x43 x43Var = this.s;
                        try {
                            x43Var.g(this.e, this.t.s());
                            x43Var.d();
                            x43Var.c();
                        } catch (Throwable th2) {
                            x43Var.c();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public final void g() {
        x43 x43Var;
        synchronized (this.d) {
            try {
                this.t.v = null;
                if (!this.e.a.g()) {
                    x43Var = this.s;
                    try {
                        x43Var.g(this.e, this.t.s());
                        x43Var.d();
                        x43Var.c();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        x43Var = this.s;
                        try {
                            x43Var.g(this.e, this.t.s());
                            x43Var.d();
                            x43Var.c();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.h():void");
    }

    public final void i(e91 e91Var) {
        try {
            synchronized (this.d) {
                j();
                lc2 lc2Var = this.n;
                this.n = jg0.k();
                try {
                    q90 q90Var = this.t;
                    if (!q90Var.e.o.I()) {
                        s90.a("Expected applyChanges() to have been called");
                    }
                    q90Var.j(lc2Var, e91Var);
                } finally {
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.e.a.g()) {
                    x43 x43Var = this.s;
                    try {
                        x43Var.g(this.e, this.t.s());
                        x43Var.d();
                        x43Var.c();
                    } catch (Throwable th2) {
                        x43Var.c();
                        throw th2;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                a();
                throw th3;
            }
        }
    }

    public final void j() {
        Object obj = ll0.a;
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                s90.b("pending composition has not been applied");
                throw new x70();
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                s90.b("corrupt pendingModifications drain: " + atomicReference);
                throw new x70();
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void k() {
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(null);
        if (um1.d(andSet, ll0.a)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            s90.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            return;
        }
        s90.b("corrupt pendingModifications drain: " + atomicReference);
        throw new x70();
    }

    public final void l() {
        gw0 gw0Var = gw0.a;
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(gw0Var);
        if (um1.d(andSet, ll0.a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            s90.b("corrupt pendingModifications drain: " + atomicReference);
            throw new x70();
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void m(ArrayList arrayList) {
        pc2 pc2Var = this.e;
        q90 q90Var = this.t;
        if (arrayList.size() > 0) {
            ((pa2) ((gm2) arrayList.get(0)).a).getClass();
            s90.a("Check failed");
        }
        try {
            q90Var.getClass();
            try {
                q90Var.u(arrayList);
                q90Var.e();
            } catch (Throwable th) {
                q90Var.a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!pc2Var.a.g()) {
                    x43 x43Var = this.s;
                    try {
                        x43Var.g(pc2Var, q90Var.s());
                        x43Var.d();
                        x43Var.c();
                    } catch (Throwable th3) {
                        x43Var.c();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final in1 n(x13 x13Var, Object obj) {
        ca0 ca0Var;
        int i = x13Var.b;
        if ((i & 2) != 0) {
            x13Var.b = i | 4;
        }
        pb pbVar = x13Var.c;
        if (pbVar == null || !pbVar.a()) {
            return in1.a;
        }
        if (this.f.k(pbVar)) {
            if (x13Var.d == null) {
                return in1.a;
            }
            in1 in1VarP = p(x13Var, pbVar, obj);
            if (in1VarP != in1.a) {
                this.r.h();
            }
            return in1VarP;
        }
        synchronized (this.d) {
            ca0Var = this.p;
        }
        if (ca0Var != null) {
            q90 q90Var = ca0Var.t;
            if (q90Var.F && q90Var.R(x13Var, obj)) {
                return in1.d;
            }
        }
        return in1.a;
    }

    public final void o() {
        ca0 ca0Var;
        synchronized (this.d) {
            try {
                for (Object obj : this.f.c) {
                    x13 x13Var = obj instanceof x13 ? (x13) obj : null;
                    if (x13Var != null && (ca0Var = x13Var.a) != null) {
                        ca0Var.n(x13Var, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2 A[Catch: all -> 0x0042, EDGE_INSN: B:81:0x00d2->B:66:0x00d2 BREAK  A[LOOP:0: B:48:0x0089->B:62:0x00ca], EDGE_INSN: B:82:0x00d2->B:66:0x00d2 BREAK  A[LOOP:0: B:48:0x0089->B:62:0x00ca], TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0047, B:27:0x004d, B:32:0x0058, B:36:0x005e, B:37:0x0067, B:40:0x006d, B:41:0x0073, B:43:0x0079, B:45:0x007d, B:48:0x0089, B:50:0x0099, B:52:0x00a5, B:54:0x00af, B:58:0x00be, B:62:0x00ca, B:63:0x00cd, B:66:0x00d2), top: B:79:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.in1 p(defpackage.x13 r21, defpackage.pb r22, java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.p(x13, pb, java.lang.Object):in1");
    }

    public final void q(Object obj) {
        Object objG = this.g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof mc2;
        in1 in1Var = in1.d;
        lc2 lc2Var = this.m;
        if (!z) {
            x13 x13Var = (x13) objG;
            if (x13Var.b(obj) == in1Var) {
                jg0.h(lc2Var, obj, x13Var);
                return;
            }
            return;
        }
        mc2 mc2Var = (mc2) objG;
        Object[] objArr = mc2Var.b;
        long[] jArr = mc2Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        x13 x13Var2 = (x13) objArr[(i << 3) + i3];
                        if (x13Var2.b(obj) == in1Var) {
                            jg0.h(lc2Var, obj, x13Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(java.util.Set r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof defpackage.hd3
            lc2 r3 = r0.j
            lc2 r0 = r0.g
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L5e
            hd3 r1 = (defpackage.hd3) r1
            mc2 r1 = r1.a
            java.lang.Object[] r2 = r1.b
            long[] r1 = r1.a
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L7b
            r7 = r4
        L1c:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L36:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r2[r13]
            boolean r14 = r0.c(r13)
            if (r14 != 0) goto L52
            boolean r13 = r3.c(r13)
            if (r13 == 0) goto L53
        L52:
            return r5
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L36
        L57:
            if (r10 != r11) goto L7b
        L59:
            if (r7 == r6) goto L7b
            int r7 = r7 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()
            boolean r6 = r0.c(r2)
            if (r6 != 0) goto L7a
            boolean r2 = r3.c(r2)
            if (r2 == 0) goto L64
        L7a:
            return r5
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.r(java.util.Set):boolean");
    }

    public final boolean s() {
        boolean zJ;
        synchronized (this.d) {
            j();
            try {
                lc2 lc2Var = this.n;
                this.n = jg0.k();
                try {
                    q90 q90Var = this.t;
                    bl2 bl2Var = q90Var.e.o;
                    if (!bl2Var.I()) {
                        s90.a("Expected applyChanges() to have been called");
                    }
                    if (lc2Var.e > 0 || !q90Var.s.isEmpty()) {
                        q90Var.j(lc2Var, null);
                        zJ = bl2Var.J();
                    } else {
                        zJ = false;
                    }
                    if (!zJ) {
                        k();
                    }
                } catch (Throwable th) {
                    this.n = lc2Var;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!this.e.a.g()) {
                        x43 x43Var = this.s;
                        try {
                            x43Var.g(this.e, this.t.s());
                            x43Var.d();
                            x43Var.c();
                        } catch (Throwable th3) {
                            x43Var.c();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
        return zJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(hd3 hd3Var) {
        Object obj;
        while (true) {
            Object obj2 = this.c.get();
            if (obj2 == null || obj2.equals(ll0.a)) {
                obj = hd3Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, hd3Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    m23.m(this.c, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = hd3Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.c;
            while (!atomicReference.compareAndSet(obj2, obj)) {
                if (atomicReference.get() != obj2) {
                    break;
                }
            }
            if (obj2 == null) {
                synchronized (this.d) {
                    k();
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.u(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.d
            monitor-enter(r0)
            r14.q(r15)     // Catch: java.lang.Throwable -> L4f
            lc2 r1 = r14.j     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r1.g(r15)     // Catch: java.lang.Throwable -> L4f
            if (r15 == 0) goto L61
            boolean r1 = r15 instanceof defpackage.mc2     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L5c
            mc2 r15 = (defpackage.mc2) r15     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r1 = r15.b     // Catch: java.lang.Throwable -> L4f
            long[] r15 = r15.a     // Catch: java.lang.Throwable -> L4f
            int r2 = r15.length     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + (-2)
            if (r2 < 0) goto L61
            r3 = 0
            r4 = r3
        L1f:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L4f
            long r7 = ~r5     // Catch: java.lang.Throwable -> L4f
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L4f
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L4f
            ho0 r10 = (defpackage.ho0) r10     // Catch: java.lang.Throwable -> L4f
            r14.q(r10)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r14 = move-exception
            goto L63
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L55:
            if (r7 != r8) goto L61
        L57:
            if (r4 == r2) goto L61
            int r4 = r4 + 1
            goto L1f
        L5c:
            ho0 r15 = (defpackage.ho0) r15     // Catch: java.lang.Throwable -> L4f
            r14.q(r15)     // Catch: java.lang.Throwable -> L4f
        L61:
            monitor-exit(r0)
            return
        L63:
            monitor-exit(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca0.v(java.lang.Object):void");
    }
}
