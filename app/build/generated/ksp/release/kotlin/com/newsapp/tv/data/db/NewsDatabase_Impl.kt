package com.newsapp.tv.`data`.db

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class NewsDatabase_Impl : NewsDatabase() {
  private val _rssFeedDao: Lazy<RssFeedDao> = lazy {
    RssFeedDao_Impl(this)
  }

  private val _newsItemDao: Lazy<NewsItemDao> = lazy {
    NewsItemDao_Impl(this)
  }

  private val _userPreferencesDao: Lazy<UserPreferencesDao> = lazy {
    UserPreferencesDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "f8c5e6e47a46cbbadb887802bb89beac", "6653dca6a51f36286076b97b93c5815b") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `rss_feeds` (`url` TEXT NOT NULL, `category` TEXT NOT NULL, `region` TEXT NOT NULL, `priorityRank` INTEGER NOT NULL, PRIMARY KEY(`url`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `news_items` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `description` TEXT, `link` TEXT, `category` TEXT NOT NULL, `region` TEXT NOT NULL, `publishDate` INTEGER NOT NULL, `isRead` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `user_preferences` (`id` INTEGER NOT NULL, `selectedCategories` TEXT NOT NULL, `selectedRegions` TEXT NOT NULL, `headlineDuration` INTEGER NOT NULL, `isDarkMode` INTEGER NOT NULL, `isAnimationPaused` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f8c5e6e47a46cbbadb887802bb89beac')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `rss_feeds`")
        connection.execSQL("DROP TABLE IF EXISTS `news_items`")
        connection.execSQL("DROP TABLE IF EXISTS `user_preferences`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsRssFeeds: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsRssFeeds.put("url", TableInfo.Column("url", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRssFeeds.put("category", TableInfo.Column("category", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRssFeeds.put("region", TableInfo.Column("region", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRssFeeds.put("priorityRank", TableInfo.Column("priorityRank", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysRssFeeds: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesRssFeeds: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoRssFeeds: TableInfo = TableInfo("rss_feeds", _columnsRssFeeds,
            _foreignKeysRssFeeds, _indicesRssFeeds)
        val _existingRssFeeds: TableInfo = read(connection, "rss_feeds")
        if (!_infoRssFeeds.equals(_existingRssFeeds)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |rss_feeds(com.newsapp.tv.data.model.RssFeed).
              | Expected:
              |""".trimMargin() + _infoRssFeeds + """
              |
              | Found:
              |""".trimMargin() + _existingRssFeeds)
        }
        val _columnsNewsItems: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsNewsItems.put("id", TableInfo.Column("id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("title", TableInfo.Column("title", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("description", TableInfo.Column("description", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("link", TableInfo.Column("link", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("category", TableInfo.Column("category", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("region", TableInfo.Column("region", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("publishDate", TableInfo.Column("publishDate", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsNewsItems.put("isRead", TableInfo.Column("isRead", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysNewsItems: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesNewsItems: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoNewsItems: TableInfo = TableInfo("news_items", _columnsNewsItems,
            _foreignKeysNewsItems, _indicesNewsItems)
        val _existingNewsItems: TableInfo = read(connection, "news_items")
        if (!_infoNewsItems.equals(_existingNewsItems)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |news_items(com.newsapp.tv.data.model.NewsItem).
              | Expected:
              |""".trimMargin() + _infoNewsItems + """
              |
              | Found:
              |""".trimMargin() + _existingNewsItems)
        }
        val _columnsUserPreferences: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsUserPreferences.put("id", TableInfo.Column("id", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsUserPreferences.put("selectedCategories", TableInfo.Column("selectedCategories",
            "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserPreferences.put("selectedRegions", TableInfo.Column("selectedRegions", "TEXT",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserPreferences.put("headlineDuration", TableInfo.Column("headlineDuration",
            "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserPreferences.put("isDarkMode", TableInfo.Column("isDarkMode", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUserPreferences.put("isAnimationPaused", TableInfo.Column("isAnimationPaused",
            "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysUserPreferences: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesUserPreferences: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoUserPreferences: TableInfo = TableInfo("user_preferences", _columnsUserPreferences,
            _foreignKeysUserPreferences, _indicesUserPreferences)
        val _existingUserPreferences: TableInfo = read(connection, "user_preferences")
        if (!_infoUserPreferences.equals(_existingUserPreferences)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |user_preferences(com.newsapp.tv.data.model.UserPreferences).
              | Expected:
              |""".trimMargin() + _infoUserPreferences + """
              |
              | Found:
              |""".trimMargin() + _existingUserPreferences)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "rss_feeds", "news_items",
        "user_preferences")
  }

  public override fun clearAllTables() {
    super.performClear(false, "rss_feeds", "news_items", "user_preferences")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(RssFeedDao::class, RssFeedDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(NewsItemDao::class, NewsItemDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(UserPreferencesDao::class,
        UserPreferencesDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun rssFeedDao(): RssFeedDao = _rssFeedDao.value

  public override fun newsItemDao(): NewsItemDao = _newsItemDao.value

  public override fun userPreferencesDao(): UserPreferencesDao = _userPreferencesDao.value
}
