package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd0 extends ad0 {
    public a10[] A0;
    public a10[] B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public WeakReference F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public final HashSet J0;
    public final ps K0;
    public ArrayList p0 = new ArrayList();
    public final s15 q0 = new s15(this);
    public final co0 r0;
    public int s0;
    public oc0 t0;
    public boolean u0;
    public final zw1 v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public bd0() {
        co0 co0Var = new co0();
        co0Var.a = true;
        co0Var.b = true;
        co0Var.e = new ArrayList();
        new ArrayList();
        co0Var.g = null;
        co0Var.h = new ps();
        co0Var.f = new ArrayList();
        co0Var.c = this;
        co0Var.d = this;
        this.r0 = co0Var;
        this.t0 = null;
        this.u0 = false;
        this.v0 = new zw1();
        this.y0 = 0;
        this.z0 = 0;
        this.A0 = new a10[4];
        this.B0 = new a10[4];
        this.C0 = 257;
        this.D0 = false;
        this.E0 = false;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = new HashSet();
        this.K0 = new ps();
    }

    public static void R(ad0 ad0Var, oc0 oc0Var, ps psVar) {
        int i;
        int i2;
        if (oc0Var == null) {
            return;
        }
        int i3 = ad0Var.f0;
        int[] iArr = ad0Var.t;
        if (i3 == 8 || (ad0Var instanceof hd1) || (ad0Var instanceof qq)) {
            psVar.e = 0;
            psVar.f = 0;
            return;
        }
        int[] iArr2 = ad0Var.o0;
        psVar.a = iArr2[0];
        psVar.b = iArr2[1];
        psVar.c = ad0Var.o();
        psVar.d = ad0Var.i();
        psVar.i = false;
        psVar.j = 0;
        boolean z = psVar.a == 3;
        boolean z2 = psVar.b == 3;
        boolean z3 = z && ad0Var.V > 0.0f;
        boolean z4 = z2 && ad0Var.V > 0.0f;
        if (z && ad0Var.r(0) && ad0Var.r == 0 && !z3) {
            psVar.a = 2;
            if (z2 && ad0Var.s == 0) {
                psVar.a = 1;
            }
            z = false;
        }
        if (z2 && ad0Var.r(1) && ad0Var.s == 0 && !z4) {
            psVar.b = 2;
            if (z && ad0Var.r == 0) {
                psVar.b = 1;
            }
            z2 = false;
        }
        if (ad0Var.y()) {
            psVar.a = 1;
            z = false;
        }
        if (ad0Var.z()) {
            psVar.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                psVar.a = 1;
            } else if (!z2) {
                if (psVar.b == 1) {
                    i2 = psVar.d;
                } else {
                    psVar.a = 2;
                    oc0Var.b(ad0Var, psVar);
                    i2 = psVar.f;
                }
                psVar.a = 1;
                psVar.c = (int) (ad0Var.V * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                psVar.b = 1;
            } else if (!z) {
                if (psVar.a == 1) {
                    i = psVar.c;
                } else {
                    psVar.b = 2;
                    oc0Var.b(ad0Var, psVar);
                    i = psVar.e;
                }
                psVar.b = 1;
                int i4 = ad0Var.W;
                float f = ad0Var.V;
                if (i4 == -1) {
                    psVar.d = (int) (i / f);
                } else {
                    psVar.d = (int) (f * i);
                }
            }
        }
        oc0Var.b(ad0Var, psVar);
        ad0Var.K(psVar.e);
        ad0Var.H(psVar.f);
        ad0Var.E = psVar.h;
        int i5 = psVar.g;
        ad0Var.Z = i5;
        ad0Var.E = i5 > 0;
        psVar.j = 0;
    }

    @Override // defpackage.ad0
    public final void A() {
        this.v0.t();
        this.w0 = 0;
        this.x0 = 0;
        this.p0.clear();
        super.A();
    }

    @Override // defpackage.ad0
    public final void C(s15 s15Var) {
        super.C(s15Var);
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            ((ad0) this.p0.get(i)).C(s15Var);
        }
    }

    @Override // defpackage.ad0
    public final void L(boolean z, boolean z2) {
        super.L(z, z2);
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            ((ad0) this.p0.get(i)).L(z, z2);
        }
    }

    public final void N(ad0 ad0Var, int i) {
        if (i == 0) {
            int i2 = this.y0 + 1;
            a10[] a10VarArr = this.B0;
            if (i2 >= a10VarArr.length) {
                this.B0 = (a10[]) Arrays.copyOf(a10VarArr, a10VarArr.length * 2);
            }
            a10[] a10VarArr2 = this.B0;
            int i3 = this.y0;
            a10VarArr2[i3] = new a10(ad0Var, 0, this.u0);
            this.y0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.z0 + 1;
            a10[] a10VarArr3 = this.A0;
            if (i4 >= a10VarArr3.length) {
                this.A0 = (a10[]) Arrays.copyOf(a10VarArr3, a10VarArr3.length * 2);
            }
            a10[] a10VarArr4 = this.A0;
            int i5 = this.z0;
            a10VarArr4[i5] = new a10(ad0Var, 1, this.u0);
            this.z0 = i5 + 1;
        }
    }

    public final void O(zw1 zw1Var) {
        bd0 bd0Var;
        zw1 zw1Var2;
        boolean zS = S(64);
        b(zw1Var, zS);
        int size = this.p0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ad0 ad0Var = (ad0) this.p0.get(i);
            boolean[] zArr = ad0Var.R;
            zArr[0] = false;
            zArr[1] = false;
            if (ad0Var instanceof qq) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ad0 ad0Var2 = (ad0) this.p0.get(i2);
                if (ad0Var2 instanceof qq) {
                    qq qqVar = (qq) ad0Var2;
                    for (int i3 = 0; i3 < qqVar.q0; i3++) {
                        ad0 ad0Var3 = qqVar.p0[i3];
                        if (qqVar.s0 || ad0Var3.c()) {
                            int i4 = qqVar.r0;
                            if (i4 == 0 || i4 == 1) {
                                ad0Var3.R[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                ad0Var3.R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.J0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            ad0 ad0Var4 = (ad0) this.p0.get(i5);
            ad0Var4.getClass();
            if (ad0Var4 instanceof hd1) {
                ad0Var4.b(zw1Var, zS);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            if (it.hasNext()) {
                ((ad0) it.next()).getClass();
                ki4.p();
                return;
            } else if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((ad0) it2.next()).b(zw1Var, zS);
                }
                hashSet.clear();
            }
        }
        if (zw1.q) {
            HashSet<ad0> hashSet2 = new HashSet();
            for (int i6 = 0; i6 < size; i6++) {
                ad0 ad0Var5 = (ad0) this.p0.get(i6);
                ad0Var5.getClass();
                if (!(ad0Var5 instanceof hd1)) {
                    hashSet2.add(ad0Var5);
                }
            }
            bd0Var = this;
            zw1Var2 = zw1Var;
            bd0Var.a(this, zw1Var2, hashSet2, this.o0[0] == 2 ? 0 : 1, false);
            for (ad0 ad0Var6 : hashSet2) {
                nl1.l(bd0Var, zw1Var2, ad0Var6);
                ad0Var6.b(zw1Var2, zS);
            }
        } else {
            bd0Var = this;
            zw1Var2 = zw1Var;
            for (int i7 = 0; i7 < size; i7++) {
                ad0 ad0Var7 = (ad0) bd0Var.p0.get(i7);
                if (ad0Var7 instanceof bd0) {
                    int[] iArr = ad0Var7.o0;
                    int i8 = iArr[0];
                    int i9 = iArr[1];
                    if (i8 == 2) {
                        ad0Var7.I(1);
                    }
                    if (i9 == 2) {
                        ad0Var7.J(1);
                    }
                    ad0Var7.b(zw1Var2, zS);
                    if (i8 == 2) {
                        ad0Var7.I(i8);
                    }
                    if (i9 == 2) {
                        ad0Var7.J(i9);
                    }
                } else {
                    nl1.l(bd0Var, zw1Var2, ad0Var7);
                    if (!(ad0Var7 instanceof hd1)) {
                        ad0Var7.b(zw1Var2, zS);
                    }
                }
            }
        }
        if (bd0Var.y0 > 0) {
            ll0.e(bd0Var, zw1Var2, null, 0);
        }
        if (bd0Var.z0 > 0) {
            ll0.e(bd0Var, zw1Var2, null, 1);
        }
    }

    public final boolean P(int i, boolean z) {
        boolean z2;
        co0 co0Var = this.r0;
        ArrayList arrayList = (ArrayList) co0Var.e;
        bd0 bd0Var = (bd0) co0Var.c;
        boolean z3 = false;
        int iH = bd0Var.h(0);
        int iH2 = bd0Var.h(1);
        int iP = bd0Var.p();
        int iQ = bd0Var.q();
        if (z && (iH == 2 || iH2 == 2)) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                od4 od4Var = (od4) obj;
                if (od4Var.f == i && !od4Var.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iH == 2) {
                    bd0Var.I(1);
                    bd0Var.K(co0Var.e(bd0Var, 0));
                    bd0Var.d.e.d(bd0Var.o());
                }
            } else if (z && iH2 == 2) {
                bd0Var.J(1);
                bd0Var.H(co0Var.e(bd0Var, 1));
                bd0Var.e.e.d(bd0Var.i());
            }
        }
        int[] iArr = bd0Var.o0;
        if (i == 0) {
            int i3 = iArr[0];
            if (i3 == 1 || i3 == 4) {
                int iO = bd0Var.o() + iP;
                bd0Var.d.i.d(iO);
                bd0Var.d.e.d(iO - iP);
                z2 = true;
            }
            z2 = false;
        } else {
            int i4 = iArr[1];
            if (i4 == 1 || i4 == 4) {
                int i5 = bd0Var.i() + iQ;
                bd0Var.e.i.d(i5);
                bd0Var.e.e.d(i5 - iQ);
                z2 = true;
            }
            z2 = false;
        }
        co0Var.j();
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            od4 od4Var2 = (od4) obj2;
            if (od4Var2.f == i && (od4Var2.b != bd0Var || od4Var2.g)) {
                od4Var2.e();
            }
        }
        int size3 = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                z3 = true;
                break;
            }
            Object obj3 = arrayList.get(i7);
            i7++;
            od4 od4Var3 = (od4) obj3;
            if (od4Var3.f == i && (z2 || od4Var3.b != bd0Var)) {
                if (!od4Var3.h.j || !od4Var3.i.j || (!(od4Var3 instanceof b10) && !od4Var3.e.j)) {
                    break;
                }
            }
        }
        bd0Var.I(iH);
        bd0Var.J(iH2);
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x080b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0818 A[LOOP:14: B:479:0x0816->B:480:0x0818, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x08e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v15 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r32v0, types: [ad0, bd0] */
    /* JADX WARN: Type inference failed for: r3v67, types: [int] */
    /* JADX WARN: Type inference failed for: r5v53, types: [int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v74, types: [int] */
    /* JADX WARN: Type inference failed for: r8v22, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q() {
        /*
            Method dump skipped, instruction units count: 2305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd0.Q():void");
    }

    public final boolean S(int i) {
        return (this.C0 & i) == i;
    }

    @Override // defpackage.ad0
    public final void l(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.T);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.U);
        sb.append("\n");
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ad0) obj).l(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
