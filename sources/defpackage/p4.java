package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p4 extends p23 {
    public final ArrayList d;
    public final ye2 e;
    public final int f;
    public boolean g;

    public p4(ArrayList arrayList, ye2 ye2Var, int i) {
        ye2Var.getClass();
        this.d = arrayList;
        this.e = ye2Var;
        this.f = i;
    }

    @Override // defpackage.p23
    public final int a() {
        return this.d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        View view = o33Var.a;
        if (o33Var instanceof r4) {
            Context context = view.getContext();
            Object obj = this.d.get(i);
            obj.getClass();
            q4 q4Var = (q4) obj;
            int i2 = 0;
            ((sl2) view).setIsLocked(!this.g && q4Var.e);
            r4 r4Var = (r4) o33Var;
            AppCompatImageView appCompatImageView = r4Var.u;
            r4Var.v.setText(context.getString(q4Var.b));
            appCompatImageView.setImageResource(q4Var.c);
            appCompatImageView.setImageTintList(q4Var.a == 19 ? null : ColorStateList.valueOf(this.f));
            View view2 = r4Var.a;
            TextView textView = r4Var.w;
            int i3 = Build.VERSION.SDK_INT;
            int i4 = q4Var.d;
            boolean z = i3 >= i4;
            view2.setEnabled(z);
            if (z) {
                view2.setAlpha(1.0f);
                textView.setVisibility(8);
                textView.setText("");
            } else {
                view2.setAlpha(0.5f);
                textView.setVisibility(0);
                textView.setText("Android " + (i4 != 24 ? i4 != 25 ? i4 != 28 ? "10" : "9" : "7.1" : "7") + "+");
            }
            view.setOnClickListener(new o4(i2, this, q4Var));
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_left_icon_item, viewGroup, false);
        viewInflate.getClass();
        r4 r4Var = new r4(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.icon);
        viewFindViewById.getClass();
        r4Var.u = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.text);
        viewFindViewById2.getClass();
        r4Var.v = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.summary);
        viewFindViewById3.getClass();
        r4Var.w = (TextView) viewFindViewById3;
        return r4Var;
    }
}
