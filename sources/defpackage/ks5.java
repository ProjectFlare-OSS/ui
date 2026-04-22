package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ks5 {
    public static final ks5 f = new ks5(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public ks5(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static ks5 a() {
        return new ks5(0, new int[8], new Object[8], true);
    }

    public final void b(v15 v15Var) throws a50 {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((fo5) v15Var.a).g(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((fo5) v15Var.a).h(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ((fo5) v15Var.a).i(i4, (bo5) obj);
                } else if (i3 == 3) {
                    ((fo5) v15Var.a).c(i4, 3);
                    ((ks5) obj).b(v15Var);
                    ((fo5) v15Var.a).c(i4, 4);
                } else {
                    if (i3 != 5) {
                        zz0.m(new cq5());
                        return;
                    }
                    ((fo5) v15Var.a).f(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int iS;
        int iA;
        int iS2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iY = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 == 1) {
                    ((Long) this.c[i2]).getClass();
                    iS2 = fo5.s(i4 << 3) + 8;
                } else if (i5 == 2) {
                    int i6 = i4 << 3;
                    bo5 bo5Var = (bo5) this.c[i2];
                    int iS3 = fo5.s(i6);
                    int iD = bo5Var.d();
                    iY = pk4.y(iD, iD, iS3, iY);
                } else if (i5 == 3) {
                    int iS4 = fo5.s(i4 << 3);
                    iS = iS4 + iS4;
                    iA = ((ks5) this.c[i2]).c();
                } else {
                    if (i5 != 5) {
                        throw new IllegalStateException(new cq5());
                    }
                    ((Integer) this.c[i2]).getClass();
                    iS2 = fo5.s(i4 << 3) + 4;
                }
                iY = iS2 + iY;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iS = fo5.s(i7);
                iA = fo5.a(jLongValue);
            }
            iY = iA + iS + iY;
        }
        this.d = iY;
        return iY;
    }

    public final void d(int i, Object obj) {
        if (!this.e) {
            ki4.r();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ks5)) {
            ks5 ks5Var = (ks5) obj;
            int i = this.a;
            if (i == ks5Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = ks5Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.c;
                        Object[] objArr2 = ks5Var.c;
                        int i3 = this.a;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (objArr[i4].equals(objArr2[i4])) {
                            }
                        }
                        return true;
                    }
                    if (iArr[i2] != iArr2[i2]) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
