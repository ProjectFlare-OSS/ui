package com.tombayley.outputchooser.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import defpackage.d5;
import defpackage.i03;
import defpackage.un;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AutoSizingList extends LinearLayout {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final Handler b;
    public ListAdapter c;
    public int d;
    public final boolean e;
    public final d5 f;
    public final un g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoSizingList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new Handler();
        this.f = new d5(6, this);
        this.g = new un(0, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i03.a);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.e = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDesiredCount() {
        ListAdapter listAdapter = this.c;
        if (listAdapter == null) {
            return 0;
        }
        listAdapter.getClass();
        return listAdapter.getCount();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        if (size != 0) {
            int desiredCount = getDesiredCount();
            if (this.e) {
                desiredCount = Math.min(size / this.a, desiredCount);
            }
            if (this.d != desiredCount) {
                this.b.post(this.f);
                this.d = desiredCount;
            }
        }
        super.onMeasure(i, i2);
    }

    public final void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.c;
        un unVar = this.g;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(unVar);
        }
        this.c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(unVar);
        }
    }
}
