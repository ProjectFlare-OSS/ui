package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class il2 extends zu0 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il2(a aVar, int i) {
        super(aVar);
        this.d = i;
    }

    @Override // defpackage.zu0
    public final int d(View view) {
        int iO;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                y23 y23Var = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iO = a.O(view);
                i = ((ViewGroup.MarginLayoutParams) y23Var).rightMargin;
                break;
            default:
                y23 y23Var2 = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iO = a.J(view);
                i = ((ViewGroup.MarginLayoutParams) y23Var2).bottomMargin;
                break;
        }
        return iO + i;
    }

    @Override // defpackage.zu0
    public final int e(View view) {
        int iN;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                y23 y23Var = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iN = a.N(view) + ((ViewGroup.MarginLayoutParams) y23Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) y23Var).rightMargin;
                break;
            default:
                y23 y23Var2 = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iN = a.M(view) + ((ViewGroup.MarginLayoutParams) y23Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) y23Var2).bottomMargin;
                break;
        }
        return iN + i;
    }

    @Override // defpackage.zu0
    public final int f(View view) {
        int iM;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                y23 y23Var = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iM = a.M(view) + ((ViewGroup.MarginLayoutParams) y23Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) y23Var).bottomMargin;
                break;
            default:
                y23 y23Var2 = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iM = a.N(view) + ((ViewGroup.MarginLayoutParams) y23Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) y23Var2).rightMargin;
                break;
        }
        return iM + i;
    }

    @Override // defpackage.zu0
    public final int g(View view) {
        int iL;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                y23 y23Var = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iL = a.L(view);
                i = ((ViewGroup.MarginLayoutParams) y23Var).leftMargin;
                break;
            default:
                y23 y23Var2 = (y23) view.getLayoutParams();
                ((a) obj).getClass();
                iL = a.P(view);
                i = ((ViewGroup.MarginLayoutParams) y23Var2).topMargin;
                break;
        }
        return iL - i;
    }

    @Override // defpackage.zu0
    public final int h() {
        switch (this.d) {
            case 0:
                return ((a) this.b).n;
            default:
                return ((a) this.b).o;
        }
    }

    @Override // defpackage.zu0
    public final int i() {
        int i;
        int paddingRight;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a aVar = (a) obj;
                i = aVar.n;
                paddingRight = aVar.getPaddingRight();
                break;
            default:
                a aVar2 = (a) obj;
                i = aVar2.o;
                paddingRight = aVar2.getPaddingBottom();
                break;
        }
        return i - paddingRight;
    }

    @Override // defpackage.zu0
    public final int j() {
        switch (this.d) {
            case 0:
                return ((a) this.b).getPaddingRight();
            default:
                return ((a) this.b).getPaddingBottom();
        }
    }

    @Override // defpackage.zu0
    public final int k() {
        switch (this.d) {
            case 0:
                return ((a) this.b).l;
            default:
                return ((a) this.b).m;
        }
    }

    @Override // defpackage.zu0
    public final int l() {
        switch (this.d) {
            case 0:
                return ((a) this.b).m;
            default:
                return ((a) this.b).l;
        }
    }

    @Override // defpackage.zu0
    public final int m() {
        switch (this.d) {
            case 0:
                return ((a) this.b).getPaddingLeft();
            default:
                return ((a) this.b).getPaddingTop();
        }
    }

    @Override // defpackage.zu0
    public final int n() {
        int paddingLeft;
        int paddingRight;
        int i = this.d;
        Object obj = this.b;
        switch (i) {
            case 0:
                a aVar = (a) obj;
                paddingLeft = aVar.n - aVar.getPaddingLeft();
                paddingRight = aVar.getPaddingRight();
                break;
            default:
                a aVar2 = (a) obj;
                paddingLeft = aVar2.o - aVar2.getPaddingTop();
                paddingRight = aVar2.getPaddingBottom();
                break;
        }
        return paddingLeft - paddingRight;
    }

    @Override // defpackage.zu0
    public final int p(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((a) obj2).U(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((a) obj2).U(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // defpackage.zu0
    public final int q(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((a) obj2).U(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((a) obj2).U(view, rect2);
                return rect2.top;
        }
    }

    @Override // defpackage.zu0
    public final void r(int i) {
        switch (this.d) {
            case 0:
                ((a) this.b).Z(i);
                break;
            default:
                ((a) this.b).a0(i);
                break;
        }
    }
}
