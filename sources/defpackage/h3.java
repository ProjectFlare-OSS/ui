package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h3 extends f3 {
    public static h3 d;
    public static final q63 e = q63.b;
    public static final q63 f = q63.a;
    public static h3 g;
    public final /* synthetic */ int c = 1;

    @Override // defpackage.f3
    public final int[] f(int i) {
        switch (this.c) {
            case 0:
                if (j().length() <= 0 || i >= j().length()) {
                    return null;
                }
                if (i < 0) {
                    um1.w("layoutResult");
                    throw null;
                }
                um1.w("layoutResult");
                throw null;
            default:
                int length = j().length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (i < length && j().charAt(i) == '\n' && (j().charAt(i) == '\n' || (i != 0 && j().charAt(i - 1) != '\n'))) {
                    i++;
                }
                if (i >= length) {
                    return null;
                }
                int i2 = i + 1;
                while (i2 < length && !o(i2)) {
                    i2++;
                }
                return i(i, i2);
        }
    }

    @Override // defpackage.f3
    public final int[] l(int i) {
        switch (this.c) {
            case 0:
                if (j().length() <= 0 || i <= 0) {
                    return null;
                }
                if (i > j().length()) {
                    um1.w("layoutResult");
                    throw null;
                }
                um1.w("layoutResult");
                throw null;
            default:
                int length = j().length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                while (i > 0 && j().charAt(i - 1) == '\n' && !o(i)) {
                    i--;
                }
                if (i <= 0) {
                    return null;
                }
                int i2 = i - 1;
                while (i2 > 0 && (j().charAt(i2) == '\n' || (i2 != 0 && j().charAt(i2 - 1) != '\n'))) {
                    i2--;
                }
                return i(i2, i);
        }
    }

    public int n(int i, q63 q63Var) {
        um1.w("layoutResult");
        throw null;
    }

    public boolean o(int i) {
        if (i <= 0 || j().charAt(i - 1) == '\n') {
            return false;
        }
        return i == j().length() || j().charAt(i) == '\n';
    }
}
