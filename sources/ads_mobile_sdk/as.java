package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.mo4;
import defpackage.uj4;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as extends ds {
    public final byte[] d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public int i;
    public int j = Integer.MAX_VALUE;

    public as(byte[] bArr, int i, int i2, boolean z) {
        this.d = bArr;
        this.e = i2 + i;
        this.g = i;
        this.h = i;
    }

    public final long A() throws sa1 {
        long j;
        long j2;
        long j3;
        int i = this.g;
        int i2 = this.e;
        if (i2 != i) {
            byte[] bArr = this.d;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j = (-2080896) ^ i9;
                            i4 = i8;
                        } else {
                            long j4 = i9;
                            i4 = i + 5;
                            long j5 = j4 ^ (((long) bArr[i8]) << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i4]) << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i4]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            j5 = j6 ^ (((long) bArr[i10]) << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                int i11 = i + 10;
                                                long j7 = j5 ^ (((long) bArr[i4]) << 63);
                                                if (j7 >= 0) {
                                                    j = j7 ^ (-9151873028817141888L);
                                                    i4 = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j6 ^ j3;
                                i4 = i10;
                            }
                            j = j2 ^ j5;
                        }
                    }
                }
                this.g = i4;
                return j;
            }
        }
        long j8 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            int i13 = this.g;
            if (i13 == this.e) {
                ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            byte[] bArr2 = this.d;
            this.g = i13 + 1;
            byte b2 = bArr2[i13];
            j8 |= ((long) (b2 & 127)) << i12;
            if ((b2 & 128) == 0) {
                return j8;
            }
        }
        ki4.l("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // ads_mobile_sdk.ds
    public final void a(int i) throws sa1 {
        if (this.i == i) {
            return;
        }
        ki4.l("Protocol message end-group tag did not match expected tag.");
    }

    @Override // ads_mobile_sdk.ds
    public final boolean b() {
        return this.g == this.e;
    }

    @Override // ads_mobile_sdk.ds
    public final void c(int i) {
        this.j = i;
        int i2 = this.e + this.f;
        this.e = i2;
        int i3 = i2 - this.h;
        if (i3 <= i) {
            this.f = 0;
            return;
        }
        int i4 = i3 - i;
        this.f = i4;
        this.e = i2 - i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // ads_mobile_sdk.ds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ads_mobile_sdk.eo d() throws ads_mobile_sdk.sa1 {
        /*
            r3 = this;
            r0 = r3
            uj4 r0 = (defpackage.uj4) r0
            int r0 = r0.z()
            if (r0 <= 0) goto L1c
            int r1 = r3.e
            int r2 = r3.g
            int r1 = r1 - r2
            if (r0 > r1) goto L1c
            byte[] r1 = r3.d
            ads_mobile_sdk.eo r1 = ads_mobile_sdk.go.b(r1, r2, r0)
            int r2 = r3.g
            int r2 = r2 + r0
            r3.g = r2
            return r1
        L1c:
            if (r0 != 0) goto L21
            ads_mobile_sdk.eo r3 = ads_mobile_sdk.go.b
            return r3
        L21:
            if (r0 <= 0) goto L34
            int r1 = r3.e
            int r2 = r3.g
            int r1 = r1 - r2
            if (r0 > r1) goto L34
            int r0 = r0 + r2
            r3.g = r0
            byte[] r3 = r3.d
            byte[] r3 = java.util.Arrays.copyOfRange(r3, r2, r0)
            goto L3b
        L34:
            r3 = 0
            if (r0 > 0) goto L4f
            if (r0 != 0) goto L49
            byte[] r3 = ads_mobile_sdk.o41.a
        L3b:
            ads_mobile_sdk.eo r0 = ads_mobile_sdk.go.b
            int r0 = r3.length
            if (r0 != 0) goto L43
            ads_mobile_sdk.eo r3 = ads_mobile_sdk.go.b
            return r3
        L43:
            ads_mobile_sdk.eo r0 = new ads_mobile_sdk.eo
            r0.<init>(r3)
            return r0
        L49:
            java.lang.String r0 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            defpackage.ki4.l(r0)
            return r3
        L4f:
            java.lang.String r0 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            defpackage.ki4.l(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.as.d():ads_mobile_sdk.eo");
    }

    @Override // ads_mobile_sdk.ds
    public final boolean e(int i) throws sa1 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                f(8);
                return true;
            }
            if (i2 == 2) {
                f(((uj4) this).z());
                return true;
            }
            if (i2 == 3) {
                u();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.b == 0) {
                    a(0);
                }
                return false;
            }
            if (i2 == 5) {
                f(4);
                return true;
            }
            ki4.n();
            return false;
        }
        if (this.e - this.g >= 10) {
            while (i3 < 10) {
                byte[] bArr = this.d;
                int i4 = this.g;
                this.g = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            ki4.l("CodedInputStream encountered a malformed varint.");
            return false;
        }
        while (i3 < 10) {
            int i5 = this.g;
            if (i5 == this.e) {
                ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return false;
            }
            byte[] bArr2 = this.d;
            this.g = i5 + 1;
            if (bArr2[i5] < 0) {
                i3++;
            }
        }
        ki4.l("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    public final void f(int i) throws sa1 {
        if (i >= 0) {
            int i2 = this.e;
            int i3 = this.g;
            if (i <= i2 - i3) {
                this.g = i3 + i;
                return;
            }
        }
        if (i < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // ads_mobile_sdk.ds
    public final int g() {
        return v();
    }

    @Override // ads_mobile_sdk.ds
    public final long h() {
        return w();
    }

    @Override // ads_mobile_sdk.ds
    public final float i() {
        return Float.intBitsToFloat(v());
    }

    @Override // ads_mobile_sdk.ds
    public final int j() {
        return ((uj4) this).z();
    }

    @Override // ads_mobile_sdk.ds
    public final long k() {
        return A();
    }

    @Override // ads_mobile_sdk.ds
    public final int l() {
        return v();
    }

    @Override // ads_mobile_sdk.ds
    public final long m() {
        return w();
    }

    @Override // ads_mobile_sdk.ds
    public final int n() {
        return ds.b(((uj4) this).z());
    }

    @Override // ads_mobile_sdk.ds
    public final long o() {
        return ds.a(A());
    }

    @Override // ads_mobile_sdk.ds
    public final String p() throws sa1 {
        int iZ = ((uj4) this).z();
        if (iZ > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iZ <= i - i2) {
                String str = new String(this.d, i2, iZ, StandardCharsets.UTF_8);
                this.g += iZ;
                return str;
            }
        }
        if (iZ == 0) {
            return "";
        }
        if (iZ < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // ads_mobile_sdk.ds
    public final String q() throws sa1 {
        int iZ = ((uj4) this).z();
        String strB = "";
        if (iZ > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iZ <= i - i2) {
                byte[] bArr = this.d;
                if (iZ == 0) {
                    mo4 mo4Var = m83.a;
                } else {
                    strB = m83.a.b(bArr, i2, iZ);
                }
                this.g += iZ;
                return strB;
            }
        }
        if (iZ == 0) {
            return "";
        }
        if (iZ <= 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // ads_mobile_sdk.ds
    public final int r() throws sa1 {
        if (b()) {
            this.i = 0;
            return 0;
        }
        int iZ = ((uj4) this).z();
        this.i = iZ;
        if ((iZ >>> 3) != 0) {
            return iZ;
        }
        ki4.l("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // ads_mobile_sdk.ds
    public final int s() {
        return ((uj4) this).z();
    }

    @Override // ads_mobile_sdk.ds
    public final long t() {
        return A();
    }

    public final int v() throws sa1 {
        int i = this.g;
        if (this.e - i < 4) {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        byte[] bArr = this.d;
        this.g = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public final long w() throws sa1 {
        int i = this.g;
        if (this.e - i < 8) {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        byte[] bArr = this.d;
        this.g = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x009f A[PHI: r3
      0x009f: PHI (r3v10 int) = (r3v9 int), (r3v12 int) binds: [B:25:0x0053, B:29:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int z() throws ads_mobile_sdk.sa1 {
        /*
            r7 = this;
            int r0 = r7.g
            int r1 = r7.e
            if (r1 != r0) goto L7
            goto L6d
        L7:
            byte[] r2 = r7.d
            int r3 = r0 + 1
            r4 = r2[r0]
            if (r4 < 0) goto L12
            r7.g = r3
            return r4
        L12:
            int r1 = r1 - r3
            r5 = 9
            if (r1 >= r5) goto L18
            goto L6d
        L18:
            int r1 = r0 + 2
            r3 = r2[r3]
            int r3 = r3 << 7
            r3 = r3 ^ r4
            if (r3 >= 0) goto L25
            r0 = r3 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La2
        L25:
            int r4 = r0 + 3
            r1 = r2[r1]
            int r1 = r1 << 14
            r1 = r1 ^ r3
            if (r1 < 0) goto L33
            r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
        L30:
            r1 = r4
            goto La2
        L33:
            int r3 = r0 + 4
            r4 = r2[r4]
            int r4 = r4 << 21
            r1 = r1 ^ r4
            if (r1 >= 0) goto L42
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r1
            r1 = r3
            goto La2
        L42:
            int r4 = r0 + 5
            r3 = r2[r3]
            int r5 = r3 << 28
            r1 = r1 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r1 = r1 ^ r5
            if (r3 >= 0) goto La0
            int r3 = r0 + 6
            r4 = r2[r4]
            if (r4 >= 0) goto L9f
            int r4 = r0 + 7
            r3 = r2[r3]
            if (r3 >= 0) goto La0
            int r3 = r0 + 8
            r4 = r2[r4]
            if (r4 >= 0) goto L9f
            int r4 = r0 + 9
            r3 = r2[r3]
            if (r3 >= 0) goto La0
            int r0 = r0 + 10
            r2 = r2[r4]
            if (r2 >= 0) goto L9d
        L6d:
            r0 = 0
            r1 = 0
            r3 = r0
        L71:
            r4 = 64
            if (r3 >= r4) goto L97
            int r4 = r7.g
            int r5 = r7.e
            if (r4 == r5) goto L91
            byte[] r5 = r7.d
            int r6 = r4 + 1
            r7.g = r6
            r4 = r5[r4]
            r5 = r4 & 127(0x7f, float:1.78E-43)
            long r5 = (long) r5
            long r5 = r5 << r3
            long r1 = r1 | r5
            r4 = r4 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L8e
            int r7 = (int) r1
            return r7
        L8e:
            int r3 = r3 + 7
            goto L71
        L91:
            java.lang.String r7 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            defpackage.ki4.l(r7)
            return r0
        L97:
            java.lang.String r7 = "CodedInputStream encountered a malformed varint."
            defpackage.ki4.l(r7)
            return r0
        L9d:
            r4 = r0
            goto La0
        L9f:
            r4 = r3
        La0:
            r0 = r1
            goto L30
        La2:
            r7.g = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.as.z():int");
    }

    @Override // ads_mobile_sdk.ds
    public final int a() {
        return this.g - this.h;
    }

    @Override // ads_mobile_sdk.ds
    public final boolean c() {
        return A() != 0;
    }

    @Override // ads_mobile_sdk.ds
    public final int f() {
        return ((uj4) this).z();
    }

    @Override // ads_mobile_sdk.ds
    public final int d(int i) {
        if (i >= 0) {
            int i2 = this.g;
            int i3 = this.h;
            int i4 = (i2 - i3) + i;
            if (i4 >= 0) {
                int i5 = this.j;
                if (i4 <= i5) {
                    this.j = i4;
                    int i6 = this.e + this.f;
                    this.e = i6;
                    int i7 = i6 - i3;
                    if (i7 > i4) {
                        int i8 = i7 - i4;
                        this.f = i8;
                        this.e = i6 - i8;
                        return i5;
                    }
                    this.f = 0;
                    return i5;
                }
                ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            ki4.l("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return 0;
    }

    @Override // ads_mobile_sdk.ds
    public final double e() {
        return Double.longBitsToDouble(w());
    }
}
