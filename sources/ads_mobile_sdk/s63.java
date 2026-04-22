package ads_mobile_sdk;

import defpackage.du4;
import defpackage.ki4;
import defpackage.xm4;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s63 {
    public static final s63 f = new s63(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public s63(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static s63 b() {
        return new s63(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iH;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iH = is.h(i4) + is.a(((Long) this.c[i2]).longValue());
            } else if (i5 == 1) {
                ((Long) this.c[i2]).getClass();
                iH = is.h(i4) + 8;
            } else if (i5 == 2) {
                iH = is.a((go) this.c[i2]) + is.h(i4);
            } else if (i5 == 3) {
                iA = ((s63) this.c[i2]).a() + (is.h(i4) * 2) + iA;
            } else {
                if (i5 != 5) {
                    throw new IllegalStateException(new du4());
                }
                ((Integer) this.c[i2]).getClass();
                iH = is.h(i4) + 4;
            }
            iA = iH + iA;
        }
        this.d = iA;
        return iA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s63)) {
            return false;
        }
        s63 s63Var = (s63) obj;
        int i = this.a;
        if (i == s63Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = s63Var.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = s63Var.c;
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
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void a(int i) {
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

    public static s63 a(s63 s63Var, s63 s63Var2) {
        int i = s63Var.a + s63Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(s63Var.b, i);
        System.arraycopy(s63Var2.b, 0, iArrCopyOf, s63Var.a, s63Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(s63Var.c, i);
        System.arraycopy(s63Var2.c, 0, objArrCopyOf, s63Var.a, s63Var2.a);
        return new s63(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final void a(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < this.a; i2++) {
            dh1.a(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    public final void a(int i, Object obj) {
        if (this.e) {
            a(this.a + 1);
            int[] iArr = this.b;
            int i2 = this.a;
            iArr[i2] = i;
            this.c[i2] = obj;
            this.a = i2 + 1;
            return;
        }
        ki4.r();
    }

    public final void a(xm4 xm4Var) {
        if (this.a == 0) {
            return;
        }
        xm4Var.getClass();
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            Object obj = this.c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                ((js) xm4Var).a.e(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                ((js) xm4Var).a.d(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                ((js) xm4Var).a.b(i3, (go) obj);
            } else if (i4 == 3) {
                js jsVar = (js) xm4Var;
                jsVar.a.g(i3, 3);
                ((s63) obj).a(xm4Var);
                jsVar.a.g(i3, 4);
            } else if (i4 == 5) {
                ((js) xm4Var).a.e(i3, ((Integer) obj).intValue());
            } else {
                defpackage.zz0.m(new du4());
                return;
            }
        }
    }
}
