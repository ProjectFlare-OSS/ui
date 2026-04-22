package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i45 implements Iterator {
    public final /* synthetic */ int a;
    public int b = 0;
    public final /* synthetic */ Object c;

    public /* synthetic */ i45(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < ((m45) this.c).a.length()) {
                }
                break;
            case 1:
                if (this.b < ((m45) this.c).a.length()) {
                }
                break;
            default:
                if (this.b < ((a35) this.c).t()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                String str = ((m45) obj).a;
                int i2 = this.b;
                if (i2 < str.length()) {
                    this.b = i2 + 1;
                    return new m45(String.valueOf(i2));
                }
                tk3.h();
                return null;
            case 1:
                m45 m45Var = (m45) obj;
                String str2 = m45Var.a;
                int i3 = this.b;
                if (i3 < str2.length()) {
                    this.b = i3 + 1;
                    return new m45(String.valueOf(m45Var.a.charAt(i3)));
                }
                tk3.h();
                return null;
            default:
                a35 a35Var = (a35) obj;
                int i4 = this.b;
                int iT = a35Var.t();
                int i5 = this.b;
                if (i4 < iT) {
                    this.b = i5 + 1;
                    return a35Var.u(i5);
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 21);
                sb.append("Out of bounds index: ");
                sb.append(i5);
                throw new NoSuchElementException(sb.toString());
        }
    }
}
