package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ie implements View.OnDragListener, qq0 {
    public final sq0 a;
    public final am b;
    public final he c;

    public ie() {
        sq0 sq0Var = new sq0();
        sq0Var.r = 0L;
        this.a = sq0Var;
        this.b = new am(0);
        this.c = new he(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        wa1 wa1Var = new wa1(17, dragEvent);
        int action = dragEvent.getAction();
        z24 z24Var = z24.a;
        am amVar = this.b;
        sq0 sq0Var = this.a;
        switch (action) {
            case 1:
                r33 r33Var = new r33();
                eb ebVar = new eb(wa1Var, sq0Var, r33Var);
                if (ebVar.invoke(sq0Var) == z24Var) {
                    um1.y(sq0Var, ebVar);
                }
                boolean z = r33Var.a;
                amVar.getClass();
                tl tlVar = new tl(amVar);
                while (tlVar.hasNext()) {
                    ((sq0) tlVar.next()).d0();
                }
                break;
            case 2:
                sq0Var.c0(wa1Var);
                break;
            case 4:
                eb ebVar2 = new eb(9, wa1Var);
                if (ebVar2.invoke(sq0Var) == z24Var) {
                    um1.y(sq0Var, ebVar2);
                }
                amVar.clear();
                break;
            case 5:
                sq0Var.a0();
                break;
            case 6:
                sq0Var.b0();
                break;
        }
        return false;
    }
}
