package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import defpackage.f62;
import defpackage.fw3;
import defpackage.iy2;
import defpackage.s60;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ProtectionLayout extends FrameLayout {
    public static final Object c = new Object();
    public final ArrayList a;
    public iy2 b;

    public ProtectionLayout(Context context, List list) {
        super(context);
        this.a = new ArrayList();
        setProtections(list);
    }

    private fw3 getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof fw3) {
            return (fw3) tag;
        }
        fw3 fw3Var = new fw3(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, fw3Var);
        return fw3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae A[LOOP:0: B:6:0x0023->B:26:0x00ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r13 = this;
            java.util.ArrayList r0 = r13.a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto La
            goto Lbc
        La:
            fw3 r1 = r13.getOrInstallSystemBarStateMonitor()
            iy2 r2 = new iy2
            r2.<init>(r1, r0)
            r13.b = r2
            int r0 = r13.getChildCount()
            iy2 r1 = r13.b
            java.util.ArrayList r1 = r1.a
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L23:
            if (r3 >= r1) goto Lbc
            iy2 r4 = r13.b
            java.util.ArrayList r4 = r4.a
            java.lang.Object r4 = r4.get(r3)
            s60 r4 = (defpackage.s60) r4
            android.content.Context r5 = r13.getContext()
            int r6 = r3 + r0
            hy2 r7 = r4.b
            int r4 = r4.a
            r8 = 1
            r9 = 4
            r10 = -1
            if (r4 == r8) goto L62
            r8 = 2
            if (r4 == r8) goto L5d
            if (r4 == r9) goto L56
            r8 = 8
            if (r4 != r8) goto L4c
            int r4 = r7.b
            r8 = 80
            goto L66
        L4c:
            java.lang.String r13 = "Unexpected side: "
            java.lang.String r13 = defpackage.pk4.k(r4, r13)
            defpackage.xw.l(r13)
            return
        L56:
            int r4 = r7.a
            r8 = 5
        L59:
            r12 = r10
            r10 = r4
            r4 = r12
            goto L66
        L5d:
            int r4 = r7.b
            r8 = 48
            goto L66
        L62:
            int r4 = r7.a
            r8 = 3
            goto L59
        L66:
            android.widget.FrameLayout$LayoutParams r11 = new android.widget.FrameLayout$LayoutParams
            r11.<init>(r10, r4, r8)
            fl1 r4 = r7.c
            int r8 = r4.a
            r11.leftMargin = r8
            int r8 = r4.b
            r11.topMargin = r8
            int r8 = r4.c
            r11.rightMargin = r8
            int r4 = r4.d
            r11.bottomMargin = r4
            android.view.View r4 = new android.view.View
            r4.<init>(r5)
            java.lang.Object r5 = androidx.core.view.insets.ProtectionLayout.c
            r4.setTag(r5)
            float r5 = r7.f
            r4.setTranslationX(r5)
            float r5 = r7.g
            r4.setTranslationY(r5)
            float r5 = r7.h
            r4.setAlpha(r5)
            boolean r5 = r7.d
            if (r5 == 0) goto L9b
            r9 = r2
        L9b:
            r4.setVisibility(r9)
            android.graphics.drawable.ColorDrawable r5 = r7.e
            r4.setBackground(r5)
            l92 r5 = new l92
            r8 = 19
            r5.<init>(r8, r11, r4)
            l92 r8 = r7.i
            if (r8 != 0) goto Lb7
            r7.i = r5
            r13.addView(r4, r6, r11)
            int r3 = r3 + 1
            goto L23
        Lb7:
            java.lang.String r13 = "Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?"
            defpackage.xw.p(r13)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.insets.ProtectionLayout.a():void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != c) {
            iy2 iy2Var = this.b;
            int childCount = getChildCount() - (iy2Var != null ? iy2Var.a.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    public final void b() {
        iy2 iy2Var;
        if (this.b != null) {
            removeViews(getChildCount() - this.b.a.size(), this.b.a.size());
            int size = this.b.a.size();
            int i = 0;
            while (true) {
                iy2Var = this.b;
                if (i >= size) {
                    break;
                }
                ((s60) iy2Var.a.get(i)).b.i = null;
                i++;
            }
            ArrayList arrayList = iy2Var.a;
            if (!iy2Var.f) {
                iy2Var.f = true;
                iy2Var.b.b.remove(iy2Var);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((s60) arrayList.get(size2)).e = null;
                }
                arrayList.clear();
            }
            this.b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b != null) {
            b();
        }
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof fw3) {
            fw3 fw3Var = (fw3) tag;
            if (fw3Var.b.isEmpty()) {
                fw3Var.a.post(new f62(26, fw3Var));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<s60> list) {
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            b();
            a();
            requestApplyInsets();
        }
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new ArrayList();
    }

    public ProtectionLayout(Context context) {
        super(context);
        this.a = new ArrayList();
    }
}
