package defpackage;

import android.view.ViewStructure;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lu2 extends nt1 implements g91 {
    public final /* synthetic */ ViewStructure i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu2(ViewStructure viewStructure) {
        super(4);
        this.i = viewStructure;
    }

    @Override // defpackage.g91
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue() - iIntValue2;
        this.i.setDimens(iIntValue, iIntValue2, 0, 0, iIntValue3 - iIntValue, iIntValue4);
        return y44.a;
    }
}
