package com.heyu.firstapp.db

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper


class DataBaseHelper(
    context: Context?//创建DBHeloer时只需要传一个上下文，其他三个参数都已经写死
) : SQLiteOpenHelper(context, NAME, null, VERSION) {

    companion object{
        private val NAME="FirstApp.db"
        private val VERSION=1
        val TABLE_NAME="users"
        val COLUMN_ID="id"
        val COLUMN_USERNAME="username"
        val COLUMN_PASSWORD="password"

        //建表语句
        val sql="CREATE TABLE $TABLE_NAME($COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,$COLUMN_USERNAME TEXT UNIQUE NOT NULL,$COLUMN_PASSWORD TEXT NOT NULL)"
    }
    override fun onCreate(db: SQLiteDatabase?) {
        //创建用户表
        db?.execSQL(sql)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
    }

    //插入注册用户
    fun registerUser(name:String,password:String): Boolean{

        //获取数据库对象
        val db=writableDatabase
        //创建ContentValues对象,用于封装要插入的数据
        val values= ContentValues()
        values.put(COLUMN_USERNAME,name)
        values.put(COLUMN_PASSWORD,password)

        //执行插入操作，返回插入成功的行数
        val result=db.insert(TABLE_NAME,null,values)
        db.close()

        //返回插入结果，判断是否插入成功
        return result!=-1L
    }

    //判断用户名是否已注册
    fun isRegistered(name:String): Boolean{
        val db=readableDatabase
        val cursor=db.query(TABLE_NAME,null,"$COLUMN_USERNAME=?", arrayOf(name),null,null,null)
        val isRegistered=cursor.count>0
        cursor.close()
        db.close()
        return isRegistered
    }

    //先查询用户是否存在，存在则删除用户
    fun deleteUser(name:String): String{
        if(isRegistered(name)){
            val db=writableDatabase
            val result=db.delete(TABLE_NAME,"$COLUMN_USERNAME=?", arrayOf(name))
            db.close()
            return if(result>0) {
                "删除成功"
            }else{
                "删除失败"
            }
        }else{
            return "用户不存在";
        }
    }

    //更新某个用户信息
    fun updateUser(name:String,password: String): String{
        if(isRegistered(name)){
            val db=writableDatabase
            //创建ContentValues对象,用于封装要插入的数据
            val values= ContentValues()
            values.put(COLUMN_PASSWORD,password)
            //执行插入操作，返回插入成功的行数
            val result=db.update(TABLE_NAME,values,"$COLUMN_USERNAME=?", arrayOf(name))
            return if(result>0) {
                "更新成功"
            }else{
                "更新失败"
            }
        }else{
            return "用户不存在"
        }

    }
    fun login(name:String,password:String): Boolean{
        val db=readableDatabase
        val cursor=db.query(
            TABLE_NAME,
            arrayOf(COLUMN_ID),
            "$COLUMN_USERNAME=? and $COLUMN_PASSWORD=?",
            arrayOf(name,password),
            null,null,null)


        //关闭cursor
        val count=cursor.count>0
        cursor.close()
        db.close()
        return count

    }

    //查询所有用户
    @SuppressLint("Range")
    fun queryAllUsers(): List<User>{
        val db=readableDatabase
        val cursor=db.query(TABLE_NAME,arrayOf(COLUMN_ID,COLUMN_USERNAME,COLUMN_PASSWORD),null,null,null,null,null)
        //遍历游标，将遍历结果封装为User对象，并添加到users列表中
        val users= mutableListOf<User>()
        while (cursor.moveToNext()){
            val id=cursor.getInt(cursor.getColumnIndex(COLUMN_ID))
            val name=cursor.getString(cursor.getColumnIndex(COLUMN_USERNAME))
            val password=cursor.getString(cursor.getColumnIndex(COLUMN_PASSWORD))
            users.add(User(id,name,password))
        }
        cursor.close()
        db.close()
        return users
    }

}

