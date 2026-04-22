package defpackage;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g60 extends BaseAdapter {
    public final te2 a;
    public final int[] b;
    public int c;
    public final int d;

    public g60(te2 te2Var, int[] iArr, int i, int i2) {
        this.a = te2Var;
        this.b = iArr;
        this.c = i;
        this.d = i2;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return Integer.valueOf(this.b[i]);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        f60 f60Var;
        View view2;
        if (view == null) {
            f60Var = new f60(this, viewGroup.getContext());
            view2 = f60Var.a;
        } else {
            f60Var = (f60) view.getTag();
            view2 = view;
        }
        g60 g60Var = f60Var.e;
        int[] iArr = g60Var.b;
        int i2 = iArr[i];
        int iAlpha = Color.alpha(i2);
        ColorPanelView colorPanelView = f60Var.b;
        colorPanelView.setColor(i2);
        ImageView imageView = f60Var.c;
        int i3 = 0;
        imageView.setImageResource(g60Var.c == i ? R.drawable.cpv_preset_checked : 0);
        if (iAlpha != 255) {
            if (iAlpha <= 165) {
                colorPanelView.setBorderColor(i2 | (-16777216));
                imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
            } else {
                colorPanelView.setBorderColor(f60Var.d);
                imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
            }
        } else if (i != g60Var.c || x60.c(iArr[i]) < 0.65d) {
            imageView.setColorFilter((ColorFilter) null);
        } else {
            imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        colorPanelView.setOnClickListener(new d60(f60Var, i));
        colorPanelView.setOnLongClickListener(new e60(i3, f60Var));
        return view2;
    }
}
