package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class op3 extends qp3 {
    public final /* synthetic */ vm2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op3(vm2 vm2Var, sp3 sp3Var, CharSequence charSequence) {
        super(sp3Var, charSequence);
        this.h = vm2Var;
    }

    @Override // defpackage.qp3
    public final int a(int i) {
        return i + 1;
    }

    @Override // defpackage.qp3
    public final int b(int i) {
        z10 z10Var = (z10) this.h.b;
        CharSequence charSequence = this.c;
        int length = charSequence.length();
        mk5.r(i, length);
        while (i < length) {
            if (z10Var.s(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
