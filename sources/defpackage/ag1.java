package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ag1 {
    public final ex a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public be1[] e = new be1[8];
    public int f = 7;

    public ag1(ex exVar) {
        this.a = exVar;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                be1 be1Var = this.e[length];
                be1Var.getClass();
                i -= be1Var.c;
                int i4 = this.h;
                be1 be1Var2 = this.e[length];
                be1Var2.getClass();
                this.h = i4 - be1Var2.c;
                this.g--;
                i3++;
                length--;
            }
            be1[] be1VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(be1VarArr, i5, be1VarArr, i5 + i3, this.g);
            be1[] be1VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(be1VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(be1 be1Var) {
        int i = be1Var.c;
        int i2 = this.d;
        if (i > i2) {
            be1[] be1VarArr = this.e;
            bm.d0(be1VarArr, 0, be1VarArr.length);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        be1[] be1VarArr2 = this.e;
        if (i3 > be1VarArr2.length) {
            be1[] be1VarArr3 = new be1[be1VarArr2.length * 2];
            System.arraycopy(be1VarArr2, 0, be1VarArr3, be1VarArr2.length, be1VarArr2.length);
            this.f = this.e.length - 1;
            this.e = be1VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = be1Var;
        this.g++;
        this.h += i;
    }

    public final void c(ly lyVar) throws EOFException {
        lyVar.getClass();
        int[] iArr = jh1.a;
        int iA = lyVar.a();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iA; i++) {
            byte bD = lyVar.d(i);
            byte[] bArr = k74.a;
            j2 += (long) jh1.b[bD & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iA2 = lyVar.a();
        ex exVar = this.a;
        if (i2 >= iA2) {
            e(lyVar.a(), 127, 0);
            lyVar.i(exVar, lyVar.a());
            return;
        }
        ex exVar2 = new ex();
        int[] iArr2 = jh1.a;
        int iA3 = lyVar.a();
        int i3 = 0;
        for (int i4 = 0; i4 < iA3; i4++) {
            byte bD2 = lyVar.d(i4);
            byte[] bArr2 = k74.a;
            int i5 = bD2 & 255;
            int i6 = jh1.a[i5];
            byte b = jh1.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                exVar2.X((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            exVar2.X((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        ly lyVarF = exVar2.f(exVar2.b);
        e(lyVarF.a(), 127, UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        lyVarF.i(exVar, lyVarF.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.util.ArrayList r14) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag1.d(java.util.ArrayList):void");
    }

    public final void e(int i, int i2, int i3) {
        ex exVar = this.a;
        if (i < i2) {
            exVar.X(i | i3);
            return;
        }
        exVar.X(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            exVar.X(128 | (i4 & 127));
            i4 >>>= 7;
        }
        exVar.X(i4);
    }
}
