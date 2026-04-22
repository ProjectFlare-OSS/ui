package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn0 implements hg3 {
    public final CharSequence a;
    public final int b;
    public final e91 c;

    public sn0(CharSequence charSequence, int i, e91 e91Var) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = e91Var;
    }

    @Override // defpackage.hg3
    public final Iterator iterator() {
        return new rn0(this);
    }
}
