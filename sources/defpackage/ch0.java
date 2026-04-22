package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ch0 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public bh0 e;
    public un f;
    public dh0 g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                bh0 bh0Var = this.e;
                if (bh0Var != null) {
                    cursor2.unregisterContentObserver(bh0Var);
                }
                un unVar = this.f;
                if (unVar != null) {
                    cursor2.unregisterDataSetObserver(unVar);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                bh0 bh0Var2 = this.e;
                if (bh0Var2 != null) {
                    cursor.registerContentObserver(bh0Var2);
                }
                un unVar2 = this.f;
                if (unVar2 != null) {
                    cursor.registerDataSetObserver(unVar2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            return null;
        }
        this.c.moveToPosition(i);
        if (view == null) {
            gu3 gu3Var = (gu3) this;
            view = gu3Var.j.inflate(gu3Var.i, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.g == null) {
            dh0 dh0Var = new dh0();
            dh0Var.a = this;
            this.g = dh0Var;
        }
        return this.g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null && cursor.moveToPosition(i)) {
            return this.c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            xw.p("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            xw.p(pk4.k(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            gu3 gu3Var = (gu3) this;
            view = gu3Var.j.inflate(gu3Var.h, viewGroup, false);
            view.setTag(new fu3(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(gu3Var.o);
        }
        a(view, this.c);
        return view;
    }
}
