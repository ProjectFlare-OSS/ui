package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vw3 extends LinearLayout {
    public static final /* synthetic */ int l = 0;
    public tw3 a;
    public TextView b;
    public ImageView c;
    public View d;
    public gq e;
    public View f;
    public TextView g;
    public ImageView h;
    public Drawable i;
    public int j;
    public final /* synthetic */ TabLayout k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw3(TabLayout tabLayout, Context context) {
        super(context);
        this.k = tabLayout;
        this.j = 2;
        f(context);
        setPaddingRelative(tabLayout.e, tabLayout.f, tabLayout.g, tabLayout.h);
        setGravity(17);
        setOrientation(!tabLayout.E ? 1 : 0);
        setClickable(true);
        PointerIcon systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
        WeakHashMap weakHashMap = s94.a;
        l94.a(this, systemIcon);
    }

    private gq getBadge() {
        return this.e;
    }

    private gq getOrCreateBadge() {
        if (this.e == null) {
            this.e = new gq(getContext());
        }
        c();
        gq gqVar = this.e;
        if (gqVar != null) {
            return gqVar;
        }
        xw.p("Unable to create badge");
        return null;
    }

    public final void a(View view) {
        if (this.e == null || view == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        gq gqVar = this.e;
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        gqVar.setBounds(rect);
        gqVar.i(view, null);
        if (gqVar.d() != null) {
            gqVar.d().setForeground(gqVar);
        } else {
            view.getOverlay().add(gqVar);
        }
        this.d = view;
    }

    public final void b() {
        if (this.e != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.d;
            if (view != null) {
                gq gqVar = this.e;
                if (gqVar != null) {
                    if (gqVar.d() != null) {
                        gqVar.d().setForeground(null);
                    } else {
                        view.getOverlay().remove(gqVar);
                    }
                }
                this.d = null;
            }
        }
    }

    public final void c() {
        tw3 tw3Var;
        if (this.e != null) {
            if (this.f != null) {
                b();
                return;
            }
            ImageView imageView = this.c;
            if (imageView != null && (tw3Var = this.a) != null && tw3Var.a != null) {
                if (this.d == imageView) {
                    d(imageView);
                    return;
                } else {
                    b();
                    a(this.c);
                    return;
                }
            }
            TextView textView = this.b;
            if (textView == null || this.a == null) {
                b();
            } else if (this.d == textView) {
                d(textView);
            } else {
                b();
                a(this.b);
            }
        }
    }

    public final void d(View view) {
        gq gqVar = this.e;
        if (gqVar == null || view != this.d) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        gqVar.setBounds(rect);
        gqVar.i(view, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.i;
        if ((drawable == null || !drawable.isStateful()) ? false : this.i.setState(drawableState)) {
            invalidate();
            this.k.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            r3 = this;
            r3.g()
            tw3 r0 = r3.a
            if (r0 == 0) goto L1e
            com.google.android.material.tabs.TabLayout r1 = r0.e
            if (r1 == 0) goto L18
            int r1 = r1.getSelectedTabPosition()
            r2 = -1
            if (r1 == r2) goto L1e
            int r0 = r0.c
            if (r1 != r0) goto L1e
            r0 = 1
            goto L1f
        L18:
            java.lang.String r3 = "Tab not attached to a TabLayout"
            defpackage.xw.l(r3)
            return
        L1e:
            r0 = 0
        L1f:
            r3.setSelected(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw3.e():void");
    }

    public final void f(Context context) {
        TabLayout tabLayout = this.k;
        int i = tabLayout.u;
        if (i != 0) {
            Drawable drawableY = rx.y(context, i);
            this.i = drawableY;
            if (drawableY != null && drawableY.isStateful()) {
                this.i.setState(getDrawableState());
            }
        } else {
            this.i = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        Drawable rippleDrawable = gradientDrawable;
        if (tabLayout.n != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList = tabLayout.n;
            int[] iArr = h83.d;
            int iA = h83.a(colorStateList, h83.c);
            int[] iArr2 = h83.b;
            ColorStateList colorStateList2 = new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{iA, h83.a(colorStateList, iArr2), h83.a(colorStateList, h83.a)});
            boolean z = tabLayout.I;
            GradientDrawable gradientDrawable3 = gradientDrawable;
            if (z) {
                gradientDrawable3 = null;
            }
            rippleDrawable = new RippleDrawable(colorStateList2, gradientDrawable3, z ? null : gradientDrawable2);
        }
        setBackground(rippleDrawable);
        tabLayout.invalidate();
    }

    public final void g() {
        int i;
        ViewParent parent;
        tw3 tw3Var = this.a;
        View view = tw3Var != null ? tw3Var.d : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.f;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.f);
                }
                addView(view);
            }
            this.f = view;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.c.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.g = textView2;
            if (textView2 != null) {
                this.j = textView2.getMaxLines();
            }
            this.h = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view3 = this.f;
            if (view3 != null) {
                removeView(view3);
                this.f = null;
            }
            this.g = null;
            this.h = null;
        }
        if (this.f == null) {
            if (this.c == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.tombayley.volumepanel.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.c = imageView2;
                addView(imageView2, 0);
            }
            if (this.b == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.tombayley.volumepanel.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.b = textView3;
                addView(textView3);
                this.j = this.b.getMaxLines();
            }
            TextView textView4 = this.b;
            TabLayout tabLayout = this.k;
            textView4.setTextAppearance(tabLayout.i);
            if (!isSelected() || (i = tabLayout.k) == -1) {
                this.b.setTextAppearance(tabLayout.j);
            } else {
                this.b.setTextAppearance(i);
            }
            ColorStateList colorStateList = tabLayout.l;
            if (colorStateList != null) {
                this.b.setTextColor(colorStateList);
            }
            h(this.b, this.c, true);
            c();
            ImageView imageView3 = this.c;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new uw3(this, imageView3));
            }
            TextView textView5 = this.b;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new uw3(this, textView5));
            }
        } else {
            TextView textView6 = this.g;
            if (textView6 != null || this.h != null) {
                h(textView6, this.h, false);
            }
        }
        if (tw3Var == null || TextUtils.isEmpty(null)) {
            return;
        }
        setContentDescription(null);
    }

    public int getContentHeight() {
        View[] viewArr = {this.b, this.c, this.f};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.b, this.c, this.f};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public tw3 getTab() {
        return this.a;
    }

    public final void h(TextView textView, ImageView imageView, boolean z) {
        boolean z2;
        Drawable drawable;
        tw3 tw3Var = this.a;
        Drawable drawableMutate = (tw3Var == null || (drawable = tw3Var.a) == null) ? null : drawable.mutate();
        TabLayout tabLayout = this.k;
        if (drawableMutate != null) {
            drawableMutate.setTintList(tabLayout.m);
            PorterDuff.Mode mode = tabLayout.q;
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
        }
        tw3 tw3Var2 = this.a;
        CharSequence charSequence = tw3Var2 != null ? tw3Var2.b : null;
        if (imageView != null) {
            if (drawableMutate != null) {
                imageView.setImageDrawable(drawableMutate);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (zIsEmpty) {
                z2 = false;
            } else {
                this.a.getClass();
                z2 = true;
            }
            textView.setText(!zIsEmpty ? charSequence : null);
            textView.setVisibility(z2 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
        } else {
            z2 = false;
        }
        if (z && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int iQ = (z2 && imageView.getVisibility() == 0) ? (int) z34.q(getContext(), 8) : 0;
            if (tabLayout.E) {
                if (iQ != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(iQ);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iQ != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iQ;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        jg0.A(this, zIsEmpty ? null : charSequence);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r8) {
        /*
            r7 = this;
            super.onInitializeAccessibilityNodeInfo(r8)
            gq r0 = r7.e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L85
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L85
            gq r0 = r7.e
            iq r3 = r0.e
            boolean r4 = r0.isVisible()
            r5 = 0
            if (r4 != 0) goto L1c
            goto L82
        L1c:
            hq r3 = r3.b
            java.lang.String r4 = r3.j
            if (r4 == 0) goto L24
            r4 = r2
            goto L25
        L24:
            r4 = r1
        L25:
            if (r4 == 0) goto L33
            java.lang.CharSequence r5 = r3.o
            if (r5 == 0) goto L2c
            goto L82
        L2c:
            iq r0 = r0.e
            hq r0 = r0.b
            java.lang.String r5 = r0.j
            goto L82
        L33:
            boolean r4 = r0.g()
            if (r4 == 0) goto L80
            int r4 = r3.q
            if (r4 == 0) goto L82
            java.lang.ref.WeakReference r4 = r0.a
            java.lang.Object r4 = r4.get()
            android.content.Context r4 = (android.content.Context) r4
            if (r4 != 0) goto L48
            goto L82
        L48:
            int r5 = r0.h
            r6 = -2
            if (r5 == r6) goto L65
            int r5 = r0.e()
            int r6 = r0.h
            if (r5 > r6) goto L56
            goto L65
        L56:
            int r0 = r3.r
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r5 = r4.getString(r0, r3)
            goto L82
        L65:
            android.content.res.Resources r4 = r4.getResources()
            int r3 = r3.q
            int r5 = r0.e()
            int r0 = r0.e()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r5 = r4.getQuantityString(r3, r5, r0)
            goto L82
        L80:
            java.lang.CharSequence r5 = r3.p
        L82:
            r8.setContentDescription(r5)
        L85:
            tw3 r0 = r7.a
            int r0 = r0.c
            boolean r3 = r7.isSelected()
            u3 r0 = defpackage.u3.b(r3, r1, r2, r0, r2)
            java.lang.Object r0 = r0.a
            android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo r0 = (android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo) r0
            r8.setCollectionItemInfo(r0)
            boolean r0 = r7.isSelected()
            if (r0 == 0) goto Laa
            r8.setClickable(r1)
            p3 r0 = defpackage.p3.e
            java.lang.Object r0 = r0.a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r0
            r8.removeAction(r0)
        Laa:
            android.content.res.Resources r7 = r7.getResources()
            r0 = 2131951919(0x7f13012f, float:1.9540266E38)
            java.lang.String r7 = r7.getString(r0)
            android.os.Bundle r8 = r8.getExtras()
            java.lang.String r0 = "AccessibilityNodeInfo.roleDescription"
            r8.putCharSequence(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw3.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        TabLayout tabLayout = this.k;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(tabLayout.v, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.b != null) {
            float f = tabLayout.r;
            if (isSelected() && tabLayout.k != -1) {
                f = tabLayout.s;
            }
            int i3 = this.j;
            ImageView imageView = this.c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.b;
                if (textView != null && textView.getLineCount() > 1) {
                    f = tabLayout.t;
                }
            } else {
                i3 = 1;
            }
            float textSize = this.b.getTextSize();
            int lineCount = this.b.getLineCount();
            int maxLines = this.b.getMaxLines();
            if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                if (tabLayout.D == 1 && f > textSize && lineCount == 1) {
                    Layout layout = this.b.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.b.setTextSize(0, f);
                this.b.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.a == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        tw3 tw3Var = this.a;
        TabLayout tabLayout = tw3Var.e;
        if (tabLayout != null) {
            tabLayout.g(tw3Var, true);
            return true;
        }
        xw.l("Tab not attached to a TabLayout");
        return false;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.b;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.f;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(tw3 tw3Var) {
        if (tw3Var != this.a) {
            this.a = tw3Var;
            e();
        }
    }
}
