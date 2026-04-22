package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gi extends pb4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gi(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.pb4, defpackage.ob4
    public void b() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((fi) obj).b.u.setVisibility(0);
                break;
            case 1:
                qi qiVar = (qi) obj;
                qiVar.u.setVisibility(0);
                if (qiVar.u.getParent() instanceof View) {
                    View view = (View) qiVar.u.getParent();
                    WeakHashMap weakHashMap = s94.a;
                    h94.c(view);
                }
                break;
        }
    }

    @Override // defpackage.ob4
    public final void c() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                qi qiVar = ((fi) obj).b;
                qiVar.u.setAlpha(1.0f);
                qiVar.x.d(null);
                qiVar.x = null;
                break;
            case 1:
                qi qiVar2 = (qi) obj;
                qiVar2.u.setAlpha(1.0f);
                qiVar2.x.d(null);
                qiVar2.x = null;
                break;
            default:
                qi qiVar3 = (qi) ((ly2) obj).c;
                qiVar3.u.setVisibility(8);
                PopupWindow popupWindow = qiVar3.v;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (qiVar3.u.getParent() instanceof View) {
                    View view = (View) qiVar3.u.getParent();
                    WeakHashMap weakHashMap = s94.a;
                    h94.c(view);
                }
                qiVar3.u.e();
                qiVar3.x.d(null);
                qiVar3.x = null;
                ViewGroup viewGroup = qiVar3.z;
                WeakHashMap weakHashMap2 = s94.a;
                h94.c(viewGroup);
                break;
        }
    }
}
