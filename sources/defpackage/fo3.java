package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fo3 {
    public static final uc3 a = new uc3(22);
    public static final jo2 b = new jo2(18);
    public static final Object c = new Object();
    public static do3 d;
    public static long e;
    public static final sd0 f;
    public static final ve g;
    public static List h;
    public static List i;
    public static final eb1 j;
    public static final qm k;

    /* JADX WARN: Type inference failed for: r2v2, types: [int[], java.lang.Cloneable] */
    static {
        do3 do3Var = do3.e;
        d = do3Var;
        e = 2L;
        sd0 sd0Var = new sd0(2);
        sd0Var.b = new long[16];
        sd0Var.e = new int[16];
        ?? r2 = new int[16];
        byte b2 = 0;
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            r2[i2] = i3;
            i2 = i3;
        }
        sd0Var.f = r2;
        f = sd0Var;
        ve veVar = new ve(10, b2);
        veVar.c = new int[16];
        veVar.d = new rc4[16];
        g = veVar;
        cw0 cw0Var = cw0.a;
        h = cw0Var;
        i = cw0Var;
        long j2 = e;
        e = 1 + j2;
        eb1 eb1Var = new eb1(j2, do3Var, null, new qw(4));
        d = d.k(eb1Var.b);
        j = eb1Var;
        k = new qm(0);
    }

    public static final void a() {
        e(a);
    }

    public static final HashMap b(long j2, rc2 rc2Var, do3 do3Var) {
        long[] jArr;
        do3 do3Var2;
        long[] jArr2;
        do3 do3Var3;
        int i2;
        int i3;
        jr3 jr3VarS;
        mc2 mc2VarX = rc2Var.x();
        if (mc2VarX != null) {
            long jG = rc2Var.g();
            do3 do3VarD = rc2Var.d().k(jG).d(rc2Var.j);
            Object[] objArr = mc2VarX.b;
            long[] jArr3 = mc2VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                hr3 hr3Var = (hr3) objArr[(i4 << 3) + i7];
                                jr3 jr3VarA = hr3Var.a();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                jr3 jr3VarS2 = s(jr3VarA, j2, do3Var);
                                if (jr3VarS2 == null || (jr3VarS = s(jr3VarA, jG, do3VarD)) == null || jr3VarS2.equals(jr3VarS)) {
                                    do3Var3 = do3VarD;
                                } else {
                                    do3Var3 = do3VarD;
                                    jr3 jr3VarS3 = s(jr3VarA, jG, rc2Var.d());
                                    if (jr3VarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    jr3 jr3VarB = hr3Var.b(jr3VarS, jr3VarS2, jr3VarS3);
                                    if (jr3VarB == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(jr3VarS2, jr3VarB);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                do3Var3 = do3VarD;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            do3VarD = do3Var3;
                        }
                        jArr = jArr3;
                        do3Var2 = do3VarD;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        do3Var2 = do3VarD;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    do3VarD = do3Var2;
                }
            }
        }
        return null;
    }

    public static final void c(zn3 zn3Var) {
        long j2;
        if (d.c(zn3Var.g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(zn3Var.g());
        sb.append(", disposed=");
        sb.append(zn3Var.c);
        sb.append(", applied=");
        rc2 rc2Var = zn3Var instanceof rc2 ? (rc2) zn3Var : null;
        sb.append(rc2Var != null ? Boolean.valueOf(rc2Var.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (c) {
            sd0 sd0Var = f;
            j2 = sd0Var.c > 0 ? ((long[]) sd0Var.b)[0] : -1L;
        }
        sb.append(j2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final do3 d(do3 do3Var, long j2, long j3) {
        while (um1.h(j2, j3) < 0) {
            do3Var = do3Var.k(j2);
            j2++;
        }
        return do3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.q81 r15) {
        /*
            eb1 r0 = defpackage.fo3.j
            java.lang.Object r1 = defpackage.fo3.c
            monitor-enter(r1)
            mc2 r2 = r0.h     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L13
            qm r3 = defpackage.fo3.k     // Catch: java.lang.Throwable -> L10
            r4 = 1
            r3.addAndGet(r4)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r15 = move-exception
            goto L9a
        L13:
            java.lang.Object r15 = v(r0, r15)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L47
            r3 = -1
            java.util.List r4 = defpackage.fo3.h     // Catch: java.lang.Throwable -> L39
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L39
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L39
            r6 = r1
        L26:
            if (r6 >= r5) goto L3b
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L39
            e91 r7 = (defpackage.e91) r7     // Catch: java.lang.Throwable -> L39
            hd3 r8 = new hd3     // Catch: java.lang.Throwable -> L39
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L39
            r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L39
            int r6 = r6 + 1
            goto L26
        L39:
            r15 = move-exception
            goto L41
        L3b:
            qm r0 = defpackage.fo3.k
            r0.addAndGet(r3)
            goto L47
        L41:
            qm r0 = defpackage.fo3.k
            r0.addAndGet(r3)
            throw r15
        L47:
            java.lang.Object r0 = defpackage.fo3.c
            monitor-enter(r0)
            f()     // Catch: java.lang.Throwable -> L89
            if (r2 == 0) goto L96
            java.lang.Object[] r3 = r2.b     // Catch: java.lang.Throwable -> L89
            long[] r2 = r2.a     // Catch: java.lang.Throwable -> L89
            int r4 = r2.length     // Catch: java.lang.Throwable -> L89
            int r4 = r4 + (-2)
            if (r4 < 0) goto L96
            r5 = r1
        L59:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L89
            long r8 = ~r6     // Catch: java.lang.Throwable -> L89
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L91
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L89
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L73:
            if (r10 >= r8) goto L8f
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L8b
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L89
            hr3 r11 = (defpackage.hr3) r11     // Catch: java.lang.Throwable -> L89
            q(r11)     // Catch: java.lang.Throwable -> L89
            goto L8b
        L89:
            r15 = move-exception
            goto L98
        L8b:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L73
        L8f:
            if (r8 != r9) goto L96
        L91:
            if (r5 == r4) goto L96
            int r5 = r5 + 1
            goto L59
        L96:
            monitor-exit(r0)
            return r15
        L98:
            monitor-exit(r0)
            throw r15
        L9a:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo3.e(q81):java.lang.Object");
    }

    public static final void f() {
        ve veVar = g;
        int i2 = veVar.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            rc4 rc4Var = ((rc4[]) veVar.d)[i3];
            Object obj = rc4Var != null ? rc4Var.get() : null;
            if (obj != null && p((hr3) obj)) {
                if (i4 != i3) {
                    ((rc4[]) veVar.d)[i4] = rc4Var;
                    int[] iArr = (int[]) veVar.c;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((rc4[]) veVar.d)[i5] = null;
            ((int[]) veVar.c)[i5] = 0;
        }
        if (i4 != i2) {
            veVar.b = i4;
        }
    }

    public static final zn3 g(zn3 zn3Var, q81 q81Var, boolean z) {
        boolean z2 = zn3Var instanceof rc2;
        if (z2 || zn3Var == null) {
            return new o24(z2 ? (rc2) zn3Var : null, q81Var, null, false, z);
        }
        return new p24(zn3Var, q81Var, false, z);
    }

    public static final jr3 h(jr3 jr3Var) {
        jr3 jr3VarS;
        zn3 zn3VarJ = j();
        jr3 jr3VarS2 = s(jr3Var, zn3VarJ.g(), zn3VarJ.d());
        if (jr3VarS2 != null) {
            return jr3VarS2;
        }
        synchronized (c) {
            zn3 zn3VarJ2 = j();
            jr3VarS = s(jr3Var, zn3VarJ2.g(), zn3VarJ2.d());
        }
        if (jr3VarS != null) {
            return jr3VarS;
        }
        r();
        throw null;
    }

    public static final jr3 i(jr3 jr3Var, zn3 zn3Var) {
        jr3 jr3VarS;
        jr3 jr3VarS2 = s(jr3Var, zn3Var.g(), zn3Var.d());
        if (jr3VarS2 != null) {
            return jr3VarS2;
        }
        synchronized (c) {
            jr3VarS = s(jr3Var, zn3Var.g(), zn3Var.d());
        }
        if (jr3VarS != null) {
            return jr3VarS;
        }
        r();
        throw null;
    }

    public static final zn3 j() {
        zn3 zn3Var = (zn3) b.get();
        return zn3Var == null ? j : zn3Var;
    }

    public static final q81 k(q81 q81Var, q81 q81Var2, boolean z) {
        if (!z) {
            q81Var2 = null;
        }
        return (q81Var == null || q81Var2 == null || q81Var == q81Var2) ? q81Var == null ? q81Var2 : q81Var : new eo3(q81Var, q81Var2, 0);
    }

    public static final q81 l(q81 q81Var, q81 q81Var2) {
        return (q81Var == null || q81Var2 == null || q81Var == q81Var2) ? q81Var == null ? q81Var2 : q81Var : new eo3(q81Var, q81Var2, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        r3 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.jr3 m(defpackage.jr3 r10, defpackage.hr3 r11) {
        /*
            jr3 r0 = r11.a()
            long r1 = defpackage.fo3.e
            sd0 r3 = defpackage.fo3.f
            int r4 = r3.c
            if (r4 <= 0) goto L14
            java.lang.Object r1 = r3.b
            long[] r1 = (long[]) r1
            r2 = 0
            r2 = r1[r2]
            r1 = r2
        L14:
            r3 = 1
            long r1 = r1 - r3
            r3 = 0
            r4 = r3
        L19:
            if (r0 == 0) goto L4b
            long r5 = r0.a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L24
            goto L44
        L24:
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L48
            int r7 = defpackage.um1.h(r5, r1)
            if (r7 > 0) goto L48
            do3 r7 = defpackage.do3.e
            boolean r5 = r7.c(r5)
            if (r5 != 0) goto L48
            if (r4 != 0) goto L3a
            r4 = r0
            goto L48
        L3a:
            long r1 = r0.a
            long r5 = r4.a
            int r1 = defpackage.um1.h(r1, r5)
            if (r1 >= 0) goto L46
        L44:
            r3 = r0
            goto L4b
        L46:
            r3 = r4
            goto L4b
        L48:
            jr3 r0 = r0.b
            goto L19
        L4b:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == 0) goto L55
            r3.a = r0
            return r3
        L55:
            jr3 r10 = r10.b(r0)
            jr3 r0 = r11.a()
            r10.b = r0
            r11.B(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo3.m(jr3, hr3):jr3");
    }

    public static final void n(zn3 zn3Var, hr3 hr3Var) {
        zn3Var.t(zn3Var.h() + 1);
        q81 q81VarI = zn3Var.i();
        if (q81VarI != null) {
            q81VarI.invoke(hr3Var);
        }
    }

    public static final jr3 o(jr3 jr3Var, ir3 ir3Var, zn3 zn3Var, jr3 jr3Var2) {
        jr3 jr3VarM;
        if (zn3Var.f()) {
            zn3Var.n(ir3Var);
        }
        long jG = zn3Var.g();
        if (jr3Var2.a == jG) {
            return jr3Var2;
        }
        synchronized (c) {
            jr3VarM = m(jr3Var, ir3Var);
        }
        jr3VarM.a = jG;
        if (jr3Var2.a != 1) {
            zn3Var.n(ir3Var);
        }
        return jr3VarM;
    }

    public static final boolean p(hr3 hr3Var) {
        jr3 jr3Var;
        long j2 = e;
        sd0 sd0Var = f;
        if (sd0Var.c > 0) {
            j2 = ((long[]) sd0Var.b)[0];
        }
        jr3 jr3Var2 = null;
        jr3 jr3VarA = null;
        int i2 = 0;
        for (jr3 jr3VarA2 = hr3Var.a(); jr3VarA2 != null; jr3VarA2 = jr3VarA2.b) {
            long j3 = jr3VarA2.a;
            if (j3 != 0) {
                if (um1.h(j3, j2) >= 0) {
                    i2++;
                } else if (jr3Var2 == null) {
                    i2++;
                    jr3Var2 = jr3VarA2;
                } else {
                    if (um1.h(jr3VarA2.a, jr3Var2.a) < 0) {
                        jr3Var = jr3Var2;
                        jr3Var2 = jr3VarA2;
                    } else {
                        jr3Var = jr3VarA2;
                    }
                    if (jr3VarA == null) {
                        jr3VarA = hr3Var.a();
                        jr3 jr3Var3 = jr3VarA;
                        while (true) {
                            if (jr3VarA == null) {
                                jr3VarA = jr3Var3;
                                break;
                            }
                            if (um1.h(jr3VarA.a, j2) >= 0) {
                                break;
                            }
                            if (um1.h(jr3Var3.a, jr3VarA.a) < 0) {
                                jr3Var3 = jr3VarA;
                            }
                            jr3VarA = jr3VarA.b;
                        }
                    }
                    jr3Var2.a = 0L;
                    jr3Var2.a(jr3VarA);
                    jr3Var2 = jr3Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void q(hr3 hr3Var) {
        if (p(hr3Var)) {
            ve veVar = g;
            int i2 = veVar.b;
            int iIdentityHashCode = System.identityHashCode(hr3Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = veVar.b - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) veVar.c)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        rc4 rc4Var = ((rc4[]) veVar.d)[i6];
                        if (hr3Var == (rc4Var != null ? rc4Var.get() : null)) {
                            i3 = i6;
                        } else {
                            for (int i8 = i6 - 1; -1 < i8 && ((int[]) veVar.c)[i8] == iIdentityHashCode; i8--) {
                                rc4 rc4Var2 = ((rc4[]) veVar.d)[i8];
                                if ((rc4Var2 != null ? rc4Var2.get() : null) == hr3Var) {
                                    i3 = i8;
                                    break;
                                }
                            }
                            i6++;
                            int i9 = veVar.b;
                            while (true) {
                                if (i6 >= i9) {
                                    i3 = -(veVar.b + 1);
                                    break;
                                } else {
                                    if (((int[]) veVar.c)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    rc4 rc4Var3 = ((rc4[]) veVar.d)[i6];
                                    if ((rc4Var3 != null ? rc4Var3.get() : null) == hr3Var) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            i3 = i6;
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            rc4[] rc4VarArr = (rc4[]) veVar.d;
            int length = rc4VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                rc4[] rc4VarArr2 = new rc4[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(rc4VarArr, i10, rc4VarArr2, i12, i2 - i10);
                System.arraycopy((rc4[]) veVar.d, 0, rc4VarArr2, 0, i10);
                bm.W(i12, i10, i2, (int[]) veVar.c, iArr);
                bm.a0(0, i10, 6, (int[]) veVar.c, iArr);
                veVar.d = rc4VarArr2;
                veVar.c = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(rc4VarArr, i10, rc4VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) veVar.c;
                bm.W(i13, i10, i2, iArr2, iArr2);
            }
            ((rc4[]) veVar.d)[i10] = new rc4(hr3Var);
            ((int[]) veVar.c)[i10] = iIdentityHashCode;
            veVar.b++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final jr3 s(jr3 jr3Var, long j2, do3 do3Var) {
        jr3 jr3Var2 = null;
        while (jr3Var != null) {
            long j3 = jr3Var.a;
            if (j3 != 0 && um1.h(j3, j2) <= 0 && !do3Var.c(j3) && (jr3Var2 == null || um1.h(jr3Var2.a, jr3Var.a) < 0)) {
                jr3Var2 = jr3Var;
            }
            jr3Var = jr3Var.b;
        }
        if (jr3Var2 != null) {
            return jr3Var2;
        }
        return null;
    }

    public static final jr3 t(jr3 jr3Var, hr3 hr3Var) {
        jr3 jr3VarS;
        zn3 zn3VarJ = j();
        q81 q81VarE = zn3VarJ.e();
        if (q81VarE != null) {
            q81VarE.invoke(hr3Var);
        }
        jr3 jr3VarS2 = s(jr3Var, zn3VarJ.g(), zn3VarJ.d());
        if (jr3VarS2 != null) {
            return jr3VarS2;
        }
        synchronized (c) {
            zn3 zn3VarJ2 = j();
            jr3 jr3VarA = hr3Var.a();
            jr3VarA.getClass();
            jr3VarS = s(jr3VarA, zn3VarJ2.g(), zn3VarJ2.d());
            if (jr3VarS == null) {
                r();
                throw null;
            }
        }
        return jr3VarS;
    }

    public static final void u(int i2) {
        sd0 sd0Var = f;
        int i3 = ((int[]) sd0Var.f)[i2];
        sd0Var.e(i3, sd0Var.c - 1);
        sd0Var.c--;
        long[] jArr = (long[]) sd0Var.b;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (um1.h(jArr[i5], j2) <= 0) {
                break;
            }
            sd0Var.e(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) sd0Var.b;
        int i6 = sd0Var.c >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < sd0Var.c && um1.h(jArr2[i7], jArr2[i8]) < 0) {
                if (um1.h(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                sd0Var.e(i7, i3);
                i3 = i7;
            } else {
                if (um1.h(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                sd0Var.e(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) sd0Var.f)[i2] = sd0Var.d;
        sd0Var.d = i2;
    }

    public static final Object v(eb1 eb1Var, q81 q81Var) {
        long j2 = eb1Var.b;
        Object objInvoke = q81Var.invoke(d.b(j2));
        long j3 = e;
        e = 1 + j3;
        do3 do3VarB = d.b(j2);
        d = do3VarB;
        eb1Var.b = j3;
        eb1Var.a = do3VarB;
        eb1Var.g = 0;
        eb1Var.h = null;
        eb1Var.o();
        d = d.k(j3);
        return objInvoke;
    }

    public static final jr3 w(jr3 jr3Var, hr3 hr3Var, zn3 zn3Var) {
        jr3 jr3VarS;
        if (zn3Var.f()) {
            zn3Var.n(hr3Var);
        }
        long jG = zn3Var.g();
        jr3 jr3VarS2 = s(jr3Var, jG, zn3Var.d());
        if (jr3VarS2 == null) {
            r();
            throw null;
        }
        if (jr3VarS2.a == zn3Var.g()) {
            return jr3VarS2;
        }
        synchronized (c) {
            jr3VarS = s(hr3Var.a(), jG, zn3Var.d());
            if (jr3VarS == null) {
                r();
                throw null;
            }
            if (jr3VarS.a != jG) {
                jr3 jr3VarM = m(jr3VarS, hr3Var);
                jr3VarM.a(jr3VarS);
                jr3VarM.a = zn3Var.g();
                jr3VarS = jr3VarM;
            }
        }
        if (jr3VarS2.a != 1) {
            zn3Var.n(hr3Var);
        }
        return jr3VarS;
    }
}
