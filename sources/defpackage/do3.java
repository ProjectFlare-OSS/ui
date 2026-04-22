package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class do3 implements Iterable, zq1 {
    public static final do3 e = new do3(0, 0, 0, null);
    public final long a;
    public final long b;
    public final long c;
    public final long[] d;

    public do3(long j, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = jArr;
    }

    public final do3 a(do3 do3Var) {
        long[] jArr;
        do3 do3VarB = this;
        do3 do3Var2 = e;
        if (do3Var == do3Var2) {
            return do3VarB;
        }
        if (do3VarB == do3Var2) {
            return do3Var2;
        }
        long j = do3Var.c;
        long j2 = do3Var.c;
        long[] jArr2 = do3Var.d;
        long j3 = do3Var.b;
        long j4 = do3Var.a;
        long j5 = do3VarB.c;
        if (j == j5 && jArr2 == (jArr = do3VarB.d)) {
            return new do3(do3VarB.a & (~j4), do3VarB.b & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                do3VarB = do3VarB.b(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    do3VarB = do3VarB.b(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    do3VarB = do3VarB.b(((long) i2) + j2 + 64);
                }
            }
        }
        return do3VarB;
    }

    public final do3 b(long j) {
        long[] jArr;
        int iE;
        long[] jArr2;
        long j2 = j - this.c;
        if (um1.h(j2, 0L) >= 0 && um1.h(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.b;
            if ((j4 & j3) != 0) {
                return new do3(this.a, j4 & (~j3), this.c, this.d);
            }
        } else if (um1.h(j2, 64L) >= 0 && um1.h(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.a;
            if ((j6 & j5) != 0) {
                return new do3(j6 & (~j5), this.b, this.c, this.d);
            }
        } else if (um1.h(j2, 0L) < 0 && (jArr = this.d) != null && (iE = a74.e(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iE > 0) {
                    bm.Z(jArr, jArr3, 0, 0, iE);
                }
                if (iE < i) {
                    bm.Z(jArr, jArr3, iE, iE + 1, length);
                }
                jArr2 = jArr3;
            }
            return new do3(this.a, this.b, this.c, jArr2);
        }
        return this;
    }

    public final boolean c(long j) {
        long[] jArr;
        long j2 = j - this.c;
        return (um1.h(j2, 0L) < 0 || um1.h(j2, 64L) >= 0) ? (um1.h(j2, 64L) < 0 || um1.h(j2, 128L) >= 0) ? um1.h(j2, 0L) <= 0 && (jArr = this.d) != null && a74.e(jArr, j) >= 0 : ((1 << (((int) j2) + (-64))) & this.a) != 0 : ((1 << ((int) j2)) & this.b) != 0;
    }

    public final do3 d(do3 do3Var) {
        do3 do3VarK;
        long[] jArr;
        do3 do3VarK2 = this;
        do3 do3Var2 = e;
        if (do3Var == do3Var2) {
            return do3VarK2;
        }
        if (do3VarK2 == do3Var2) {
            return do3Var;
        }
        long j = do3Var.c;
        long j2 = do3Var.c;
        long[] jArr2 = do3Var.d;
        long j3 = do3Var.b;
        long j4 = do3Var.a;
        long j5 = do3VarK2.c;
        long j6 = do3VarK2.b;
        long j7 = do3VarK2.a;
        if (j == j5 && jArr2 == (jArr = do3VarK2.d)) {
            return new do3(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = do3VarK2.d;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    do3VarK2 = do3VarK2.k(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        do3VarK2 = do3VarK2.k(((long) i2) + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        do3VarK2 = do3VarK2.k(((long) i) + j2 + 64);
                    }
                    i++;
                }
            }
            return do3VarK2;
        }
        if (jArr3 != null) {
            do3VarK = do3Var;
            for (long j9 : jArr3) {
                do3VarK = do3VarK.k(j9);
            }
        } else {
            do3VarK = do3Var;
        }
        long j10 = do3VarK2.c;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    do3VarK = do3VarK.k(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    do3VarK = do3VarK.k(((long) i) + j10 + 64);
                }
                i++;
            }
        }
        return do3VarK;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return um1.r(new co3(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.do3 k(long r30) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do3.k(long):do3");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(m50.E(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
