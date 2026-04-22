package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gs extends d3 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gs(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.d3
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 2:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.e).d);
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.d3
    public final void d(View view, v3 v3Var) {
        int i = this.d;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = v3Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v3Var.a(1048576);
                accessibilityNodeInfo.setDismissable(true);
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = v3Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                if (!((nv) obj).k) {
                    accessibilityNodeInfo2.setDismissable(false);
                } else {
                    v3Var.a(1048576);
                    accessibilityNodeInfo2.setDismissable(true);
                }
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo3 = v3Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo3.setCheckable(checkableImageButton.e);
                accessibilityNodeInfo3.setChecked(checkableImageButton.d);
                break;
            case 3:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v3Var.a);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i2 = MaterialButtonToggleGroup.s;
                if (view instanceof MaterialButton) {
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i3 < materialButtonToggleGroup.getChildCount()) {
                            if (materialButtonToggleGroup.getChildAt(i3) == view) {
                                iB = i4;
                            } else {
                                if ((materialButtonToggleGroup.getChildAt(i3) instanceof MaterialButton) && materialButtonToggleGroup.getChildAt(i3).getVisibility() != 8) {
                                    i4++;
                                }
                                i3++;
                            }
                        }
                    }
                }
                v3Var.k(u3.b(((MaterialButton) view).u, 0, 1, iB, 1));
                break;
            default:
                mv2 mv2Var = (mv2) obj;
                mv2Var.g.d(view, v3Var);
                RecyclerView recyclerView = mv2Var.f;
                recyclerView.getClass();
                o33 o33VarN = RecyclerView.N(view);
                iB = o33VarN != null ? o33VarN.b() : -1;
                p23 adapter = recyclerView.getAdapter();
                if (adapter instanceof jv2) {
                    ((jv2) adapter).t(iB);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.d3
    public boolean g(View view, int i, Bundle bundle) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                if (i != 1048576) {
                    return super.g(view, i, bundle);
                }
                ((wn3) ((ks) obj)).a(3);
                return true;
            case 1:
                if (i == 1048576) {
                    nv nvVar = (nv) obj;
                    if (nvVar.k) {
                        nvVar.cancel();
                        return true;
                    }
                }
                return super.g(view, i, bundle);
            case 2:
            case 3:
            default:
                return super.g(view, i, bundle);
            case 4:
                return ((mv2) obj).g.g(view, i, bundle);
        }
    }
}
