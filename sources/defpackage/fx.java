package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fx extends t1 {
    public final /* synthetic */ int c = 1;
    public final Object d;

    public fx(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    tk3.h();
                } else {
                    int i2 = this.a;
                    this.a = i2 + 1;
                }
                break;
            default:
                if (!hasNext()) {
                    tk3.h();
                } else {
                    this.a++;
                }
                break;
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                if (!hasPrevious()) {
                    tk3.h();
                } else {
                    int i2 = this.a - 1;
                    this.a = i2;
                }
                break;
            default:
                if (!hasPrevious()) {
                    tk3.h();
                } else {
                    this.a--;
                }
                break;
        }
        return null;
    }

    public fx(int i, Object obj) {
        super(i, 1);
        this.d = obj;
    }
}
