package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rp1 implements ug2 {
    public final /* synthetic */ int a;

    public /* synthetic */ rp1(int i) {
        this.a = i;
    }

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new lw0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                vg2 vg2Var = (vg2) obj2;
                vg2Var.a(uy2.g, entry.getKey());
                vg2Var.a(uy2.h, entry.getValue());
                return;
            default:
                throw new lw0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
