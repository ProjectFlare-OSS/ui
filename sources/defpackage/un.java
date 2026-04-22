package defpackage;

import android.database.DataSetObserver;
import android.view.ViewGroup;
import com.tombayley.outputchooser.view.AutoSizingList;
import com.tombayley.volumepanel.service.ui.panels.extensions.ServiceTabLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class un extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ un(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AutoSizingList autoSizingList = (AutoSizingList) obj;
                if (autoSizingList.d > autoSizingList.getDesiredCount()) {
                    autoSizingList.d = autoSizingList.getDesiredCount();
                }
                autoSizingList.b.post(autoSizingList.f);
                return;
            case 1:
                gu3 gu3Var = (gu3) obj;
                gu3Var.a = true;
                gu3Var.notifyDataSetChanged();
                return;
            case 2:
                hy1 hy1Var = (hy1) obj;
                if (hy1Var.z.isShowing()) {
                    hy1Var.f();
                    return;
                }
                return;
            default:
                int i2 = ServiceTabLayout.h;
                ViewGroup viewGroup = ((ServiceTabLayout) obj).c;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                    return;
                } else {
                    um1.w("tabArea");
                    throw null;
                }
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AutoSizingList autoSizingList = (AutoSizingList) obj;
                int i2 = AutoSizingList.h;
                autoSizingList.b.post(autoSizingList.f);
                break;
            case 1:
                gu3 gu3Var = (gu3) obj;
                gu3Var.a = false;
                gu3Var.notifyDataSetInvalidated();
                break;
            case 2:
                ((hy1) obj).dismiss();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
