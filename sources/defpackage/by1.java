package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class by1 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ cy1 b;

    public by1(cy1 cy1Var) {
        this.b = cy1Var;
        a();
    }

    public final void a() {
        y72 y72Var = this.b.c;
        b82 b82Var = y72Var.v;
        if (b82Var != null) {
            y72Var.i();
            ArrayList arrayList = y72Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((b82) arrayList.get(i)) == b82Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b82 getItem(int i) {
        cy1 cy1Var = this.b;
        y72 y72Var = cy1Var.c;
        y72Var.i();
        ArrayList arrayList = y72Var.j;
        cy1Var.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (b82) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        cy1 cy1Var = this.b;
        y72 y72Var = cy1Var.c;
        y72Var.i();
        int size = y72Var.j.size();
        cy1Var.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((p82) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
