package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z95 implements Iterator {
    public String a;
    public final String c;
    public int b = 2;
    public int d = 0;
    public int e = Integer.MAX_VALUE;

    public z95(String str) {
        this.c = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2 = this.b;
        if (i2 == 4) {
            ki4.i();
            return false;
        }
        int i3 = i2 - 1;
        String string = null;
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            return true;
        }
        if (i3 != 2) {
            this.b = 4;
            int i4 = this.d;
            while (true) {
                int length = this.d;
                if (length == -1) {
                    this.b = 3;
                    break;
                }
                String str = this.c;
                int length2 = str.length();
                nl1.R(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (str.charAt(length) == ',') {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = str.length();
                    this.d = -1;
                    i = -1;
                } else {
                    i = length + 1;
                    this.d = i;
                }
                if (i == i4) {
                    int i5 = i + 1;
                    this.d = i5;
                    if (i5 > str.length()) {
                        this.d = -1;
                    }
                } else {
                    if (i4 < length) {
                        str.charAt(i4);
                    }
                    if (i4 < length) {
                        str.charAt(length - 1);
                    }
                    int i6 = this.e;
                    if (i6 == 1) {
                        length = str.length();
                        this.d = -1;
                        if (length > i4) {
                            str.charAt(length - 1);
                        }
                    } else {
                        this.e = i6 - 1;
                    }
                    string = str.subSequence(i4, length).toString();
                }
            }
            this.a = string;
            if (this.b != 3) {
                this.b = 1;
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
        this.b = 2;
        String str = this.a;
        this.a = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
