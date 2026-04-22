package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.like.CircleView;
import com.like.DotsView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c10 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c10(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((CircleView) obj).getInnerCircleRadiusProgress());
            case 6:
                return Float.valueOf(((CircleView) obj).getOuterCircleRadiusProgress());
            case 7:
                return Float.valueOf(((DotsView) obj).getCurrentProgress());
            case 8:
                return Float.valueOf(((SwitchCompat) obj).z);
            case 9:
                return Float.valueOf(sb4.a.A((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                f10 f10Var = (f10) obj;
                PointF pointF = (PointF) obj2;
                f10Var.getClass();
                f10Var.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                f10Var.b = iRound;
                int i = f10Var.f + 1;
                f10Var.f = i;
                if (i == f10Var.g) {
                    sb4.a(f10Var.e, f10Var.a, iRound, f10Var.c, f10Var.d);
                    f10Var.f = 0;
                    f10Var.g = 0;
                }
                break;
            case 1:
                f10 f10Var2 = (f10) obj;
                PointF pointF2 = (PointF) obj2;
                f10Var2.getClass();
                f10Var2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                f10Var2.d = iRound2;
                int i2 = f10Var2.g + 1;
                f10Var2.g = i2;
                if (f10Var2.f == i2) {
                    sb4.a(f10Var2.e, f10Var2.a, f10Var2.b, f10Var2.c, iRound2);
                    f10Var2.f = 0;
                    f10Var2.g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                sb4.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                sb4.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                sb4.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                ((CircleView) obj).setInnerCircleRadiusProgress(((Float) obj2).floatValue());
                break;
            case 6:
                ((CircleView) obj).setOuterCircleRadiusProgress(((Float) obj2).floatValue());
                break;
            case 7:
                ((DotsView) obj).setCurrentProgress(((Float) obj2).floatValue());
                break;
            case 8:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 9:
                float fFloatValue = ((Float) obj2).floatValue();
                sb4.a.V((View) obj, fFloatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
