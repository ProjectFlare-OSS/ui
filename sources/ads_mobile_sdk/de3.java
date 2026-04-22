package ads_mobile_sdk;

import defpackage.at4;
import defpackage.dr4;
import defpackage.jj4;
import defpackage.k85;
import defpackage.ki4;
import defpackage.kq4;
import defpackage.lk4;
import defpackage.p14;
import defpackage.si4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class de3 {
    public int a;
    public yd3 b;
    public kq4 c;
    public final dr4 d;

    public de3(at4 at4Var) {
        this(yd3.b, 0, new p14(false));
        this.d = at4Var;
    }

    public final void a(long j) throws lk4, jj4 {
        long[] jArr = {2139842053, 728564241, 750932242, 1403848321, 1892818418, 4558981222L, 1919655804, 1856374729, 899334107};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = ((((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - jArr[5]) + jArr[6]) ^ (jArr[7] % jArr[8]);
        c(j);
        long j8 = j / j7;
        if (j8 < 0 || j8 > this.b.a.length) {
            throw new lk4();
        }
        this.a = (int) j8;
    }

    public final yd3 b(long j) throws lk4, jj4 {
        int[] iArr = {1667674495, 1502201381, 1197125461, 478240810, 622476187, -1652496091, 840440151, 1203013321, 774318984};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int iB = k85.b((i2 & (~i)) | i3, (i & i4) | iArr[4], iArr[5], iArr[6]) ^ (iArr[7] % iArr[8]);
        c(a() + j);
        int i5 = this.a;
        long j2 = i5;
        yd3 yd3Var = this.b;
        long j3 = (j >> iB) + j2;
        if (j3 > yd3Var.a.length || j3 < j2) {
            throw new lk4();
        }
        try {
            int i6 = (int) j3;
            yd3 yd3VarA = this.c.a(yd3Var, i5, i6);
            this.a = i6;
            return yd3VarA;
        } catch (IndexOutOfBoundsException e) {
            ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e);
            return null;
        }
    }

    public final int c() throws lk4 {
        int iB = k85.b(((~413360099) & 1621678468) | 84323740, (413360099 & 1621644360) | 385888249, 1519637107, 6072641) ^ (1609416931 % 1031126087);
        try {
            kq4 kq4Var = this.c;
            yd3 yd3Var = this.b;
            int i = this.a;
            this.a = i + 1;
            int iA = kq4Var.a(yd3Var, i) & iB;
            kq4 kq4Var2 = this.c;
            yd3 yd3Var2 = this.b;
            int i2 = this.a;
            this.a = i2 + 1;
            int iA2 = iA | ((kq4Var2.a(yd3Var2, i2) & iB) << 8);
            kq4 kq4Var3 = this.c;
            yd3 yd3Var3 = this.b;
            int i3 = this.a;
            this.a = i3 + 1;
            int iA3 = ((iB & kq4Var3.a(yd3Var3, i3)) << 16) | iA2;
            kq4 kq4Var4 = this.c;
            yd3 yd3Var4 = this.b;
            int i4 = this.a;
            this.a = i4 + 1;
            return (kq4Var4.a(yd3Var4, i4) << 24) | iA3;
        } catch (IndexOutOfBoundsException e) {
            throw new lk4(e);
        }
    }

    public final long d() throws lk4, si4 {
        int iB = k85.b(((~1246322141) & 272302173) | 1841378864, (1246322141 & 825937997) | 658822930, -1784934195, 38700438) ^ (1600766768 % 649830540);
        int i = 0;
        long j = 0;
        while (i < iB) {
            try {
                kq4 kq4Var = this.c;
                yd3 yd3Var = this.b;
                int i2 = this.a;
                this.a = i2 + 1;
                byte bA = kq4Var.a(yd3Var, i2);
                j |= ((long) (bA & 127)) << i;
                if (i == 63) {
                    if (bA > 1) {
                        throw new si4();
                    }
                    i = 63;
                }
                if ((bA & 128) == 0) {
                    return (j >>> 1) ^ (-(j & 1));
                }
                i += 7;
            } catch (IndexOutOfBoundsException e) {
                throw new lk4(e);
            }
        }
        throw new si4();
    }

    public de3(yd3 yd3Var, int i, kq4 kq4Var) {
        this.b = yd3Var;
        this.a = i;
        this.c = kq4Var;
    }

    public de3(yd3 yd3Var, int i, kq4 kq4Var, dr4 dr4Var) {
        this(yd3Var, i, kq4Var);
        this.d = dr4Var;
    }

    public final long a() {
        long[] jArr = {491705403, 818579170, 1201981453, 810223590, 1243973916, 3701563257L, 554701476, 1889947178, 1780695788};
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        return ((long) this.a) * (((((((~j) & j2) | j3) + ((j & j4) | j5)) - j6) + jArr[6]) ^ (jArr[7] % jArr[8]));
    }

    public final long b() throws lk4 {
        try {
            kq4 kq4Var = this.c;
            yd3 yd3Var = this.b;
            this.a = this.a + 1;
            return kq4Var.a(yd3Var, r2);
        } catch (IndexOutOfBoundsException e) {
            throw new lk4(e);
        }
    }

    public static final void c(long j) throws jj4 {
        long[] jArr = {141540322, 456640674, 1141397064, 993500330, 1614820873, 3337980909L, 410218731, 1716462158, 477127367};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        if (j % (((((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7) + jArr[6]) ^ (jArr[7] % jArr[8])) != 0) {
            throw new jj4();
        }
    }
}
