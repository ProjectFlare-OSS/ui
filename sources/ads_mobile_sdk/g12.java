package ads_mobile_sdk;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TableRow;
import android.widget.TextView;
import defpackage.cw4;
import defpackage.nv4;
import defpackage.xw;
import defpackage.y44;
import defpackage.yc2;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g12 {
    public final Context a;
    public final dr0 b;
    public final x c;
    public final t11 d;
    public final nv4 e;
    public final nv4 f;
    public final nv4 g;
    public final nv4 h;
    public final nv4 i;
    public final yc2 j;
    public final LinkedHashMap k;

    public g12(Context context, dr0 dr0Var, x xVar, t11 t11Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5) {
        context.getClass();
        dr0Var.getClass();
        xVar.getClass();
        t11Var.getClass();
        cw4Var.getClass();
        cw4Var2.getClass();
        cw4Var3.getClass();
        cw4Var4.getClass();
        cw4Var5.getClass();
        this.a = context;
        this.b = dr0Var;
        this.c = xVar;
        this.d = t11Var;
        this.e = cw4Var;
        this.f = cw4Var2;
        this.g = cw4Var3;
        this.h = cw4Var4;
        this.i = cw4Var5;
        this.j = defpackage.ll0.a();
        this.k = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.g12 r10, ads_mobile_sdk.i12 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.g12.a(ads_mobile_sdk.g12, ads_mobile_sdk.i12, ee0):java.lang.Object");
    }

    public static final TextView b(g12 g12Var, Context context, String str, String str2) {
        g12Var.getClass();
        TextView textView = new TextView(context);
        textView.setTag(str2);
        textView.setText(str);
        textView.setTextAppearance(R.style.TextAppearance.Medium);
        textView.setTextColor(-16777216);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 12.0f, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    public static final TextView a(g12 g12Var, Context context, String str, String str2) {
        g12Var.getClass();
        TextView textView = new TextView(context);
        textView.setTag(str2);
        textView.setText(str);
        textView.setTextAppearance(R.style.TextAppearance.Small);
        textView.setTextColor(-9210245);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 0.0f, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.hp4 r10, ads_mobile_sdk.i12 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.g12.a(hp4, ads_mobile_sdk.i12, ee0):java.lang.Object");
    }

    public final Object a(i12 i12Var, defpackage.ee0 ee0Var) throws Throwable {
        rh2 rh2Var = i12Var.b;
        defpackage.h6 h6Var = i12Var.d;
        if (h6Var == null) {
            String str = i12Var.a;
            str.getClass();
            h6Var = new defpackage.h6(str, new LinkedHashSet(), null, new LinkedHashMap(), new Bundle(), new HashSet(), new HashSet(), new LinkedHashMap(), null);
        }
        la0 la0Var = (la0) ((la0) ((la0) this.i.get()).a(rh2Var)).a(h6Var);
        la0Var.c = h6Var;
        Object objA = a(((la0) ((la0) la0Var.b(true)).a(false)).b(), i12Var, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public static void a(defpackage.h6 h6Var, defpackage.vq vqVar) {
        for (String str : h6Var.f) {
            vqVar.getClass();
            str.getClass();
            vqVar.f.add(str);
        }
        vqVar.b(h6Var.e);
        for (Map.Entry entry : h6Var.d.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            str2.getClass();
            str3.getClass();
            vqVar.d.put(str2, str3);
        }
        String str4 = h6Var.c;
        if (str4 != null) {
            if (str4.length() > 0) {
                vqVar.c = str4;
            } else {
                xw.l("Content URL must be non-empty.");
                return;
            }
        }
        vqVar.c(h6Var.g);
        String str5 = h6Var.i;
        if (str5 != null) {
            vqVar.i = str5;
        }
        for (String str6 : h6Var.b) {
            str6.getClass();
            vqVar.b.add(str6);
        }
    }
}
