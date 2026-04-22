package ads_mobile_sdk;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rr extends FrameLayout {
    public defpackage.o81 a;
    public final ImageButton b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public rr(android.content.Context r6, java.lang.String r7, ads_mobile_sdk.sr r8) {
        /*
            r5 = this;
            r6.getClass()
            r7.getClass()
            r8.getClass()
            r5.<init>(r6)
            android.widget.ImageButton r0 = new android.widget.ImageButton
            r0.<init>(r6)
            r5.b = r0
            android.content.res.Resources r0 = r6.getResources()
            r1 = 0
            java.lang.String r2 = "white"
            boolean r2 = r7.equals(r2)     // Catch: android.content.res.Resources.NotFoundException -> L39
            if (r2 == 0) goto L29
            r7 = 2131230916(0x7f0800c4, float:1.8077898E38)
            android.graphics.drawable.Drawable r7 = r0.getDrawable(r7, r1)     // Catch: android.content.res.Resources.NotFoundException -> L39
        L27:
            r1 = r7
            goto L39
        L29:
            java.lang.String r2 = "black"
            boolean r7 = r7.equals(r2)     // Catch: android.content.res.Resources.NotFoundException -> L39
            if (r7 == 0) goto L39
            r7 = 2131230915(0x7f0800c3, float:1.8077896E38)
            android.graphics.drawable.Drawable r7 = r0.getDrawable(r7, r1)     // Catch: android.content.res.Resources.NotFoundException -> L39
            goto L27
        L39:
            android.widget.ImageButton r7 = r5.b
            if (r1 != 0) goto L44
            r0 = 17301527(0x1080017, float:2.497932E-38)
            r7.setImageResource(r0)
            goto L4e
        L44:
            r7.setImageDrawable(r1)
            android.widget.ImageButton r7 = r5.b
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER
            r7.setScaleType(r0)
        L4e:
            android.widget.ImageButton r7 = r5.b
            r0 = 0
            r7.setBackgroundColor(r0)
            android.widget.ImageButton r7 = r5.b
            int r1 = r8.a
            int r1 = defpackage.qg0.a(r6, r1)
            int r2 = defpackage.qg0.a(r6, r0)
            int r3 = r8.b
            int r3 = defpackage.qg0.a(r6, r3)
            int r4 = r8.c
            int r4 = defpackage.qg0.a(r6, r4)
            r7.setPadding(r1, r2, r3, r4)
            android.widget.ImageButton r7 = r5.b
            java.lang.String r1 = "Fullscreen ad close button"
            r7.setContentDescription(r1)
            pu4 r7 = new pu4
            r7.<init>(r5)
            r5.setOnClickListener(r7)
            android.widget.ImageButton r7 = r5.b
            pu4 r0 = new pu4
            r1 = 1
            r0.<init>(r5)
            r7.setOnClickListener(r0)
            android.widget.ImageButton r7 = r5.b
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            int r1 = r8.a
            int r1 = r1 + 50
            int r2 = r8.b
            int r1 = r1 + r2
            int r1 = defpackage.qg0.a(r6, r1)
            int r8 = r8.c
            int r8 = r8 + 50
            int r6 = defpackage.qg0.a(r6, r8)
            r0.<init>(r1, r6)
            r5.addView(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rr.<init>(android.content.Context, java.lang.String, ads_mobile_sdk.sr):void");
    }

    public static final void a(rr rrVar, View view) {
        rrVar.getClass();
        defpackage.o81 o81Var = rrVar.a;
        if (o81Var != null) {
            o81Var.invoke();
        }
    }

    public static final void b(rr rrVar, View view) {
        rrVar.getClass();
        defpackage.o81 o81Var = rrVar.a;
        if (o81Var != null) {
            o81Var.invoke();
        }
    }
}
