package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.R;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pk extends p23 {
    public final /* synthetic */ int d = 0;
    public final LinkedList e;
    public final LinkedList f;
    public final Object g;

    public pk(LinkedList linkedList, b93 b93Var, byte b) {
        linkedList.getClass();
        this.e = linkedList;
        this.g = b93Var;
        this.f = new LinkedList();
        this.f = r(linkedList);
    }

    public static LinkedList r(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            fq2 fq2Var = (fq2) it.next();
            linkedList2.add(new fq2(fq2Var.a, fq2Var.b, fq2Var.c, new LinkedList(fq2Var.d), fq2Var.e));
        }
        return linkedList2;
    }

    @Override // defpackage.p23
    public final int a() {
        switch (this.d) {
        }
        return this.e.size();
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        int i2 = this.d;
        Object obj = this.g;
        LinkedList linkedList = this.e;
        switch (i2) {
            case 0:
                if (o33Var instanceof qk) {
                    Object obj2 = linkedList.get(i);
                    obj2.getClass();
                    y yVar = (y) obj2;
                    qk qkVar = (qk) o33Var;
                    qkVar.v.setText(yVar.b);
                    qkVar.u.setImageDrawable(yVar.c);
                    b93 b93Var = (b93) obj;
                    b93Var.getClass();
                    qkVar.a.setOnClickListener(new o4(2, b93Var, yVar));
                    break;
                }
                break;
            default:
                if (o33Var instanceof gq2) {
                    Object obj3 = linkedList.get(i);
                    obj3.getClass();
                    fq2 fq2Var = (fq2) obj3;
                    gq2 gq2Var = (gq2) o33Var;
                    gq2Var.x.setText(fq2Var.b);
                    gq2Var.w.setImageDrawable(fq2Var.c);
                    gq2Var.y.setText(String.valueOf(fq2Var.d.size()));
                    b93 b93Var2 = (b93) obj;
                    b93Var2.getClass();
                    RecyclerView recyclerView = gq2Var.z;
                    gq2Var.a.getContext();
                    recyclerView.setLayoutManager(new LinearLayoutManager(false));
                    recyclerView.setAdapter(new nk(fq2Var.d, b93Var2));
                    gq2Var.u.setOnClickListener(new o4(13, gq2Var, fq2Var));
                    if (!fq2Var.e) {
                        gq2Var.s(fq2Var, false);
                    } else {
                        gq2Var.t(fq2Var, false);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        switch (this.d) {
            case 0:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_left_app_icon_item, viewGroup, false);
                viewInflate.getClass();
                qk qkVar = new qk(viewInflate);
                View viewFindViewById = viewInflate.findViewById(R.id.icon);
                viewFindViewById.getClass();
                qkVar.u = (AppCompatImageView) viewFindViewById;
                View viewFindViewById2 = viewInflate.findViewById(R.id.text);
                viewFindViewById2.getClass();
                qkVar.v = (TextView) viewFindViewById2;
                View viewFindViewById3 = viewInflate.findViewById(R.id.summary);
                viewFindViewById3.getClass();
                return qkVar;
            default:
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recyclerview_dropdown_parent, viewGroup, false);
                viewInflate2.getClass();
                gq2 gq2Var = new gq2(viewInflate2);
                View viewFindViewById4 = viewInflate2.findViewById(R.id.parent_header);
                viewFindViewById4.getClass();
                gq2Var.u = (ConstraintLayout) viewFindViewById4;
                View viewFindViewById5 = viewInflate2.findViewById(R.id.expand_arrow);
                viewFindViewById5.getClass();
                gq2Var.v = (ImageView) viewFindViewById5;
                View viewFindViewById6 = viewInflate2.findViewById(R.id.icon);
                viewFindViewById6.getClass();
                gq2Var.w = (ImageView) viewFindViewById6;
                View viewFindViewById7 = viewInflate2.findViewById(R.id.text);
                viewFindViewById7.getClass();
                gq2Var.x = (TextView) viewFindViewById7;
                View viewFindViewById8 = viewInflate2.findViewById(R.id.num_children);
                viewFindViewById8.getClass();
                gq2Var.y = (TextView) viewFindViewById8;
                View viewFindViewById9 = viewInflate2.findViewById(R.id.children_recyclerview);
                viewFindViewById9.getClass();
                gq2Var.z = (RecyclerView) viewFindViewById9;
                return gq2Var;
        }
    }

    public pk(LinkedList linkedList, b93 b93Var) {
        this.e = linkedList;
        this.g = b93Var;
        this.f = new LinkedList(linkedList);
    }
}
