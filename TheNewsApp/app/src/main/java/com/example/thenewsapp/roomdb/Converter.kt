package com.example.thenewsapp.roomdb

import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.example.thenewsapp.models.Source


class Converter {

    // Converter class are need to convert the data which are not supported by the Database like -> Source(not supported )

    @TypeConverter
    fun fromSource(source: Source): String{
        return source.name
    }

    @TypeConverter
    fun toSource(name: String): Source{
        return Source(name , name)
    }
}