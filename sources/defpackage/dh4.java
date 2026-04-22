package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dh4 extends p23 {
    public LinkedList d;
    public sn1 e;

    @Override // defpackage.p23
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.p23
    public final int c(int i) {
        return ((fh4) this.d.get(i)).b;
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        LinkedList linkedList = this.d;
        if (c(i) != 0) {
            ((xe3) o33Var).u.setText(((fh4) linkedList.get(i)).d);
        } else if (o33Var instanceof ox1) {
            ox1 ox1Var = (ox1) o33Var;
            ox1Var.v.setText(((fh4) linkedList.get(i)).d);
            ox1Var.u.setImageDrawable(((fh4) linkedList.get(i)).e);
            ox1Var.w.setOnTouchListener(new xh1(3, this, o33Var));
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.list_data_item, viewGroup, false);
            viewInflate.getClass();
            return new ox1(viewInflate);
        }
        if (i != 1) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.list_data_item, viewGroup, false);
            viewInflate2.getClass();
            return new ox1(viewInflate2);
        }
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.list_data_section_header, viewGroup, false);
        viewInflate3.getClass();
        xe3 xe3Var = new xe3(viewInflate3);
        View viewFindViewById = viewInflate3.findViewById(R.id.section_header);
        viewFindViewById.getClass();
        xe3Var.u = (TextView) viewFindViewById;
        return xe3Var;
    }

    public final void r(int i, int i2) {
        LinkedList linkedList = this.d;
        fh4 fh4Var = (fh4) linkedList.get(i);
        linkedList.remove(i);
        linkedList.add(i2, fh4Var);
        eh4 eh4Var = eh4.a;
        int i3 = 0;
        for (Object obj : linkedList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                ei4.A();
                throw null;
            }
            fh4 fh4Var2 = (fh4) obj;
            if (c(i3) == 1) {
                eh4Var = fh4Var2.c;
            } else if (i3 == i2) {
                fh4Var.getClass();
                eh4Var.getClass();
                fh4Var.c = eh4Var;
            }
            i3 = i4;
        }
        g(i, i2);
    }
}
