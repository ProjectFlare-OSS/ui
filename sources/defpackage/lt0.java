package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lt0 {
    public static final it0 a = new it0(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final kt0 b = new kt0(new s15(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, 24), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final byte[] c = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    public static boolean a(long[] jArr) {
        long[] jArr2 = new long[jArr.length + 1];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        mk5.b0(jArr2);
        byte[] bArrV = mk5.v(jArr2);
        for (int i = 0; i < 32; i++) {
            if (bArrV[i] != 0) {
                return true;
            }
        }
        return false;
    }

    public static void b(kt0 kt0Var, kt0 kt0Var2, it0 it0Var) {
        long[] jArr = new long[10];
        s15 s15Var = kt0Var.a;
        long[] jArr2 = (long[]) s15Var.b;
        s15 s15Var2 = kt0Var2.a;
        mk5.k0(jArr2, (long[]) s15Var2.c, (long[]) s15Var2.b);
        mk5.j0((long[]) s15Var.c, (long[]) s15Var2.c, (long[]) s15Var2.b);
        long[] jArr3 = (long[]) s15Var.c;
        mk5.W(jArr3, jArr3, it0Var.b);
        long[] jArr4 = (long[]) s15Var.d;
        long[] jArr5 = (long[]) s15Var.b;
        mk5.W(jArr4, jArr5, it0Var.a);
        long[] jArr6 = kt0Var.b;
        mk5.W(jArr6, kt0Var2.b, it0Var.c);
        it0Var.b(jArr5, (long[]) s15Var2.d);
        mk5.k0(jArr, jArr5, jArr5);
        mk5.j0(jArr5, jArr4, jArr3);
        mk5.k0(jArr3, jArr4, jArr3);
        mk5.k0(jArr4, jArr, jArr6);
        mk5.j0(jArr6, jArr, jArr6);
    }

    public static void c(kt0 kt0Var, s15 s15Var) {
        long[] jArr = new long[10];
        s15 s15Var2 = kt0Var.a;
        mk5.i0((long[]) s15Var2.b, (long[]) s15Var.b);
        long[] jArr2 = (long[]) s15Var2.d;
        long[] jArr3 = (long[]) s15Var.c;
        mk5.i0(jArr2, jArr3);
        long[] jArr4 = kt0Var.b;
        mk5.i0(jArr4, (long[]) s15Var.d);
        mk5.k0(jArr4, jArr4, jArr4);
        long[] jArr5 = (long[]) s15Var2.c;
        mk5.k0(jArr5, (long[]) s15Var.b, jArr3);
        mk5.i0(jArr, jArr5);
        long[] jArr6 = (long[]) s15Var2.d;
        long[] jArr7 = (long[]) s15Var2.b;
        mk5.k0(jArr5, jArr6, jArr7);
        mk5.j0(jArr6, jArr6, jArr7);
        mk5.j0(jArr7, jArr, jArr5);
        mk5.j0(jArr4, jArr4, jArr6);
    }

    public static int d(int i, int i2) {
        int i3 = (~(i ^ i2)) & 255;
        int i4 = i3 & (i3 << 4);
        int i5 = i4 & (i4 << 2);
        return ((i5 & (i5 << 1)) >> 7) & 1;
    }

    public static byte[] e(byte[] bArr) {
        MessageDigest messageDigest = (MessageDigest) vw0.e.a.i("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b2 = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b2;
        bArrDigest[31] = (byte) (b2 | 64);
        return bArrDigest;
    }

    public static long f(int i, byte[] bArr) {
        return (((long) (bArr[i + 2] & 255)) << 16) | (((long) bArr[i]) & 255) | (((long) (bArr[i + 1] & 255)) << 8);
    }

    public static long g(int i, byte[] bArr) {
        return (((long) (bArr[i + 3] & 255)) << 24) | f(i, bArr);
    }

    public static s15 h(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[64];
        int i2 = 0;
        while (true) {
            if (i2 >= 32) {
                break;
            }
            int i3 = i2 * 2;
            bArr2[i3] = (byte) (bArr[i2] & 15);
            bArr2[i3 + 1] = (byte) (((bArr[i2] & 255) >> 4) & 15);
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < 63) {
            byte b2 = (byte) (bArr2[i4] + i5);
            bArr2[i4] = b2;
            int i6 = (b2 + 8) >> 4;
            bArr2[i4] = (byte) (b2 - (i6 << 4));
            i4++;
            i5 = i6;
        }
        bArr2[63] = (byte) (bArr2[63] + i5);
        kt0 kt0Var = new kt0(0);
        kt0 kt0Var2 = new kt0(1);
        for (i = 1; i < 64; i += 2) {
            it0 it0Var = new it0();
            i(it0Var, i / 2, bArr2[i]);
            kt0.a(kt0Var2, kt0Var);
            b(kt0Var, kt0Var2, it0Var);
        }
        s15 s15Var = new s15(24);
        s15.o(kt0Var, s15Var);
        c(kt0Var, s15Var);
        s15.o(kt0Var, s15Var);
        c(kt0Var, s15Var);
        s15.o(kt0Var, s15Var);
        c(kt0Var, s15Var);
        s15.o(kt0Var, s15Var);
        c(kt0Var, s15Var);
        for (int i7 = 0; i7 < 64; i7 += 2) {
            it0 it0Var2 = new it0();
            i(it0Var2, i7 / 2, bArr2[i7]);
            kt0.a(kt0Var2, kt0Var);
            b(kt0Var, kt0Var2, it0Var2);
        }
        s15 s15Var2 = new s15(kt0Var);
        long[] jArr = new long[10];
        mk5.i0(jArr, (long[]) s15Var2.b);
        long[] jArr2 = new long[10];
        mk5.i0(jArr2, (long[]) s15Var2.c);
        long[] jArr3 = new long[10];
        mk5.i0(jArr3, (long[]) s15Var2.d);
        long[] jArr4 = new long[10];
        mk5.i0(jArr4, jArr3);
        long[] jArr5 = new long[10];
        mk5.j0(jArr5, jArr2, jArr);
        mk5.W(jArr5, jArr5, jArr3);
        long[] jArr6 = new long[10];
        mk5.W(jArr6, jArr, jArr2);
        mk5.W(jArr6, jArr6, mt0.a);
        mk5.k0(jArr6, jArr6, jArr4);
        mk5.a0(jArr6, jArr6);
        if (MessageDigest.isEqual(mk5.v(jArr5), mk5.v(jArr6))) {
            return s15Var2;
        }
        xw.p("arithmetic error in scalar multiplication");
        return null;
    }

    public static void i(it0 it0Var, int i, byte b2) {
        int i2 = (b2 & 255) >> 7;
        int i3 = b2 - (((-i2) & b2) << 1);
        it0[][] it0VarArr = mt0.d;
        it0Var.a(it0VarArr[i][0], d(i3, 1));
        it0Var.a(it0VarArr[i][1], d(i3, 2));
        it0Var.a(it0VarArr[i][2], d(i3, 3));
        it0Var.a(it0VarArr[i][3], d(i3, 4));
        it0Var.a(it0VarArr[i][4], d(i3, 5));
        it0Var.a(it0VarArr[i][5], d(i3, 6));
        it0Var.a(it0VarArr[i][6], d(i3, 7));
        it0Var.a(it0VarArr[i][7], d(i3, 8));
        long[] jArr = it0Var.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        long[] jArr2 = it0Var.a;
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
        long[] jArr3 = it0Var.c;
        long[] jArrCopyOf3 = Arrays.copyOf(jArr3, 10);
        for (int i4 = 0; i4 < jArrCopyOf3.length; i4++) {
            jArrCopyOf3[i4] = -jArrCopyOf3[i4];
        }
        mk5.w(jArr2, jArrCopyOf, i2);
        mk5.w(jArr, jArrCopyOf2, i2);
        mk5.w(jArr3, jArrCopyOf3, i2);
    }

    public static byte[] j(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[256];
        for (int i2 = 0; i2 < 256; i2++) {
            bArr2[i2] = (byte) (1 & ((bArr[i2 >> 3] & 255) >> (i2 & 7)));
        }
        for (int i3 = 0; i3 < 256; i3++) {
            if (bArr2[i3] != 0) {
                for (int i4 = 1; i4 <= 6 && (i = i3 + i4) < 256; i4++) {
                    byte b2 = bArr2[i];
                    if (b2 != 0) {
                        byte b3 = bArr2[i3];
                        if ((b2 << i4) + b3 <= 15) {
                            bArr2[i3] = (byte) (b3 + (b2 << i4));
                            bArr2[i] = 0;
                        } else if (b3 - (b2 << i4) >= -15) {
                            bArr2[i3] = (byte) (b3 - (b2 << i4));
                            while (true) {
                                if (i >= 256) {
                                    break;
                                }
                                if (bArr2[i] == 0) {
                                    bArr2[i] = 1;
                                    break;
                                }
                                bArr2[i] = 0;
                                i++;
                            }
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static void k(kt0 kt0Var, kt0 kt0Var2, it0 it0Var) {
        long[] jArr = new long[10];
        s15 s15Var = kt0Var.a;
        long[] jArr2 = (long[]) s15Var.b;
        s15 s15Var2 = kt0Var2.a;
        mk5.k0(jArr2, (long[]) s15Var2.c, (long[]) s15Var2.b);
        mk5.j0((long[]) s15Var.c, (long[]) s15Var2.c, (long[]) s15Var2.b);
        long[] jArr3 = (long[]) s15Var.c;
        mk5.W(jArr3, jArr3, it0Var.a);
        long[] jArr4 = (long[]) s15Var.d;
        long[] jArr5 = (long[]) s15Var.b;
        mk5.W(jArr4, jArr5, it0Var.b);
        long[] jArr6 = kt0Var.b;
        mk5.W(jArr6, kt0Var2.b, it0Var.c);
        it0Var.b(jArr5, (long[]) s15Var2.d);
        mk5.k0(jArr, jArr5, jArr5);
        mk5.j0(jArr5, jArr4, jArr3);
        mk5.k0(jArr3, jArr4, jArr3);
        mk5.j0(jArr4, jArr, jArr6);
        mk5.k0(jArr6, jArr, jArr6);
    }
}
