package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lg5 implements eh5 {
    public static final int[] j = new int[0];
    public static final Unsafe k = yi5.i();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final cb5 e;
    public final int[] f;
    public final int g;
    public final int h;
    public final ba5 i;

    public lg5(int[] iArr, Object[] objArr, int i, int i2, cb5 cb5Var, int[] iArr2, int i3, int i4, ba5 ba5Var, aa5 aa5Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = ba5Var;
        this.e = cb5Var;
    }

    public static Field E(Class cls, String str) {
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

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof gd5) {
            return ((gd5) obj).h();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.lg5 u(defpackage.ah5 r35, defpackage.ba5 r36, defpackage.aa5 r37) {
        /*
            Method dump skipped, instruction units count: 1050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg5.u(ah5, ba5, aa5):lg5");
    }

    public static int v(Object obj, long j2) {
        return ((Integer) yi5.h(obj, j2)).intValue();
    }

    public static int x(int i) {
        return (i >>> 20) & 255;
    }

    public static long z(Object obj, long j2) {
        return ((Long) yi5.h(obj, j2)).longValue();
    }

    public final bb5 A(int i) {
        int i2 = i / 3;
        return (bb5) this.b[i2 + i2 + 1];
    }

    public final eh5 B(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        eh5 eh5Var = (eh5) objArr[i3];
        if (eh5Var != null) {
            return eh5Var;
        }
        eh5 eh5VarA = vg5.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = eh5VarA;
        return eh5VarA;
    }

    public final Object C(int i, Object obj) {
        eh5 eh5VarB = B(i);
        int iY = y(i) & 1048575;
        if (!p(i, obj)) {
            return eh5VarB.a();
        }
        Object object = k.getObject(obj, iY);
        if (r(object)) {
            return object;
        }
        gd5 gd5VarA = eh5VarB.a();
        if (object != null) {
            eh5VarB.h(gd5VarA, object);
        }
        return gd5VarA;
    }

    public final Object D(int i, int i2, Object obj) {
        eh5 eh5VarB = B(i2);
        if (!s(i, i2, obj)) {
            return eh5VarB.a();
        }
        Object object = k.getObject(obj, y(i2) & 1048575);
        if (r(object)) {
            return object;
        }
        gd5 gd5VarA = eh5VarB.a();
        if (object != null) {
            eh5VarB.h(gd5VarA, object);
        }
        return gd5VarA;
    }

    @Override // defpackage.eh5
    public final gd5 a() {
        return (gd5) ((gd5) this.e).j(4);
    }

    @Override // defpackage.eh5
    public final boolean b(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iY = y(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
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
            if ((268435456 & iY) == 0 || q(obj, i2, i, i3, i11)) {
                int iX = x(iY);
                if (iX != 9 && iX != 17) {
                    if (iX != 27) {
                        if (iX == 60 || iX == 68) {
                            if (!s(i8, i2, obj) || B(i2).b(yi5.h(obj, iY & 1048575))) {
                            }
                        } else if (iX != 49) {
                            if (iX == 50 && !((lf5) yi5.h(obj, iY & 1048575)).isEmpty()) {
                                int i13 = i2 / 3;
                                throw s82.n(this.b[i13 + i13]);
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) yi5.h(obj, iY & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        eh5 eh5VarB = B(i2);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (eh5VarB.b(list.get(i14))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else if (!q(obj, i2, i, i3, i11) || B(i2).b(yi5.h(obj, iY & 1048575))) {
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // defpackage.eh5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg5.c(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.eh5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(defpackage.gd5 r11) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg5.d(gd5):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.eh5
    public final void e(Object obj, c65 c65Var) throws a50 {
        int[] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char c;
        lg5 lg5Var = this;
        yb5 yb5Var = (yb5) c65Var.b;
        Unsafe unsafe = k;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr2 = lg5Var.a;
            if (i9 >= iArr2.length) {
                ((gd5) obj).zzc.d(c65Var);
                return;
            }
            int iY = lg5Var.y(i9);
            int iX = x(iY);
            int i11 = iArr2[i9];
            if (iX <= 17) {
                int i12 = iArr2[i9 + 2];
                int i13 = i12 & i7;
                if (i13 != i8) {
                    i10 = i13 == i7 ? 0 : unsafe.getInt(obj, i13);
                    i8 = i13;
                }
                iArr = iArr2;
                i = 1 << (i12 >>> 20);
            } else {
                iArr = iArr2;
                i = 0;
            }
            long j2 = iY & i7;
            char c2 = 3;
            switch (iX) {
                case 0:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.f(i11, Double.doubleToRawLongBits(yi5.c.a(obj, j2)));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 1:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.d(i11, Float.floatToRawIntBits(yi5.c.c(obj, j2)));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 2:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.m(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 3:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.m(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 4:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.h(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 5:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.f(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 6:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.d(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 7:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        boolean zM = yi5.c.m(obj, j2);
                        yb5Var.l(i11 << 3);
                        yb5Var.a(zM ? (byte) 1 : (byte) 0);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 8:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            String str = (String) object;
                            yb5Var.l((i11 << 3) | 2);
                            int i14 = yb5Var.c;
                            byte[] bArr = yb5Var.b;
                            int i15 = yb5Var.d;
                            try {
                                int iO = yb5.o(str.length() * 3);
                                int iO2 = yb5.o(str.length());
                                if (iO2 == iO) {
                                    int i16 = i15 + iO2;
                                    yb5Var.d = i16;
                                    int iA = fj5.a(str, bArr, i16, i14 - i16);
                                    yb5Var.d = i15;
                                    yb5Var.l((iA - i15) - iO2);
                                    yb5Var.d = iA;
                                } else {
                                    yb5Var.l(fj5.b(str));
                                    int i17 = yb5Var.d;
                                    yb5Var.d = fj5.a(str, bArr, i17, i14 - i17);
                                }
                            } catch (IndexOutOfBoundsException e) {
                                throw new a50("CodedOutputStream was writing to a flat byte array and ran out of space.", e);
                            }
                        } else {
                            yb5Var.c(i11, (rb5) object);
                        }
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 9:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        c65Var.h(i11, unsafe.getObject(obj, j2), lg5Var.B(i9));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 10:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.c(i11, (rb5) unsafe.getObject(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 11:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.k(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 12:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.h(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 13:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.d(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 14:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        yb5Var.f(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 15:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        int i18 = unsafe.getInt(obj, j2);
                        yb5Var.k(i11, (i18 >> 31) ^ (i18 + i18));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 16:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        yb5Var.m(i11, (j3 >> 63) ^ (j3 + j3));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 17:
                    if (lg5Var.q(obj, i9, i8, i10, i)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        yb5Var.j(i11, 3);
                        lg5Var.B(i9).e((cb5) object2, c65Var);
                        yb5Var.j(i11, 4);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 18:
                    i2 = i9;
                    gh5.r(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 19:
                    i2 = i9;
                    gh5.v(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 20:
                    i2 = i9;
                    gh5.x(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 21:
                    i2 = i9;
                    gh5.e(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 22:
                    i2 = i9;
                    gh5.w(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 23:
                    i2 = i9;
                    gh5.u(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 24:
                    i2 = i9;
                    gh5.t(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 25:
                    i2 = i9;
                    gh5.q(iArr[i2], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 = i2;
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 26:
                    int i19 = iArr[i9];
                    List list = (List) unsafe.getObject(obj, j2);
                    ba5 ba5Var = gh5.a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof oe5) {
                            oe5 oe5Var = (oe5) list;
                            int i20 = 0;
                            while (i20 < list.size()) {
                                Object objF = oe5Var.f();
                                if (objF instanceof String) {
                                    String str2 = (String) objF;
                                    yb5Var.l((i19 << 3) | 2);
                                    int i21 = yb5Var.c;
                                    c = c2;
                                    byte[] bArr2 = yb5Var.b;
                                    int i22 = yb5Var.d;
                                    try {
                                        i5 = i9;
                                        int iO3 = yb5.o(str2.length() * 3);
                                        i6 = i8;
                                        int iO4 = yb5.o(str2.length());
                                        if (iO4 == iO3) {
                                            int i23 = i22 + iO4;
                                            yb5Var.d = i23;
                                            int iA2 = fj5.a(str2, bArr2, i23, i21 - i23);
                                            yb5Var.d = i22;
                                            yb5Var.l((iA2 - i22) - iO4);
                                            yb5Var.d = iA2;
                                        } else {
                                            yb5Var.l(fj5.b(str2));
                                            int i24 = yb5Var.d;
                                            yb5Var.d = fj5.a(str2, bArr2, i24, i21 - i24);
                                        }
                                    } catch (IndexOutOfBoundsException e2) {
                                        throw new a50("CodedOutputStream was writing to a flat byte array and ran out of space.", e2);
                                    }
                                } else {
                                    i5 = i9;
                                    i6 = i8;
                                    c = c2;
                                    yb5Var.c(i19, (rb5) objF);
                                }
                                i20++;
                                c2 = c;
                                i9 = i5;
                                i8 = i6;
                            }
                            i3 = i9;
                            i4 = i8;
                        } else {
                            i3 = i9;
                            i4 = i8;
                            for (int i25 = 0; i25 < list.size(); i25++) {
                                String str3 = (String) list.get(i25);
                                yb5Var.l((i19 << 3) | 2);
                                int i26 = yb5Var.c;
                                byte[] bArr3 = yb5Var.b;
                                int i27 = yb5Var.d;
                                try {
                                    int iO5 = yb5.o(str3.length() * 3);
                                    int iO6 = yb5.o(str3.length());
                                    if (iO6 == iO5) {
                                        int i28 = i27 + iO6;
                                        yb5Var.d = i28;
                                        int iA3 = fj5.a(str3, bArr3, i28, i26 - i28);
                                        yb5Var.d = i27;
                                        yb5Var.l((iA3 - i27) - iO6);
                                        yb5Var.d = iA3;
                                    } else {
                                        yb5Var.l(fj5.b(str3));
                                        int i29 = yb5Var.d;
                                        yb5Var.d = fj5.a(str3, bArr3, i29, i26 - i29);
                                    }
                                } catch (IndexOutOfBoundsException e3) {
                                    throw new a50("CodedOutputStream was writing to a flat byte array and ran out of space.", e3);
                                }
                            }
                        }
                        i9 = i3;
                        i8 = i4;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 27:
                    int i30 = iArr[i9];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    eh5 eh5VarB = lg5Var.B(i9);
                    ba5 ba5Var2 = gh5.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i31 = 0; i31 < list2.size(); i31++) {
                            c65Var.h(i30, list2.get(i31), eh5VarB);
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 28:
                    int i32 = iArr[i9];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    ba5 ba5Var3 = gh5.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i33 = 0; i33 < list3.size(); i33++) {
                            yb5Var.c(i32, (rb5) list3.get(i33));
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 29:
                    gh5.d(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 30:
                    gh5.s(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 31:
                    gh5.y(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 32:
                    gh5.a(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 33:
                    gh5.b(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 34:
                    gh5.c(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 35:
                    gh5.r(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 36:
                    gh5.v(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 37:
                    gh5.x(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 38:
                    gh5.e(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 39:
                    gh5.w(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 40:
                    gh5.u(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 41:
                    gh5.t(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 42:
                    gh5.q(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 43:
                    gh5.d(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 44:
                    gh5.s(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 45:
                    gh5.y(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 46:
                    gh5.a(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 47:
                    gh5.b(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 48:
                    gh5.c(iArr[i9], (List) unsafe.getObject(obj, j2), c65Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 49:
                    int i34 = iArr[i9];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    eh5 eh5VarB2 = lg5Var.B(i9);
                    ba5 ba5Var4 = gh5.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i35 = 0; i35 < list4.size(); i35++) {
                            cb5 cb5Var = (cb5) list4.get(i35);
                            yb5Var.j(i34, 3);
                            eh5VarB2.e(cb5Var, c65Var);
                            yb5Var.j(i34, 4);
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        int i36 = i9 / 3;
                        throw s82.n(lg5Var.b[i36 + i36]);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 51:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.f(i11, Double.doubleToRawLongBits(((Double) yi5.h(obj, j2)).doubleValue()));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 52:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.d(i11, Float.floatToRawIntBits(((Float) yi5.h(obj, j2)).floatValue()));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 53:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.m(i11, z(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 54:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.m(i11, z(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 55:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.h(i11, v(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 56:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.f(i11, z(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 57:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.d(i11, v(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 58:
                    if (lg5Var.s(i11, i9, obj)) {
                        boolean zBooleanValue = ((Boolean) yi5.h(obj, j2)).booleanValue();
                        yb5Var.l(i11 << 3);
                        yb5Var.a(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 59:
                    if (lg5Var.s(i11, i9, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof String) {
                            String str4 = (String) object3;
                            yb5Var.l((i11 << 3) | 2);
                            int i37 = yb5Var.c;
                            byte[] bArr4 = yb5Var.b;
                            int i38 = yb5Var.d;
                            try {
                                int iO7 = yb5.o(str4.length() * 3);
                                int iO8 = yb5.o(str4.length());
                                if (iO8 == iO7) {
                                    int i39 = i38 + iO8;
                                    yb5Var.d = i39;
                                    int iA4 = fj5.a(str4, bArr4, i39, i37 - i39);
                                    yb5Var.d = i38;
                                    yb5Var.l((iA4 - i38) - iO8);
                                    yb5Var.d = iA4;
                                } else {
                                    yb5Var.l(fj5.b(str4));
                                    int i40 = yb5Var.d;
                                    yb5Var.d = fj5.a(str4, bArr4, i40, i37 - i40);
                                }
                            } catch (IndexOutOfBoundsException e4) {
                                throw new a50("CodedOutputStream was writing to a flat byte array and ran out of space.", e4);
                            }
                        } else {
                            yb5Var.c(i11, (rb5) object3);
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 60:
                    if (lg5Var.s(i11, i9, obj)) {
                        c65Var.h(i11, unsafe.getObject(obj, j2), lg5Var.B(i9));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 61:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.c(i11, (rb5) unsafe.getObject(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 62:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.k(i11, v(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 63:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.h(i11, v(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 64:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.d(i11, v(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 65:
                    if (lg5Var.s(i11, i9, obj)) {
                        yb5Var.f(i11, z(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 66:
                    if (lg5Var.s(i11, i9, obj)) {
                        int iV = v(obj, j2);
                        yb5Var.k(i11, (iV >> 31) ^ (iV + iV));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 67:
                    if (lg5Var.s(i11, i9, obj)) {
                        long jZ = z(obj, j2);
                        yb5Var.m(i11, (jZ >> 63) ^ (jZ + jZ));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                case 68:
                    if (lg5Var.s(i11, i9, obj)) {
                        Object object4 = unsafe.getObject(obj, j2);
                        yb5Var.j(i11, 3);
                        lg5Var.B(i9).e((cb5) object4, c65Var);
                        yb5Var.j(i11, 4);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
                default:
                    i9 += 3;
                    i7 = 1048575;
                    lg5Var = this;
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    @Override // defpackage.eh5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f(defpackage.cb5 r18) {
        /*
            Method dump skipped, instruction units count: 1876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg5.f(cb5):int");
    }

    @Override // defpackage.eh5
    public final void g(Object obj, byte[] bArr, int i, int i2, pl plVar) {
        t(obj, bArr, i, i2, 0, plVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // defpackage.eh5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.lang.Object r13, java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg5.h(java.lang.Object, java.lang.Object):void");
    }

    @Override // defpackage.eh5
    public final boolean i(gd5 gd5Var, gd5 gd5Var2) {
        boolean zF;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iY = y(i);
                long j2 = iY & 1048575;
                switch (x(iY)) {
                    case 0:
                        if (o(gd5Var, gd5Var2, i)) {
                            wi5 wi5Var = yi5.c;
                            if (Double.doubleToLongBits(wi5Var.a(gd5Var, j2)) == Double.doubleToLongBits(wi5Var.a(gd5Var2, j2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (o(gd5Var, gd5Var2, i)) {
                            wi5 wi5Var2 = yi5.c;
                            if (Float.floatToIntBits(wi5Var2.c(gd5Var, j2)) == Float.floatToIntBits(wi5Var2.c(gd5Var2, j2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (o(gd5Var, gd5Var2, i) && yi5.f(gd5Var, j2) == yi5.f(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (o(gd5Var, gd5Var2, i) && yi5.f(gd5Var, j2) == yi5.f(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (o(gd5Var, gd5Var2, i) && yi5.e(gd5Var, j2) == yi5.e(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (o(gd5Var, gd5Var2, i) && yi5.f(gd5Var, j2) == yi5.f(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (o(gd5Var, gd5Var2, i) && yi5.e(gd5Var, j2) == yi5.e(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (o(gd5Var, gd5Var2, i)) {
                            wi5 wi5Var3 = yi5.c;
                            if (wi5Var3.m(gd5Var, j2) == wi5Var3.m(gd5Var2, j2)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (o(gd5Var, gd5Var2, i) && gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (o(gd5Var, gd5Var2, i) && gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (o(gd5Var, gd5Var2, i) && gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (o(gd5Var, gd5Var2, i) && yi5.e(gd5Var, j2) == yi5.e(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (o(gd5Var, gd5Var2, i) && yi5.e(gd5Var, j2) == yi5.e(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (o(gd5Var, gd5Var2, i) && yi5.e(gd5Var, j2) == yi5.e(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (o(gd5Var, gd5Var2, i) && yi5.f(gd5Var, j2) == yi5.f(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (o(gd5Var, gd5Var2, i) && yi5.e(gd5Var, j2) == yi5.e(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (o(gd5Var, gd5Var2, i) && yi5.f(gd5Var, j2) == yi5.f(gd5Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (o(gd5Var, gd5Var2, i) && gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2))) {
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
                        zF = gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2));
                        break;
                    case 50:
                        zF = gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2));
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
                        long j3 = iArr[i + 2] & 1048575;
                        if (yi5.e(gd5Var, j3) == yi5.e(gd5Var2, j3) && gh5.f(yi5.h(gd5Var, j2), yi5.h(gd5Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                        break;
                }
                if (zF) {
                    i += 3;
                }
            } else if (gd5Var.zzc.equals(gd5Var2.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final void j(int i, Object obj, Object obj2) {
        if (p(i, obj2)) {
            int iY = y(i) & 1048575;
            Unsafe unsafe = k;
            long j2 = iY;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                ki4.d(this.a[i], obj2);
                return;
            }
            eh5 eh5VarB = B(i);
            if (!p(i, obj)) {
                if (r(object)) {
                    gd5 gd5VarA = eh5VarB.a();
                    eh5VarB.h(gd5VarA, object);
                    unsafe.putObject(obj, j2, gd5VarA);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                l(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!r(object2)) {
                gd5 gd5VarA2 = eh5VarB.a();
                eh5VarB.h(gd5VarA2, object2);
                unsafe.putObject(obj, j2, gd5VarA2);
                object2 = gd5VarA2;
            }
            eh5VarB.h(object2, object);
        }
    }

    public final void k(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (s(i2, i, obj2)) {
            int iY = y(i) & 1048575;
            Unsafe unsafe = k;
            long j2 = iY;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                ki4.d(iArr[i], obj2);
                return;
            }
            eh5 eh5VarB = B(i);
            if (!s(i2, i, obj)) {
                if (r(object)) {
                    gd5 gd5VarA = eh5VarB.a();
                    eh5VarB.h(gd5VarA, object);
                    unsafe.putObject(obj, j2, gd5VarA);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                yi5.j(i2, iArr[i + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!r(object2)) {
                gd5 gd5VarA2 = eh5VarB.a();
                eh5VarB.h(gd5VarA2, object2);
                unsafe.putObject(obj, j2, gd5VarA2);
                object2 = gd5VarA2;
            }
            eh5VarB.h(object2, object);
        }
    }

    public final void l(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        yi5.j((1 << (i2 >>> 20)) | yi5.e(obj, j2), j2, obj);
    }

    public final void m(int i, Object obj, Object obj2) {
        k.putObject(obj, y(i) & 1048575, obj2);
        l(i, obj);
    }

    public final void n(Object obj, int i, int i2, Object obj2) {
        k.putObject(obj, y(i2) & 1048575, obj2);
        yi5.j(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final boolean o(gd5 gd5Var, gd5 gd5Var2, int i) {
        return p(i, gd5Var) == p(i, gd5Var2);
    }

    public final boolean p(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return ((1 << (i2 >>> 20)) & yi5.e(obj, j2)) != 0;
        }
        int iY = y(i);
        long j3 = iY & 1048575;
        switch (x(iY)) {
            case 0:
                if (Double.doubleToRawLongBits(yi5.c.a(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(yi5.c.c(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (yi5.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (yi5.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (yi5.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (yi5.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (yi5.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object objH = yi5.h(obj, j3);
                if (!(objH instanceof String)) {
                    if (!(objH instanceof rb5)) {
                        m23.h();
                        break;
                    } else if (!rb5.b.equals(objH)) {
                    }
                } else if (!((String) objH).isEmpty()) {
                }
                break;
            case 9:
                if (yi5.h(obj, j3) != null) {
                }
                break;
            case 10:
                if (!rb5.b.equals(yi5.h(obj, j3))) {
                }
                break;
            case 11:
                if (yi5.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (yi5.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (yi5.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (yi5.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (yi5.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (yi5.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (yi5.h(obj, j3) != null) {
                }
                break;
            default:
                m23.h();
                break;
        }
        return false;
    }

    public final boolean q(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? p(i, obj) : (i3 & i4) != 0;
    }

    public final boolean s(int i, int i2, Object obj) {
        return yi5.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x02a5, code lost:
    
        defpackage.ki4.u("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02aa, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02fc, code lost:
    
        defpackage.ki4.u("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0301, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0362, code lost:
    
        defpackage.ki4.u("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0366, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0460, code lost:
    
        r8 = r10;
        r7 = r11;
        r9 = r12;
        r3 = r13;
        r6 = r15;
        r15 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04de, code lost:
    
        r1 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0571, code lost:
    
        r9 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e4, code lost:
    
        r5 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e6, code lost:
    
        r3 = r9;
        r8 = r10;
        r7 = r11;
        r9 = r12;
        r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0155, code lost:
    
        r3 = r2;
        r2 = r1;
        r1 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02dd A[PHI: r3
      0x02dd: PHI (r3v57 byte) = (r3v56 byte), (r3v64 byte) binds: [B:122:0x02d8, B:124:0x02dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0d19 A[PHI: r1 r4 r8 r10 r11 r28
      0x0d19: PHI (r1v181 byte[]) = 
      (r1v157 byte[])
      (r1v158 byte[])
      (r1v159 byte[])
      (r1v160 byte[])
      (r1v161 byte[])
      (r1v162 byte[])
      (r1v163 byte[])
      (r1v164 byte[])
      (r1v165 byte[])
      (r1v171 byte[])
      (r1v172 byte[])
      (r1v182 byte[])
     binds: [B:542:0x0d02, B:539:0x0cdf, B:536:0x0cc0, B:533:0x0ca1, B:530:0x0c82, B:527:0x0c62, B:520:0x0c39, B:506:0x0bf7, B:504:0x0be2, B:483:0x0b4a, B:479:0x0b26, B:467:0x0abb] A[DONT_GENERATE, DONT_INLINE]
      0x0d19: PHI (r4v178 pl) = 
      (r4v150 pl)
      (r4v151 pl)
      (r4v152 pl)
      (r4v153 pl)
      (r4v154 pl)
      (r4v155 pl)
      (r4v156 pl)
      (r4v157 pl)
      (r4v159 pl)
      (r4v165 pl)
      (r4v167 pl)
      (r4v179 pl)
     binds: [B:542:0x0d02, B:539:0x0cdf, B:536:0x0cc0, B:533:0x0ca1, B:530:0x0c82, B:527:0x0c62, B:520:0x0c39, B:506:0x0bf7, B:504:0x0be2, B:483:0x0b4a, B:479:0x0b26, B:467:0x0abb] A[DONT_GENERATE, DONT_INLINE]
      0x0d19: PHI (r8v75 int) = 
      (r8v53 int)
      (r8v54 int)
      (r8v55 int)
      (r8v56 int)
      (r8v57 int)
      (r8v58 int)
      (r8v59 int)
      (r8v60 int)
      (r8v61 int)
      (r8v65 int)
      (r8v66 int)
      (r8v76 int)
     binds: [B:542:0x0d02, B:539:0x0cdf, B:536:0x0cc0, B:533:0x0ca1, B:530:0x0c82, B:527:0x0c62, B:520:0x0c39, B:506:0x0bf7, B:504:0x0be2, B:483:0x0b4a, B:479:0x0b26, B:467:0x0abb] A[DONT_GENERATE, DONT_INLINE]
      0x0d19: PHI (r10v53 int) = 
      (r10v31 int)
      (r10v32 int)
      (r10v33 int)
      (r10v34 int)
      (r10v35 int)
      (r10v36 int)
      (r10v37 int)
      (r10v38 int)
      (r10v39 int)
      (r10v43 int)
      (r10v44 int)
      (r10v54 int)
     binds: [B:542:0x0d02, B:539:0x0cdf, B:536:0x0cc0, B:533:0x0ca1, B:530:0x0c82, B:527:0x0c62, B:520:0x0c39, B:506:0x0bf7, B:504:0x0be2, B:483:0x0b4a, B:479:0x0b26, B:467:0x0abb] A[DONT_GENERATE, DONT_INLINE]
      0x0d19: PHI (r11v56 ii5) = 
      (r11v33 ii5)
      (r11v34 ii5)
      (r11v35 ii5)
      (r11v36 ii5)
      (r11v37 ii5)
      (r11v38 ii5)
      (r11v39 ii5)
      (r11v40 ii5)
      (r11v41 ii5)
      (r11v48 ii5)
      (r11v49 ii5)
      (r11v57 ii5)
     binds: [B:542:0x0d02, B:539:0x0cdf, B:536:0x0cc0, B:533:0x0ca1, B:530:0x0c82, B:527:0x0c62, B:520:0x0c39, B:506:0x0bf7, B:504:0x0be2, B:483:0x0b4a, B:479:0x0b26, B:467:0x0abb] A[DONT_GENERATE, DONT_INLINE]
      0x0d19: PHI (r28v59 int) = 
      (r28v36 int)
      (r28v37 int)
      (r28v38 int)
      (r28v39 int)
      (r28v40 int)
      (r28v41 int)
      (r28v42 int)
      (r28v43 int)
      (r28v44 int)
      (r28v49 int)
      (r28v50 int)
      (r28v60 int)
     binds: [B:542:0x0d02, B:539:0x0cdf, B:536:0x0cc0, B:533:0x0ca1, B:530:0x0c82, B:527:0x0c62, B:520:0x0c39, B:506:0x0bf7, B:504:0x0be2, B:483:0x0b4a, B:479:0x0b26, B:467:0x0abb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0d3a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0d4c  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0a28 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0d1c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:654:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0d31 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int t(java.lang.Object r37, byte[] r38, int r39, int r40, int r41, defpackage.pl r42) {
        /*
            Method dump skipped, instruction units count: 3698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg5.t(java.lang.Object, byte[], int, int, int, pl):int");
    }

    public final int w(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int y(int i) {
        return this.a[i + 1];
    }
}
