package defpackage;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g3 extends f3 {
    public static g3 e;
    public static g3 f;
    public static g3 g;
    public static final q63 h = q63.b;
    public static final q63 i = q63.a;
    public final /* synthetic */ int c;
    public Object d;

    @Override // defpackage.f3
    public final int[] f(int i2) {
        switch (this.c) {
            case 0:
                int length = j().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        um1.w("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            um1.w("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return i(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        um1.w("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (j().length() <= 0 || i2 >= j().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!q(i2) && (!q(i2) || (i2 != 0 && q(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        um1.w("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    um1.w("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !p(iFollowing2)) {
                    return null;
                }
                return i(i2, iFollowing2);
            default:
                if (j().length() > 0 && i2 < j().length()) {
                    try {
                        of3 of3Var = (of3) this.d;
                        if (of3Var == null) {
                            um1.w("node");
                            throw null;
                        }
                        f23 f23VarG = of3Var.g();
                        Math.round(f23VarG.d - f23VarG.b);
                        um1.w("layoutResult");
                        throw null;
                    } catch (IllegalStateException unused) {
                    }
                }
                return null;
        }
    }

    @Override // defpackage.f3
    public final int[] l(int i2) {
        switch (this.c) {
            case 0:
                int length = j().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        um1.w("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            um1.w("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return i(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        um1.w("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = j().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !q(i2 - 1) && !p(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        um1.w("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    um1.w("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !q(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !q(iPreceding2 - 1)) {
                    return i(iPreceding2, i2);
                }
                return null;
            default:
                if (j().length() > 0 && i2 > 0) {
                    try {
                        of3 of3Var = (of3) this.d;
                        if (of3Var == null) {
                            um1.w("node");
                            throw null;
                        }
                        f23 f23VarG = of3Var.g();
                        Math.round(f23VarG.d - f23VarG.b);
                        j();
                        um1.w("layoutResult");
                        throw null;
                    } catch (IllegalStateException unused) {
                    }
                }
                return null;
        }
    }

    public int n(int i2, q63 q63Var) {
        um1.w("layoutResult");
        throw null;
    }

    public void o(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    um1.w("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    um1.w("impl");
                    throw null;
                }
        }
    }

    public boolean p(int i2) {
        if (i2 <= 0 || !q(i2 - 1)) {
            return false;
        }
        return i2 == j().length() || !q(i2);
    }

    public boolean q(int i2) {
        if (i2 < 0 || i2 >= j().length()) {
            return false;
        }
        return Character.isLetterOrDigit(j().codePointAt(i2));
    }
}
