package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ex implements px, ox, Cloneable, ByteChannel {
    public bf3 a;
    public long b;

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) {
        bf3 bf3VarB;
        exVar.getClass();
        if (exVar == this) {
            xw.l("source == this");
            return;
        }
        jw.h(exVar.b, 0L, j);
        while (j > 0) {
            bf3 bf3Var = exVar.a;
            bf3Var.getClass();
            int i = bf3Var.c;
            bf3 bf3Var2 = exVar.a;
            bf3Var2.getClass();
            long j2 = i - bf3Var2.b;
            int i2 = 0;
            if (j < j2) {
                bf3 bf3Var3 = this.a;
                bf3 bf3Var4 = bf3Var3 != null ? bf3Var3.g : null;
                if (bf3Var4 != null && bf3Var4.e) {
                    if ((((long) bf3Var4.c) + j) - ((long) (bf3Var4.d ? 0 : bf3Var4.b)) <= 8192) {
                        bf3 bf3Var5 = exVar.a;
                        bf3Var5.getClass();
                        bf3Var5.d(bf3Var4, (int) j);
                        exVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                bf3 bf3Var6 = exVar.a;
                bf3Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > bf3Var6.c - bf3Var6.b) {
                    xw.l("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    bf3VarB = bf3Var6.c();
                } else {
                    bf3VarB = df3.b();
                    byte[] bArr = bf3Var6.a;
                    byte[] bArr2 = bf3VarB.a;
                    int i4 = bf3Var6.b;
                    bm.Y(bArr, 0, bArr2, i4, i4 + i3);
                }
                bf3VarB.c = bf3VarB.b + i3;
                bf3Var6.b += i3;
                bf3 bf3Var7 = bf3Var6.g;
                bf3Var7.getClass();
                bf3Var7.b(bf3VarB);
                exVar.a = bf3VarB;
            }
            bf3 bf3Var8 = exVar.a;
            bf3Var8.getClass();
            long j3 = bf3Var8.c - bf3Var8.b;
            exVar.a = bf3Var8.a();
            bf3 bf3Var9 = this.a;
            if (bf3Var9 == null) {
                this.a = bf3Var8;
                bf3Var8.g = bf3Var8;
                bf3Var8.f = bf3Var8;
            } else {
                bf3 bf3Var10 = bf3Var9.g;
                bf3Var10.getClass();
                bf3Var10.b(bf3Var8);
                bf3 bf3Var11 = bf3Var8.g;
                if (bf3Var11 == bf3Var8) {
                    xw.p("cannot compact");
                    return;
                }
                bf3Var11.getClass();
                if (bf3Var11.e) {
                    int i5 = bf3Var8.c - bf3Var8.b;
                    bf3 bf3Var12 = bf3Var8.g;
                    bf3Var12.getClass();
                    int i6 = 8192 - bf3Var12.c;
                    bf3 bf3Var13 = bf3Var8.g;
                    bf3Var13.getClass();
                    if (!bf3Var13.d) {
                        bf3 bf3Var14 = bf3Var8.g;
                        bf3Var14.getClass();
                        i2 = bf3Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        bf3 bf3Var15 = bf3Var8.g;
                        bf3Var15.getClass();
                        bf3Var8.d(bf3Var15, i5);
                        bf3Var8.a();
                        df3.a(bf3Var8);
                    }
                }
            }
            exVar.b -= j3;
            this.b += j3;
            j -= j3;
        }
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox B(long j) {
        Z(j);
        return this;
    }

    @Override // defpackage.px
    public final boolean D(long j) {
        return this.b >= j;
    }

    public final byte[] E(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            xw.o(pk4.m(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            throw new EOFException();
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return bArr;
    }

    @Override // defpackage.px
    public final long F(ex exVar) {
        long j = this.b;
        if (j > 0) {
            exVar.A(this, j);
        }
        return j;
    }

    @Override // defpackage.px
    public final String H() {
        return s(Long.MAX_VALUE);
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) {
        exVar.getClass();
        if (j < 0) {
            xw.o(pk4.m(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        exVar.A(this, j);
        return j;
    }

    public final String K(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            xw.o(pk4.m(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        int i = bf3Var.b;
        if (((long) i) + j > bf3Var.c) {
            return new String(E(j), charset);
        }
        int i2 = (int) j;
        String str = new String(bf3Var.a, i, i2, charset);
        int i3 = bf3Var.b + i2;
        bf3Var.b = i3;
        this.b -= j;
        if (i3 == bf3Var.c) {
            this.a = bf3Var.a();
            df3.a(bf3Var);
        }
        return str;
    }

    @Override // defpackage.px
    public final int L(gl2 gl2Var) throws EOFException {
        gl2Var.getClass();
        int iB = b.b(this, gl2Var, false);
        if (iB == -1) {
            return -1;
        }
        skip(gl2Var.a[iB].a());
        return iB;
    }

    public final String M() {
        return K(this.b, e20.a);
    }

    @Override // defpackage.px
    public final void O(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox P(long j) {
        Y(j);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:38:0x00a2 BREAK  A[LOOP:0: B:5:0x000c->B:46:?], SYNTHETIC] */
    @Override // defpackage.px
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long Q() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La9
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            bf3 r7 = r15.a
            r7.getClass()
            byte[] r8 = r7.a
            int r9 = r7.b
            int r10 = r7.c
        L17:
            if (r9 >= r10) goto L8e
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L66
            r12 = 70
            if (r11 > r12) goto L66
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            ex r15 = new ex
            r15.<init>()
            r15.Z(r4)
            r15.X(r11)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r15 = r15.M()
            java.lang.String r1 = "Number too large: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        L66:
            r6 = 1
            if (r1 == 0) goto L6a
            goto L8e
        L6a:
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            char[] r1 = defpackage.sg0.d
            int r2 = r11 >> 4
            r2 = r2 & 15
            char r2 = r1[r2]
            r3 = r11 & 15
            char r1 = r1[r3]
            r3 = 2
            char[] r3 = new char[r3]
            r3[r0] = r2
            r3[r6] = r1
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r15.<init>(r0)
            throw r15
        L8e:
            if (r9 != r10) goto L9a
            bf3 r8 = r7.a()
            r15.a = r8
            defpackage.df3.a(r7)
            goto L9c
        L9a:
            r7.b = r9
        L9c:
            if (r6 != 0) goto La2
            bf3 r7 = r15.a
            if (r7 != 0) goto Lc
        La2:
            long r2 = r15.b
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.b = r2
            return r4
        La9:
            java.io.EOFException r15 = new java.io.EOFException
            r15.<init>()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex.Q():long");
    }

    @Override // defpackage.ox
    public final ox S(ly lyVar) {
        lyVar.getClass();
        lyVar.i(this, lyVar.a());
        return this;
    }

    @Override // defpackage.px
    public final InputStream T() {
        return new cx(this, 0);
    }

    public final ly U(int i) {
        if (i == 0) {
            return ly.d;
        }
        jw.h(this.b, 0L, i);
        bf3 bf3Var = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            bf3Var.getClass();
            int i5 = bf3Var.c;
            int i6 = bf3Var.b;
            if (i5 == i6) {
                xw.i("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            bf3Var = bf3Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        bf3 bf3Var2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            bf3Var2.getClass();
            bArr[i7] = bf3Var2.a;
            i2 += bf3Var2.c - bf3Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = bf3Var2.b;
            bf3Var2.d = true;
            i7++;
            bf3Var2 = bf3Var2.f;
        }
        return new ef3(bArr, iArr);
    }

    public final bf3 V(int i) {
        if (i < 1 || i > 8192) {
            xw.l("unexpected capacity");
            return null;
        }
        bf3 bf3Var = this.a;
        if (bf3Var == null) {
            bf3 bf3VarB = df3.b();
            this.a = bf3VarB;
            bf3VarB.g = bf3VarB;
            bf3VarB.f = bf3VarB;
            return bf3VarB;
        }
        bf3 bf3Var2 = bf3Var.g;
        bf3Var2.getClass();
        if (bf3Var2.c + i <= 8192 && bf3Var2.e) {
            return bf3Var2;
        }
        bf3 bf3VarB2 = df3.b();
        bf3Var2.b(bf3VarB2);
        return bf3VarB2;
    }

    public final void W(ap3 ap3Var) {
        ap3Var.getClass();
        while (ap3Var.J(this, 8192L) != -1) {
        }
    }

    public final void X(int i) {
        bf3 bf3VarV = V(1);
        byte[] bArr = bf3VarV.a;
        int i2 = bf3VarV.c;
        bf3VarV.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
    }

    public final void Y(long j) {
        boolean z;
        if (j == 0) {
            X(48);
            return;
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                d0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        bf3 bf3VarV = V(i);
        byte[] bArr = bf3VarV.a;
        int i2 = bf3VarV.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        bf3VarV.c += i;
        this.b += (long) i;
    }

    public final void Z(long j) {
        if (j == 0) {
            X(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        bf3 bf3VarV = V(i);
        byte[] bArr = bf3VarV.a;
        int i2 = bf3VarV.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        bf3VarV.c += i;
        this.b += (long) i;
    }

    public final void a0(int i) {
        bf3 bf3VarV = V(4);
        byte[] bArr = bf3VarV.a;
        int i2 = bf3VarV.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        bf3VarV.c = i2 + 4;
        this.b += 4;
    }

    public final void b0(int i) {
        bf3 bf3VarV = V(2);
        byte[] bArr = bf3VarV.a;
        int i2 = bf3VarV.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        bf3VarV.c = i2 + 2;
        this.b += 2;
    }

    public final void c() throws EOFException {
        skip(this.b);
    }

    public final void c0(int i, String str, int i2) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            xw.o(pk4.k(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            xw.o(pk4.j(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbR = pk4.r(i2, "endIndex > string.length: ", " > ");
            sbR.append(str.length());
            throw new IllegalArgumentException(sbR.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                bf3 bf3VarV = V(1);
                byte[] bArr = bf3VarV.a;
                int i3 = bf3VarV.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = bf3VarV.c;
                int i6 = (i3 + i) - i5;
                bf3VarV.c = i5 + i6;
                this.b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    bf3 bf3VarV2 = V(2);
                    byte[] bArr2 = bf3VarV2.a;
                    int i7 = bf3VarV2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    bf3VarV2.c = i7 + 2;
                    this.b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    bf3 bf3VarV3 = V(3);
                    byte[] bArr3 = bf3VarV3.a;
                    int i8 = bf3VarV3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    bf3VarV3.c = i8 + 3;
                    this.b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        X(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        bf3 bf3VarV4 = V(4);
                        byte[] bArr4 = bf3VarV4.a;
                        int i11 = bf3VarV4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                        bf3VarV4.c = i11 + 4;
                        this.b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final Object clone() {
        ex exVar = new ex();
        if (this.b == 0) {
            return exVar;
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        bf3 bf3VarC = bf3Var.c();
        exVar.a = bf3VarC;
        bf3VarC.g = bf3VarC;
        bf3VarC.f = bf3VarC;
        for (bf3 bf3Var2 = bf3Var.f; bf3Var2 != bf3Var; bf3Var2 = bf3Var2.f) {
            bf3 bf3Var3 = bf3VarC.g;
            bf3Var3.getClass();
            bf3Var2.getClass();
            bf3Var3.b(bf3Var2.c());
        }
        exVar.b = this.b;
        return exVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.dm3
    public final void close() {
    }

    public final void d0(String str) {
        str.getClass();
        c0(0, str, str.length());
    }

    public final long e() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        bf3 bf3Var2 = bf3Var.g;
        bf3Var2.getClass();
        int i = bf3Var2.c;
        return (i >= 8192 || !bf3Var2.e) ? j : j - ((long) (i - bf3Var2.b));
    }

    public final void e0(int i) {
        String str;
        if (i < 128) {
            X(i);
            return;
        }
        if (i < 2048) {
            bf3 bf3VarV = V(2);
            byte[] bArr = bf3VarV.a;
            int i2 = bf3VarV.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            bf3VarV.c = i2 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            X(63);
            return;
        }
        if (i < 65536) {
            bf3 bf3VarV2 = V(3);
            byte[] bArr2 = bf3VarV2.a;
            int i3 = bf3VarV2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            bArr2[i3 + 2] = (byte) ((i & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            bf3VarV2.c = i3 + 3;
            this.b += 3;
            return;
        }
        if (i <= 1114111) {
            bf3 bf3VarV3 = V(4);
            byte[] bArr3 = bf3VarV3.a;
            int i4 = bf3VarV3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            bArr3[i4 + 3] = (byte) ((i & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
            bf3VarV3.c = i4 + 4;
            this.b += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = sg0.d;
            int i5 = 0;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i5 < 8 && cArr2[i5] == '0') {
                i5++;
            }
            qg0.k(i5, 8, 8);
            str = new String(cArr2, i5, 8 - i5);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex)) {
            return false;
        }
        long j = this.b;
        ex exVar = (ex) obj;
        if (j != exVar.b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        bf3 bf3Var2 = exVar.a;
        bf3Var2.getClass();
        int i = bf3Var.b;
        int i2 = bf3Var2.b;
        long j2 = 0;
        while (j2 < this.b) {
            long jMin = Math.min(bf3Var.c - i, bf3Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (bf3Var.a[i] != bf3Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == bf3Var.c) {
                bf3Var = bf3Var.f;
                bf3Var.getClass();
                i = bf3Var.b;
            }
            if (i2 == bf3Var2.c) {
                bf3Var2 = bf3Var2.f;
                bf3Var2.getClass();
                i2 = bf3Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.px
    public final ly f(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            xw.o(pk4.m(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ly(E(j));
        }
        ly lyVarU = U((int) j);
        skip(j);
        return lyVarU;
    }

    @Override // defpackage.ox, defpackage.dm3, java.io.Flushable
    public final void flush() {
    }

    public final void h(ex exVar, long j, long j2) {
        exVar.getClass();
        long j3 = j;
        jw.h(this.b, j3, j2);
        if (j2 == 0) {
            return;
        }
        exVar.b += j2;
        bf3 bf3Var = this.a;
        while (true) {
            bf3Var.getClass();
            long j4 = bf3Var.c - bf3Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            bf3Var = bf3Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            bf3Var.getClass();
            bf3 bf3VarC = bf3Var.c();
            int i = bf3VarC.b + ((int) j3);
            bf3VarC.b = i;
            bf3VarC.c = Math.min(i + ((int) j5), bf3VarC.c);
            bf3 bf3Var2 = exVar.a;
            if (bf3Var2 == null) {
                bf3VarC.g = bf3VarC;
                bf3VarC.f = bf3VarC;
                exVar.a = bf3VarC;
            } else {
                bf3 bf3Var3 = bf3Var2.g;
                bf3Var3.getClass();
                bf3Var3.b(bf3VarC);
            }
            j5 -= (long) (bf3VarC.c - bf3VarC.b);
            bf3Var = bf3Var.f;
            j3 = 0;
        }
    }

    public final int hashCode() {
        bf3 bf3Var = this.a;
        if (bf3Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = bf3Var.c;
            for (int i3 = bf3Var.b; i3 < i2; i3++) {
                i = (i * 31) + bf3Var.a[i3];
            }
            bf3Var = bf3Var.f;
            bf3Var.getClass();
        } while (bf3Var != this.a);
        return i;
    }

    @Override // defpackage.px, defpackage.ox
    public final ex i() {
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return h04.d;
    }

    @Override // defpackage.px
    public final byte[] m() {
        return E(this.b);
    }

    public final boolean n() {
        return this.b == 0;
    }

    public final byte q(long j) {
        jw.h(this.b, j, 1L);
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                bf3Var = bf3Var.g;
                bf3Var.getClass();
                j2 -= (long) (bf3Var.c - bf3Var.b);
            }
            return bf3Var.a[(int) ((((long) bf3Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = bf3Var.c;
            int i2 = bf3Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return bf3Var.a[(int) ((((long) i2) + j) - j3)];
            }
            bf3Var = bf3Var.f;
            bf3Var.getClass();
            j3 = j4;
        }
    }

    public final int read(byte[] bArr, int i, int i2) {
        jw.h(bArr.length, i, i2);
        bf3 bf3Var = this.a;
        if (bf3Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, bf3Var.c - bf3Var.b);
        byte[] bArr2 = bf3Var.a;
        int i3 = bf3Var.b;
        bm.Y(bArr2, i, bArr, i3, i3 + iMin);
        int i4 = bf3Var.b + iMin;
        bf3Var.b = i4;
        this.b -= (long) iMin;
        if (i4 == bf3Var.c) {
            this.a = bf3Var.a();
            df3.a(bf3Var);
        }
        return iMin;
    }

    @Override // defpackage.px
    public final byte readByte() {
        if (this.b == 0) {
            throw new EOFException();
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        int i = bf3Var.b;
        int i2 = bf3Var.c;
        int i3 = i + 1;
        byte b = bf3Var.a[i];
        this.b--;
        if (i3 != i2) {
            bf3Var.b = i3;
            return b;
        }
        this.a = bf3Var.a();
        df3.a(bf3Var);
        return b;
    }

    @Override // defpackage.px
    public final int readInt() throws EOFException {
        if (this.b < 4) {
            throw new EOFException();
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        int i = bf3Var.b;
        int i2 = bf3Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = bf3Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 4;
        if (i5 != i2) {
            bf3Var.b = i5;
            return i6;
        }
        this.a = bf3Var.a();
        df3.a(bf3Var);
        return i6;
    }

    @Override // defpackage.px
    public final short readShort() throws EOFException {
        if (this.b < 2) {
            throw new EOFException();
        }
        bf3 bf3Var = this.a;
        bf3Var.getClass();
        int i = bf3Var.b;
        int i2 = bf3Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = bf3Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 2;
        if (i5 == i2) {
            this.a = bf3Var.a();
            df3.a(bf3Var);
        } else {
            bf3Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.px
    public final String s(long j) throws EOFException {
        if (j < 0) {
            xw.o(pk4.m(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jU = u((byte) 10, 0L, j2);
        if (jU != -1) {
            return b.a(this, jU);
        }
        if (j2 < this.b && q(j2 - 1) == 13 && q(j2) == 10) {
            return b.a(this, j2);
        }
        ex exVar = new ex();
        h(exVar, 0L, Math.min(32L, this.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b, j) + " content=" + exVar.f(exVar.b).b() + (char) 8230);
    }

    @Override // defpackage.px
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            bf3 bf3Var = this.a;
            if (bf3Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, bf3Var.c - bf3Var.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i = bf3Var.b + iMin;
            bf3Var.b = i;
            if (i == bf3Var.c) {
                this.a = bf3Var.a();
                df3.a(bf3Var);
            }
        }
    }

    public final String toString() {
        long j = this.b;
        if (j <= 2147483647L) {
            return U((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    public final long u(byte b, long j, long j2) {
        bf3 bf3Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.b + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (bf3Var = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                bf3Var = bf3Var.g;
                bf3Var.getClass();
                j4 -= (long) (bf3Var.c - bf3Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = bf3Var.a;
                int iMin = (int) Math.min(bf3Var.c, (((long) bf3Var.b) + j2) - j4);
                for (int i = (int) ((((long) bf3Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - bf3Var.b)) + j4;
                    }
                }
                j4 += (long) (bf3Var.c - bf3Var.b);
                bf3Var = bf3Var.f;
                bf3Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (bf3Var.c - bf3Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            bf3Var = bf3Var.f;
            bf3Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = bf3Var.a;
            int iMin2 = (int) Math.min(bf3Var.c, (((long) bf3Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) bf3Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - bf3Var.b)) + j3;
                }
            }
            j3 += (long) (bf3Var.c - bf3Var.b);
            bf3Var = bf3Var.f;
            bf3Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox w(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        jw.h(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            bf3 bf3VarV = V(1);
            int iMin = Math.min(i3 - i, 8192 - bf3VarV.c);
            int i4 = i + iMin;
            bm.Y(bArr, bf3VarV.c, bf3VarV.a, i, i4);
            bf3VarV.c += iMin;
            i = i4;
        }
        this.b += j;
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox writeByte(int i) {
        X(i);
        return this;
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox writeInt(int i) {
        a0(i);
        return this;
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox writeShort(int i) {
        b0(i);
        return this;
    }

    @Override // defpackage.ox
    public final /* bridge */ /* synthetic */ ox x(String str) {
        d0(str);
        return this;
    }

    @Override // defpackage.px
    public final String z(Charset charset) {
        return K(this.b, charset);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            bf3 bf3VarV = V(1);
            int iMin = Math.min(i, 8192 - bf3VarV.c);
            byteBuffer.get(bf3VarV.a, bf3VarV.c, iMin);
            i -= iMin;
            bf3VarV.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        bf3 bf3Var = this.a;
        if (bf3Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), bf3Var.c - bf3Var.b);
        byteBuffer.put(bf3Var.a, bf3Var.b, iMin);
        int i = bf3Var.b + iMin;
        bf3Var.b = i;
        this.b -= (long) iMin;
        if (i == bf3Var.c) {
            this.a = bf3Var.a();
            df3.a(bf3Var);
        }
        return iMin;
    }

    @Override // defpackage.ox
    public final ox write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }
}
