package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.c72;
import defpackage.m5;
import defpackage.xl;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public final Bundle a;

    static {
        xl xlVar = new xl(0);
        xlVar.put("android.media.metadata.TITLE", 1);
        xlVar.put("android.media.metadata.ARTIST", 1);
        xlVar.put("android.media.metadata.DURATION", 0);
        xlVar.put("android.media.metadata.ALBUM", 1);
        xlVar.put("android.media.metadata.AUTHOR", 1);
        xlVar.put("android.media.metadata.WRITER", 1);
        xlVar.put("android.media.metadata.COMPOSER", 1);
        xlVar.put("android.media.metadata.COMPILATION", 1);
        xlVar.put("android.media.metadata.DATE", 1);
        xlVar.put("android.media.metadata.YEAR", 0);
        xlVar.put("android.media.metadata.GENRE", 1);
        xlVar.put("android.media.metadata.TRACK_NUMBER", 0);
        xlVar.put("android.media.metadata.NUM_TRACKS", 0);
        xlVar.put("android.media.metadata.DISC_NUMBER", 0);
        xlVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        xlVar.put("android.media.metadata.ART", 2);
        xlVar.put("android.media.metadata.ART_URI", 1);
        xlVar.put("android.media.metadata.ALBUM_ART", 2);
        xlVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        xlVar.put("android.media.metadata.USER_RATING", 3);
        xlVar.put("android.media.metadata.RATING", 3);
        xlVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        xlVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        xlVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        xlVar.put("android.media.metadata.DISPLAY_ICON", 2);
        xlVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        xlVar.put("android.media.metadata.MEDIA_ID", 1);
        xlVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        xlVar.put("android.media.metadata.MEDIA_URI", 1);
        xlVar.put("android.media.metadata.ADVERTISEMENT", 0);
        xlVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new m5(20);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.a = parcel.readBundle(c72.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }
}
