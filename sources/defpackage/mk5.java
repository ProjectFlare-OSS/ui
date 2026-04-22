package defpackage;

import ads_mobile_sdk.an;
import ads_mobile_sdk.eh1;
import ads_mobile_sdk.g41;
import ads_mobile_sdk.go;
import ads_mobile_sdk.m83;
import ads_mobile_sdk.qs;
import ads_mobile_sdk.ro0;
import ads_mobile_sdk.s63;
import ads_mobile_sdk.sa1;
import ads_mobile_sdk.xc1;
import ads_mobile_sdk.yh;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Trace;
import com.google.gson.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mk5 {
    public static w80 a;
    public static final int[] b = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    public static final int[] c = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    public static final int[] d = {67108863, 33554431};
    public static final int[] e = {26, 25};
    public static final f23 f = new f23(0.0f, 0.0f, 10.0f, 10.0f);
    public static final ii4 g = new ii4(14);
    public static final fz0 h;
    public static final fz0[] i;

    static {
        fz0 fz0Var = new fz0("CLIENT_TELEMETRY");
        h = fz0Var;
        i = new fz0[]{fz0Var};
    }

    public static boolean A(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String B(jy jyVar) {
        StringBuilder sb = new StringBuilder(jyVar.size());
        for (int i2 = 0; i2 < jyVar.size(); i2++) {
            byte b2 = jyVar.b(i2);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static long[] C(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = b[i2];
            jArr[i2] = ((((((long) (bArr[i3] & 255)) | (((long) (bArr[i3 + 1] & 255)) << 8)) | (((long) (bArr[i3 + 2] & 255)) << 16)) | (((long) (bArr[i3 + 3] & 255)) << 24)) >> c[i2]) & ((long) d[i2 & 1]);
        }
        return jArr;
    }

    public static nd4 D(ad0 ad0Var, int i2, ArrayList arrayList, nd4 nd4Var) {
        int i3;
        int i4 = i2 == 0 ? ad0Var.m0 : ad0Var.n0;
        if (i4 != -1 && (nd4Var == null || i4 != nd4Var.b)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                nd4 nd4Var2 = (nd4) arrayList.get(i5);
                if (nd4Var2.b == i4) {
                    if (nd4Var != null) {
                        nd4Var.c(i2, nd4Var2);
                        arrayList.remove(nd4Var);
                    }
                    nd4Var = nd4Var2;
                } else {
                    i5++;
                }
            }
        } else if (i4 != -1) {
            return nd4Var;
        }
        if (nd4Var == null) {
            if (ad0Var instanceof qq) {
                qq qqVar = (qq) ad0Var;
                int i6 = 0;
                while (true) {
                    if (i6 >= qqVar.q0) {
                        i3 = -1;
                        break;
                    }
                    ad0 ad0Var2 = qqVar.p0[i6];
                    if ((i2 == 0 && (i3 = ad0Var2.m0) != -1) || (i2 == 1 && (i3 = ad0Var2.n0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        nd4 nd4Var3 = (nd4) arrayList.get(i7);
                        if (nd4Var3.b == i3) {
                            nd4Var = nd4Var3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (nd4Var == null) {
                nd4Var = new nd4();
                nd4Var.a = new ArrayList();
                nd4Var.d = null;
                nd4Var.e = -1;
                int i8 = nd4.f;
                nd4.f = i8 + 1;
                nd4Var.b = i8;
                nd4Var.c = i2;
            }
            arrayList.add(nd4Var);
        }
        ArrayList arrayList2 = nd4Var.a;
        if (arrayList2.contains(ad0Var)) {
            return nd4Var;
        }
        arrayList2.add(ad0Var);
        if (ad0Var instanceof hd1) {
            hd1 hd1Var = (hd1) ad0Var;
            hd1Var.s0.b(hd1Var.t0 == 0 ? 1 : 0, nd4Var, arrayList);
        }
        int i9 = nd4Var.b;
        if (i2 == 0) {
            ad0Var.m0 = i9;
            ad0Var.H.b(i2, nd4Var, arrayList);
            ad0Var.J.b(i2, nd4Var, arrayList);
        } else {
            ad0Var.n0 = i9;
            ad0Var.I.b(i2, nd4Var, arrayList);
            ad0Var.L.b(i2, nd4Var, arrayList);
            ad0Var.K.b(i2, nd4Var, arrayList);
        }
        ad0Var.O.b(i2, nd4Var, arrayList);
        return nd4Var;
    }

    public static final sb2 E(rf3 rf3Var, q81 q81Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            of3 of3VarA = rf3Var.a();
            du1 du1Var = of3VarA.c;
            if (du1Var.D() && du1Var.C()) {
                sb2 sb2Var = new sb2(48);
                s42 s42Var = new s42(19);
                zl1 zl1VarZ = ei4.z(of3VarA.g());
                ((Region) s42Var.b).set(zl1VarZ.a, zl1VarZ.b, zl1VarZ.c, zl1VarZ.d);
                F(s42Var, of3VarA, sb2Var, q81Var, of3VarA, new s42(19));
                return sb2Var;
            }
            sb2 sb2Var2 = vl1.a;
            sb2Var2.getClass();
            return sb2Var2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void F(s42 s42Var, of3 of3Var, sb2 sb2Var, q81 q81Var, of3 of3Var2, s42 s42Var2) {
        f23 f23VarU0;
        du1 du1Var;
        of3 of3Var3 = of3Var;
        int i2 = of3Var3.g;
        s42 s42Var3 = s42Var2;
        Region region = (Region) s42Var3.b;
        du1 du1Var2 = of3Var2.c;
        int i3 = of3Var2.g;
        boolean z = (du1Var2.D() && du1Var2.C()) ? false : true;
        s42 s42Var4 = s42Var;
        Region region2 = (Region) s42Var4.b;
        if (!region2.isEmpty() || i3 == i2) {
            if (!z || of3Var2.e) {
                gn0 gn0VarF = of3Var2.f();
                if (gn0VarF == null) {
                    f23VarU0 = ((rk1) du1Var2.F.d).U0();
                } else {
                    w92 w92Var = ((w92) gn0VarF).b;
                    Object objG = of3Var2.d.a.g(jf3.b);
                    if (objG == null) {
                        objG = null;
                    }
                    boolean z2 = objG != null;
                    if (!w92Var.b.o) {
                        f23VarU0 = f23.e;
                    } else if (z2) {
                        f23VarU0 = jg0.v(w92Var, 8).U0();
                    } else {
                        yf2 yf2VarV = jg0.v(w92Var, 8);
                        f23VarU0 = ll0.t(yf2VarV).H(yf2VarV, true);
                    }
                }
                zl1 zl1VarZ = ei4.z(f23VarU0);
                region.set(zl1VarZ.a, zl1VarZ.b, zl1VarZ.c, zl1VarZ.d);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (of3Var2.e) {
                        of3 of3VarL = of3Var2.l();
                        sb2Var.g(i3, new qf3(of3Var2, ei4.z((of3VarL == null || (du1Var = of3VarL.c) == null || !du1Var.D()) ? f : of3VarL.g())));
                        return;
                    } else {
                        if (i3 == -1) {
                            Rect bounds = region.getBounds();
                            sb2Var.g(i3, new qf3(of3Var2, new zl1(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                sb2Var.g(i3, new qf3(of3Var2, new zl1(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listI = of3Var2.i((4 & 1) != 0 ? !of3Var2.b : false, (4 & 2) == 0);
                int size = listI.size() - 1;
                while (-1 < size) {
                    if (!((Boolean) q81Var.invoke(listI.get(size))).booleanValue()) {
                        F(s42Var4, of3Var3, sb2Var, q81Var, (of3) listI.get(size), s42Var3);
                    }
                    size--;
                    s42Var4 = s42Var;
                    of3Var3 = of3Var;
                    s42Var3 = s42Var2;
                }
                if (P(of3Var2)) {
                    region2.op(zl1VarZ.a, zl1VarZ.b, zl1VarZ.c, zl1VarZ.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static ColorStateList G(Context context, jo2 jo2Var, int i2) {
        int resourceId;
        ColorStateList colorStateListO;
        TypedArray typedArray = (TypedArray) jo2Var.b;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListO = yi1.o(context, resourceId)) == null) ? jo2Var.o(i2) : colorStateListO;
    }

    public static ColorStateList H(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateListO;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListO = yi1.o(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListO;
    }

    public static Drawable I(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableY;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableY = rx.y(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableY;
    }

    public static final Object J(hc2 hc2Var, pv2 pv2Var, Serializable serializable) {
        hc2Var.getClass();
        pv2Var.getClass();
        Object objCopyOf = hc2Var.a.get(pv2Var);
        if (objCopyOf instanceof byte[]) {
            byte[] bArr = (byte[]) objCopyOf;
            objCopyOf = Arrays.copyOf(bArr, bArr.length);
        }
        return objCopyOf == null ? serializable : objCopyOf;
    }

    public static int K(byte[] bArr, int i2, sr4 sr4Var, yh yhVar) throws sa1 {
        g41 g41Var = (g41) sr4Var;
        int iY = y(bArr, i2, yhVar);
        int i3 = yhVar.a + iY;
        while (iY < i3) {
            int i4 = iY + 1;
            byte b2 = bArr[iY];
            if (b2 >= 0) {
                yhVar.a = b2;
                iY = i4;
            } else {
                iY = d(b2, bArr, i4, yhVar);
            }
            g41Var.b(yhVar.a);
        }
        if (iY == i3) {
            return iY;
        }
        ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static boolean N(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static final boolean O(of3 of3Var) {
        yf2 yf2VarD = of3Var.d();
        lc2 lc2Var = of3Var.d.a;
        return (yf2VarD != null ? yf2VarD.H0() : false) || lc2Var.c(sf3.o) || lc2Var.c(sf3.n);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean P(defpackage.of3 r14) {
        /*
            boolean r0 = O(r14)
            r1 = 0
            if (r0 != 0) goto L5b
            kf3 r14 = r14.d
            boolean r0 = r14.c
            if (r0 != 0) goto L59
            lc2 r14 = r14.a
            java.lang.Object[] r0 = r14.b
            java.lang.Object[] r2 = r14.c
            long[] r14 = r14.a
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5b
            r4 = r1
        L1b:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L54
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L35:
            if (r9 >= r7) goto L52
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r2[r10]
            vf3 r11 = (defpackage.vf3) r11
            boolean r10 = r11.c
            if (r10 == 0) goto L4e
            goto L59
        L4e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L52:
            if (r7 != r8) goto L5b
        L54:
            if (r4 == r3) goto L5b
            int r4 = r4 + 1
            goto L1b
        L59:
            r14 = 1
            return r14
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk5.P(of3):boolean");
    }

    public static boolean Q(byte b2) {
        return b2 > -65;
    }

    public static int R(int i2, byte[] bArr, int i3, int i4, sr4 sr4Var, yh yhVar) {
        g41 g41Var = (g41) sr4Var;
        int iY = y(bArr, i3, yhVar);
        g41Var.b(yhVar.a);
        while (iY < i4) {
            int iD = iY + 1;
            byte b2 = bArr[iY];
            if (b2 >= 0) {
                yhVar.a = b2;
            } else {
                iD = d(b2, bArr, iD, yhVar);
            }
            if (i2 != yhVar.a) {
                break;
            }
            iY = iD + 1;
            byte b3 = bArr[iD];
            if (b3 >= 0) {
                yhVar.a = b3;
            } else {
                iY = d(b3, bArr, iY, yhVar);
            }
            g41Var.b(yhVar.a);
        }
        return iY;
    }

    public static final nq3 S(kf0 kf0Var, ye0 ye0Var, nf0 nf0Var, e91 e91Var) {
        ye0 ye0VarH = q74.H(kf0Var, ye0Var);
        nf0Var.getClass();
        nq3 nu1Var = nf0Var == nf0.b ? new nu1(ye0VarH, e91Var) : new nq3(ye0VarH, true);
        nu1Var.c0(nf0Var, nu1Var, e91Var);
        return nu1Var;
    }

    public static /* synthetic */ nq3 T(kf0 kf0Var, ye0 ye0Var, e91 e91Var, int i2) {
        if ((i2 & 1) != 0) {
            ye0Var = zv0.a;
        }
        return S(kf0Var, ye0Var, (i2 & 2) != 0 ? nf0.a : nf0.d, e91Var);
    }

    public static int U(int i2, int i3, int i4) {
        return (i2 & (~i4)) | (i3 & i4);
    }

    public static List V(rn3 rn3Var, int i2, rn3 rn3Var2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int i3;
        int i4;
        int iU = rn3Var.u(i2);
        int i5 = i2 + iU;
        int iF = rn3Var.f(i2);
        int iF2 = rn3Var.f(i5);
        int i6 = iF2 - iF;
        boolean z5 = i2 >= 0 && (rn3Var.b[(rn3Var.r(i2) * 5) + 1] & 201326592) != 0;
        rn3Var2.w(iU);
        rn3Var2.x(i6, rn3Var2.t);
        if (rn3Var.g < i5) {
            rn3Var.A(i5);
        }
        if (rn3Var.k < iF2) {
            rn3Var.B(iF2, i5);
        }
        int[] iArr = rn3Var2.b;
        int i7 = rn3Var2.t;
        int i8 = i7 * 5;
        bm.W(i8, i2 * 5, i5 * 5, rn3Var.b, iArr);
        Object[] objArr = rn3Var2.c;
        int i9 = rn3Var2.i;
        System.arraycopy(rn3Var.c, iF, objArr, i9, i6);
        int i10 = rn3Var2.v;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i2;
        int i12 = i7 + iU;
        int iG = i9 - rn3Var2.g(iArr, i7);
        int i13 = rn3Var2.m;
        int i14 = rn3Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int[] iArr2 = iArr;
            int iG2 = rn3Var2.g(iArr, i16) + iG;
            if (i15 < i16) {
                i3 = i7;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = rn3Var2.k;
            }
            iArr2[(i16 * 5) + 4] = rn3.i(iG2, i4, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i7 = i3;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        rn3Var2.m = i15;
        int iA = qn3.a(rn3Var.d, i2, rn3Var.p());
        int iA2 = qn3.a(rn3Var.d, i5, rn3Var.p());
        if (iA < iA2) {
            ArrayList arrayList = rn3Var.d;
            ArrayList arrayList2 = new ArrayList(iA2 - iA);
            for (int i18 = iA; i18 < iA2; i18++) {
                pb pbVar = (pb) arrayList.get(i18);
                pbVar.a += i11;
                arrayList2.add(pbVar);
            }
            rn3Var2.d.addAll(qn3.a(rn3Var2.d, rn3Var2.t, rn3Var2.p()), arrayList2);
            arrayList.subList(iA, iA2).clear();
            list = arrayList2;
        } else {
            list = cw0.a;
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            HashMap map = rn3Var.e;
            HashMap map2 = rn3Var2.e;
            if (map != null && map2 != null) {
                int size = list2.size();
                for (int i19 = 0; i19 < size; i19++) {
                }
            }
        }
        int i20 = rn3Var2.v;
        rn3Var2.N(i10);
        int iD = rn3Var.D(rn3Var.b, i2);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iD >= 0;
            if (z7) {
                rn3Var.O();
                rn3Var.a(iD - rn3Var.t);
                rn3Var.O();
            }
            rn3Var.a(i2 - rn3Var.t);
            boolean zG = rn3Var.G();
            if (z7) {
                rn3Var.L();
                rn3Var.j();
                rn3Var.L();
                rn3Var.j();
            }
            z4 = zG;
        } else {
            boolean zH = rn3Var.H(i2, iU);
            rn3Var.I(iF, i6, i2 - 1);
            z4 = zH;
        }
        if (z4) {
            s90.a("Unexpectedly removed anchors");
        }
        int i21 = rn3Var2.o;
        int i22 = iArr3[i8 + 1];
        rn3Var2.o = i21 + ((1073741824 & i22) != 0 ? 1 : i22 & 67108863);
        if (z2) {
            rn3Var2.t = i12;
            rn3Var2.i = i9 + i6;
        }
        if (z6) {
            rn3Var2.S(i10);
        }
        return list;
    }

    public static void W(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr2[0];
        long j2 = jArr3[0];
        long j3 = j * j2;
        long j4 = jArr3[1];
        long j5 = jArr2[1];
        long j6 = (j5 * j2) + (j * j4);
        long j7 = jArr3[2];
        long j8 = jArr2[2];
        long j9 = (j8 * j2) + (j * j7) + (j5 * 2 * j4);
        long j10 = jArr3[3];
        long j11 = jArr2[3];
        long j12 = (j11 * j2) + (j * j10) + (j8 * j4) + (j5 * j7);
        long j13 = jArr3[4];
        long j14 = jArr2[4];
        long j15 = (j14 * j2) + (j * j13) + (((j11 * j4) + (j5 * j10)) * 2) + (j8 * j7);
        long j16 = jArr3[5];
        long j17 = jArr2[5];
        long j18 = (j17 * j2) + (j * j16) + (j14 * j4) + (j5 * j13) + (j11 * j7) + (j8 * j10);
        long j19 = jArr3[6];
        long j20 = (j * j19) + (j14 * j7) + (j8 * j13) + (((j17 * j4) + (j5 * j16) + (j11 * j10)) * 2);
        long j21 = jArr2[6];
        long j22 = (j21 * j2) + j20;
        long j23 = jArr3[7];
        long j24 = jArr2[7];
        long j25 = (j24 * j2) + (j * j23) + (j21 * j4) + (j5 * j19) + (j17 * j7) + (j8 * j16) + (j14 * j10) + (j11 * j13);
        long j26 = jArr3[8];
        long j27 = jArr2[8];
        long j28 = (j27 * j2) + (j * j26) + (j21 * j7) + (j8 * j19) + (((j24 * j4) + (j5 * j23) + (j17 * j10) + (j11 * j16)) * 2) + (j14 * j13);
        long j29 = jArr3[9];
        long j30 = jArr2[9];
        long j31 = (j2 * j30) + (j * j29) + (j27 * j4) + (j5 * j26) + (j24 * j7) + (j8 * j23) + (j21 * j10) + (j11 * j19) + (j17 * j13) + (j14 * j16);
        long j32 = j4 * j30;
        long j33 = (j27 * j7) + (j8 * j26) + (j21 * j13) + (j14 * j19) + ((j32 + (j5 * j29) + (j24 * j10) + (j11 * j23) + (j17 * j16)) * 2);
        long j34 = j7 * j30;
        long j35 = j34 + (j8 * j29) + (j27 * j10) + (j11 * j26) + (j24 * j13) + (j14 * j23) + (j21 * j16) + (j17 * j19);
        long j36 = j10 * j30;
        long j37 = j27 * j13;
        long j38 = j13 * j30;
        long j39 = j27 * j19;
        long j40 = j19 * j30;
        a0(new long[]{j3, j6, j9, j12, j15, j18, j22, j25, j28, j31, j33, j35, j37 + (j14 * j26) + ((j36 + (j11 * j29) + (j24 * j16) + (j17 * j23)) * 2) + (j21 * j19), j38 + (j14 * j29) + (j27 * j16) + (j17 * j26) + (j24 * j19) + (j21 * j23), j39 + (j21 * j26) + (((j16 * j30) + (j17 * j29) + (j24 * j23)) * 2), j40 + (j21 * j29) + (j27 * j23) + (j24 * j26), (((j23 * j30) + (j24 * j29)) * 2) + (j27 * j26), (j26 * j30) + (j27 * j29), j30 * 2 * j29}, jArr);
    }

    public static int X(int i2) {
        return (i2 + 1) * (i2 < 32 ? 4 : 2);
    }

    public static final ve a() {
        return new ve(new Paint(7));
    }

    public static void a0(long[] jArr, long[] jArr2) {
        if (jArr.length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
            jArr = jArr3;
        }
        long j = jArr[8];
        long j2 = jArr[18];
        long j3 = j + (j2 << 4);
        jArr[8] = j3;
        long j4 = j3 + (j2 << 1);
        jArr[8] = j4;
        jArr[8] = j4 + j2;
        long j5 = jArr[7];
        long j6 = jArr[17];
        long j7 = j5 + (j6 << 4);
        jArr[7] = j7;
        long j8 = j7 + (j6 << 1);
        jArr[7] = j8;
        jArr[7] = j8 + j6;
        long j9 = jArr[6];
        long j10 = jArr[16];
        long j11 = j9 + (j10 << 4);
        jArr[6] = j11;
        long j12 = j11 + (j10 << 1);
        jArr[6] = j12;
        jArr[6] = j12 + j10;
        long j13 = jArr[5];
        long j14 = jArr[15];
        long j15 = j13 + (j14 << 4);
        jArr[5] = j15;
        long j16 = j15 + (j14 << 1);
        jArr[5] = j16;
        jArr[5] = j16 + j14;
        long j17 = jArr[4];
        long j18 = jArr[14];
        long j19 = j17 + (j18 << 4);
        jArr[4] = j19;
        long j20 = j19 + (j18 << 1);
        jArr[4] = j20;
        jArr[4] = j20 + j18;
        long j21 = jArr[3];
        long j22 = jArr[13];
        long j23 = j21 + (j22 << 4);
        jArr[3] = j23;
        long j24 = j23 + (j22 << 1);
        jArr[3] = j24;
        jArr[3] = j24 + j22;
        long j25 = jArr[2];
        long j26 = jArr[12];
        long j27 = j25 + (j26 << 4);
        jArr[2] = j27;
        long j28 = j27 + (j26 << 1);
        jArr[2] = j28;
        jArr[2] = j28 + j26;
        long j29 = jArr[1];
        long j30 = jArr[11];
        long j31 = j29 + (j30 << 4);
        jArr[1] = j31;
        long j32 = j31 + (j30 << 1);
        jArr[1] = j32;
        jArr[1] = j32 + j30;
        long j33 = jArr[0];
        long j34 = jArr[10];
        long j35 = j33 + (j34 << 4);
        jArr[0] = j35;
        long j36 = j35 + (j34 << 1);
        jArr[0] = j36;
        jArr[0] = j36 + j34;
        b0(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static int b(int i2, byte[] bArr, int i3, int i4, s63 s63Var, yh yhVar) throws sa1 {
        if ((i2 >>> 3) == 0) {
            ki4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZ = z(bArr, i3, yhVar);
            s63Var.a(i2, Long.valueOf(yhVar.b));
            return iZ;
        }
        if (i5 == 1) {
            s63Var.a(i2, Long.valueOf(n(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iY = y(bArr, i3, yhVar);
            int i6 = yhVar.a;
            if (i6 < 0) {
                ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - iY) {
                ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                s63Var.a(i2, go.b);
            } else {
                s63Var.a(i2, go.a(bArr, iY, i6));
            }
            return iY + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                s63Var.a(i2, Integer.valueOf(j(i3, bArr)));
                return i3 + 4;
            }
            ki4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        s63 s63VarB = s63.b();
        int i7 = (i2 & (-8)) | 4;
        int i8 = yhVar.d + 1;
        yhVar.d = i8;
        if (i8 >= 100) {
            ki4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i9 = 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            int iY2 = y(bArr, i3, yhVar);
            int i10 = yhVar.a;
            if (i10 == i7) {
                i9 = i10;
                i3 = iY2;
                break;
            }
            i3 = b(i10, bArr, iY2, i4, s63VarB, yhVar);
            i9 = i10;
        }
        yhVar.d--;
        if (i3 > i4 || i9 != i7) {
            ki4.l("Failed to parse the message.");
            return 0;
        }
        s63Var.a(i2, s63VarB);
        return i3;
    }

    public static void b0(long[] jArr) {
        jArr[10] = 0;
        int i2 = 0;
        while (i2 < 10) {
            long j = jArr[i2];
            long j2 = j / 67108864;
            jArr[i2] = j - (j2 << 26);
            int i3 = i2 + 1;
            long j3 = jArr[i3] + j2;
            jArr[i3] = j3;
            long j4 = j3 / 33554432;
            jArr[i3] = j3 - (j4 << 25);
            i2 += 2;
            jArr[i2] = jArr[i2] + j4;
        }
        long j5 = jArr[0];
        long j6 = jArr[10];
        long j7 = j5 + (j6 << 4);
        jArr[0] = j7;
        long j8 = j7 + (j6 << 1);
        jArr[0] = j8;
        long j9 = j8 + j6;
        jArr[0] = j9;
        jArr[10] = 0;
        long j10 = j9 / 67108864;
        jArr[0] = j9 - (j10 << 26);
        jArr[1] = jArr[1] + j10;
    }

    public static int c(int i2, byte[] bArr, int i3, int i4, yh yhVar) throws sa1 {
        if ((i2 >>> 3) == 0) {
            ki4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return z(bArr, i3, yhVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return y(bArr, i3, yhVar) + yhVar.a;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            ki4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = y(bArr, i3, yhVar);
            i7 = yhVar.a;
            if (i7 == i6) {
                break;
            }
            i3 = c(i7, bArr, i3, i4, yhVar);
        }
        if (i3 <= i4 && i7 == i6) {
            return i3;
        }
        ki4.l("Failed to parse the message.");
        return 0;
    }

    public static int c0(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i3;
        int i4;
        int iD = a74.D(obj);
        int i5 = iD & i2;
        int iL0 = l0(i5, obj3);
        if (iL0 != 0) {
            int i6 = ~i2;
            int i7 = iD & i6;
            int i8 = -1;
            while (true) {
                i3 = iL0 - 1;
                i4 = iArr[i3];
                if ((i4 & i6) == i7 && n95.p(obj, objArr[i3]) && (objArr2 == null || n95.p(obj2, objArr2[i3]))) {
                    break;
                }
                int i9 = i4 & i2;
                if (i9 == 0) {
                    break;
                }
                i8 = i3;
                iL0 = i9;
            }
            int i10 = i4 & i2;
            if (i8 == -1) {
                m0(i5, i10, obj3);
                return i3;
            }
            iArr[i8] = U(iArr[i8], i10, i2);
            return i3;
        }
        return -1;
    }

    public static int d(int i2, byte[] bArr, int i3, yh yhVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            yhVar.a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            yhVar.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            yhVar.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            yhVar.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                yhVar.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static final Object d0(ye0 ye0Var, e91 e91Var) throws Throwable {
        kx0 kx0VarA;
        ye0 ye0VarK;
        long jB0;
        Thread threadCurrentThread = Thread.currentThread();
        xe0 xe0Var = ju0.f;
        bf0 bf0Var = (bf0) ye0Var.get(xe0Var);
        zv0 zv0Var = zv0.a;
        if (bf0Var == null) {
            kx0VarA = jz3.a();
            ye0VarK = q74.k(zv0Var, ye0Var.plus(kx0VarA), true);
            nm0 nm0Var = pp0.a;
            if (ye0VarK != nm0Var && ye0VarK.get(xe0Var) == null) {
                ye0VarK = ye0VarK.plus(nm0Var);
            }
        } else {
            kx0VarA = (kx0) jz3.a.get();
            ye0VarK = q74.k(zv0Var, ye0Var, true);
            nm0 nm0Var2 = pp0.a;
            if (ye0VarK != nm0Var2 && ye0VarK.get(xe0Var) == null) {
                ye0VarK = ye0VarK.plus(nm0Var2);
            }
        }
        fu fuVar = new fu(ye0VarK, threadCurrentThread, kx0VarA);
        fuVar.c0(nf0.a, fuVar, e91Var);
        kx0 kx0Var = fuVar.e;
        if (kx0Var != null) {
            int i2 = kx0.f;
            kx0Var.a0(false);
        }
        while (true) {
            if (kx0Var != null) {
                try {
                    jB0 = kx0Var.b0();
                } catch (Throwable th) {
                    if (kx0Var != null) {
                        int i3 = kx0.f;
                        kx0Var.Y(false);
                    }
                    throw th;
                }
            } else {
                jB0 = Long.MAX_VALUE;
            }
            if (fuVar.K()) {
                break;
            }
            LockSupport.parkNanos(fuVar, jB0);
            if (Thread.interrupted()) {
                fuVar.t(new InterruptedException());
            }
        }
        if (kx0Var != null) {
            int i4 = kx0.f;
            kx0Var.Y(false);
        }
        Object objC = jw.C(lp1.a.get(fuVar));
        w70 w70Var = objC instanceof w70 ? (w70) objC : null;
        if (w70Var == null) {
            return objC;
        }
        throw w70Var.a;
    }

    public static int e(Object obj, xt4 xt4Var, byte[] bArr, int i2, int i3, int i4, yh yhVar) throws sa1 {
        eh1 eh1Var = (eh1) xt4Var;
        int i5 = yhVar.d + 1;
        yhVar.d = i5;
        if (i5 >= 100) {
            ki4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iA = eh1Var.a(obj, bArr, i2, i3, i4, yhVar);
        yhVar.d--;
        yhVar.c = obj;
        return iA;
    }

    public static int f(Object obj, xt4 xt4Var, byte[] bArr, int i2, int i3, yh yhVar) throws sa1 {
        int iD = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iD = d(i4, bArr, iD, yhVar);
            i4 = yhVar.a;
        }
        int i5 = iD;
        if (i4 < 0 || i4 > i3 - i5) {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = yhVar.d + 1;
        yhVar.d = i6;
        if (i6 >= 100) {
            ki4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i7 = i5 + i4;
        xt4Var.a(obj, bArr, i5, i7, yhVar);
        yhVar.d--;
        yhVar.c = obj;
        return i7;
    }

    public static int g(byte[] bArr, int i2, yh yhVar) throws sa1 {
        int iY = y(bArr, i2, yhVar);
        int i3 = yhVar.a;
        if (i3 < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - iY) {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            yhVar.c = go.b;
            return iY;
        }
        yhVar.c = go.a(bArr, iY, i3);
        return iY + i3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static qs h(fq1 fq1Var) {
        int i2;
        long j;
        long j2;
        fq1 fq1Var2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i3;
        long j3;
        fq1 fq1Var3;
        fq1 fq1Var4;
        an anVar;
        boolean z;
        int i4;
        fq1 fq1Var5;
        fq1 fq1Var6;
        fq1 fq1Var7;
        ArrayList arrayList = new ArrayList();
        int i5 = es0.d;
        int iE = 1;
        gs0 gs0Var = gs0.SECONDS;
        long jG = 0;
        long jG2 = es0.g(0L, as4.G(1, gs0Var));
        fq1 fq1Var8 = new fq1();
        fq1 fq1Var9 = new fq1();
        fq1 fq1Var10 = new fq1();
        fq1 fq1Var11 = new fq1();
        if (fq1Var != null) {
            Iterator it = ((hx1) fq1Var.a.entrySet()).iterator();
            fq1 fq1Var12 = fq1Var11;
            String strS = "";
            String strS2 = strS;
            String strS3 = strS2;
            String strS4 = strS3;
            String strS5 = strS4;
            String strS6 = strS5;
            int iE2 = 0;
            an anVar2 = null;
            boolean zB = false;
            fq1 fq1VarO = fq1Var9;
            fq1 fq1Var13 = fq1Var10;
            fq1 fq1Var14 = fq1Var8;
            long jQ = 0;
            while (((gx1) it).hasNext()) {
                ix1 ix1VarC = ((gx1) it).c();
                String str7 = (String) ix1VarC.getKey();
                xp1 xp1Var = (xp1) ix1VarC.getValue();
                if (str7 != null) {
                    switch (str7.hashCode()) {
                        case -1934789405:
                            i4 = iE;
                            if (str7.equals("adRequestUrl")) {
                                strS3 = xp1Var.s();
                                strS3.getClass();
                            }
                            break;
                        case -1664768712:
                            i4 = iE;
                            if (str7.equals("inspector_ad_transaction_extras")) {
                                fq1 fq1VarA = xc1.a(xp1Var);
                                if (fq1VarA != null) {
                                    fq1Var13 = fq1VarA;
                                } else {
                                    try {
                                        fq1Var5 = (fq1) new a().d(xp1Var.s(), new a44(fq1.class));
                                    } catch (Exception e2) {
                                        List list = n95.a(e2, e2).s;
                                        String message = e2.getMessage();
                                        if (message == null) {
                                            message = e2.getClass().getName();
                                        }
                                        list.add(message);
                                        fq1Var5 = null;
                                    }
                                    if (fq1Var5 != null) {
                                        fq1Var13 = fq1Var5;
                                    }
                                }
                            }
                            break;
                        case -1550155393:
                            i4 = iE;
                            if (str7.equals("nofill_urls")) {
                                ArrayList arrayList2 = xp1Var.k().a;
                                int size = arrayList2.size();
                                int i6 = 0;
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList2.get(i7);
                                    i7++;
                                    int i8 = i6 + 1;
                                    if (i6 < 0) {
                                        ei4.A();
                                        throw null;
                                    }
                                    xp1 xp1Var2 = (xp1) obj;
                                    xp1Var2.getClass();
                                    String strS7 = xp1Var2.s();
                                    strS7.getClass();
                                    Uri uri = Uri.parse(strS7);
                                    if (uri != null) {
                                        arrayList.add(uri);
                                    }
                                    i6 = i8;
                                }
                            }
                            break;
                        case -1076723292:
                            i4 = iE;
                            if (str7.equals("adapter_response_replacement_key")) {
                                strS5 = xp1Var.s();
                                strS5.getClass();
                            }
                            break;
                        case -996058782:
                            i4 = iE;
                            if (str7.equals("adResponseHeaders")) {
                                fq1 fq1VarA2 = xc1.a(xp1Var);
                                if (fq1VarA2 != null) {
                                    fq1Var12 = fq1VarA2;
                                } else {
                                    try {
                                        fq1Var6 = (fq1) new a().d(xp1Var.s(), new a44(fq1.class));
                                    } catch (Exception e3) {
                                        List list2 = n95.a(e3, e3).s;
                                        String message2 = e3.getMessage();
                                        if (message2 == null) {
                                            message2 = e3.getClass().getName();
                                        }
                                        list2.add(message2);
                                        fq1Var6 = null;
                                    }
                                    if (fq1Var6 != null) {
                                        fq1Var12 = fq1Var6;
                                    }
                                }
                            }
                            break;
                        case -878581970:
                            i4 = iE;
                            if (str7.equals("gws_query_id")) {
                                strS = xp1Var.s();
                                strS.getClass();
                            }
                            break;
                        case -729197079:
                            i4 = iE;
                            if (str7.equals("is_idless")) {
                                zB = xp1Var.b();
                            }
                            break;
                        case -644504941:
                            i4 = iE;
                            if (str7.equals("max_parallel_renderers")) {
                                iE = xp1Var.e();
                            }
                            break;
                        case -46576386:
                            i4 = iE;
                            if (str7.equals("latency")) {
                                jQ = xp1Var.q();
                            }
                            break;
                        case 532938054:
                            i4 = iE;
                            if (str7.equals("adResponseBody")) {
                                strS6 = xp1Var.s();
                                strS6.getClass();
                            }
                            break;
                        case 864007346:
                            i4 = iE;
                            if (str7.equals("public_error")) {
                                xp1Var.getClass();
                                if (!(xp1Var instanceof eq1)) {
                                    try {
                                        int iE3 = xp1Var.o().A("code").e();
                                        String strS8 = xp1Var.o().A("description").s();
                                        strS8.getClass();
                                        anVar2 = new an(strS8, iE3);
                                    } catch (Exception e4) {
                                        List list3 = n95.a(e4, e4).s;
                                        String message3 = e4.getMessage();
                                        if (message3 == null) {
                                            message3 = e4.getClass().getName();
                                        }
                                        list3.add(message3);
                                        iE = i4;
                                        anVar2 = null;
                                    }
                                    break;
                                }
                                iE = i4;
                                anVar2 = null;
                            }
                            break;
                        case 868720662:
                            i4 = iE;
                            if (str7.equals("response_info_extras")) {
                                fq1VarO = xp1Var.o();
                            }
                            break;
                        case 961728366:
                            i4 = iE;
                            if (str7.equals("adRequestPostBody")) {
                                strS4 = xp1Var.s();
                                strS4.getClass();
                            }
                            break;
                        case 1128093708:
                            i4 = iE;
                            if (str7.equals("analytics_query_ad_event_id")) {
                                strS2 = xp1Var.s();
                                strS2.getClass();
                            }
                            break;
                        case 1282999366:
                            i4 = iE;
                            if (str7.equals("refresh_load_delay_time_interval")) {
                                int i9 = es0.d;
                                jG2 = as4.G(xp1Var.e(), gs0Var);
                            }
                            break;
                        case 1676268331:
                            i4 = iE;
                            if (str7.equals("response_code")) {
                                iE2 = xp1Var.e();
                            }
                            break;
                        case 1722800622:
                            i4 = iE;
                            if (str7.equals("bidding_data")) {
                                fq1 fq1VarA3 = xc1.a(xp1Var);
                                if (fq1VarA3 != null) {
                                    fq1Var14 = fq1VarA3;
                                } else {
                                    try {
                                        fq1Var7 = (fq1) new a().d(xp1Var.s(), new a44(fq1.class));
                                    } catch (Exception e5) {
                                        List list4 = n95.a(e5, e5).s;
                                        String message4 = e5.getMessage();
                                        if (message4 == null) {
                                            message4 = e5.getClass().getName();
                                        }
                                        list4.add(message4);
                                        fq1Var7 = null;
                                    }
                                    if (fq1Var7 != null) {
                                        fq1Var14 = fq1Var7;
                                    }
                                }
                            }
                            break;
                        case 1816824233:
                            if (!str7.equals("refresh_interval")) {
                                i4 = iE;
                            } else {
                                int i10 = es0.d;
                                jG = as4.G(xp1Var.e(), gs0Var);
                            }
                            break;
                        default:
                            i4 = iE;
                            break;
                    }
                } else {
                    i4 = iE;
                }
                iE = i4;
            }
            int i11 = iE;
            long j4 = jG;
            fq1Var4 = fq1Var12;
            j2 = j4;
            i2 = i11;
            fq1Var3 = fq1Var14;
            fq1Var10 = fq1Var13;
            str2 = strS4;
            str = strS5;
            j3 = jQ;
            fq1Var2 = fq1VarO;
            str5 = strS;
            str6 = strS2;
            anVar = anVar2;
            z = zB;
            j = jG2;
            str3 = strS3;
            str4 = strS6;
            i3 = iE2;
        } else {
            i2 = 1;
            j = jG2;
            j2 = 0;
            fq1Var2 = fq1Var9;
            str = "";
            str2 = str;
            str3 = str2;
            str4 = str3;
            str5 = str4;
            str6 = str5;
            i3 = 0;
            j3 = 0;
            fq1Var3 = fq1Var8;
            fq1Var4 = fq1Var11;
            anVar = null;
            z = false;
        }
        return new qs(str, str2, str3, str4, fq1Var4, fq1Var3, anVar, str5, fq1Var10, z, j3, i2, arrayList, j2, j, i3, fq1Var2, str6);
    }

    public static an0 i(kf0 kf0Var, ye0 ye0Var, e91 e91Var, int i2) {
        if ((i2 & 1) != 0) {
            ye0Var = zv0.a;
        }
        an0 an0Var = new an0(q74.H(kf0Var, ye0Var), true);
        an0Var.c0(nf0.a, an0Var, e91Var);
        return an0Var;
    }

    public static void i0(long[] jArr, long[] jArr2) {
        long j = jArr2[0];
        long j2 = j * 2;
        long j3 = jArr2[1];
        long j4 = jArr2[2];
        long j5 = jArr2[3];
        long j6 = jArr2[4];
        long j7 = jArr2[5];
        long j8 = jArr2[6];
        long j9 = jArr2[7];
        long j10 = jArr2[8];
        long j11 = jArr2[9];
        a0(new long[]{j * j, j2 * j3, ((j * j4) + (j3 * j3)) * 2, ((j * j5) + (j3 * j4)) * 2, (j2 * j6) + (j3 * 4 * j5) + (j4 * j4), ((j * j7) + (j3 * j6) + (j4 * j5)) * 2, ((j3 * 2 * j7) + (j * j8) + (j4 * j6) + (j5 * j5)) * 2, ((j * j9) + (j3 * j8) + (j4 * j7) + (j5 * j6)) * 2, (((((j5 * j7) + (j3 * j9)) * 2) + (j * j10) + (j4 * j8)) * 2) + (j6 * j6), ((j * j11) + (j3 * j10) + (j4 * j9) + (j5 * j8) + (j6 * j7)) * 2, ((((j3 * j11) + (j5 * j9)) * 2) + (j4 * j10) + (j6 * j8) + (j7 * j7)) * 2, ((j4 * j11) + (j5 * j10) + (j6 * j9) + (j7 * j8)) * 2, (((((j5 * j11) + (j7 * j9)) * 2) + (j6 * j10)) * 2) + (j8 * j8), ((j6 * j11) + (j7 * j10) + (j8 * j9)) * 2, ((j7 * 2 * j11) + (j8 * j10) + (j9 * j9)) * 2, ((j8 * j11) + (j9 * j10)) * 2, (j9 * 4 * j11) + (j10 * j10), j10 * 2 * j11, 2 * j11 * j11}, jArr);
    }

    public static int j(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static void j0(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] - jArr3[i2];
        }
    }

    public static int k(xt4 xt4Var, int i2, byte[] bArr, int i3, int i4, sr4 sr4Var, yh yhVar) throws sa1 {
        ro0 ro0VarA = xt4Var.a();
        xt4 xt4Var2 = xt4Var;
        byte[] bArr2 = bArr;
        int i5 = i4;
        yh yhVar2 = yhVar;
        int iF = f(ro0VarA, xt4Var2, bArr2, i3, i5, yhVar2);
        xt4Var2.c(ro0VarA);
        yhVar2.c = ro0VarA;
        sr4Var.add(ro0VarA);
        while (iF < i5) {
            int iD = iF + 1;
            byte b2 = bArr2[iF];
            if (b2 >= 0) {
                yhVar2.a = b2;
            } else {
                iD = d(b2, bArr2, iD, yhVar2);
            }
            if (i2 != yhVar2.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            xt4 xt4Var3 = xt4Var2;
            ro0 ro0VarA2 = xt4Var3.a();
            yh yhVar3 = yhVar2;
            int i6 = i5;
            iF = f(ro0VarA2, xt4Var3, bArr3, iD, i6, yhVar3);
            xt4Var2 = xt4Var3;
            bArr2 = bArr3;
            i5 = i6;
            yhVar2 = yhVar3;
            xt4Var2.c(ro0VarA2);
            yhVar2.c = ro0VarA2;
            sr4Var.add(ro0VarA2);
        }
        return iF;
    }

    public static void k0(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] + jArr3[i2];
        }
    }

    public static String l(int i2, String str, int i3) {
        if (i2 < 0) {
            return ll0.C("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return ll0.C("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        xw.l(pk4.k(i3, "negative size: "));
        return null;
    }

    public static int l0(int i2, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i2] & 255 : obj instanceof short[] ? ((short[]) obj)[i2] & 65535 : ((int[]) obj)[i2];
    }

    public static int m(byte[] bArr, int i2, yh yhVar) throws sa1 {
        int iY = y(bArr, i2, yhVar);
        int i3 = yhVar.a;
        if (i3 < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        String strB = "";
        if (i3 == 0) {
            yhVar.c = "";
            return iY;
        }
        if (i3 == 0) {
            mo4 mo4Var = m83.a;
        } else {
            strB = m83.a.b(bArr, iY, i3);
        }
        yhVar.c = strB;
        return iY + i3;
    }

    public static void m0(int i2, int i3, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }

    public static long n(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static int n0(int i2) {
        int iMax = Math.max(i2 + 1, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (1.0d * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
            iHighestOneBit = 1073741824;
        }
        return Math.max(4, iHighestOneBit);
    }

    public static void o(boolean z) {
        if (z) {
            return;
        }
        m23.h();
    }

    public static boolean o0(int i2, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }

    public static void p(int i2, int i3) {
        String strC;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strC = ll0.C("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    xw.l(pk4.k(i3, "negative size: "));
                    return;
                }
                strC = ll0.C("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static final Object p0(ye0 ye0Var, e91 e91Var, ee0 ee0Var) throws Throwable {
        ye0 context = ee0Var.getContext();
        ye0 ye0VarPlus = !((Boolean) ye0Var.fold(Boolean.FALSE, new z60(2))).booleanValue() ? context.plus(ye0Var) : q74.k(context, ye0Var, false);
        vl5.n(ye0VarPlus);
        if (ye0VarPlus == context) {
            td3 td3Var = new td3(ee0Var, ye0VarPlus);
            return y25.z(td3Var, true, td3Var, e91Var);
        }
        ju0 ju0Var = ju0.f;
        if (um1.d(ye0VarPlus.get(ju0Var), context.get(ju0Var))) {
            t44 t44Var = new t44(ee0Var, ye0VarPlus);
            ye0 ye0Var2 = t44Var.c;
            Object objI = ow.I(ye0Var2, null);
            try {
                return y25.z(t44Var, true, t44Var, e91Var);
            } finally {
                ow.E(ye0Var2, objI);
            }
        }
        lp0 lp0Var = new lp0(ee0Var, ye0VarPlus);
        try {
            z34.M(y25.t(y25.j(lp0Var, lp0Var, e91Var)), y44.a);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = lp0.e;
            do {
                int i2 = atomicIntegerFieldUpdater.get(lp0Var);
                if (i2 != 0) {
                    if (i2 != 2) {
                        xw.p("Already suspended");
                        return null;
                    }
                    Object objC = jw.C(lp1.a.get(lp0Var));
                    if (objC instanceof w70) {
                        throw ((w70) objC).a;
                    }
                    return objC;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(lp0Var, 0, 1));
            return lf0.a;
        } catch (Throwable th) {
            th = th;
            if (th instanceof jp0) {
                th = ((jp0) th).a;
            }
            lp0Var.resumeWith(wx4.v(th));
            throw th;
        }
    }

    public static void q(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ki4.q(str);
    }

    public static int q0(int i2) {
        return (i2 >>> 1) ^ (-(i2 & 1));
    }

    public static void r(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            ki4.o(l(i2, "index", i3));
        }
    }

    public static long r0(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static void s(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException((i2 < 0 || i2 > i4) ? l(i2, "start index", i4) : (i3 < 0 || i3 > i4) ? l(i3, "end index", i4) : ll0.C("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    public static void t(String str, boolean z) {
        if (z) {
            return;
        }
        xw.p(str);
    }

    public static final Object u(s83 s83Var, q81 q81Var, ee0 ee0Var) {
        di diVar;
        if (s83Var.m() && s83Var.p() && s83Var.n()) {
            return q81Var.invoke(ee0Var);
        }
        if (ee0Var.getContext().get(u83.b) == null) {
            return q81Var.invoke(ee0Var);
        }
        i5 i5Var = new i5(q81Var, null, 25);
        q14 q14Var = (q14) ee0Var.getContext().get(q14.b);
        bf0 bf0Var = q14Var != null ? q14Var.a : null;
        if (bf0Var != null) {
            return p0(bf0Var, i5Var, ee0Var);
        }
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        try {
            diVar = s83Var.c;
        } catch (RejectedExecutionException e2) {
            rzVar.o(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e2));
        }
        if (diVar != null) {
            diVar.execute(new rc0(rzVar, s83Var, i5Var, 5));
            return rzVar.s();
        }
        um1.w("internalTransactionExecutor");
        throw null;
    }

    public static byte[] v(long[] jArr) {
        long j;
        int[] iArr;
        int i2;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            j = 19;
            iArr = e;
            if (i4 >= 2) {
                break;
            }
            int i5 = 0;
            while (i5 < 9) {
                long j2 = jArrCopyOf[i5];
                int i6 = iArr[i5 & 1];
                int i7 = -((int) (((j2 >> 31) & j2) >> i6));
                jArrCopyOf[i5] = j2 + ((long) (i7 << i6));
                i5++;
                jArrCopyOf[i5] = jArrCopyOf[i5] - ((long) i7);
            }
            long j3 = jArrCopyOf[9];
            int i8 = -((int) (((j3 >> 31) & j3) >> 25));
            jArrCopyOf[9] = j3 + ((long) (i8 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i8) * 19);
            i4++;
        }
        long j4 = jArrCopyOf[0];
        int i9 = -((int) (((j4 >> 31) & j4) >> 26));
        jArrCopyOf[0] = j4 + ((long) (i9 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i9);
        int i10 = 0;
        while (true) {
            iArr2 = d;
            if (i10 >= 2) {
                break;
            }
            int i11 = i3;
            while (i11 < 9) {
                long j5 = jArrCopyOf[i11];
                int i12 = i11 & 1;
                int i13 = i3;
                int i14 = i10;
                int i15 = (int) (j5 >> iArr[i12]);
                jArrCopyOf[i11] = j5 & ((long) iArr2[i12]);
                i11++;
                jArrCopyOf[i11] = jArrCopyOf[i11] + ((long) i15);
                i3 = i13;
                j = j;
                i10 = i14;
            }
            i10++;
        }
        int i16 = i3;
        long j6 = jArrCopyOf[9];
        jArrCopyOf[9] = j6 & 33554431;
        long j7 = (((long) ((int) (j6 >> 25))) * j) + jArrCopyOf[i16];
        jArrCopyOf[i16] = j7;
        int i17 = ~((((int) j7) - 67108845) >> 31);
        for (int i18 = 1; i18 < 10; i18++) {
            int i19 = ~(((int) jArrCopyOf[i18]) ^ iArr2[i18 & 1]);
            int i20 = i19 & (i19 << 16);
            int i21 = i20 & (i20 << 8);
            int i22 = i21 & (i21 << 4);
            int i23 = i22 & (i22 << 2);
            i17 &= (i23 & (i23 << 1)) >> 31;
        }
        jArrCopyOf[i16] = jArrCopyOf[i16] - ((long) (67108845 & i17));
        long j8 = 33554431 & i17;
        jArrCopyOf[1] = jArrCopyOf[1] - j8;
        for (i2 = 2; i2 < 10; i2 += 2) {
            jArrCopyOf[i2] = jArrCopyOf[i2] - ((long) (67108863 & i17));
            int i24 = i2 + 1;
            jArrCopyOf[i24] = jArrCopyOf[i24] - j8;
        }
        for (int i25 = i16; i25 < 10; i25++) {
            jArrCopyOf[i25] = jArrCopyOf[i25] << c[i25];
        }
        byte[] bArr = new byte[32];
        for (int i26 = i16; i26 < 10; i26++) {
            int i27 = b[i26];
            long j9 = bArr[i27];
            long j10 = jArrCopyOf[i26];
            bArr[i27] = (byte) (j9 | (j10 & 255));
            bArr[i27 + 1] = (byte) (((long) bArr[r5]) | ((j10 >> 8) & 255));
            bArr[i27 + 2] = (byte) (((long) bArr[r5]) | ((j10 >> 16) & 255));
            bArr[i27 + 3] = (byte) (((long) bArr[r4]) | ((j10 >> 24) & 255));
        }
        return bArr;
    }

    public static void w(long[] jArr, long[] jArr2, int i2) {
        int i3 = -i2;
        for (int i4 = 0; i4 < 10; i4++) {
            long j = jArr[i4];
            jArr[i4] = ((int) j) ^ ((((int) j) ^ ((int) jArr2[i4])) & i3);
        }
    }

    public static Object x(int i2) {
        if (i2 >= 2 && i2 <= 1073741824 && Integer.highestOneBit(i2) == i2) {
            return i2 <= 256 ? new byte[i2] : i2 <= 65536 ? new short[i2] : new int[i2];
        }
        xw.l(pk4.k(i2, "must be power of 2 between 2^1 and 2^30: "));
        return null;
    }

    public static int y(byte[] bArr, int i2, yh yhVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return d(b2, bArr, i3, yhVar);
        }
        yhVar.a = b2;
        return i3;
    }

    public static int z(byte[] bArr, int i2, yh yhVar) {
        int i3 = i2 + 1;
        long j = bArr[i2];
        if (j >= 0) {
            yhVar.b = j;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j2 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        yhVar.b = j2;
        return i4;
    }

    public abstract void L(int i2);

    public abstract boolean M();

    public abstract void Y(Throwable th);

    public abstract void Z(o14 o14Var);

    public void f0(boolean z) {
    }

    public abstract void g0(boolean z);

    public abstract void h0();
}
