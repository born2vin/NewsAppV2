package com.newsapp.tv.data.db

import android.content.Context
import androidx.room.*
import com.newsapp.tv.data.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Database(
    entities = [RssFeed::class, NewsItem::class, UserPreferences::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun rssFeedDao(): RssFeedDao
    abstract fun newsItemDao(): NewsItemDao
    abstract fun userPreferencesDao(): UserPreferencesDao

    companion object {
        @Volatile
        private var INSTANCE: NewsDatabase? = null

        fun getDatabase(context: Context): NewsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NewsDatabase::class.java,
                    "news_database"
                )
                .fallbackToDestructiveMigration(false)
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromNewsCategory(value: NewsCategory): String = value.name

    @TypeConverter
    fun toNewsCategory(value: String): NewsCategory = enumValueOf(value)

    @TypeConverter
    fun fromNewsRegion(value: NewsRegion): String = value.name

    @TypeConverter
    fun toNewsRegion(value: String): NewsRegion = enumValueOf(value)

    @TypeConverter
    fun fromNewsCategorySet(value: Set<NewsCategory>): String = gson.toJson(value)

    @TypeConverter
    fun toNewsCategorySet(value: String): Set<NewsCategory> {
        val type = object : TypeToken<Set<NewsCategory>>() {}.type
        return gson.fromJson(value, type)
    }

    @TypeConverter
    fun fromNewsRegionSet(value: Set<NewsRegion>): String = gson.toJson(value)

    @TypeConverter
    fun toNewsRegionSet(value: String): Set<NewsRegion> {
        val type = object : TypeToken<Set<NewsRegion>>() {}.type
        return gson.fromJson(value, type)
    }
}
