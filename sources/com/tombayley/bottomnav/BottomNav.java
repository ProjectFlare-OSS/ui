package com.tombayley.bottomnav;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import defpackage.bq;
import defpackage.cv;
import defpackage.cw0;
import defpackage.dv;
import defpackage.ei4;
import defpackage.g03;
import defpackage.gj;
import defpackage.hg3;
import defpackage.pl0;
import defpackage.r50;
import defpackage.um1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class BottomNav extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public BottomNavTab a;
    public final List b;
    public final int c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public cv j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNav(Context context, AttributeSet attributeSet, int i, int i2) throws Throwable {
        int next;
        String attributeValue;
        super(context, attributeSet, i, i2);
        context.getClass();
        this.b = cw0.a;
        int i3 = 1;
        this.e = 1;
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g03.a);
        typedArrayObtainStyledAttributes.getClass();
        int i4 = 0;
        XmlResourceParser xml = context.getResources().getXml(typedArrayObtainStyledAttributes.getResourceId(4, 0));
        xml.getClass();
        ArrayList arrayList = new ArrayList();
        do {
            next = xml.next();
            if (next == 2 && um1.d(xml.getName(), "item")) {
                int attributeCount = xml.getAttributeCount();
                int attributeResourceValue = 0;
                Drawable drawable = null;
                String str = null;
                for (int i5 = 0; i5 < attributeCount; i5++) {
                    String attributeName = xml.getAttributeName(i5);
                    if (attributeName != null) {
                        int iHashCode = attributeName.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 3226745) {
                                if (iHashCode == 110371416 && attributeName.equals("title")) {
                                    try {
                                        attributeValue = context.getString(xml.getAttributeResourceValue(i5, 0));
                                    } catch (Resources.NotFoundException unused) {
                                        attributeValue = xml.getAttributeValue(i5);
                                    }
                                    str = attributeValue;
                                }
                            } else if (attributeName.equals("icon")) {
                                drawable = context.getDrawable(xml.getAttributeResourceValue(i5, 0));
                            }
                        } else if (attributeName.equals("id")) {
                            attributeResourceValue = xml.getAttributeResourceValue(i5, 0);
                        }
                    }
                }
                if (drawable == null) {
                    throw new Throwable("Item icon can not be null!");
                }
                String strValueOf = String.valueOf(str);
                dv dvVar = new dv();
                dvVar.a = attributeResourceValue;
                dvVar.b = strValueOf;
                dvVar.c = drawable;
                arrayList.add(dvVar);
            }
        } while (next != 1);
        this.b = arrayList;
        this.c = (int) typedArrayObtainStyledAttributes.getDimension(3, this.c);
        this.d = typedArrayObtainStyledAttributes.getDimension(8, this.d);
        this.e = typedArrayObtainStyledAttributes.getInt(7, this.e);
        this.f = typedArrayObtainStyledAttributes.getColor(5, this.f);
        this.g = typedArrayObtainStyledAttributes.getColor(6, this.g);
        this.h = typedArrayObtainStyledAttributes.getColor(1, this.h);
        this.i = typedArrayObtainStyledAttributes.getColor(2, this.i);
        setElevation(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
        removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            int i7 = i4 + 1;
            if (i4 < 0) {
                ei4.A();
                throw null;
            }
            dv dvVar2 = (dv) obj;
            layoutInflaterFrom.getClass();
            View viewInflate = layoutInflaterFrom.inflate(R.layout.tab_item, (ViewGroup) null);
            viewInflate.getClass();
            BottomNavTab bottomNavTab = (BottomNavTab) viewInflate;
            bottomNavTab.setIconColorActive(this.i);
            bottomNavTab.setIcon(dvVar2.c);
            bottomNavTab.setIconSize(this.c);
            bottomNavTab.setTitle(dvVar2.b);
            bottomNavTab.setTextSize(this.d);
            bottomNavTab.setTextLines(this.e);
            addView(bottomNavTab);
            if (i4 == 0) {
                setTabActive(bottomNavTab);
            } else {
                setTabInactive(bottomNavTab);
            }
            bottomNavTab.setOnClickListener(new bq(this, bottomNavTab, dvVar2, i3));
            i4 = i7;
        }
    }

    private final hg3 getAllTabs() {
        return new r50(3, this);
    }

    private final void setTabActive(BottomNavTab bottomNavTab) {
        AppCompatImageView appCompatImageView = bottomNavTab.a;
        if (appCompatImageView == null) {
            um1.w("icon");
            throw null;
        }
        Drawable drawable = appCompatImageView.getDrawable();
        if (drawable instanceof AnimatedStateListDrawable) {
            ((AnimatedStateListDrawable) drawable).setState(new int[]{android.R.attr.state_checked});
        }
        Drawable drawable2 = bottomNavTab.getContext().getDrawable(R.drawable.radial_gradient_fade);
        drawable2.getClass();
        drawable2.setTint(bottomNavTab.d);
        bottomNavTab.setBackground(drawable2);
        BottomNavTab.c(bottomNavTab, this.i);
        BottomNavTab.d(bottomNavTab, this.g);
        this.a = bottomNavTab;
    }

    private final void setTabInactive(BottomNavTab bottomNavTab) {
        if (bottomNavTab != null) {
            AppCompatImageView appCompatImageView = bottomNavTab.a;
            if (appCompatImageView == null) {
                um1.w("icon");
                throw null;
            }
            Drawable drawable = appCompatImageView.getDrawable();
            if (drawable instanceof AnimatedStateListDrawable) {
                ((AnimatedStateListDrawable) drawable).setState(new int[]{-16842912});
            }
            bottomNavTab.setBackground(null);
        }
        if (bottomNavTab != null) {
            BottomNavTab.c(bottomNavTab, this.h);
        }
        if (bottomNavTab != null) {
            BottomNavTab.d(bottomNavTab, this.f);
        }
    }

    public final void a(BottomNavTab bottomNavTab) {
        setTabInactive(this.a);
        setTabActive(bottomNavTab);
    }

    public final void b(float f) {
        int i = 0;
        boolean z = getResources().getConfiguration().getLayoutDirection() == 1;
        int size = (int) (f / this.b.size());
        for (Object obj : getAllTabs()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            View view = (View) obj;
            view.getLayoutParams().width = size;
            float f2 = i * size;
            if (z) {
                f2 = -f2;
            }
            view.setX(f2);
            view.requestLayout();
            i = i2;
        }
    }

    public final void c(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        BottomNavTab bottomNavTab = (BottomNavTab) childAt;
        if (um1.d(this.a, bottomNavTab)) {
            return;
        }
        a(bottomNavTab);
    }

    public final cv getOnNavItemSelectedListener() {
        return this.j;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        getViewTreeObserver().addOnGlobalLayoutListener(new gj(2, this));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b(i);
    }

    public final void setOnNavItemSelectedListener(cv cvVar) {
        this.j = cvVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNav(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNav(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNav(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ BottomNav(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
