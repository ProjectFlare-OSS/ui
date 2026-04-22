package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v72 extends BaseAdapter {
    public final y72 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public v72(y72 y72Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = y72Var;
        this.f = i;
        a();
    }

    public final void a() {
        y72 y72Var = this.a;
        b82 b82Var = y72Var.v;
        if (b82Var != null) {
            y72Var.i();
            ArrayList arrayList = y72Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((b82) arrayList.get(i)) == b82Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b82 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.d;
        y72 y72Var = this.a;
        if (z) {
            y72Var.i();
            arrayListL = y72Var.j;
        } else {
            arrayListL = y72Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (b82) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.d;
        y72 y72Var = this.a;
        if (z) {
            y72Var.i();
            arrayListL = y72Var.j;
        } else {
            arrayListL = y72Var.l();
        }
        return this.b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        p82 p82Var = (p82) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        p82Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
