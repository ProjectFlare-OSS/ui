package defpackage;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yt0 implements cz2 {
    public final /* synthetic */ int a = 1;
    public final byte[] b;
    public final byte[] c;
    public final Object d;

    public yt0(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!s82.f(1)) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (bArr.length != 32) {
            xw.l("Given public key's length is not 32.");
            throw null;
        }
        this.d = my.a(bArr);
        this.b = bArr2;
        this.c = bArr3;
        if (mt0.a != null) {
            return;
        }
        xw.p("Could not initialize Ed25519.");
        throw null;
    }

    public static byte[] b(ky2 ky2Var) {
        ol2 ol2Var = ky2Var.e;
        Integer num = ky2Var.f;
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return pl2.b(num.intValue()).b();
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return pl2.a.b();
            }
            if (iOrdinal != 4) {
                ki4.s("unknown output prefix type");
                return null;
            }
        }
        return pl2.a(num.intValue()).b();
    }

    @Override // defpackage.cz2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i = this.a;
        byte[] bArr3 = this.b;
        byte[] bArr4 = this.c;
        switch (i) {
            case 0:
                if (bArr3.length == 0 && bArr4.length == 0) {
                    c(bArr, bArr2);
                } else if (!j74.b(bArr3, bArr)) {
                    ki4.s("Invalid signature (output prefix mismatch)");
                } else {
                    if (bArr4.length != 0) {
                        bArr2 = cf1.j(bArr2, bArr4);
                    }
                    c(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                break;
            default:
                cz2 cz2Var = (cz2) this.d;
                if (bArr3.length == 0 && bArr4.length == 0) {
                    cz2Var.a(bArr, bArr2);
                } else if (!j74.b(bArr3, bArr)) {
                    ki4.s("Invalid signature (output prefix mismatch)");
                } else {
                    if (bArr4.length != 0) {
                        bArr2 = cf1.j(bArr2, bArr4);
                    }
                    cz2Var.a(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                break;
        }
    }

    public void c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = bArr;
        if (bArr3.length != 64) {
            ki4.s("The length of the signature is not 64.");
            return;
        }
        byte[] bArrB = ((my) this.d).b();
        if (bArr3.length == 64) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 32, 64);
            int i = 31;
            while (true) {
                if (i < 0) {
                    break;
                }
                int i2 = bArrCopyOfRange[i] & 255;
                int i3 = lt0.c[i] & 255;
                if (i2 == i3) {
                    i--;
                    bArr3 = bArr;
                    bArrB = bArrB;
                } else if (i2 < i3) {
                    MessageDigest messageDigest = (MessageDigest) vw0.e.a.i("SHA-512");
                    messageDigest.update(bArr3, 0, 32);
                    messageDigest.update(bArrB);
                    messageDigest.update(bArr2);
                    byte[] bArrDigest = messageDigest.digest();
                    long jF = lt0.f(0, bArrDigest) & 2097151;
                    long jG = (lt0.g(2, bArrDigest) >> 5) & 2097151;
                    long jF2 = (lt0.f(5, bArrDigest) >> 2) & 2097151;
                    long jG2 = (lt0.g(7, bArrDigest) >> 7) & 2097151;
                    long jG3 = (lt0.g(10, bArrDigest) >> 4) & 2097151;
                    long jF3 = (lt0.f(13, bArrDigest) >> 1) & 2097151;
                    long jG4 = (lt0.g(15, bArrDigest) >> 6) & 2097151;
                    long jF4 = (lt0.f(18, bArrDigest) >> 3) & 2097151;
                    long jF5 = lt0.f(21, bArrDigest) & 2097151;
                    long jG5 = (lt0.g(23, bArrDigest) >> 5) & 2097151;
                    long jF6 = (lt0.f(26, bArrDigest) >> 2) & 2097151;
                    long jG6 = (lt0.g(28, bArrDigest) >> 7) & 2097151;
                    long jG7 = (lt0.g(31, bArrDigest) >> 4) & 2097151;
                    long jF7 = (lt0.f(34, bArrDigest) >> 1) & 2097151;
                    long jG8 = (lt0.g(36, bArrDigest) >> 6) & 2097151;
                    long jF8 = (lt0.f(39, bArrDigest) >> 3) & 2097151;
                    long jF9 = lt0.f(42, bArrDigest) & 2097151;
                    long jG9 = (lt0.g(44, bArrDigest) >> 5) & 2097151;
                    long jF10 = (lt0.f(47, bArrDigest) >> 2) & 2097151;
                    long jG10 = (lt0.g(49, bArrDigest) >> 7) & 2097151;
                    long jG11 = (lt0.g(52, bArrDigest) >> 4) & 2097151;
                    long jF11 = (lt0.f(55, bArrDigest) >> 1) & 2097151;
                    long jG12 = (lt0.g(57, bArrDigest) >> 6) & 2097151;
                    long jG13 = lt0.g(60, bArrDigest) >> 3;
                    long j = (jG13 * 666643) + jG6;
                    long j2 = (jG13 * 470296) + jG7;
                    long j3 = (jG13 * 654183) + jF7;
                    long j4 = jG8 - (jG13 * 997805);
                    long j5 = (jG13 * 136657) + jF8;
                    long j6 = jF9 - (jG13 * 683901);
                    long j7 = (jG12 * 666643) + jF6;
                    long j8 = (jG12 * 470296) + j;
                    long j9 = (jG12 * 654183) + j2;
                    long j10 = j3 - (jG12 * 997805);
                    long j11 = (jG12 * 136657) + j4;
                    long j12 = j5 - (jG12 * 683901);
                    long j13 = (jF11 * 666643) + jG5;
                    long j14 = (jF11 * 470296) + j7;
                    long j15 = (jF11 * 654183) + j8;
                    long j16 = j9 - (jF11 * 997805);
                    long j17 = (jF11 * 136657) + j10;
                    long j18 = j11 - (jF11 * 683901);
                    long j19 = (jG11 * 666643) + jF5;
                    long j20 = (jG11 * 470296) + j13;
                    long j21 = (jG11 * 654183) + j14;
                    long j22 = j15 - (jG11 * 997805);
                    long j23 = (jG11 * 136657) + j16;
                    long j24 = j17 - (jG11 * 683901);
                    long j25 = (jG10 * 666643) + jF4;
                    long j26 = (jG10 * 470296) + j19;
                    long j27 = (jG10 * 654183) + j20;
                    long j28 = j21 - (jG10 * 997805);
                    long j29 = (jG10 * 136657) + j22;
                    long j30 = j23 - (jG10 * 683901);
                    long j31 = (jF10 * 666643) + jG4;
                    long j32 = (jF10 * 470296) + j25;
                    long j33 = (jF10 * 654183) + j26;
                    long j34 = j27 - (jF10 * 997805);
                    long j35 = (jF10 * 136657) + j28;
                    long j36 = j29 - (jF10 * 683901);
                    long j37 = (j31 + 1048576) >> 21;
                    long j38 = j32 + j37;
                    long j39 = j31 - (j37 << 21);
                    long j40 = (j33 + 1048576) >> 21;
                    long j41 = j34 + j40;
                    long j42 = j33 - (j40 << 21);
                    long j43 = (j35 + 1048576) >> 21;
                    long j44 = j36 + j43;
                    long j45 = j35 - (j43 << 21);
                    long j46 = (j30 + 1048576) >> 21;
                    long j47 = j24 + j46;
                    long j48 = j30 - (j46 << 21);
                    long j49 = (j18 + 1048576) >> 21;
                    long j50 = j12 + j49;
                    long j51 = j18 - (j49 << 21);
                    long j52 = (j6 + 1048576) >> 21;
                    long j53 = jG9 + j52;
                    long j54 = j6 - (j52 << 21);
                    long j55 = (j38 + 1048576) >> 21;
                    long j56 = j42 + j55;
                    long j57 = j38 - (j55 << 21);
                    long j58 = (j41 + 1048576) >> 21;
                    long j59 = j45 + j58;
                    long j60 = j41 - (j58 << 21);
                    long j61 = (j44 + 1048576) >> 21;
                    long j62 = j48 + j61;
                    long j63 = j44 - (j61 << 21);
                    long j64 = (j47 + 1048576) >> 21;
                    long j65 = j51 + j64;
                    long j66 = j47 - (j64 << 21);
                    long j67 = (j50 + 1048576) >> 21;
                    long j68 = j54 + j67;
                    long j69 = j50 - (j67 << 21);
                    long j70 = (j53 * 666643) + jF3;
                    long j71 = (j53 * 470296) + j39;
                    long j72 = (j53 * 654183) + j57;
                    long j73 = j56 - (j53 * 997805);
                    long j74 = (j53 * 136657) + j60;
                    long j75 = j59 - (j53 * 683901);
                    long j76 = (j68 * 666643) + jG3;
                    long j77 = (j68 * 470296) + j70;
                    long j78 = (j68 * 654183) + j71;
                    long j79 = j72 - (j68 * 997805);
                    long j80 = (j68 * 136657) + j73;
                    long j81 = j74 - (j68 * 683901);
                    long j82 = (j69 * 666643) + jG2;
                    long j83 = (j69 * 470296) + j76;
                    long j84 = (j69 * 654183) + j77;
                    long j85 = (j69 * 136657) + j79;
                    long j86 = j80 - (j69 * 683901);
                    long j87 = (j65 * 666643) + jF2;
                    long j88 = (j65 * 470296) + j82;
                    long j89 = (j65 * 654183) + j83;
                    long j90 = (j65 * 136657) + (j78 - (j69 * 997805));
                    long j91 = (j66 * 666643) + jG;
                    long j92 = (j66 * 470296) + j87;
                    long j93 = (j66 * 654183) + j88;
                    long j94 = j89 - (j66 * 997805);
                    long j95 = (j66 * 136657) + (j84 - (j65 * 997805));
                    long j96 = j90 - (j66 * 683901);
                    long j97 = (j62 * 666643) + jF;
                    long j98 = (j62 * 470296) + j91;
                    long j99 = (j62 * 654183) + j92;
                    long j100 = j93 - (j62 * 997805);
                    long j101 = (j62 * 136657) + j94;
                    long j102 = j95 - (j62 * 683901);
                    long j103 = (j97 + 1048576) >> 21;
                    long j104 = j98 + j103;
                    long j105 = j97 - (j103 << 21);
                    long j106 = (j99 + 1048576) >> 21;
                    long j107 = j100 + j106;
                    long j108 = j99 - (j106 << 21);
                    long j109 = (j101 + 1048576) >> 21;
                    long j110 = j102 + j109;
                    long j111 = j101 - (j109 << 21);
                    long j112 = (j96 + 1048576) >> 21;
                    long j113 = (j85 - (j65 * 683901)) + j112;
                    long j114 = j96 - (j112 << 21);
                    long j115 = (j86 + 1048576) >> 21;
                    long j116 = j81 + j115;
                    long j117 = j86 - (j115 << 21);
                    long j118 = (j75 + 1048576) >> 21;
                    long j119 = j63 + j118;
                    long j120 = j75 - (j118 << 21);
                    long j121 = (j104 + 1048576) >> 21;
                    long j122 = j108 + j121;
                    long j123 = j104 - (j121 << 21);
                    long j124 = (j107 + 1048576) >> 21;
                    long j125 = j111 + j124;
                    long j126 = j107 - (j124 << 21);
                    long j127 = (j110 + 1048576) >> 21;
                    long j128 = j114 + j127;
                    long j129 = j110 - (j127 << 21);
                    long j130 = (j113 + 1048576) >> 21;
                    long j131 = j117 + j130;
                    long j132 = j113 - (j130 << 21);
                    long j133 = (j116 + 1048576) >> 21;
                    long j134 = j120 + j133;
                    long j135 = j116 - (j133 << 21);
                    long j136 = (j119 + 1048576) >> 21;
                    long j137 = (j136 * 666643) + j105;
                    long j138 = (j136 * 136657) + j125;
                    long j139 = j137 >> 21;
                    long j140 = (j136 * 470296) + j123 + j139;
                    long j141 = j137 - (j139 << 21);
                    long j142 = j140 >> 21;
                    long j143 = (j136 * 654183) + j122 + j142;
                    long j144 = j140 - (j142 << 21);
                    long j145 = j143 >> 21;
                    long j146 = (j126 - (j136 * 997805)) + j145;
                    long j147 = j143 - (j145 << 21);
                    long j148 = j146 >> 21;
                    long j149 = j138 + j148;
                    long j150 = j146 - (j148 << 21);
                    long j151 = j149 >> 21;
                    long j152 = (j129 - (j136 * 683901)) + j151;
                    long j153 = j149 - (j151 << 21);
                    long j154 = j152 >> 21;
                    long j155 = j128 + j154;
                    long j156 = j152 - (j154 << 21);
                    long j157 = j155 >> 21;
                    long j158 = j132 + j157;
                    long j159 = j155 - (j157 << 21);
                    long j160 = j158 >> 21;
                    long j161 = j131 + j160;
                    long j162 = j158 - (j160 << 21);
                    long j163 = j161 >> 21;
                    long j164 = j135 + j163;
                    long j165 = j161 - (j163 << 21);
                    long j166 = j164 >> 21;
                    long j167 = j134 + j166;
                    long j168 = j164 - (j166 << 21);
                    long j169 = j167 >> 21;
                    long j170 = (j119 - (j136 << 21)) + j169;
                    long j171 = j167 - (j169 << 21);
                    long j172 = j170 >> 21;
                    long j173 = j170 - (j172 << 21);
                    long j174 = (666643 * j172) + j141;
                    long j175 = (654183 * j172) + j147;
                    long j176 = j150 - (997805 * j172);
                    long j177 = (136657 * j172) + j153;
                    long j178 = j156 - (j172 * 683901);
                    long j179 = j174 >> 21;
                    long j180 = (470296 * j172) + j144 + j179;
                    long j181 = j180 >> 21;
                    long j182 = j175 + j181;
                    long j183 = j180 - (j181 << 21);
                    long j184 = j182 >> 21;
                    long j185 = j176 + j184;
                    long j186 = j182 - (j184 << 21);
                    long j187 = j185 >> 21;
                    long j188 = j177 + j187;
                    long j189 = j185 - (j187 << 21);
                    long j190 = j188 >> 21;
                    long j191 = j178 + j190;
                    long j192 = j188 - (j190 << 21);
                    long j193 = j191 >> 21;
                    long j194 = j159 + j193;
                    long j195 = j191 - (j193 << 21);
                    long j196 = j194 >> 21;
                    long j197 = j162 + j196;
                    long j198 = j194 - (j196 << 21);
                    long j199 = j197 >> 21;
                    long j200 = j165 + j199;
                    long j201 = j197 - (j199 << 21);
                    long j202 = j200 >> 21;
                    long j203 = j168 + j202;
                    long j204 = j203 >> 21;
                    long j205 = j171 + j204;
                    long j206 = j203 - (j204 << 21);
                    long j207 = j205 >> 21;
                    long j208 = j173 + j207;
                    long j209 = j205 - (j207 << 21);
                    bArrDigest[0] = (byte) (j174 - (j179 << 21));
                    bArrDigest[1] = (byte) (r8 >> 8);
                    bArrDigest[2] = (byte) ((r8 >> 16) | (j183 << 5));
                    bArrDigest[3] = (byte) (j183 >> 3);
                    bArrDigest[4] = (byte) (j183 >> 11);
                    bArrDigest[5] = (byte) ((j183 >> 19) | (j186 << 2));
                    bArrDigest[6] = (byte) (j186 >> 6);
                    bArrDigest[7] = (byte) ((j186 >> 14) | (j189 << 7));
                    bArrDigest[8] = (byte) (j189 >> 1);
                    bArrDigest[9] = (byte) (j189 >> 9);
                    bArrDigest[10] = (byte) ((j189 >> 17) | (j192 << 4));
                    bArrDigest[11] = (byte) (j192 >> 4);
                    bArrDigest[12] = (byte) (j192 >> 12);
                    bArrDigest[13] = (byte) ((j192 >> 20) | (j195 << 1));
                    bArrDigest[14] = (byte) (j195 >> 7);
                    bArrDigest[15] = (byte) ((j195 >> 15) | (j198 << 6));
                    bArrDigest[16] = (byte) (j198 >> 2);
                    bArrDigest[17] = (byte) (j198 >> 10);
                    bArrDigest[18] = (byte) ((j198 >> 18) | (j201 << 3));
                    bArrDigest[19] = (byte) (j201 >> 5);
                    bArrDigest[20] = (byte) (j201 >> 13);
                    bArrDigest[21] = (byte) (j200 - (j202 << 21));
                    bArrDigest[22] = (byte) (r13 >> 8);
                    bArrDigest[23] = (byte) ((r13 >> 16) | (j206 << 5));
                    bArrDigest[24] = (byte) (j206 >> 3);
                    bArrDigest[25] = (byte) (j206 >> 11);
                    bArrDigest[26] = (byte) ((j206 >> 19) | (j209 << 2));
                    bArrDigest[27] = (byte) (j209 >> 6);
                    bArrDigest[28] = (byte) ((j209 >> 14) | (j208 << 7));
                    bArrDigest[29] = (byte) (j208 >> 1);
                    bArrDigest[30] = (byte) (j208 >> 9);
                    bArrDigest[31] = (byte) (j208 >> 17);
                    long[] jArr = new long[10];
                    long[] jArrC = mk5.C(bArrB);
                    long[] jArr2 = new long[10];
                    jArr2[0] = 1;
                    long[] jArr3 = new long[10];
                    long[] jArr4 = new long[10];
                    long[] jArr5 = new long[10];
                    long[] jArr6 = new long[10];
                    long[] jArr7 = new long[10];
                    mk5.i0(jArr4, jArrC);
                    mk5.W(jArr5, jArr4, mt0.a);
                    mk5.j0(jArr4, jArr4, jArr2);
                    mk5.k0(jArr5, jArr5, jArr2);
                    long[] jArr8 = new long[10];
                    mk5.i0(jArr8, jArr5);
                    mk5.W(jArr8, jArr8, jArr5);
                    mk5.i0(jArr, jArr8);
                    mk5.W(jArr, jArr, jArr5);
                    mk5.W(jArr, jArr, jArr4);
                    long[] jArr9 = new long[10];
                    long[] jArr10 = new long[10];
                    long[] jArr11 = new long[10];
                    mk5.i0(jArr9, jArr);
                    mk5.i0(jArr10, jArr9);
                    mk5.i0(jArr10, jArr10);
                    mk5.W(jArr10, jArr, jArr10);
                    mk5.W(jArr9, jArr9, jArr10);
                    mk5.i0(jArr9, jArr9);
                    mk5.W(jArr9, jArr10, jArr9);
                    mk5.i0(jArr10, jArr9);
                    byte[] bArr4 = bArrB;
                    for (int i4 = 1; i4 < 5; i4++) {
                        mk5.i0(jArr10, jArr10);
                    }
                    mk5.W(jArr9, jArr10, jArr9);
                    mk5.i0(jArr10, jArr9);
                    for (int i5 = 1; i5 < 10; i5++) {
                        mk5.i0(jArr10, jArr10);
                    }
                    mk5.W(jArr10, jArr10, jArr9);
                    mk5.i0(jArr11, jArr10);
                    for (int i6 = 1; i6 < 20; i6++) {
                        mk5.i0(jArr11, jArr11);
                    }
                    mk5.W(jArr10, jArr11, jArr10);
                    mk5.i0(jArr10, jArr10);
                    for (int i7 = 1; i7 < 10; i7++) {
                        mk5.i0(jArr10, jArr10);
                    }
                    mk5.W(jArr9, jArr10, jArr9);
                    mk5.i0(jArr10, jArr9);
                    for (int i8 = 1; i8 < 50; i8++) {
                        mk5.i0(jArr10, jArr10);
                    }
                    mk5.W(jArr10, jArr10, jArr9);
                    mk5.i0(jArr11, jArr10);
                    for (int i9 = 1; i9 < 100; i9++) {
                        mk5.i0(jArr11, jArr11);
                    }
                    mk5.W(jArr10, jArr11, jArr10);
                    mk5.i0(jArr10, jArr10);
                    for (int i10 = 1; i10 < 50; i10++) {
                        mk5.i0(jArr10, jArr10);
                    }
                    mk5.W(jArr9, jArr10, jArr9);
                    mk5.i0(jArr9, jArr9);
                    mk5.i0(jArr9, jArr9);
                    mk5.W(jArr, jArr9, jArr);
                    mk5.W(jArr, jArr, jArr8);
                    mk5.W(jArr, jArr, jArr4);
                    mk5.i0(jArr6, jArr);
                    mk5.W(jArr6, jArr6, jArr5);
                    mk5.j0(jArr7, jArr6, jArr4);
                    if (lt0.a(jArr7)) {
                        mk5.k0(jArr7, jArr6, jArr4);
                        if (lt0.a(jArr7)) {
                            ki4.s("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                            return;
                        }
                        mk5.W(jArr, jArr, mt0.c);
                    }
                    if (!lt0.a(jArr) && ((bArr4[31] & 255) >> 7) != 0) {
                        ki4.s("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                        return;
                    }
                    int i11 = 255;
                    if ((mk5.v(jArr)[0] & 1) == ((bArr4[31] & 255) >> 7)) {
                        for (int i12 = 0; i12 < 10; i12++) {
                            jArr[i12] = -jArr[i12];
                        }
                    }
                    mk5.W(jArr3, jArr, jArrC);
                    s15 s15Var = new s15(jArr, jArrC, jArr2, 24);
                    jt0[] jt0VarArr = new jt0[8];
                    jt0VarArr[0] = new jt0(new kt0(s15Var, jArr3));
                    kt0 kt0Var = new kt0(new s15(24), new long[10]);
                    lt0.c(kt0Var, s15Var);
                    kt0 kt0Var2 = new kt0(kt0Var);
                    for (int i13 = 1; i13 < 8; i13++) {
                        lt0.b(kt0Var, kt0Var2, jt0VarArr[i13 - 1]);
                        jt0VarArr[i13] = new jt0(new kt0(kt0Var));
                    }
                    byte[] bArrJ = lt0.j(bArrDigest);
                    byte[] bArrJ2 = lt0.j(bArrCopyOfRange);
                    kt0 kt0Var3 = new kt0(0);
                    kt0 kt0Var4 = new kt0(1);
                    while (i11 >= 0 && bArrJ[i11] == 0 && bArrJ2[i11] == 0) {
                        i11--;
                    }
                    while (i11 >= 0) {
                        lt0.c(kt0Var3, new s15(kt0Var3));
                        byte b = bArrJ[i11];
                        if (b > 0) {
                            kt0.a(kt0Var4, kt0Var3);
                            lt0.b(kt0Var3, kt0Var4, jt0VarArr[bArrJ[i11] / 2]);
                        } else if (b < 0) {
                            kt0.a(kt0Var4, kt0Var3);
                            lt0.k(kt0Var3, kt0Var4, jt0VarArr[(-bArrJ[i11]) / 2]);
                        }
                        byte b2 = bArrJ2[i11];
                        if (b2 > 0) {
                            kt0.a(kt0Var4, kt0Var3);
                            lt0.b(kt0Var3, kt0Var4, mt0.e[bArrJ2[i11] / 2]);
                        } else if (b2 < 0) {
                            kt0.a(kt0Var4, kt0Var3);
                            lt0.k(kt0Var3, kt0Var4, mt0.e[(-bArrJ2[i11]) / 2]);
                        }
                        i11--;
                    }
                    byte[] bArrG = new s15(kt0Var3).G();
                    for (int i14 = 0; i14 < 32; i14++) {
                        if (bArrG[i14] == bArr[i14]) {
                        }
                    }
                    return;
                }
            }
        }
        ki4.s("Signature check failed.");
    }

    public yt0(cz2 cz2Var, byte[] bArr, byte[] bArr2) {
        this.d = cz2Var;
        this.b = bArr;
        this.c = bArr2;
    }
}
