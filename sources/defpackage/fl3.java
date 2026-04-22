package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.shortcuts.ShortcutItemView;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl3 extends p23 {
    public final cl3 d;
    public boolean e = false;
    public dl3 f = null;

    public fl3(cl3 cl3Var) {
        this.d = cl3Var;
    }

    @Override // defpackage.p23
    public final int a() {
        return this.d.a.size();
    }

    @Override // defpackage.p23
    public final int c(int i) {
        return ((zk3) this.d.a.get(i)).f();
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        if (o33Var instanceof al3) {
            cl3 cl3Var = this.d;
            Object obj = cl3Var.a.get(i);
            obj.getClass();
            zk3 zk3Var = (zk3) obj;
            View view = o33Var.a;
            view.getClass();
            ShortcutItemView shortcutItemView = (ShortcutItemView) view;
            CustomShortcutView customShortcut = shortcutItemView.getCustomShortcut();
            oh0 oh0VarA = zk3Var.a();
            ut3 ut3Var = cl3Var.g;
            customShortcut.getClass();
            ut3Var.getClass();
            customShortcut.d = oh0VarA;
            customShortcut.d(ut3Var);
            el3 el3Var = cl3Var.j;
            if (el3Var != null) {
                el3Var.h((al3) o33Var);
            }
            shortcutItemView.getLayoutParams().width = cl3Var.b;
            shortcutItemView.getLayoutParams().height = cl3Var.b;
            int iF = zk3Var.f();
            int i2 = cl3Var.f;
            if (iF == -1) {
                t83.D(shortcutItemView, Build.VERSION.SDK_INT >= 26 ? Color.argb(0.5f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb(127, Color.red(i2), Color.green(i2), Color.blue(i2)), 0.0f);
            } else {
                t83.D(shortcutItemView, i2, cl3Var.k);
            }
            float f = cl3Var.b / 2.0f;
            float f2 = cl3Var.d;
            if (f2 < f) {
                f = f2;
            }
            shortcutItemView.setRadius(f);
            shortcutItemView.setImageColor(ei4.s(4, 5, 20, 19).contains(Integer.valueOf(zk3Var.f())) ? null : ColorStateList.valueOf(cl3Var.e));
            shortcutItemView.setImagePadding((int) (cl3Var.b * 0.28f));
            if (cl3Var.i == null) {
                shortcutItemView.getCustomShortcut().setShortcutClickListener(cl3Var.h);
            } else {
                shortcutItemView.setOnTouchListener(new xh1(1, this, zk3Var));
            }
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.shortcut_item, viewGroup, false);
        viewInflate.getClass();
        return new al3(viewInflate);
    }
}
