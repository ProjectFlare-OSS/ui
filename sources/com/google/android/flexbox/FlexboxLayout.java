package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.i21;
import defpackage.j21;
import defpackage.jg;
import defpackage.k21;
import defpackage.l21;
import defpackage.m21;
import defpackage.n21;
import defpackage.pk4;
import defpackage.s94;
import defpackage.xw;
import defpackage.xz2;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements i21 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Drawable g;
    public Drawable h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int[] m;
    public SparseIntArray n;
    public final jg o;
    public List p;
    public final l21 q;

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = -1;
        this.o = new jg((i21) this);
        this.p = new ArrayList();
        this.q = new l21();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xz2.a, i, 0);
        this.a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i2 != 0) {
            this.j = i2;
            this.i = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i3 != 0) {
            this.j = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i4 != 0) {
            this.i = i4;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            k21 k21Var = (k21) this.p.get(i);
            for (int i2 = 0; i2 < k21Var.h; i2++) {
                int i3 = k21Var.o + i2;
                View viewO = o(i3);
                if (viewO != null && viewO.getVisibility() != 8) {
                    n21 n21Var = (n21) viewO.getLayoutParams();
                    if (p(i3, i2)) {
                        n(canvas, z ? viewO.getRight() + ((ViewGroup.MarginLayoutParams) n21Var).rightMargin : (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) n21Var).leftMargin) - this.l, k21Var.b, k21Var.g);
                    }
                    if (i2 == k21Var.h - 1 && (this.j & 4) > 0) {
                        n(canvas, z ? (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) n21Var).leftMargin) - this.l : viewO.getRight() + ((ViewGroup.MarginLayoutParams) n21Var).rightMargin, k21Var.b, k21Var.g);
                    }
                }
            }
            if (q(i)) {
                m(canvas, paddingLeft, z2 ? k21Var.d : k21Var.b - this.k, iMax);
            }
            if (r(i) && (this.i & 4) > 0) {
                m(canvas, paddingLeft, z2 ? k21Var.b - this.k : k21Var.d, iMax);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        jg jgVar = this.o;
        i21 i21Var = (i21) jgVar.b;
        int flexItemCount = i21Var.getFlexItemCount();
        ArrayList arrayListK = jgVar.k(flexItemCount);
        m21 m21Var = new m21();
        if (view == null || !(layoutParams instanceof j21)) {
            m21Var.b = 1;
        } else {
            m21Var.b = ((j21) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= i21Var.getFlexItemCount()) {
            m21Var.a = flexItemCount;
        } else {
            m21Var.a = i;
            for (int i2 = i; i2 < flexItemCount; i2++) {
                ((m21) arrayListK.get(i2)).a++;
            }
        }
        arrayListK.add(m21Var);
        this.m = jg.C(flexItemCount + 1, arrayListK, sparseIntArray);
        super.addView(view, i, layoutParams);
    }

    @Override // defpackage.i21
    public final View b(int i) {
        return o(i);
    }

    @Override // defpackage.i21
    public final int c(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof n21;
    }

    @Override // defpackage.i21
    public final void d(View view, int i, int i2, k21 k21Var) {
        if (p(i, i2)) {
            boolean zJ = j();
            int i3 = k21Var.e;
            if (zJ) {
                int i4 = this.l;
                k21Var.e = i3 + i4;
                k21Var.f += i4;
            } else {
                int i5 = this.k;
                k21Var.e = i3 + i5;
                k21Var.f += i5;
            }
        }
    }

    @Override // defpackage.i21
    public final View e(int i) {
        return getChildAt(i);
    }

    @Override // defpackage.i21
    public final int f(View view, int i, int i2) {
        int i3;
        int i4;
        if (j()) {
            i3 = p(i, i2) ? this.l : 0;
            if ((this.j & 4) <= 0) {
                return i3;
            }
            i4 = this.l;
        } else {
            i3 = p(i, i2) ? this.k : 0;
            if ((this.i & 4) <= 0) {
                return i3;
            }
            i4 = this.k;
        }
        return i3 + i4;
    }

    @Override // defpackage.i21
    public final int g(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof n21) {
            n21 n21Var = (n21) layoutParams;
            n21 n21Var2 = new n21(n21Var);
            n21Var2.a = 1;
            n21Var2.b = 0.0f;
            n21Var2.c = 1.0f;
            n21Var2.d = -1;
            n21Var2.e = -1.0f;
            n21Var2.f = -1;
            n21Var2.g = -1;
            n21Var2.h = 16777215;
            n21Var2.i = 16777215;
            n21Var2.a = n21Var.a;
            n21Var2.b = n21Var.b;
            n21Var2.c = n21Var.c;
            n21Var2.d = n21Var.d;
            n21Var2.e = n21Var.e;
            n21Var2.f = n21Var.f;
            n21Var2.g = n21Var.g;
            n21Var2.h = n21Var.h;
            n21Var2.i = n21Var.i;
            n21Var2.j = n21Var.j;
            return n21Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            n21 n21Var3 = new n21((ViewGroup.MarginLayoutParams) layoutParams);
            n21Var3.a = 1;
            n21Var3.b = 0.0f;
            n21Var3.c = 1.0f;
            n21Var3.d = -1;
            n21Var3.e = -1.0f;
            n21Var3.f = -1;
            n21Var3.g = -1;
            n21Var3.h = 16777215;
            n21Var3.i = 16777215;
            return n21Var3;
        }
        n21 n21Var4 = new n21(layoutParams);
        n21Var4.a = 1;
        n21Var4.b = 0.0f;
        n21Var4.c = 1.0f;
        n21Var4.d = -1;
        n21Var4.e = -1.0f;
        n21Var4.f = -1;
        n21Var4.g = -1;
        n21Var4.h = 16777215;
        n21Var4.i = 16777215;
        return n21Var4;
    }

    @Override // defpackage.i21
    public int getAlignContent() {
        return this.e;
    }

    @Override // defpackage.i21
    public int getAlignItems() {
        return this.d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.h;
    }

    @Override // defpackage.i21
    public int getFlexDirection() {
        return this.a;
    }

    @Override // defpackage.i21
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<k21> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.p.size());
        for (k21 k21Var : this.p) {
            if (k21Var.a() != 0) {
                arrayList.add(k21Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.i21
    public List<k21> getFlexLinesInternal() {
        return this.p;
    }

    @Override // defpackage.i21
    public int getFlexWrap() {
        return this.b;
    }

    public int getJustifyContent() {
        return this.c;
    }

    @Override // defpackage.i21
    public int getLargestMainSize() {
        Iterator it = this.p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((k21) it.next()).e);
        }
        return iMax;
    }

    @Override // defpackage.i21
    public int getMaxLine() {
        return this.f;
    }

    public int getShowDividerHorizontal() {
        return this.i;
    }

    public int getShowDividerVertical() {
        return this.j;
    }

    @Override // defpackage.i21
    public int getSumOfCrossSize() {
        int size = this.p.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            k21 k21Var = (k21) this.p.get(i2);
            if (q(i2)) {
                i += j() ? this.k : this.l;
            }
            if (r(i2)) {
                i += j() ? this.k : this.l;
            }
            i += k21Var.g;
        }
        return i;
    }

    @Override // defpackage.i21
    public final void h(k21 k21Var) {
        if (j()) {
            if ((this.j & 4) > 0) {
                int i = k21Var.e;
                int i2 = this.l;
                k21Var.e = i + i2;
                k21Var.f += i2;
                return;
            }
            return;
        }
        if ((this.i & 4) > 0) {
            int i3 = k21Var.e;
            int i4 = this.k;
            k21Var.e = i3 + i4;
            k21Var.f += i4;
        }
    }

    @Override // defpackage.i21
    public final void i(View view, int i) {
    }

    @Override // defpackage.i21
    public final boolean j() {
        int i = this.a;
        return i == 0 || i == 1;
    }

    @Override // defpackage.i21
    public final int k(View view) {
        return 0;
    }

    public final void l(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            k21 k21Var = (k21) this.p.get(i);
            for (int i2 = 0; i2 < k21Var.h; i2++) {
                int i3 = k21Var.o + i2;
                View viewO = o(i3);
                if (viewO != null && viewO.getVisibility() != 8) {
                    n21 n21Var = (n21) viewO.getLayoutParams();
                    if (p(i3, i2)) {
                        m(canvas, k21Var.a, z2 ? viewO.getBottom() + ((ViewGroup.MarginLayoutParams) n21Var).bottomMargin : (viewO.getTop() - ((ViewGroup.MarginLayoutParams) n21Var).topMargin) - this.k, k21Var.g);
                    }
                    if (i2 == k21Var.h - 1 && (this.i & 4) > 0) {
                        m(canvas, k21Var.a, z2 ? (viewO.getTop() - ((ViewGroup.MarginLayoutParams) n21Var).topMargin) - this.k : viewO.getBottom() + ((ViewGroup.MarginLayoutParams) n21Var).bottomMargin, k21Var.g);
                    }
                }
            }
            if (q(i)) {
                n(canvas, z ? k21Var.c : k21Var.a - this.l, paddingTop, iMax);
            }
            if (r(i) && (this.j & 4) > 0) {
                n(canvas, z ? k21Var.a - this.l : k21Var.c, paddingTop, iMax);
            }
        }
    }

    public final void m(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.k + i2);
        this.g.draw(canvas);
    }

    public final void n(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.l + i, i3 + i2);
        this.h.draw(canvas);
    }

    public final View o(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.m;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h == null && this.g == null) {
            return;
        }
        if (this.i == 0 && this.j == 0) {
            return;
        }
        WeakHashMap weakHashMap = s94.a;
        int layoutDirection = getLayoutDirection();
        int i = this.a;
        if (i == 0) {
            a(canvas, layoutDirection == 1, this.b == 2);
            return;
        }
        if (i == 1) {
            a(canvas, layoutDirection != 1, this.b == 2);
            return;
        }
        if (i == 2) {
            boolean z = layoutDirection == 1;
            if (this.b == 2) {
                z = !z;
            }
            l(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = layoutDirection == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        l(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        WeakHashMap weakHashMap = s94.a;
        int layoutDirection = getLayoutDirection();
        int i5 = this.a;
        if (i5 == 0) {
            s(layoutDirection == 1, i, i2, i3, i4);
            return;
        }
        if (i5 == 1) {
            s(layoutDirection != 1, i, i2, i3, i4);
            return;
        }
        if (i5 == 2) {
            z2 = layoutDirection == 1;
            if (this.b == 2) {
                z2 = !z2;
            }
            t(i, i2, i3, i4, z2, false);
            return;
        }
        if (i5 != 3) {
            zz0.e(this.a, "Invalid flex direction is set: ");
            return;
        }
        z2 = layoutDirection == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        t(i, i2, i3, i4, z2, true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        jg jgVar = this.o;
        i21 i21Var = (i21) jgVar.b;
        int flexItemCount = i21Var.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.n;
            int flexItemCount2 = ((i21) jgVar.b).getFlexItemCount();
            this.m = jg.C(flexItemCount2, jgVar.k(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i3 = 0; i3 < flexItemCount; i3++) {
            View viewE = i21Var.e(i3);
            if (viewE != null && ((j21) viewE.getLayoutParams()).getOrder() != sparseIntArray.get(i3)) {
                SparseIntArray sparseIntArray22 = this.n;
                int flexItemCount22 = ((i21) jgVar.b).getFlexItemCount();
                this.m = jg.C(flexItemCount22, jgVar.k(flexItemCount22), sparseIntArray22);
                break;
            }
        }
        int i4 = this.a;
        l21 l21Var = this.q;
        if (i4 != 0 && i4 != 1) {
            if (i4 != 2 && i4 != 3) {
                zz0.e(this.a, "Invalid value for the flex direction is set: ");
                return;
            }
            this.p.clear();
            l21Var.b = null;
            l21Var.a = 0;
            this.o.e(this.q, i2, i, Integer.MAX_VALUE, 0, -1, null);
            this.p = l21Var.b;
            jgVar.m(i, i2, 0);
            jgVar.l(i, i2, getPaddingRight() + getPaddingLeft());
            jgVar.F(0);
            u(this.a, i, i2, l21Var.a);
            return;
        }
        this.p.clear();
        l21Var.b = null;
        l21Var.a = 0;
        this.o.e(this.q, i, i2, Integer.MAX_VALUE, 0, -1, null);
        this.p = l21Var.b;
        jgVar.m(i, i2, 0);
        if (this.d == 3) {
            for (k21 k21Var : this.p) {
                int iMax = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < k21Var.h; i5++) {
                    View viewO = o(k21Var.o + i5);
                    if (viewO != null && viewO.getVisibility() != 8) {
                        n21 n21Var = (n21) viewO.getLayoutParams();
                        int i6 = this.b;
                        int i7 = k21Var.l;
                        iMax = i6 != 2 ? Math.max(iMax, viewO.getMeasuredHeight() + Math.max(i7 - viewO.getBaseline(), ((ViewGroup.MarginLayoutParams) n21Var).topMargin) + ((ViewGroup.MarginLayoutParams) n21Var).bottomMargin) : Math.max(iMax, viewO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) n21Var).topMargin + Math.max(viewO.getBaseline() + (i7 - viewO.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) n21Var).bottomMargin));
                    }
                }
                k21Var.g = iMax;
            }
        }
        jgVar.l(i, i2, getPaddingBottom() + getPaddingTop());
        jgVar.F(0);
        u(this.a, i, i2, l21Var.a);
    }

    public final boolean p(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewO = o(i - i3);
            if (viewO != null && viewO.getVisibility() != 8) {
                return j() ? (this.j & 2) != 0 : (this.i & 2) != 0;
            }
        }
        return j() ? (this.j & 1) != 0 : (this.i & 1) != 0;
    }

    public final boolean q(int i) {
        if (i >= 0 && i < this.p.size()) {
            for (int i2 = 0; i2 < i; i2++) {
                if (((k21) this.p.get(i2)).a() > 0) {
                    return j() ? (this.i & 2) != 0 : (this.j & 2) != 0;
                }
            }
            if (j()) {
                return (this.i & 1) != 0;
            }
            if ((this.j & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r(int i) {
        if (i >= 0 && i < this.p.size()) {
            for (int i2 = i + 1; i2 < this.p.size(); i2++) {
                if (((k21) this.p.get(i2)).a() > 0) {
                    return false;
                }
            }
            if (j()) {
                return (this.i & 4) != 0;
            }
            if ((this.j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.s(boolean, int, int, int, int):void");
    }

    public void setAlignContent(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.g) {
            return;
        }
        this.g = drawable;
        if (drawable != null) {
            this.k = drawable.getIntrinsicHeight();
        } else {
            this.k = 0;
        }
        if (this.g == null && this.h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.h) {
            return;
        }
        this.h = drawable;
        if (drawable != null) {
            this.l = drawable.getIntrinsicWidth();
        } else {
            this.l = 0;
        }
        if (this.g == null && this.h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // defpackage.i21
    public void setFlexLines(List<k21> list) {
        this.p = list;
    }

    public void setFlexWrap(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f != i) {
            this.f = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.i) {
            this.i = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.j) {
            this.j = i;
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(int r25, int r26, int r27, int r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.t(int, int, int, int, boolean, boolean):void");
    }

    public final void u(int i, int i2, int i3, int i4) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                xw.l(pk4.k(i, "Invalid flex direction: "));
                return;
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode != 1073741824) {
            xw.p(pk4.k(mode, "Unknown width mode is set: "));
            return;
        } else {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i3, i4);
        } else if (mode2 != 1073741824) {
            xw.p(pk4.k(mode2, "Unknown height mode is set: "));
            return;
        } else {
            if (size2 < paddingBottom) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        n21 n21Var = new n21(context, attributeSet);
        n21Var.a = 1;
        n21Var.b = 0.0f;
        n21Var.c = 1.0f;
        n21Var.d = -1;
        n21Var.e = -1.0f;
        n21Var.f = -1;
        n21Var.g = -1;
        n21Var.h = 16777215;
        n21Var.i = 16777215;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xz2.b);
        n21Var.a = typedArrayObtainStyledAttributes.getInt(8, 1);
        n21Var.b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        n21Var.c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        n21Var.d = typedArrayObtainStyledAttributes.getInt(0, -1);
        n21Var.e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        n21Var.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        n21Var.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
        n21Var.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
        n21Var.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
        n21Var.j = typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.recycle();
        return n21Var;
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }
}
