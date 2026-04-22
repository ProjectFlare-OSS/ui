package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zf1 {
    public final m13 c;
    public int f;
    public int g;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public be1[] d = new be1[8];
    public int e = 7;

    public zf1(vg1 vg1Var) {
        this.c = new m13(vg1Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                be1 be1Var = this.d[length];
                be1Var.getClass();
                int i4 = be1Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            be1[] be1VarArr = this.d;
            System.arraycopy(be1VarArr, i2 + 1, be1VarArr, i2 + 1 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final ly b(int i) throws IOException {
        if (i >= 0) {
            be1[] be1VarArr = bg1.a;
            if (i <= be1VarArr.length - 1) {
                return be1VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - bg1.a.length);
        if (length >= 0) {
            be1[] be1VarArr2 = this.d;
            if (length < be1VarArr2.length) {
                be1 be1Var = be1VarArr2[length];
                be1Var.getClass();
                return be1Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(be1 be1Var) {
        this.b.add(be1Var);
        int i = be1Var.c;
        int i2 = this.a;
        if (i > i2) {
            be1[] be1VarArr = this.d;
            bm.d0(be1VarArr, 0, be1VarArr.length);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        be1[] be1VarArr2 = this.d;
        if (i3 > be1VarArr2.length) {
            be1[] be1VarArr3 = new be1[be1VarArr2.length * 2];
            System.arraycopy(be1VarArr2, 0, be1VarArr3, be1VarArr2.length, be1VarArr2.length);
            this.e = this.d.length - 1;
            this.d = be1VarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = be1Var;
        this.f++;
        this.g += i;
    }

    public final ly d() {
        m13 m13Var = this.c;
        byte b = m13Var.readByte();
        byte[] bArr = k74.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i, 127);
        if (!z) {
            return m13Var.f(jE);
        }
        ex exVar = new ex();
        int[] iArr = jh1.a;
        m13Var.getClass();
        yt ytVar = jh1.c;
        yt ytVar2 = ytVar;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = m13Var.readByte();
            byte[] bArr2 = k74.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                yt[] ytVarArr = (yt[]) ytVar2.c;
                ytVarArr.getClass();
                ytVar2 = ytVarArr[(i2 >>> (i3 - 8)) & 255];
                ytVar2.getClass();
                if (((yt[]) ytVar2.c) == null) {
                    exVar.X(ytVar2.a);
                    i3 -= ytVar2.b;
                    ytVar2 = ytVar;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            yt[] ytVarArr2 = (yt[]) ytVar2.c;
            ytVarArr2.getClass();
            yt ytVar3 = ytVarArr2[(i2 << (8 - i3)) & 255];
            ytVar3.getClass();
            int i4 = ytVar3.b;
            if (((yt[]) ytVar3.c) != null || i4 > i3) {
                break;
            }
            exVar.X(ytVar3.a);
            i3 -= i4;
            ytVar2 = ytVar;
        }
        return exVar.f(exVar.b);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.c.readByte();
            byte[] bArr = k74.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
