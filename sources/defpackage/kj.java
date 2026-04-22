package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kj implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kj(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mj mjVar = (mj) obj;
                AppCompatSpinner appCompatSpinner = mjVar.G;
                appCompatSpinner.setSelection(i);
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i, mjVar.D.getItemId(i));
                }
                mjVar.dismiss();
                break;
            case 1:
                f42 f42Var = (f42) obj;
                hy1 hy1Var = f42Var.e;
                f42Var.setText(f42Var.convertSelectionToString(i < 0 ? !hy1Var.z.isShowing() ? null : hy1Var.c.getSelectedItem() : f42Var.getAdapter().getItem(i)), false);
                AdapterView.OnItemClickListener onItemClickListener = f42Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !hy1Var.z.isShowing() ? null : hy1Var.c.getSelectedView();
                        i = !hy1Var.z.isShowing() ? -1 : hy1Var.c.getSelectedItemPosition();
                        j = !hy1Var.z.isShowing() ? Long.MIN_VALUE : hy1Var.c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(hy1Var.c, view, i, j);
                }
                hy1Var.dismiss();
                break;
            default:
                ((SearchView) obj).m(i);
                break;
        }
    }
}
