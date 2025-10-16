package com.example.sqliteejemplo

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/* 
Course 
name: SqliteEjemplo
by Master Ivàn Azamar Palma
System Computing Engineering 
copylef
15/10/2025  at 18:31
*/

class BaseDatosAlumnos(
    context: Context?,
    name: String?,
    factory: SQLiteDatabase.CursorFactory?,
    version: Int
) : SQLiteOpenHelper(context, name, factory, version) {
    override fun onCreate(db: SQLiteDatabase?) {
        val sql= """
            CREATE TABLE $TABLE_ALUMNOS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_NOMBRE TEXT NOT NULL,
                $COLUMN_EDAD INTEGER NOT NULL,
                $COLUMN_APROBADO INTEGER NOT NULL
            );
        """.trimIndent()

        db?.execSQL(sql)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_ALUMNOS")
        onCreate(db)
    }

    companion object{
        const val DATABASE_NAME = "escuela.db"
        const val DATABASE_VERSION = 1
        const val TABLE_ALUMNOS = "alumnos"
        const val COLUMN_ID = "id"
        const val COLUMN_NOMBRE = "nombre"
        const val COLUMN_EDAD = "edad"
        const val COLUMN_APROBADO = "aprobado"
    }
}