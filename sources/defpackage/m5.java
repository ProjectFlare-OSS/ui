package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.view.ViewGroup;
import androidx.versionedparcelable.ParcelImpl;
import defpackage.m5;
import defpackage.pk4;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m5 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ m5(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new n5(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                nj njVar = new nj(parcel);
                njVar.a = parcel.readByte() != 0;
                return njVar;
            case 2:
                return new sp(parcel);
            case 3:
                return new tp(parcel);
            case 4:
                hq hqVar = new hq();
                hqVar.i = 255;
                hqVar.k = -2;
                hqVar.l = -2;
                hqVar.m = -2;
                hqVar.t = Boolean.TRUE;
                hqVar.a = parcel.readInt();
                hqVar.b = (Integer) parcel.readSerializable();
                hqVar.c = (Integer) parcel.readSerializable();
                hqVar.d = (Integer) parcel.readSerializable();
                hqVar.e = (Integer) parcel.readSerializable();
                hqVar.f = (Integer) parcel.readSerializable();
                hqVar.g = (Integer) parcel.readSerializable();
                hqVar.h = (Integer) parcel.readSerializable();
                hqVar.i = parcel.readInt();
                hqVar.j = parcel.readString();
                hqVar.k = parcel.readInt();
                hqVar.l = parcel.readInt();
                hqVar.m = parcel.readInt();
                hqVar.o = parcel.readString();
                hqVar.p = parcel.readString();
                hqVar.q = parcel.readInt();
                hqVar.s = (Integer) parcel.readSerializable();
                hqVar.u = (Integer) parcel.readSerializable();
                hqVar.v = (Integer) parcel.readSerializable();
                hqVar.w = (Integer) parcel.readSerializable();
                hqVar.x = (Integer) parcel.readSerializable();
                hqVar.y = (Integer) parcel.readSerializable();
                hqVar.z = (Integer) parcel.readSerializable();
                hqVar.C = (Integer) parcel.readSerializable();
                hqVar.A = (Integer) parcel.readSerializable();
                hqVar.B = (Integer) parcel.readSerializable();
                hqVar.t = (Boolean) parcel.readSerializable();
                hqVar.n = (Locale) parcel.readSerializable();
                hqVar.D = (Boolean) parcel.readSerializable();
                hqVar.E = (Integer) parcel.readSerializable();
                return hqVar;
            case 5:
                xr xrVar = new xr(parcel);
                xrVar.a = parcel.readFloat();
                xrVar.b = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                xrVar.c = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                xrVar.d = parcel.readFloat();
                xrVar.e = parcel.createBooleanArray()[0];
                return xrVar;
            case 6:
                return new ku0(parcel);
            case 7:
                n21 n21Var = new n21(0, 0);
                n21Var.a = 1;
                n21Var.b = 0.0f;
                n21Var.c = 1.0f;
                n21Var.d = -1;
                n21Var.e = -1.0f;
                n21Var.f = -1;
                n21Var.g = -1;
                n21Var.h = 16777215;
                n21Var.i = 16777215;
                n21Var.a = parcel.readInt();
                n21Var.b = parcel.readFloat();
                n21Var.c = parcel.readFloat();
                n21Var.d = parcel.readInt();
                n21Var.e = parcel.readFloat();
                n21Var.f = parcel.readInt();
                n21Var.g = parcel.readInt();
                n21Var.h = parcel.readInt();
                n21Var.i = parcel.readInt();
                n21Var.j = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) n21Var).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) n21Var).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) n21Var).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) n21Var).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) n21Var).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) n21Var).width = parcel.readInt();
                return n21Var;
            case 8:
                p21 p21Var = new p21(-2, -2);
                p21Var.e = 0.0f;
                p21Var.f = 1.0f;
                p21Var.g = -1;
                p21Var.h = -1.0f;
                p21Var.k = 16777215;
                p21Var.l = 16777215;
                p21Var.e = parcel.readFloat();
                p21Var.f = parcel.readFloat();
                p21Var.g = parcel.readInt();
                p21Var.h = parcel.readFloat();
                p21Var.i = parcel.readInt();
                p21Var.j = parcel.readInt();
                p21Var.k = parcel.readInt();
                p21Var.l = parcel.readInt();
                p21Var.m = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) p21Var).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) p21Var).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) p21Var).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) p21Var).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) p21Var).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) p21Var).width = parcel.readInt();
                return p21Var;
            case 9:
                r21 r21Var = new r21();
                r21Var.a = parcel.readInt();
                r21Var.b = parcel.readInt();
                return r21Var;
            case 10:
                j71 j71Var = new j71();
                j71Var.a = parcel.readString();
                j71Var.b = parcel.readInt();
                return j71Var;
            case 11:
                o71 o71Var = new o71();
                o71Var.e = null;
                o71Var.f = new ArrayList();
                o71Var.g = new ArrayList();
                o71Var.a = parcel.createStringArrayList();
                o71Var.b = parcel.createStringArrayList();
                o71Var.c = (sp[]) parcel.createTypedArray(sp.CREATOR);
                o71Var.d = parcel.readInt();
                o71Var.e = parcel.readString();
                o71Var.f = parcel.createStringArrayList();
                o71Var.g = parcel.createTypedArrayList(tp.CREATOR);
                o71Var.h = parcel.createTypedArrayList(j71.CREATOR);
                return o71Var;
            case 12:
                return new t71(parcel);
            case 13:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new em1((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 14:
                xw1 xw1Var = new xw1();
                xw1Var.a = parcel.readInt();
                xw1Var.b = parcel.readInt();
                xw1Var.c = parcel.readInt() == 1;
                return xw1Var;
            case 15:
                return new iy1(parcel);
            case 16:
                c12 c12Var = new c12(parcel);
                c12Var.a = parcel.readString();
                c12Var.c = parcel.readFloat();
                c12Var.d = parcel.readInt() == 1;
                c12Var.e = parcel.readString();
                c12Var.f = parcel.readInt();
                c12Var.g = parcel.readInt();
                return c12Var;
            case 17:
                b52 b52Var = new b52(parcel);
                b52Var.a = ((Integer) parcel.readValue(b52.class.getClassLoader())).intValue();
                return b52Var;
            case 18:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new m5(18);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 19:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strG = a62.g(mediaDescription);
                CharSequence charSequenceI = a62.i(mediaDescription);
                CharSequence charSequenceH = a62.h(mediaDescription);
                CharSequence charSequenceC = a62.c(mediaDescription);
                Bitmap bitmapE = a62.e(mediaDescription);
                Uri uriF = a62.f(mediaDescription);
                Bundle bundleD = a62.d(mediaDescription);
                if (bundleD != null) {
                    bundleD = c72.a(bundleD);
                }
                Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriA == null) {
                    bundle = bundleD;
                } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
                    bundle = null;
                } else {
                    bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleD;
                }
                if (uriA == null) {
                    uriA = b62.a(mediaDescription);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
                mediaDescriptionCompat.i = mediaDescription;
                return mediaDescriptionCompat;
            case 20:
                return new MediaMetadataCompat(parcel);
            case 21:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new m5(21);
                    public final MediaDescriptionCompat a;
                    public final long b;

                    {
                        this.a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.b = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.a);
                        sb.append(", Id=");
                        return pk4.o(sb, this.b, " }");
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        this.a.writeToParcel(parcel2, i);
                        parcel2.writeLong(this.b);
                    }
                };
            case 22:
                final Parcelable parcelable2 = parcel.readParcelable(null);
                return new Parcelable(parcelable2) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new m5(22);
                    public final Object a = new Object();
                    public final Object b;

                    {
                        this.b = parcelable2;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Object obj2 = ((MediaSessionCompat$Token) obj).b;
                        Object obj3 = this.b;
                        if (obj3 == null) {
                            return obj2 == null;
                        }
                        if (obj2 == null) {
                            return false;
                        }
                        return obj3.equals(obj2);
                    }

                    public final int hashCode() {
                        Object obj = this.b;
                        if (obj == null) {
                            return 0;
                        }
                        return obj.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeParcelable((Parcelable) this.b, i);
                    }
                };
            case 23:
                return new bb2(parcel);
            case 24:
                ne2 ne2Var = new ne2(parcel);
                ne2Var.a = parcel.readInt();
                return ne2Var;
            case 25:
                ig2 ig2Var = new ig2();
                ig2Var.a = parcel.readString();
                ig2Var.b = parcel.readString();
                ig2Var.c = parcel.readString();
                return ig2Var;
            case 26:
                return new jg2(parcel);
            case 27:
                return new ParcelImpl(parcel);
            case 28:
                return new xp2(parcel.readFloat());
            default:
                return new yp2(parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n5[i];
            case 1:
                return new nj[i];
            case 2:
                return new sp[i];
            case 3:
                return new tp[i];
            case 4:
                return new hq[i];
            case 5:
                return new xr[i];
            case 6:
                return new ku0[i];
            case 7:
                return new n21[i];
            case 8:
                return new p21[i];
            case 9:
                return new r21[i];
            case 10:
                return new j71[i];
            case 11:
                return new o71[i];
            case 12:
                return new t71[i];
            case 13:
                return new em1[i];
            case 14:
                return new xw1[i];
            case 15:
                return new iy1[i];
            case 16:
                return new c12[i];
            case 17:
                return new b52[i];
            case 18:
                return new MediaBrowserCompat$MediaItem[i];
            case 19:
                return new MediaDescriptionCompat[i];
            case 20:
                return new MediaMetadataCompat[i];
            case 21:
                return new MediaSessionCompat$QueueItem[i];
            case 22:
                return new MediaSessionCompat$Token[i];
            case 23:
                return new bb2[i];
            case 24:
                return new ne2[i];
            case 25:
                return new ig2[i];
            case 26:
                return new jg2[i];
            case 27:
                return new ParcelImpl[i];
            case 28:
                return new xp2[i];
            default:
                return new yp2[i];
        }
    }
}
