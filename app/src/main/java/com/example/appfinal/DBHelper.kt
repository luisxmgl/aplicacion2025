package com.example.appfinal

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "usuarios.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE usuarios(id INTEGER PRIMARY KEY AUTOINCREMENT, usuario TEXT UNIQUE, password TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS usuarios")
        onCreate(db)
    }

    fun registrarUsuario(usuario: String, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("usuario", usuario)
        values.put("password", password)
        val result = db.insert("usuarios", null, values)
        return result != -1L
    }

    fun validarUsuario(usuario: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM usuarios WHERE usuario=? AND password=?", arrayOf(usuario, password))
        val existe = cursor.count > 0
        cursor.close()
        return existe
    }

    fun editarPassword(usuario: String, nuevaPass: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("password", nuevaPass)
        val result = db.update("usuarios", values, "usuario=?", arrayOf(usuario))
        return result > 0
    }

    fun eliminarUsuario(usuario: String): Boolean {
        val db = writableDatabase
        val result = db.delete("usuarios", "usuario=?", arrayOf(usuario))
        return result > 0
    }

    // 📜 Nuevo método: obtenerUsuarios()
    fun obtenerUsuarios(): List<String> {
        val usuarios = mutableListOf<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT usuario FROM usuarios", null)
        if (cursor.moveToFirst()) {
            do {
                usuarios.add(cursor.getString(0))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return usuarios
    }
}
