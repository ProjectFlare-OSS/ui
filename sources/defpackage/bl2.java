package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bl2 extends jw {
    public int p;
    public int r;
    public int t;
    public zk2[] o = new zk2[16];
    public int[] q = new int[16];
    public Object[] s = new Object[16];

    public final void G() {
        this.p = 0;
        this.r = 0;
        Arrays.fill(this.s, 0, this.t, (Object) null);
        this.t = 0;
    }

    public final void H(il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        if (J()) {
            y40 y40Var = new y40(this);
            bl2 bl2Var = (bl2) y40Var.e;
            while (true) {
                zk2 zk2Var = bl2Var.o[y40Var.b];
                pb pbVarB = zk2Var.b(y40Var);
                il ilVar2 = ilVar;
                rn3 rn3Var2 = rn3Var;
                x43 x43Var2 = x43Var;
                al2 al2Var2 = al2Var;
                try {
                    zk2Var.a(y40Var, ilVar2, rn3Var2, x43Var2, al2Var2);
                    int i = y40Var.b;
                    int i2 = bl2Var.p;
                    if (i < i2) {
                        zk2 zk2Var2 = bl2Var.o[i];
                        y40Var.c += zk2Var2.a;
                        y40Var.d += zk2Var2.b;
                        int i3 = i + 1;
                        y40Var.b = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        ilVar = ilVar2;
                        rn3Var = rn3Var2;
                        x43Var = x43Var2;
                        al2Var = al2Var2;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        G();
    }

    public final boolean I() {
        return this.p == 0;
    }

    public final boolean J() {
        return this.p != 0;
    }

    public final void K(zk2 zk2Var) {
        int i = this.p;
        zk2[] zk2VarArr = this.o;
        int length = zk2VarArr.length;
        int i2 = UserMetadata.MAX_ATTRIBUTE_SIZE;
        if (i == length) {
            zk2[] zk2VarArr2 = new zk2[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(zk2VarArr, 0, zk2VarArr2, 0, i);
            this.o = zk2VarArr2;
        }
        int i3 = this.r;
        int i4 = zk2Var.a;
        int i5 = zk2Var.b;
        int i6 = i3 + i4;
        int[] iArr = this.q;
        int length2 = iArr.length;
        if (i6 > length2) {
            int i7 = (length2 > 1024 ? 1024 : length2) + length2;
            if (i7 >= i6) {
                i6 = i7;
            }
            int[] iArr2 = new int[i6];
            bm.W(0, 0, length2, iArr, iArr2);
            this.q = iArr2;
        }
        int i8 = this.t + i5;
        Object[] objArr = this.s;
        int length3 = objArr.length;
        if (i8 > length3) {
            if (length3 <= 1024) {
                i2 = length3;
            }
            int i9 = i2 + length3;
            if (i9 >= i8) {
                i8 = i9;
            }
            Object[] objArr2 = new Object[i8];
            System.arraycopy(objArr, 0, objArr2, 0, length3);
            this.s = objArr2;
        }
        zk2[] zk2VarArr3 = this.o;
        int i10 = this.p;
        this.p = i10 + 1;
        zk2VarArr3[i10] = zk2Var;
        this.r += zk2Var.a;
        this.t += i5;
    }
}
