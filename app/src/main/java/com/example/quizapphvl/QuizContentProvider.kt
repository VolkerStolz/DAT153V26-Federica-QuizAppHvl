package com.example.quizapphvl

import android.R
import android.content.ContentProvider
import android.content.ContentValues
import android.content.res.AssetFileDescriptor
import android.database.Cursor
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import android.util.Base64
import android.util.Log
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import java.io.ByteArrayInputStream

class QuizContentProvider : ContentProvider() {

    override fun query(
        p0: Uri,
        p1: Array<out String?>?,
        p2: String?,
        p3: Array<out String?>?,
        p4: String?
    ): Cursor? {
        val db = GalleryDatabase
            .getDatabase(context!!, CoroutineScope(Dispatchers.IO))
            .openHelper
            .readableDatabase
        Log.d("VS-s", "query: " + p0.toString())
        var where = ""
        try {
            val lp = p0.lastPathSegment
            if (lp != null && lp.toInt() > 0) {
                where = "WHERE imageUri = 'android.resource://com.example.quizapphvl/"+lp+"'"
            }
        } catch (e: NumberFormatException) {}
        Log.d("VS-q", where)
        return db.query("SELECT idItem, name, imageUri, ${OpenableColumns.SIZE}, offset FROM image ${where}")
    }


    override fun delete(
        p0: Uri,
        p1: String?,
        p2: Array<out String?>?
    ): Int {
        return 0
    }

    override fun getType(p0: Uri): String? {
        return null
    }

    override fun insert(p0: Uri, p1: ContentValues?): Uri? {
        return null
    }

    override fun onCreate(): Boolean {
        return true
    }

    override fun openFile(uri: Uri, mode: String): ParcelFileDescriptor? {
        assert(mode=="r")
        Log.d("VS-server", uri.toString())
        return context?.resources?.openRawResourceFd(uri.lastPathSegment.toString().toInt())!!.parcelFileDescriptor
    }

    override fun update(
        p0: Uri,
        p1: ContentValues?,
        p2: String?,
        p3: Array<out String?>?
    ): Int {
        return 0
    }

}