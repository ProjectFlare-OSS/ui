package ads_mobile_sdk;

import android.app.Activity;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.tombayley.volumepanel.R;
import defpackage.ea4;
import defpackage.mk5;
import defpackage.xk4;
import defpackage.yc2;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lj1 {
    public final vh1 a;
    public final defpackage.kf0 b;
    public final defpackage.kf0 c;
    public final dk1 d;
    public final x e;
    public final xk4 f;
    public final ss0 g;
    public final bs0 h;
    public final yc2 i;
    public PopupWindow j;
    public ImageView k;
    public ViewGroup.LayoutParams l;
    public dc3 m;
    public ViewGroup n;

    public lj1(vh1 vh1Var, defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, dk1 dk1Var, Optional optional, x xVar, xk4 xk4Var) {
        vh1Var.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        dk1Var.getClass();
        optional.getClass();
        xVar.getClass();
        xk4Var.getClass();
        this.a = vh1Var;
        this.b = kf0Var;
        this.c = kf0Var2;
        this.d = dk1Var;
        this.e = xVar;
        this.f = xk4Var;
        ss0 ss0Var = (ss0) optional.orElse(null);
        this.g = ss0Var;
        this.h = ss0Var != null ? ss0Var.a() : null;
        this.i = defpackage.ll0.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.lj1 r23, java.util.Map r24, defpackage.ee0 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.lj1.a(ads_mobile_sdk.lj1, java.util.Map, ee0):java.lang.Object");
    }

    public final void a(boolean z) {
        mk5.T(this.b, null, new dj1(this, z, null), 3);
    }

    public final PopupWindow a(uh2 uh2Var, Activity activity, bs0 bs0Var) {
        String string;
        int i = uh2Var.a;
        activity.getClass();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        int iApplyDimension = (int) TypedValue.applyDimension(1, i, displayMetrics);
        float f = uh2Var.b;
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, f, displayMetrics2);
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setBackgroundColor(0);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(iApplyDimension, iApplyDimension2));
        relativeLayout.addView(this.g, -1, -1);
        bs0Var.a(new dc3(cc3.FIXED_RECTANGLE, iApplyDimension, iApplyDimension2, 8));
        LinearLayout linearLayout = new LinearLayout(activity);
        DisplayMetrics displayMetrics3 = activity.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        int iApplyDimension3 = (int) TypedValue.applyDimension(1, 50.0f, displayMetrics3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iApplyDimension3, iApplyDimension3);
        defpackage.qj1 qj1Var = uh2Var.f.a;
        int size = qj1Var.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = qj1Var.get(i2);
            i2++;
            layoutParams.addRule(((Number) obj).intValue());
        }
        linearLayout.setOnClickListener(new ea4(17, this));
        Resources resources = activity.getResources();
        if (resources == null || (string = resources.getString(R.string.close_button)) == null) {
            string = "Close button";
        }
        linearLayout.setContentDescription(string);
        relativeLayout.addView(linearLayout, layoutParams);
        PopupWindow popupWindow = new PopupWindow((View) relativeLayout, iApplyDimension, iApplyDimension2, false);
        popupWindow.setOutsideTouchable(false);
        popupWindow.setTouchable(true);
        popupWindow.setClippingEnabled(!uh2Var.e);
        return popupWindow;
    }

    public static final void a(lj1 lj1Var, View view) {
        lj1Var.getClass();
        lj1Var.a(true);
    }

    public final void a(bs0 bs0Var, String str) {
        mk5.T(this.b, null, new gj1(str, this, bs0Var, null), 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(1:(1:(1:(7:13|97|14|59|85|86|87)(2:20|21))(8:22|91|23|24|93|55|(5:58|59|85|86|87)|57))(1:27))(3:28|(1:31)|57)|105|32|(5:34|106|35|36|(5:41|42|85|86|87)(1:43))|44|(1:46)|47|101|48|49|103|50|51|(4:54|93|55|(0))|57) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a4, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c3 A[Catch: all -> 0x01c6, TryCatch #2 {all -> 0x01c6, blocks: (B:67:0x01a8, B:69:0x01c3, B:74:0x01cc, B:75:0x01cf, B:77:0x01d3, B:78:0x01d8, B:80:0x01dc, B:81:0x01df, B:83:0x01e3), top: B:95:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cc A[Catch: all -> 0x01c6, TryCatch #2 {all -> 0x01c6, blocks: (B:67:0x01a8, B:69:0x01c3, B:74:0x01cc, B:75:0x01cf, B:77:0x01d3, B:78:0x01d8, B:80:0x01dc, B:81:0x01df, B:83:0x01e3), top: B:95:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d3 A[Catch: all -> 0x01c6, TryCatch #2 {all -> 0x01c6, blocks: (B:67:0x01a8, B:69:0x01c3, B:74:0x01cc, B:75:0x01cf, B:77:0x01d3, B:78:0x01d8, B:80:0x01dc, B:81:0x01df, B:83:0x01e3), top: B:95:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01dc A[Catch: all -> 0x01c6, TryCatch #2 {all -> 0x01c6, blocks: (B:67:0x01a8, B:69:0x01c3, B:74:0x01cc, B:75:0x01cf, B:77:0x01d3, B:78:0x01d8, B:80:0x01dc, B:81:0x01df, B:83:0x01e3), top: B:95:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e3 A[Catch: all -> 0x01c6, TRY_LEAVE, TryCatch #2 {all -> 0x01c6, blocks: (B:67:0x01a8, B:69:0x01c3, B:74:0x01cc, B:75:0x01cf, B:77:0x01d3, B:78:0x01d8, B:80:0x01dc, B:81:0x01df, B:83:0x01e3), top: B:95:0x01a8 }] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14, types: [yc2] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.view.ViewGroup r17, ads_mobile_sdk.uh2 r18, android.app.Activity r19, android.view.Window r20, ads_mobile_sdk.bs0 r21, ads_mobile_sdk.ss0 r22, defpackage.ee0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.lj1.a(android.view.ViewGroup, ads_mobile_sdk.uh2, android.app.Activity, android.view.Window, ads_mobile_sdk.bs0, ads_mobile_sdk.ss0, ee0):java.lang.Object");
    }

    public final Object a(Map map, li1 li1Var) {
        return a(this, map, li1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.lj1 r7, boolean r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.lj1.a(ads_mobile_sdk.lj1, boolean, ee0):java.lang.Object");
    }
}
