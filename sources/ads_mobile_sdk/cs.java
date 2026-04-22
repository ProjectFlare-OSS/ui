package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.mo4;
import defpackage.pk4;
import defpackage.xw;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cs extends ds {
    public final InputStream d;
    public final byte[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k = Integer.MAX_VALUE;

    public cs(InputStream inputStream) {
        o41.a(inputStream, "input");
        this.d = inputStream;
        this.e = new byte[4096];
        this.f = 0;
        this.h = 0;
        this.j = 0;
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
        return this.h == this.f && !l(1);
    }

    @Override // ads_mobile_sdk.ds
    public final boolean c() {
        return y() != 0;
    }

    @Override // ads_mobile_sdk.ds
    public final eo d() throws IOException {
        int iX = x();
        int i = this.f;
        int i2 = this.h;
        if (iX <= i - i2 && iX > 0) {
            eo eoVarB = go.b(this.e, i2, iX);
            this.h += iX;
            return eoVarB;
        }
        if (iX == 0) {
            return go.b;
        }
        if (iX < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrG = g(iX);
        if (bArrG != null) {
            return go.b(bArrG, 0, bArrG.length);
        }
        int i3 = this.h;
        int i4 = this.f;
        int length = i4 - i3;
        this.j += i4;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListH = h(iX - length);
        byte[] bArr = new byte[iX];
        System.arraycopy(this.e, i3, bArr, 0, length);
        int size = arrayListH.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListH.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        eo eoVar = go.b;
        try {
            return iX == 0 ? go.b : new eo(bArr);
        } catch (sa1 e) {
            ki4.h("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
            return null;
        }
    }

    @Override // ads_mobile_sdk.ds
    public final boolean e(int i) throws sa1 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                j(8);
                return true;
            }
            if (i2 == 2) {
                j(x());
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
                j(4);
                return true;
            }
            ki4.n();
            return false;
        }
        if (this.f - this.h >= 10) {
            while (i3 < 10) {
                byte[] bArr = this.e;
                int i4 = this.h;
                this.h = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            ki4.l("CodedInputStream encountered a malformed varint.");
            return false;
        }
        while (i3 < 10) {
            if (this.h == this.f) {
                i(1);
            }
            byte[] bArr2 = this.e;
            int i5 = this.h;
            this.h = i5 + 1;
            if (bArr2[i5] < 0) {
                i3++;
            }
        }
        ki4.l("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    public final byte[] f(int i) throws IOException {
        byte[] bArrG = g(i);
        if (bArrG != null) {
            return bArrG;
        }
        int i2 = this.h;
        int i3 = this.f;
        int length = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListH = h(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, length);
        int size = arrayListH.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListH.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] g(int i) throws IOException {
        if (i == 0) {
            return o41.a;
        }
        if (i < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            ki4.l("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.k;
        if (i4 > i5) {
            j((i5 - i2) - i3);
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.f - i3;
        int i7 = i - i6;
        if (i7 >= 4096) {
            try {
                if (i7 > this.d.available()) {
                    return null;
                }
            } catch (sa1 e) {
                e.a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, this.h, bArr, 0, i6);
        this.j += this.f;
        this.h = 0;
        this.f = 0;
        while (i6 < i) {
            try {
                int i8 = this.d.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.j += i8;
                i6 += i8;
            } catch (sa1 e2) {
                e2.a = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList h(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.j += i3;
                    i2 += i3;
                } catch (sa1 e) {
                    e.a = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void i(int i) throws sa1 {
        if (l(i)) {
            return;
        }
        if (i > (Integer.MAX_VALUE - this.j) - this.h) {
            ki4.l("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            ki4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final void j(int i) throws sa1 {
        int i2 = this.f;
        int i3 = this.h;
        if (i > i2 - i3 || i < 0) {
            k(i);
        } else {
            this.h = i3 + i;
        }
    }

    public final void k(int i) throws sa1 {
        if (i < 0) {
            throw sa1.b();
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i2 + i3;
        int i5 = i4 + i;
        int i6 = this.k;
        if (i5 > i6) {
            j((i6 - i2) - i3);
            throw sa1.d();
        }
        this.j = i4;
        int i7 = this.f - i3;
        this.f = 0;
        this.h = 0;
        while (i7 < i) {
            try {
                long j = i - i7;
                try {
                    long jSkip = this.d.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(String.valueOf(this.d.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i7 += (int) jSkip;
                    }
                } catch (sa1 e) {
                    e.a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.j += i7;
                z();
                throw th;
            }
        }
        this.j += i7;
        z();
        if (i7 >= i) {
            return;
        }
        int i8 = this.f;
        int i9 = i8 - this.h;
        this.h = i8;
        i(1);
        while (true) {
            int i10 = i - i9;
            int i11 = this.f;
            if (i10 <= i11) {
                this.h = i10;
                return;
            } else {
                i9 += i11;
                this.h = i11;
                i(1);
            }
        }
    }

    public final boolean l(int i) throws IOException {
        int i2 = this.h;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 <= i4) {
            xw.p(pk4.l(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.j;
        if (i > (Integer.MAX_VALUE - i5) - i2 || i5 + i2 + i > this.k) {
            return false;
        }
        if (i2 > 0) {
            if (i4 > i2) {
                byte[] bArr = this.e;
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            this.j += i2;
            this.f -= i2;
            this.h = 0;
        }
        InputStream inputStream = this.d;
        byte[] bArr2 = this.e;
        int i6 = this.f;
        try {
            int i7 = inputStream.read(bArr2, i6, Math.min(bArr2.length - i6, (Integer.MAX_VALUE - this.j) - i6));
            if (i7 != 0 && i7 >= -1 && i7 <= this.e.length) {
                if (i7 <= 0) {
                    return false;
                }
                this.f += i7;
                z();
                return this.f >= i || l(i);
            }
            throw new IllegalStateException(String.valueOf(this.d.getClass()) + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
        } catch (sa1 e) {
            e.a = true;
            throw e;
        }
    }

    @Override // ads_mobile_sdk.ds
    public final long m() {
        return w();
    }

    @Override // ads_mobile_sdk.ds
    public final int n() {
        return ds.b(x());
    }

    @Override // ads_mobile_sdk.ds
    public final long o() {
        return ds.a(y());
    }

    @Override // ads_mobile_sdk.ds
    public final String p() throws sa1 {
        int iX = x();
        if (iX > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iX <= i - i2) {
                String str = new String(this.e, i2, iX, StandardCharsets.UTF_8);
                this.h += iX;
                return str;
            }
        }
        if (iX == 0) {
            return "";
        }
        if (iX < 0) {
            ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iX > this.f) {
            return new String(f(iX), StandardCharsets.UTF_8);
        }
        i(iX);
        String str2 = new String(this.e, this.h, iX, StandardCharsets.UTF_8);
        this.h += iX;
        return str2;
    }

    @Override // ads_mobile_sdk.ds
    public final String q() throws IOException {
        byte[] bArrF;
        int iX = x();
        int i = this.h;
        int i2 = this.f;
        if (iX <= i2 - i && iX > 0) {
            bArrF = this.e;
            this.h = i + iX;
        } else {
            if (iX == 0) {
                return "";
            }
            if (iX < 0) {
                ki4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (iX <= i2) {
                i(iX);
                bArrF = this.e;
                this.h = iX;
            } else {
                bArrF = f(iX);
            }
        }
        if (iX != 0) {
            return m83.a.b(bArrF, i, iX);
        }
        mo4 mo4Var = m83.a;
        return "";
    }

    @Override // ads_mobile_sdk.ds
    public final int r() throws sa1 {
        if (b()) {
            this.i = 0;
            return 0;
        }
        int iX = x();
        this.i = iX;
        if ((iX >>> 3) != 0) {
            return iX;
        }
        ki4.l("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // ads_mobile_sdk.ds
    public final int s() {
        return x();
    }

    @Override // ads_mobile_sdk.ds
    public final long t() {
        return y();
    }

    public final int v() throws sa1 {
        int i = this.h;
        if (this.f - i < 4) {
            i(4);
            i = this.h;
        }
        byte[] bArr = this.e;
        this.h = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public final long w() throws sa1 {
        int i = this.h;
        if (this.f - i < 8) {
            i(8);
            i = this.h;
        }
        byte[] bArr = this.e;
        this.h = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009f A[PHI: r3
      0x009f: PHI (r3v10 int) = (r3v9 int), (r3v12 int) binds: [B:25:0x0053, B:29:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int x() throws ads_mobile_sdk.sa1 {
        /*
            r7 = this;
            int r0 = r7.h
            int r1 = r7.f
            if (r1 != r0) goto L7
            goto L6d
        L7:
            byte[] r2 = r7.e
            int r3 = r0 + 1
            r4 = r2[r0]
            if (r4 < 0) goto L12
            r7.h = r3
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
            int r4 = r7.h
            int r5 = r7.f
            if (r4 != r5) goto L7f
            r4 = 1
            r7.i(r4)
        L7f:
            byte[] r4 = r7.e
            int r5 = r7.h
            int r6 = r5 + 1
            r7.h = r6
            r4 = r4[r5]
            r5 = r4 & 127(0x7f, float:1.78E-43)
            long r5 = (long) r5
            long r5 = r5 << r3
            long r1 = r1 | r5
            r4 = r4 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L94
            int r7 = (int) r1
            return r7
        L94:
            int r3 = r3 + 7
            goto L71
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
            r7.h = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cs.x():int");
    }

    public final long y() throws sa1 {
        long j;
        long j2;
        long j3;
        int i = this.h;
        int i2 = this.f;
        if (i2 != i) {
            byte[] bArr = this.e;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.h = i3;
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
                this.h = i4;
                return j;
            }
        }
        long j8 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            if (this.h == this.f) {
                i(1);
            }
            byte[] bArr2 = this.e;
            int i13 = this.h;
            this.h = i13 + 1;
            byte b2 = bArr2[i13];
            j8 |= ((long) (b2 & 127)) << i12;
            if ((b2 & 128) == 0) {
                return j8;
            }
        }
        ki4.l("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final void z() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.j + i;
        int i3 = this.k;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    @Override // ads_mobile_sdk.ds
    public final int a() {
        return this.j + this.h;
    }

    @Override // ads_mobile_sdk.ds
    public final void c(int i) {
        this.k = i;
        z();
    }

    @Override // ads_mobile_sdk.ds
    public final int j() {
        return x();
    }

    @Override // ads_mobile_sdk.ds
    public final float i() {
        return Float.intBitsToFloat(v());
    }

    @Override // ads_mobile_sdk.ds
    public final long h() {
        return w();
    }

    @Override // ads_mobile_sdk.ds
    public final int f() {
        return x();
    }

    @Override // ads_mobile_sdk.ds
    public final int d(int i) throws sa1 {
        if (i >= 0) {
            int i2 = this.j + this.h + i;
            if (i2 >= 0) {
                int i3 = this.k;
                if (i2 <= i3) {
                    this.k = i2;
                    z();
                    return i3;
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
    public final int g() {
        return v();
    }

    @Override // ads_mobile_sdk.ds
    public final double e() {
        return Double.longBitsToDouble(w());
    }

    @Override // ads_mobile_sdk.ds
    public final long k() {
        return y();
    }

    @Override // ads_mobile_sdk.ds
    public final int l() {
        return v();
    }
}
