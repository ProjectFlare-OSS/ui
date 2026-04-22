package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xw5 implements gx5 {
    public static final int[] g = new int[0];
    public static final Unsafe h = px5.i();
    public final int[] a;
    public final Object[] b;
    public final kt5 c;
    public final int[] d;
    public final int e;
    public final ba5 f;

    public xw5(int[] iArr, Object[] objArr, kt5 kt5Var, int[] iArr2, int i, ba5 ba5Var, y95 y95Var) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i;
        this.f = ba5Var;
        this.c = kt5Var;
    }

    public static boolean i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof lv5) {
            return ((lv5) obj).e();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0379  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.xw5 k(defpackage.cx5 r30, defpackage.ba5 r31, defpackage.y95 r32) {
        /*
            Method dump skipped, instruction units count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw5.k(cx5, ba5, y95):xw5");
    }

    public static int l(Object obj, long j) {
        return ((Integer) px5.h(obj, j)).intValue();
    }

    public static int m(int i) {
        return (i >>> 20) & 255;
    }

    public static long o(Object obj, long j) {
        return ((Long) px5.h(obj, j)).longValue();
    }

    public static Field q(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbT = pk4.t("Field ", str, " for ", name, " not found. Known fields are ");
            sbT.append(string);
            throw new RuntimeException(sbT.toString(), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // defpackage.gx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw5.a(java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // defpackage.gx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Object r13, java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw5.b(java.lang.Object, java.lang.Object):void");
    }

    @Override // defpackage.gx5
    public final boolean c(lv5 lv5Var, lv5 lv5Var2) {
        boolean zE;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iN = n(i);
                long j = iN & 1048575;
                switch (m(iN)) {
                    case 0:
                        if (u(lv5Var, lv5Var2, i)) {
                            wi5 wi5Var = px5.c;
                            if (Double.doubleToLongBits(wi5Var.a(lv5Var, j)) == Double.doubleToLongBits(wi5Var.a(lv5Var2, j))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (u(lv5Var, lv5Var2, i)) {
                            wi5 wi5Var2 = px5.c;
                            if (Float.floatToIntBits(wi5Var2.c(lv5Var, j)) == Float.floatToIntBits(wi5Var2.c(lv5Var2, j))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (u(lv5Var, lv5Var2, i) && px5.f(lv5Var, j) == px5.f(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (u(lv5Var, lv5Var2, i) && px5.f(lv5Var, j) == px5.f(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (u(lv5Var, lv5Var2, i) && px5.e(lv5Var, j) == px5.e(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (u(lv5Var, lv5Var2, i) && px5.f(lv5Var, j) == px5.f(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (u(lv5Var, lv5Var2, i) && px5.e(lv5Var, j) == px5.e(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (u(lv5Var, lv5Var2, i)) {
                            wi5 wi5Var3 = px5.c;
                            if (wi5Var3.m(lv5Var, j) == wi5Var3.m(lv5Var2, j)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (u(lv5Var, lv5Var2, i) && hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (u(lv5Var, lv5Var2, i) && hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (u(lv5Var, lv5Var2, i) && hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (u(lv5Var, lv5Var2, i) && px5.e(lv5Var, j) == px5.e(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (u(lv5Var, lv5Var2, i) && px5.e(lv5Var, j) == px5.e(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (u(lv5Var, lv5Var2, i) && px5.e(lv5Var, j) == px5.e(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (u(lv5Var, lv5Var2, i) && px5.f(lv5Var, j) == px5.f(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (u(lv5Var, lv5Var2, i) && px5.e(lv5Var, j) == px5.e(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (u(lv5Var, lv5Var2, i) && px5.f(lv5Var, j) == px5.f(lv5Var2, j)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (u(lv5Var, lv5Var2, i) && hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zE = hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j));
                        break;
                    case 50:
                        zE = hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (px5.e(lv5Var, j2) == px5.e(lv5Var2, j2) && hx5.e(px5.h(lv5Var, j), px5.h(lv5Var2, j))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                        break;
                }
                if (zE) {
                    i += 3;
                }
            } else if (lv5Var.zzc.equals(lv5Var2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.gx5
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.e) {
            int i7 = this.d[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iN = n(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = h.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & iN) == 0 || w(obj, i2, i, i3, i11)) {
                int iM = m(iN);
                if (iM != 9 && iM != 17) {
                    if (iM != 27) {
                        if (iM == 60 || iM == 68) {
                            if (!j(i8, i2, obj) || p(i2).d(px5.h(obj, iN & 1048575))) {
                                i5++;
                                i6 = i;
                                i4 = i3;
                            }
                        } else if (iM != 49) {
                            if (iM != 50) {
                                continue;
                            } else {
                                ow5 ow5Var = (ow5) px5.h(obj, iN & 1048575);
                                if (ow5Var.isEmpty()) {
                                    continue;
                                } else {
                                    int i13 = i2 / 3;
                                    if (((sx5) ((mw5) this.b[i13 + i13]).a.b).a == wx5.i) {
                                        gx5 gx5VarA = null;
                                        for (Object obj2 : ow5Var.values()) {
                                            if (gx5VarA == null) {
                                                gx5VarA = ax5.c.a(obj2.getClass());
                                            }
                                            if (!gx5VarA.d(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i5++;
                            i6 = i;
                            i4 = i3;
                        }
                    }
                    List list = (List) px5.h(obj, iN & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        gx5 gx5VarP = p(i2);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (gx5VarP.d(list.get(i14))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else if (!w(obj, i2, i, i3, i11) || p(i2).d(px5.h(obj, iN & 1048575))) {
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0608 A[PHI: r10 r17 r22
      0x0608: PHI (r10v25 int) = (r10v8 int), (r10v9 int), (r10v15 int), (r10v17 int), (r10v18 int), (r10v19 int), (r10v22 int), (r10v26 int) binds: [B:277:0x07e7, B:273:0x07c6, B:247:0x071a, B:233:0x06ac, B:229:0x068b, B:225:0x066c, B:218:0x062b, B:212:0x0606] A[DONT_GENERATE, DONT_INLINE]
      0x0608: PHI (r17v37 int) = (r17v23 int), (r17v24 int), (r17v29 int), (r17v31 int), (r17v32 int), (r17v33 int), (r17v36 int), (r17v38 int) binds: [B:277:0x07e7, B:273:0x07c6, B:247:0x071a, B:233:0x06ac, B:229:0x068b, B:225:0x066c, B:218:0x062b, B:212:0x0606] A[DONT_GENERATE, DONT_INLINE]
      0x0608: PHI (r22v21 int) = (r22v3 int), (r22v4 int), (r22v10 int), (r22v12 int), (r22v13 int), (r22v14 int), (r22v18 int), (r22v22 int) binds: [B:277:0x07e7, B:273:0x07c6, B:247:0x071a, B:233:0x06ac, B:229:0x068b, B:225:0x066c, B:218:0x062b, B:212:0x0606] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0784 A[PHI: r10 r17 r22
      0x0784: PHI (r10v13 int) = (r10v7 int), (r10v14 int) binds: [B:281:0x0808, B:266:0x0782] A[DONT_GENERATE, DONT_INLINE]
      0x0784: PHI (r17v27 int) = (r17v22 int), (r17v28 int) binds: [B:281:0x0808, B:266:0x0782] A[DONT_GENERATE, DONT_INLINE]
      0x0784: PHI (r22v8 int) = (r22v2 int), (r22v9 int) binds: [B:281:0x0808, B:266:0x0782] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x034b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // defpackage.gx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e(defpackage.kt5 r29) {
        /*
            Method dump skipped, instruction units count: 2780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw5.e(kt5):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:117:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0346 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // defpackage.gx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r29, defpackage.c65 r30) {
        /*
            Method dump skipped, instruction units count: 2468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw5.f(java.lang.Object, c65):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v35 int) = (r1v11 int), (r1v36 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.gx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(defpackage.lv5 r11) {
        /*
            Method dump skipped, instruction units count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw5.g(lv5):int");
    }

    @Override // defpackage.gx5
    public final lv5 h() {
        return (lv5) ((lv5) this.c).f(4);
    }

    public final boolean j(int i, int i2, Object obj) {
        return px5.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final int n(int i) {
        return this.a[i + 1];
    }

    public final gx5 p(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        gx5 gx5Var = (gx5) objArr[i3];
        if (gx5Var != null) {
            return gx5Var;
        }
        gx5 gx5VarA = ax5.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = gx5VarA;
        return gx5VarA;
    }

    public final void r(int i, Object obj, Object obj2) {
        if (v(i, obj2)) {
            int iN = n(i) & 1048575;
            Unsafe unsafe = h;
            long j = iN;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                ki4.d(this.a[i], obj2);
                return;
            }
            gx5 gx5VarP = p(i);
            if (!v(i, obj)) {
                if (i(object)) {
                    lv5 lv5VarH = gx5VarP.h();
                    gx5VarP.b(lv5VarH, object);
                    unsafe.putObject(obj, j, lv5VarH);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                t(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!i(object2)) {
                lv5 lv5VarH2 = gx5VarP.h();
                gx5VarP.b(lv5VarH2, object2);
                unsafe.putObject(obj, j, lv5VarH2);
                object2 = lv5VarH2;
            }
            gx5VarP.b(object2, object);
        }
    }

    public final void s(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (j(i2, i, obj2)) {
            int iN = n(i) & 1048575;
            Unsafe unsafe = h;
            long j = iN;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                ki4.d(iArr[i], obj2);
                return;
            }
            gx5 gx5VarP = p(i);
            if (!j(i2, i, obj)) {
                if (i(object)) {
                    lv5 lv5VarH = gx5VarP.h();
                    gx5VarP.b(lv5VarH, object);
                    unsafe.putObject(obj, j, lv5VarH);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                px5.j(i2, iArr[i + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!i(object2)) {
                lv5 lv5VarH2 = gx5VarP.h();
                gx5VarP.b(lv5VarH2, object2);
                unsafe.putObject(obj, j, lv5VarH2);
                object2 = lv5VarH2;
            }
            gx5VarP.b(object2, object);
        }
    }

    public final void t(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        px5.j((1 << (i2 >>> 20)) | px5.e(obj, j), j, obj);
    }

    public final boolean u(lv5 lv5Var, lv5 lv5Var2, int i) {
        return v(i, lv5Var) == v(i, lv5Var2);
    }

    public final boolean v(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & px5.e(obj, j)) != 0;
        }
        int iN = n(i);
        long j2 = iN & 1048575;
        switch (m(iN)) {
            case 0:
                if (Double.doubleToRawLongBits(px5.c.a(obj, j2)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(px5.c.c(obj, j2)) != 0) {
                }
                break;
            case 2:
                if (px5.f(obj, j2) != 0) {
                }
                break;
            case 3:
                if (px5.f(obj, j2) != 0) {
                }
                break;
            case 4:
                if (px5.e(obj, j2) != 0) {
                }
                break;
            case 5:
                if (px5.f(obj, j2) != 0) {
                }
                break;
            case 6:
                if (px5.e(obj, j2) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object objH = px5.h(obj, j2);
                if (!(objH instanceof String)) {
                    if (!(objH instanceof au5)) {
                        m23.h();
                        break;
                    } else if (!au5.c.equals(objH)) {
                    }
                } else if (!((String) objH).isEmpty()) {
                }
                break;
            case 9:
                if (px5.h(obj, j2) != null) {
                }
                break;
            case 10:
                if (!au5.c.equals(px5.h(obj, j2))) {
                }
                break;
            case 11:
                if (px5.e(obj, j2) != 0) {
                }
                break;
            case 12:
                if (px5.e(obj, j2) != 0) {
                }
                break;
            case 13:
                if (px5.e(obj, j2) != 0) {
                }
                break;
            case 14:
                if (px5.f(obj, j2) != 0) {
                }
                break;
            case 15:
                if (px5.e(obj, j2) != 0) {
                }
                break;
            case 16:
                if (px5.f(obj, j2) != 0) {
                }
                break;
            case 17:
                if (px5.h(obj, j2) != null) {
                }
                break;
            default:
                m23.h();
                break;
        }
        return false;
    }

    public final boolean w(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? v(i, obj) : (i3 & i4) != 0;
    }
}
