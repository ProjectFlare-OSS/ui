package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lb5 extends rb5 {
    public final byte[] c;
    public final int d;
    public final int e;

    public lb5(byte[] bArr, int i, int i2) {
        rb5.q(i, i + i2, bArr.length);
        this.c = bArr;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.rb5
    public final byte b(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(pk4.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(pk4.j(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.rb5
    public final byte c(int i) {
        return this.c[this.d + i];
    }

    @Override // defpackage.rb5
    public final int d(int i, int i2) {
        return wd5.a(i, this.c, this.d, i2);
    }

    @Override // defpackage.rb5
    public final int e() {
        return this.e;
    }

    @Override // defpackage.rb5
    public final rb5 k(int i, int i2) {
        int iQ = rb5.q(i, i2, this.e);
        if (iQ == 0) {
            return rb5.b;
        }
        return new lb5(this.c, this.d + i, iQ);
    }

    @Override // defpackage.rb5
    public final void o(yb5 yb5Var) {
        yb5Var.b(this.c, this.d, this.e);
    }

    @Override // defpackage.rb5
    public final boolean p(rb5 rb5Var) {
        boolean z = rb5Var instanceof sb5;
        if (!z && !(rb5Var instanceof lb5)) {
            return rb5Var.p(this);
        }
        int iE = rb5Var.e();
        int i = this.e;
        if (i > iE) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > rb5Var.e()) {
            xw.l(pk4.j(i, rb5Var.e(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        byte[] bArr = this.c;
        int i2 = this.d;
        if (z) {
            return rb5.s(bArr, i2, ((sb5) rb5Var).c, 0, i);
        }
        if (!(rb5Var instanceof lb5)) {
            return rb5Var.k(0, i).equals(k(i2, i + i2));
        }
        lb5 lb5Var = (lb5) rb5Var;
        return rb5.s(bArr, i2, lb5Var.c, lb5Var.d, i);
    }
}
