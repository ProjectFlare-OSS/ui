package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mn3 extends p23 {
    public LinkedList d;
    public sn1 e;

    @Override // defpackage.p23
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.p23
    public final int c(int i) {
        return ((ln3) this.d.get(i)).b;
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        LinkedList linkedList = this.d;
        if (c(i) != 0) {
            ((ye3) o33Var).u.setText(((ln3) linkedList.get(i)).d);
        } else if (o33Var instanceof px1) {
            px1 px1Var = (px1) o33Var;
            px1Var.v.setText(((ln3) linkedList.get(i)).d);
            px1Var.u.setImageDrawable(((ln3) linkedList.get(i)).e);
            px1Var.w.setOnTouchListener(new xh1(2, this, o33Var));
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        if (i == 0) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_data_item, viewGroup, false);
            viewInflate.getClass();
            return new px1(viewInflate);
        }
        if (i != 1) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_data_item, viewGroup, false);
            viewInflate2.getClass();
            return new px1(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_data_section_header, viewGroup, false);
        viewInflate3.getClass();
        ye3 ye3Var = new ye3(viewInflate3);
        View viewFindViewById = viewInflate3.findViewById(R.id.section_header);
        viewFindViewById.getClass();
        ye3Var.u = (TextView) viewFindViewById;
        return ye3Var;
    }

    public final void r(int i, int i2) {
        LinkedList linkedList = this.d;
        ln3 ln3Var = (ln3) linkedList.get(i);
        linkedList.remove(i);
        linkedList.add(i2, ln3Var);
        dn3 dn3Var = dn3.a;
        int i3 = 0;
        for (Object obj : linkedList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                ei4.A();
                throw null;
            }
            ln3 ln3Var2 = (ln3) obj;
            if (c(i3) == 1) {
                dn3Var = ln3Var2.c;
            } else if (i3 == i2) {
                ln3Var.getClass();
                dn3Var.getClass();
                ln3Var.c = dn3Var;
            }
            i3 = i4;
        }
        g(i, i2);
    }
}
