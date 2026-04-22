package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p21 extends y23 implements j21 {
    public static final Parcelable.Creator<p21> CREATOR = new m5(8);
    public float e;
    public float f;
    public int g;
    public float h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;

    @Override // defpackage.j21
    public final boolean A() {
        return this.m;
    }

    @Override // defpackage.j21
    public final int D() {
        return this.l;
    }

    @Override // defpackage.j21
    public final int E() {
        return this.k;
    }

    @Override // defpackage.j21
    public final int c() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // defpackage.j21
    public final int d() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.j21
    public final int getOrder() {
        return 1;
    }

    @Override // defpackage.j21
    public final float k() {
        return this.f;
    }

    @Override // defpackage.j21
    public final int o() {
        return this.i;
    }

    @Override // defpackage.j21
    public final int p() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // defpackage.j21
    public final void q(int i) {
        this.i = i;
    }

    @Override // defpackage.j21
    public final int r() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // defpackage.j21
    public final int s() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // defpackage.j21
    public final int t() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // defpackage.j21
    public final void u(int i) {
        this.j = i;
    }

    @Override // defpackage.j21
    public final float v() {
        return this.e;
    }

    @Override // defpackage.j21
    public final float w() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeInt(this.g);
        parcel.writeFloat(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }

    @Override // defpackage.j21
    public final int y() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // defpackage.j21
    public final int z() {
        return this.j;
    }
}
