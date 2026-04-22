package com.example.weather.dao

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.weather.model.Item
import com.google.android.material.tabs.TabLayout

private const val DB_NAME = "weather.db"
private const val DB_VERSION = 1
private const val TABLE_NAME = "weather"
private val CREATE_TABLE = "create table $TABLE_NAME( " +
        "${Item::id.name} integer primary key autoincrement, " +
        "${Item::_name.name} text not null, " +
        "${Item::temperature.name} integer not null, " +
        "${Item::humidity.name} integer not null, " +
        "${Item::windSpeed.name} real not null, " +
        "${Item::pressure.name} integer not null, " +
        "${Item::description.name} text not null" +

        ")"

private const val TABLE_FAVORITES = "favorites"

private val CREATE_FAVORITES_TABLE = """
    CREATE TABLE $TABLE_FAVORITES (
        ${Item::id.name} INTEGER PRIMARY KEY,
        ${Item::_name.name} TEXT NOT NULL,
        ${Item::temperature.name} INTEGER NOT NULL,
        ${Item::humidity.name} INTEGER NOT NULL,
        ${Item::windSpeed.name} REAL NOT NULL,
        ${Item::pressure.name} INTEGER NOT NULL,
        ${Item::description.name} TEXT NOT NULL
    )
""".trimIndent()
private const val DROP_TABLE = "drop table $TABLE_NAME"



class DBRepository(context: Context?):
SQLiteOpenHelper(context,DB_NAME,null,DB_VERSION),

    Repository {
    override fun delete(
        selection: String?,
        selectionArgs: Array<String>?
    ): Int =writableDatabase.delete(
        TABLE_NAME,
        selection,
        selectionArgs
    )

    override fun update(
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<String>?
    ): Int =writableDatabase.update(
        TABLE_NAME,
        values,
        selection
        ,selectionArgs
    )

    override fun query(
        projection: Array<String>?,
        selection: String?,
        selectionArgs: Array<String>?,
        sortOrder: String?
    ): Cursor =readableDatabase.query(
        TABLE_NAME,
        projection,
        selection,
        selectionArgs,
        null,
        null,
        sortOrder
    )

    override fun insert(values: ContentValues?): Long
    =writableDatabase.insert(
        TABLE_NAME,
        null,
        values
    )

    override fun insertFavorite(values: ContentValues?): Long =
        writableDatabase.insert("favorites", null, values)

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(CREATE_TABLE)
        db?.execSQL(CREATE_FAVORITES_TABLE)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL(DROP_TABLE)
        onCreate(db)
    }
}