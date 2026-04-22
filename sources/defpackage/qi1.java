package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.flexbox.FlexboxLayout;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qi1 extends p23 {
    public final ArrayList d;
    public final xg0 e;
    public final int f;

    public qi1(ArrayList arrayList, xg0 xg0Var, int i) {
        this.d = arrayList;
        this.e = xg0Var;
        this.f = i;
    }

    @Override // defpackage.p23
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.p23
    public final int c(int i) {
        return ((si1) this.d.get(i)).a;
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        if (o33Var instanceof ui1) {
            Object obj = this.d.get(i);
            obj.getClass();
            si1 si1Var = (si1) obj;
            ui1 ui1Var = (ui1) o33Var;
            View view = ui1Var.a;
            Context context = view.getContext();
            FlexboxLayout flexboxLayout = ui1Var.v;
            flexboxLayout.removeAllViews();
            AppCompatTextView appCompatTextView = ui1Var.u;
            appCompatTextView.setText(si1Var.b);
            int i2 = this.f;
            appCompatTextView.setTextColor(i2);
            context.getClass();
            int iO = d55.o(context, 40);
            int iO2 = d55.o(context, 10);
            int iO3 = d55.o(context, 6);
            n21 n21Var = new n21(new ViewGroup.LayoutParams(-2, iO));
            n21Var.a = 1;
            n21Var.b = 0.0f;
            n21Var.c = 1.0f;
            n21Var.d = -1;
            n21Var.e = -1.0f;
            n21Var.f = -1;
            n21Var.g = -1;
            n21Var.h = 16777215;
            n21Var.i = 16777215;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            colorStateListValueOf.getClass();
            for (int i3 : si1Var.c) {
                AppCompatImageView appCompatImageView = new AppCompatImageView(view.getContext());
                appCompatImageView.setImageResource(i3);
                appCompatImageView.setPadding(iO3, iO2, iO3, iO2);
                appCompatImageView.setImageTintList(colorStateListValueOf);
                flexboxLayout.addView(appCompatImageView, n21Var);
            }
            o33Var.a.setOnClickListener(new o4(11, this, si1Var));
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) throws Exception {
        if (i == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.icon_styles_recyclerview_item_compact, viewGroup, false);
            viewInflate.getClass();
            return new ui1(viewInflate);
        }
        if (i != 2) {
            throw new Exception("This should never happen");
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.icon_styles_recyclerview_item_full, viewGroup, false);
        viewInflate2.getClass();
        return new ui1(viewInflate2);
    }
}
