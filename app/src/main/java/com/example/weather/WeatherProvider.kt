package com.example.weather

import android.content.ContentProvider
import android.content.ContentUris
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.net.Uri
import androidx.core.net.toUri
import com.example.weather.dao.Repository
import com.example.weather.dao.getRepository
import com.example.weather.model.Item

private const val AUTHORITY = "com.example.weather.provider"
private const val PATH = "items"

val WEATHER_PROVIDER_CONTENT_URI: Uri =
    "content://$AUTHORITY/$PATH".toUri()

private const val ITEMS = 10
private const val ITEM_ID = 20
private const val FAVORITES = 30
private const val PATH_FAVORITES = "favorites"

val WEATHER_FAVORITES_CONTENT_URI =
    "content://$AUTHORITY/$PATH_FAVORITES".toUri()

private val URI_MATCHER=with(UriMatcher(UriMatcher.NO_MATCH)){

    addURI(AUTHORITY,PATH,ITEMS)
    addURI(AUTHORITY,"$PATH/#",ITEM_ID)
    addURI(AUTHORITY, PATH_FAVORITES, FAVORITES)

    this
}

class WeatherProvider : ContentProvider() {

    private lateinit var repository: Repository
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        when(URI_MATCHER.match(uri)){
            ITEMS->return repository.delete(selection,selectionArgs)
            ITEM_ID->{
                val id=uri.lastPathSegment
                if(id!=null)
                return repository.delete("${Item::id.name}=?",arrayOf(id))

            }

        }
        throw IllegalArgumentException("WRONG URI")
    }

    override fun getType(uri: Uri): String? {
        TODO(
            "Implement this to handle requests for the MIME type of the data" +
                    "at the given URI"
        )
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        return when (URI_MATCHER.match(uri)) {

            ITEMS -> {
                val id = repository.insert(values)
                ContentUris.withAppendedId(WEATHER_PROVIDER_CONTENT_URI, id)
            }

            FAVORITES -> {
                val id = repository.insertFavorite(values)
                ContentUris.withAppendedId(WEATHER_FAVORITES_CONTENT_URI, id)
            }

            else -> throw IllegalArgumentException("WRONG URI")
        }
    }

    override fun onCreate(): Boolean {
        repository= getRepository(context)
        return true
    }

    override fun query(
        uri: Uri, projection: Array<String>?, selection: String?,
        selectionArgs: Array<String>?, sortOrder: String?
    ): Cursor=repository.query(
        projection,
        selection,
        selectionArgs,
        sortOrder
    )

    override fun update(
        uri: Uri, values: ContentValues?, selection: String?,
        selectionArgs: Array<String>?
    ): Int {
        when(URI_MATCHER.match(uri)){
            ITEMS->return repository.update(values,selection,selectionArgs)
            ITEM_ID->{
                val id=uri.lastPathSegment
                if(id!=null)
                    return repository.update(values,"${Item::id.name}=?",arrayOf(id))

            }

        }
        throw IllegalArgumentException("WRONG URI")
    }
}