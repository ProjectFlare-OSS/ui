package ads_mobile_sdk;

import defpackage.bl4;
import defpackage.ki4;
import defpackage.zx4;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pk2 extends go {
    public static final int[] i = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    public final int d;
    public final go e;
    public final go f;
    public final int g;
    public final int h;

    public pk2(go goVar, go goVar2) {
        this.e = goVar;
        this.f = goVar2;
        int size = goVar.size();
        this.g = size;
        this.d = goVar2.size() + size;
        this.h = Math.max(goVar.a(), goVar2.a()) + 1;
    }

    public static go a(go goVar, go goVar2) {
        if (goVar2.size() == 0) {
            return goVar;
        }
        if (goVar.size() == 0) {
            return goVar2;
        }
        int size = goVar2.size() + goVar.size();
        go goVar3 = null;
        if (size < 128) {
            int size2 = goVar.size();
            int size3 = goVar2.size();
            int i2 = size2 + size3;
            byte[] bArr = new byte[i2];
            go.a(0, size2, goVar.size());
            go.a(0, size2, i2);
            if (size2 > 0) {
                goVar.a(0, 0, size2, bArr);
            }
            go.a(0, size3, goVar2.size());
            go.a(size2, i2, i2);
            if (size3 > 0) {
                goVar2.a(0, size2, size3, bArr);
            }
            try {
                return i2 == 0 ? go.b : new eo(bArr);
            } catch (sa1 e) {
                ki4.h("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
                return null;
            }
        }
        if (goVar instanceof pk2) {
            pk2 pk2Var = (pk2) goVar;
            if (goVar2.size() + pk2Var.f.size() < 128) {
                go goVar4 = pk2Var.f;
                int size4 = goVar4.size();
                int size5 = goVar2.size();
                int i3 = size4 + size5;
                byte[] bArr2 = new byte[i3];
                go.a(0, size4, goVar4.size());
                go.a(0, size4, i3);
                if (size4 > 0) {
                    goVar4.a(0, 0, size4, bArr2);
                }
                go.a(0, size5, goVar2.size());
                go.a(size4, i3, i3);
                if (size5 > 0) {
                    goVar2.a(0, size4, size5, bArr2);
                }
                try {
                    eo eoVar = i3 == 0 ? go.b : new eo(bArr2);
                    goVar3 = pk2Var.e;
                    return new pk2(goVar3, eoVar);
                } catch (sa1 e2) {
                    ki4.h("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e2);
                    return goVar3;
                }
            }
            if (pk2Var.e.a() > pk2Var.f.a() && pk2Var.h > goVar2.a()) {
                return new pk2(pk2Var.e, new pk2(pk2Var.f, goVar2));
            }
        }
        return size >= c(Math.max(goVar.a(), goVar2.a()) + 1) ? new pk2(goVar, goVar2) : new nk2().a(goVar, goVar2);
    }

    public static int c(int i2) {
        int[] iArr = i;
        if (i2 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i2];
    }

    @Override // ads_mobile_sdk.go
    public final boolean b(go goVar) {
        ok2 ok2Var = new ok2(this);
        bl4 bl4VarB = ok2Var.next();
        ok2 ok2Var2 = new ok2(goVar);
        bl4 bl4VarB2 = ok2Var2.next();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = bl4VarB.size() - i2;
            int size2 = bl4VarB2.size() - i3;
            int iMin = Math.min(size, size2);
            if (!(i2 == 0 ? bl4VarB.a(bl4VarB2, i3, iMin) : bl4VarB2.a(bl4VarB, i2, iMin))) {
                return false;
            }
            i4 += iMin;
            int i5 = this.d;
            if (i4 >= i5) {
                if (i4 == i5) {
                    return true;
                }
                ki4.i();
                return false;
            }
            if (iMin == size) {
                i2 = 0;
                bl4VarB = ok2Var.next();
            } else {
                i2 += iMin;
                bl4VarB = bl4VarB;
            }
            if (iMin == size2) {
                bl4VarB2 = ok2Var2.next();
                i3 = 0;
            } else {
                i3 += iMin;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mk2(this);
    }

    @Override // ads_mobile_sdk.go
    public final int size() {
        return this.d;
    }

    @Override // ads_mobile_sdk.go
    public final byte b(int i2) {
        int i3 = this.g;
        if (i2 < i3) {
            return this.e.b(i2);
        }
        return this.f.b(i2 - i3);
    }

    @Override // ads_mobile_sdk.go
    public final boolean b() {
        return this.d >= c(this.h);
    }

    @Override // ads_mobile_sdk.go
    public final int b(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.g;
        if (i5 <= i6) {
            return this.e.b(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.f.b(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.f.b(this.e.b(i2, i3, i7), 0, i4 - i7);
    }

    @Override // ads_mobile_sdk.go
    public final go b(int i2, int i3) {
        int iA = go.a(i2, i3, this.d);
        if (iA == 0) {
            return go.b;
        }
        if (iA == this.d) {
            return this;
        }
        int i4 = this.g;
        if (i3 <= i4) {
            return this.e.a(i2, i3);
        }
        if (i2 >= i4) {
            return this.f.a(i2 - i4, i3 - i4);
        }
        go goVar = this.e;
        return new pk2(goVar.a(i2, goVar.size()), this.f.a(0, i3 - this.g));
    }

    @Override // ads_mobile_sdk.go
    public final void a(int i2, int i3, int i4, byte[] bArr) {
        int i5 = i2 + i4;
        int i6 = this.g;
        if (i5 <= i6) {
            this.e.a(i2, i3, i4, bArr);
        } else {
            if (i2 >= i6) {
                this.f.a(i2 - i6, i3, i4, bArr);
                return;
            }
            int i7 = i6 - i2;
            this.e.a(i2, i3, i7, bArr);
            this.f.a(0, i3 + i7, i4 - i7, bArr);
        }
    }

    @Override // ads_mobile_sdk.go
    public final int a() {
        return this.h;
    }

    @Override // ads_mobile_sdk.go
    public final go a(int i2, int i3) {
        return b(i2, i3);
    }

    @Override // ads_mobile_sdk.go
    public final void a(zx4 zx4Var) {
        this.e.a(zx4Var);
        this.f.a(zx4Var);
    }
}
