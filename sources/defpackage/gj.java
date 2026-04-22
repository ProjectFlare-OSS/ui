package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatSpinner;
import com.hanks.htextview.evaporate.EvaporateTextView;
import com.tombayley.bottomnav.BottomNav;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gj implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gj(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().a()) {
                    appCompatSpinner.f.n(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                mj mjVar = (mj) obj;
                AppCompatSpinner appCompatSpinner2 = mjVar.G;
                if (appCompatSpinner2.isAttachedToWindow() && appCompatSpinner2.getGlobalVisibleRect(mjVar.E)) {
                    mjVar.s();
                    mjVar.f();
                } else {
                    mjVar.dismiss();
                }
                break;
            case 2:
                BottomNav bottomNav = (BottomNav) obj;
                bottomNav.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                bottomNav.b(bottomNav.getWidth());
                break;
            case 3:
                i00 i00Var = (i00) obj;
                ArrayList arrayList = i00Var.i;
                if (i00Var.a() && arrayList.size() > 0 && !((h00) arrayList.get(0)).a.y) {
                    View view = i00Var.p;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            ((h00) obj2).a.f();
                        }
                    } else {
                        i00Var.dismiss();
                    }
                    break;
                }
                break;
            case 4:
                hx0 hx0Var = (hx0) obj;
                hx0Var.e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                hx0Var.i = hx0Var.e.getTextSize();
                hx0Var.e.getWidth();
                hx0Var.e.getHeight();
                hx0Var.j = 0.0f;
                try {
                    EvaporateTextView evaporateTextView = hx0Var.e;
                    WeakHashMap weakHashMap = s94.a;
                    int layoutDirection = evaporateTextView.getLayoutDirection();
                    EvaporateTextView evaporateTextView2 = hx0Var.e;
                    hx0Var.j = layoutDirection == 0 ? evaporateTextView2.getLayout().getLineLeft(0) : evaporateTextView2.getLayout().getLineRight(0);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                pq3 pq3Var = (pq3) obj;
                m82 m82Var = pq3Var.i;
                if (pq3Var.a() && !m82Var.y) {
                    View view2 = pq3Var.n;
                    if (view2 != null && view2.isShown()) {
                        m82Var.f();
                    } else {
                        pq3Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
