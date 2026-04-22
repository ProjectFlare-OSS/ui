package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bf3 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public bf3 f;
    public bf3 g;

    public bf3(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    public final bf3 a() {
        bf3 bf3Var = this.f;
        if (bf3Var == this) {
            bf3Var = null;
        }
        bf3 bf3Var2 = this.g;
        bf3Var2.getClass();
        bf3Var2.f = this.f;
        bf3 bf3Var3 = this.f;
        bf3Var3.getClass();
        bf3Var3.g = this.g;
        this.f = null;
        this.g = null;
        return bf3Var;
    }

    public final void b(bf3 bf3Var) {
        bf3Var.getClass();
        bf3Var.g = this;
        bf3Var.f = this.f;
        bf3 bf3Var2 = this.f;
        bf3Var2.getClass();
        bf3Var2.g = bf3Var;
        this.f = bf3Var;
    }

    public final bf3 c() {
        this.d = true;
        return new bf3(this.a, this.b, this.c, true);
    }

    public final void d(bf3 bf3Var, int i) {
        bf3Var.getClass();
        byte[] bArr = bf3Var.a;
        if (!bf3Var.e) {
            xw.p("only owner can write");
            return;
        }
        int i2 = bf3Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (bf3Var.d) {
                m23.h();
                return;
            }
            int i4 = bf3Var.b;
            if (i3 - i4 > 8192) {
                m23.h();
                return;
            } else {
                bm.Y(bArr, 0, bArr, i4, i2);
                bf3Var.c -= bf3Var.b;
                bf3Var.b = 0;
            }
        }
        int i5 = bf3Var.c;
        int i6 = this.b;
        bm.Y(this.a, i5, bArr, i6, i6 + i);
        bf3Var.c += i;
        this.b += i;
    }

    public bf3() {
        this.a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        this.e = true;
        this.d = false;
    }
}
