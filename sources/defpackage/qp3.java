package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qp3 implements Iterator {
    public String b;
    public final CharSequence c;
    public final um1 d;
    public final boolean e;
    public int g;
    public int a = 2;
    public int f = 0;

    public qp3(sp3 sp3Var, CharSequence charSequence) {
        this.d = sp3Var.a;
        this.e = sp3Var.b;
        this.g = sp3Var.d;
        this.c = charSequence;
    }

    public abstract int a(int i);

    public abstract int b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int iB;
        CharSequence charSequence;
        um1 um1Var;
        int i = this.a;
        if (i == 4) {
            ki4.i();
            return false;
        }
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return true;
        }
        if (iQ != 2) {
            this.a = 4;
            int i2 = this.f;
            while (true) {
                int i3 = this.f;
                if (i3 == -1) {
                    this.a = 3;
                    string = null;
                    break;
                }
                iB = b(i3);
                charSequence = this.c;
                if (iB == -1) {
                    iB = charSequence.length();
                    this.f = -1;
                } else {
                    this.f = a(iB);
                }
                int i4 = this.f;
                if (i4 == i2) {
                    int i5 = i4 + 1;
                    this.f = i5;
                    if (i5 > charSequence.length()) {
                        this.f = -1;
                    }
                } else {
                    while (true) {
                        um1Var = this.d;
                        if (i2 >= iB || !um1Var.s(charSequence.charAt(i2))) {
                            break;
                        }
                        i2++;
                    }
                    while (iB > i2 && um1Var.s(charSequence.charAt(iB - 1))) {
                        iB--;
                    }
                    if (!this.e || i2 != iB) {
                        break;
                    }
                    i2 = this.f;
                }
            }
            int i6 = this.g;
            if (i6 == 1) {
                iB = charSequence.length();
                this.f = -1;
                while (iB > i2 && um1Var.s(charSequence.charAt(iB - 1))) {
                    iB--;
                }
            } else {
                this.g = i6 - 1;
            }
            string = charSequence.subSequence(i2, iB).toString();
            this.b = string;
            if (this.a != 3) {
                this.a = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            tk3.h();
            return null;
        }
        this.a = 2;
        String str = this.b;
        this.b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
