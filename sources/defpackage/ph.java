package defpackage;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ph implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ph(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num;
        int i = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj4;
                j52 j52Var = (j52) obj2;
                Integer num2 = (Integer) obj;
                LinkedHashSet linkedHashSet = appBarLayout.s;
                ArrayList arrayList = appBarLayout.r;
                int iZ = n95.z(appBarLayout.w, ((Float) valueAnimator.getAnimatedValue()).floatValue(), ((ColorStateList) obj3).getDefaultColor());
                j52Var.s(ColorStateList.valueOf(iZ));
                if (appBarLayout.x != null && (num = appBarLayout.y) != null && num.equals(num2)) {
                    appBarLayout.x.setTint(iZ);
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj5 = arrayList.get(i2);
                        i2++;
                        if (obj5 != null) {
                            ki4.p();
                            return;
                        } else if (j52Var.b.c != null) {
                            throw null;
                        }
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw pk4.i(it);
                }
                return;
            default:
                vo2 vo2Var = (vo2) obj3;
                ro2 ro2Var = (ro2) obj2;
                tn2 tn2Var = (tn2) obj;
                valueAnimator.getClass();
                float animatedFraction = ((ValueAnimator) obj4).getAnimatedFraction();
                int iOrdinal = vo2Var.j.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    vo2Var.setTranslationX(((ro2Var.b - r7) * animatedFraction) + ro2Var.a);
                } else if (iOrdinal == 2 || iOrdinal == 3) {
                    vo2Var.setTranslationY(((ro2Var.b - r7) * animatedFraction) + ro2Var.a);
                } else if (iOrdinal != 4) {
                    ki4.a();
                    return;
                }
                int iOrdinal2 = tn2Var.ordinal();
                if (iOrdinal2 == 0) {
                    animatedFraction = 1.0f - animatedFraction;
                } else if (iOrdinal2 != 1) {
                    return;
                }
                vo2Var.setAlpha(animatedFraction);
                return;
        }
    }
}
