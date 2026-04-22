package defpackage;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mt0 {
    public static final long[] a;
    public static final long[] b;
    public static final long[] c;
    public static final it0[][] d;
    public static final it0[] e;
    public static final BigInteger f;
    public static final BigInteger g;
    public static final BigInteger h;

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        g = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        h = bigIntegerMod2;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerModPow = bigIntegerValueOf.modPow(bigIntegerSubtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        xg0 xg0Var = new xg0(10, false);
        BigInteger bigIntegerMod3 = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        xg0Var.c = bigIntegerMod3;
        BigInteger bigIntegerMultiply = bigIntegerMod3.pow(2).subtract(bigInteger).multiply(bigIntegerMod.multiply(bigIntegerMod3.pow(2)).add(bigInteger).modInverse(bigIntegerSubtract));
        BigInteger bigIntegerModPow2 = bigIntegerMultiply.modPow(bigIntegerSubtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigIntegerSubtract);
        if (!bigIntegerModPow2.pow(2).subtract(bigIntegerMultiply).mod(bigIntegerSubtract).equals(BigInteger.ZERO)) {
            bigIntegerModPow2 = bigIntegerModPow2.multiply(bigIntegerModPow).mod(bigIntegerSubtract);
        }
        if (bigIntegerModPow2.testBit(0)) {
            bigIntegerModPow2 = bigIntegerSubtract.subtract(bigIntegerModPow2);
        }
        xg0Var.b = bigIntegerModPow2;
        a = mk5.C(c(bigIntegerMod));
        b = mk5.C(c(bigIntegerMod2));
        c = mk5.C(c(bigIntegerModPow));
        d = (it0[][]) Array.newInstance((Class<?>) it0.class, 32, 8);
        xg0 xg0VarA = xg0Var;
        for (int i = 0; i < 32; i++) {
            xg0 xg0VarA2 = xg0VarA;
            for (int i2 = 0; i2 < 8; i2++) {
                d[i][i2] = b(xg0VarA2);
                xg0VarA2 = a(xg0VarA2, xg0VarA);
            }
            for (int i3 = 0; i3 < 8; i3++) {
                xg0VarA = a(xg0VarA, xg0VarA);
            }
        }
        xg0 xg0VarA3 = a(xg0Var, xg0Var);
        e = new it0[8];
        for (int i4 = 0; i4 < 8; i4++) {
            e[i4] = b(xg0Var);
            xg0Var = a(xg0Var, xg0VarA3);
        }
    }

    public static xg0 a(xg0 xg0Var, xg0 xg0Var2) {
        xg0 xg0Var3 = new xg0(10, false);
        BigInteger bigIntegerMultiply = g.multiply(((BigInteger) xg0Var.b).multiply((BigInteger) xg0Var2.b).multiply((BigInteger) xg0Var.c).multiply((BigInteger) xg0Var2.c));
        BigInteger bigInteger = f;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = ((BigInteger) xg0Var.b).multiply((BigInteger) xg0Var2.c).add(((BigInteger) xg0Var2.b).multiply((BigInteger) xg0Var.c));
        BigInteger bigInteger2 = BigInteger.ONE;
        xg0Var3.b = bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        xg0Var3.c = ((BigInteger) xg0Var.c).multiply((BigInteger) xg0Var2.c).add(((BigInteger) xg0Var.b).multiply((BigInteger) xg0Var2.b)).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        return xg0Var3;
    }

    public static it0 b(xg0 xg0Var) {
        BigInteger bigIntegerAdd = ((BigInteger) xg0Var.c).add((BigInteger) xg0Var.b);
        BigInteger bigInteger = f;
        return new it0(mk5.C(c(bigIntegerAdd.mod(bigInteger))), mk5.C(c(((BigInteger) xg0Var.c).subtract((BigInteger) xg0Var.b).mod(bigInteger))), mk5.C(c(h.multiply((BigInteger) xg0Var.b).multiply((BigInteger) xg0Var.c).mod(bigInteger))));
    }

    public static byte[] c(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        for (int i = 0; i < 16; i++) {
            byte b2 = bArr[i];
            int i2 = 31 - i;
            bArr[i] = bArr[i2];
            bArr[i2] = b2;
        }
        return bArr;
    }
}
