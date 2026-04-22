package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class rc2 extends zn3 {
    public static final int[] n = new int[0];
    public final q81 e;
    public final q81 f;
    public int g;
    public mc2 h;
    public ArrayList i;
    public do3 j;
    public int[] k;
    public int l;
    public boolean m;

    public rc2(long j, do3 do3Var, q81 q81Var, q81 q81Var2) {
        super(j, do3Var);
        this.e = q81Var;
        this.f = q81Var2;
        this.j = do3.e;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (fo3.c) {
            this.j = this.j.k(j);
        }
    }

    public void B(mc2 mc2Var) {
        this.h = mc2Var;
    }

    public rc2 C(q81 q81Var, q81 q81Var2) {
        ie2 ie2Var;
        if (this.c) {
            su2.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            su2.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = fo3.c;
        synchronized (obj) {
            long j = fo3.e;
            fo3.e = j + 1;
            fo3.d = fo3.d.k(j);
            do3 do3VarD = d();
            r(do3VarD.k(j));
            ie2Var = new ie2(j, fo3.d(do3VarD, g() + 1, j), fo3.k(q81Var, e(), true), fo3.l(q81Var2, i()), this);
        }
        if (this.m || this.c) {
            return ie2Var;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = fo3.e;
            fo3.e = j2 + 1;
            s(j2);
            fo3.d = fo3.d.k(g());
        }
        r(fo3.d(d(), jG + 1, g()));
        return ie2Var;
    }

    @Override // defpackage.zn3
    public final void b() {
        fo3.d = fo3.d.b(g()).a(this.j);
    }

    @Override // defpackage.zn3
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (fo3.c) {
            o();
        }
        l();
    }

    @Override // defpackage.zn3
    public boolean f() {
        return false;
    }

    @Override // defpackage.zn3
    public int h() {
        return this.g;
    }

    @Override // defpackage.zn3
    public q81 i() {
        return this.f;
    }

    @Override // defpackage.zn3
    public void k() {
        this.l++;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    @Override // defpackage.zn3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l() {
        /*
            r17 = this;
            r0 = r17
            int r1 = r0.l
            if (r1 <= 0) goto L7
            goto Lc
        L7:
            java.lang.String r1 = "no pending nested snapshots"
            defpackage.su2.a(r1)
        Lc:
            int r1 = r0.l
            int r1 = r1 + (-1)
            r0.l = r1
            if (r1 != 0) goto L94
            boolean r1 = r0.m
            if (r1 != 0) goto L94
            mc2 r1 = r0.x()
            if (r1 == 0) goto L91
            boolean r2 = r0.m
            if (r2 == 0) goto L27
            java.lang.String r2 = "Unsupported operation on a snapshot that has been applied"
            defpackage.su2.b(r2)
        L27:
            r2 = 0
            r0.B(r2)
            long r2 = r0.g()
            java.lang.Object[] r4 = r1.b
            long[] r1 = r1.a
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L91
            r7 = 0
        L39:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L8c
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L53:
            if (r12 >= r10) goto L8a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L86
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            hr3 r13 = (defpackage.hr3) r13
            jr3 r13 = r13.a()
        L69:
            if (r13 == 0) goto L86
            long r14 = r13.a
            int r16 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r16 == 0) goto L7d
            do3 r6 = r0.j
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            boolean r6 = defpackage.l50.L(r6, r14)
            if (r6 == 0) goto L83
        L7d:
            uc3 r6 = defpackage.fo3.a
            r14 = 0
            r13.a = r14
        L83:
            jr3 r13 = r13.b
            goto L69
        L86:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L53
        L8a:
            if (r10 != r11) goto L91
        L8c:
            if (r7 == r5) goto L91
            int r7 = r7 + 1
            goto L39
        L91:
            r0.a()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.l():void");
    }

    @Override // defpackage.zn3
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.zn3
    public void n(hr3 hr3Var) {
        mc2 mc2VarX = x();
        if (mc2VarX == null) {
            int i = gd3.a;
            mc2VarX = new mc2();
            B(mc2VarX);
        }
        mc2VarX.a(hr3Var);
    }

    @Override // defpackage.zn3
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            fo3.u(this.k[i]);
        }
        o();
    }

    @Override // defpackage.zn3
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.zn3
    public zn3 u(q81 q81Var) {
        je2 je2Var;
        if (this.c) {
            su2.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            su2.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = fo3.c;
        synchronized (obj) {
            long j = fo3.e;
            fo3.e = j + 1;
            fo3.d = fo3.d.k(j);
            je2Var = new je2(j, fo3.d(d(), jG + 1, j), fo3.k(q81Var, e(), true), this);
        }
        if (this.m || this.c) {
            return je2Var;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = fo3.e;
            fo3.e = j2 + 1;
            s(j2);
            fo3.d = fo3.d.k(g());
        }
        r(fo3.d(d(), jG2 + 1, g()));
        return je2Var;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (fo3.c) {
            long j = fo3.e;
            fo3.e = j + 1;
            s(j);
            fo3.d = fo3.d.k(g());
        }
        r(fo3.d(d(), jG + 1, g()));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.vl5 w() {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.w():vl5");
    }

    public mc2 x() {
        return this.h;
    }

    @Override // defpackage.zn3
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public q81 e() {
        return this.e;
    }

    public final vl5 z(long j, mc2 mc2Var, HashMap map, do3 do3Var) {
        ArrayList arrayList;
        ArrayList arrayListX;
        ArrayList arrayList2;
        do3 do3Var2;
        Object[] objArr;
        long[] jArr;
        do3 do3Var3;
        Object[] objArr2;
        long[] jArr2;
        int i;
        long j2;
        ArrayList arrayList3;
        jr3 jr3VarB;
        do3 do3VarD = d().k(g()).d(this.j);
        Object[] objArr3 = mc2Var.b;
        long[] jArr3 = mc2Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            arrayList2 = null;
            arrayListX = null;
            while (true) {
                long j3 = jArr3[i2];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            hr3 hr3Var = (hr3) objArr3[(i2 << 3) + i4];
                            jArr2 = jArr3;
                            jr3 jr3VarA = hr3Var.a();
                            i = i4;
                            ArrayList arrayList4 = arrayList2;
                            jr3 jr3VarS = fo3.s(jr3VarA, j, do3Var);
                            if (jr3VarS == null) {
                                arrayList3 = arrayListX;
                                j2 = j3;
                            } else {
                                arrayList3 = arrayListX;
                                j2 = j3;
                                jr3 jr3VarS2 = fo3.s(jr3VarA, g(), do3VarD);
                                if (jr3VarS2 != null && jr3VarS2.a != 1 && !jr3VarS.equals(jr3VarS2)) {
                                    do3Var3 = do3VarD;
                                    jr3 jr3VarS3 = fo3.s(jr3VarA, g(), d());
                                    if (jr3VarS3 == null) {
                                        fo3.r();
                                        throw null;
                                    }
                                    if (map == null || (jr3VarB = (jr3) map.get(jr3VarS)) == null) {
                                        jr3VarB = hr3Var.b(jr3VarS2, jr3VarS, jr3VarS3);
                                    }
                                    if (jr3VarB == null) {
                                        return new ao3(this);
                                    }
                                    if (!jr3VarB.equals(jr3VarS3)) {
                                        if (jr3VarB.equals(jr3VarS)) {
                                            ArrayList arrayList5 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList5.add(new gm2(hr3Var, jr3VarS.b(g())));
                                            arrayListX = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayListX.add(hr3Var);
                                            arrayList2 = arrayList5;
                                        } else {
                                            arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList2.add(!jr3VarB.equals(jr3VarS2) ? new gm2(hr3Var, jr3VarB) : new gm2(hr3Var, jr3VarS2.b(g())));
                                        }
                                    }
                                    arrayListX = arrayList3;
                                }
                                arrayList2 = arrayList4;
                                arrayListX = arrayList3;
                            }
                            do3Var3 = do3VarD;
                            arrayList2 = arrayList4;
                            arrayListX = arrayList3;
                        } else {
                            do3Var3 = do3VarD;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i = i4;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i4 = i + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        do3VarD = do3Var3;
                    }
                    do3Var2 = do3VarD;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    do3Var2 = do3VarD;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i2 == length) {
                    arrayList = arrayList2;
                    break;
                }
                i2++;
                jArr3 = jArr;
                objArr3 = objArr;
                do3VarD = do3Var2;
            }
        } else {
            arrayList = null;
            arrayListX = null;
        }
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                gm2 gm2Var = (gm2) arrayList2.get(i5);
                hr3 hr3Var2 = (hr3) gm2Var.a;
                jr3 jr3Var = (jr3) gm2Var.b;
                jr3Var.a = j;
                synchronized (fo3.c) {
                    jr3Var.b = hr3Var2.a();
                    hr3Var2.B(jr3Var);
                }
            }
        }
        if (arrayListX != null) {
            int size2 = arrayListX.size();
            for (int i6 = 0; i6 < size2; i6++) {
                mc2Var.k((hr3) arrayListX.get(i6));
            }
            ArrayList arrayList6 = this.i;
            if (arrayList6 != null) {
                arrayListX = l50.X(arrayList6, arrayListX);
            }
            this.i = arrayListX;
        }
        return bo3.h;
    }
}
