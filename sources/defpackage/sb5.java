package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sb5 extends rb5 {
    public final byte[] c;

    public sb5(byte[] bArr) {
        bArr.getClass();
        this.c = bArr;
    }

    @Override // defpackage.rb5
    public final byte b(int i) {
        return this.c[i];
    }

    @Override // defpackage.rb5
    public final byte c(int i) {
        return this.c[i];
    }

    @Override // defpackage.rb5
    public final int d(int i, int i2) {
        return wd5.a(i, this.c, 0, i2);
    }

    @Override // defpackage.rb5
    public final int e() {
        return this.c.length;
    }

    @Override // defpackage.rb5
    public final rb5 k(int i, int i2) {
        byte[] bArr = this.c;
        int iQ = rb5.q(0, i2, bArr.length);
        return iQ == 0 ? rb5.b : new lb5(bArr, 0, iQ);
    }

    @Override // defpackage.rb5
    public final void o(yb5 yb5Var) {
        byte[] bArr = this.c;
        yb5Var.b(bArr, 0, bArr.length);
    }

    @Override // defpackage.rb5
    public final boolean p(rb5 rb5Var) {
        boolean z = rb5Var instanceof sb5;
        byte[] bArr = this.c;
        if (z) {
            return Arrays.equals(bArr, ((sb5) rb5Var).c);
        }
        boolean z2 = rb5Var instanceof lb5;
        if (!z2) {
            return rb5Var.p(this);
        }
        lb5 lb5Var = (lb5) rb5Var;
        int i = lb5Var.e;
        int length = bArr.length;
        if (length <= i) {
            if (length <= i) {
                return z ? rb5.s(bArr, 0, ((sb5) rb5Var).c, 0, length) : z2 ? rb5.s(bArr, 0, lb5Var.c, lb5Var.d, length) : rb5Var.k(0, length).equals(k(0, length));
            }
            xw.l(pk4.j(length, i, "Ran off end of other: 0, ", ", "));
            return false;
        }
        throw new IllegalArgumentException("Length too large: " + length + length);
    }
}
