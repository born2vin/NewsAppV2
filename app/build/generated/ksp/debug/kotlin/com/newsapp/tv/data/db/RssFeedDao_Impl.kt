package com.newsapp.tv.`data`.db

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.newsapp.tv.`data`.model.NewsCategory
import com.newsapp.tv.`data`.model.NewsRegion
import com.newsapp.tv.`data`.model.RssFeed
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class RssFeedDao_Impl(
  __db: RoomDatabase,
) : RssFeedDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfRssFeed: EntityInsertAdapter<RssFeed>

  private val __converters: Converters = Converters()

  private val __deleteAdapterOfRssFeed: EntityDeleteOrUpdateAdapter<RssFeed>

  private val __updateAdapterOfRssFeed: EntityDeleteOrUpdateAdapter<RssFeed>
  init {
    this.__db = __db
    this.__insertAdapterOfRssFeed = object : EntityInsertAdapter<RssFeed>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `rss_feeds` (`url`,`category`,`region`,`priorityRank`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: RssFeed) {
        statement.bindText(1, entity.url)
        val _tmp: String = __converters.fromNewsCategory(entity.category)
        statement.bindText(2, _tmp)
        val _tmp_1: String = __converters.fromNewsRegion(entity.region)
        statement.bindText(3, _tmp_1)
        statement.bindLong(4, entity.priorityRank.toLong())
      }
    }
    this.__deleteAdapterOfRssFeed = object : EntityDeleteOrUpdateAdapter<RssFeed>() {
      protected override fun createQuery(): String = "DELETE FROM `rss_feeds` WHERE `url` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: RssFeed) {
        statement.bindText(1, entity.url)
      }
    }
    this.__updateAdapterOfRssFeed = object : EntityDeleteOrUpdateAdapter<RssFeed>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `rss_feeds` SET `url` = ?,`category` = ?,`region` = ?,`priorityRank` = ? WHERE `url` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: RssFeed) {
        statement.bindText(1, entity.url)
        val _tmp: String = __converters.fromNewsCategory(entity.category)
        statement.bindText(2, _tmp)
        val _tmp_1: String = __converters.fromNewsRegion(entity.region)
        statement.bindText(3, _tmp_1)
        statement.bindLong(4, entity.priorityRank.toLong())
        statement.bindText(5, entity.url)
      }
    }
  }

  public override suspend fun insertFeed(feed: RssFeed): Unit = performSuspending(__db, false, true)
      { _connection ->
    __insertAdapterOfRssFeed.insert(_connection, feed)
  }

  public override suspend fun deleteFeed(feed: RssFeed): Unit = performSuspending(__db, false, true)
      { _connection ->
    __deleteAdapterOfRssFeed.handle(_connection, feed)
  }

  public override suspend fun updateFeed(feed: RssFeed): Unit = performSuspending(__db, false, true)
      { _connection ->
    __updateAdapterOfRssFeed.handle(_connection, feed)
  }

  public override fun getAllFeeds(): Flow<List<RssFeed>> {
    val _sql: String = "SELECT * FROM rss_feeds ORDER BY priorityRank DESC"
    return createFlow(__db, false, arrayOf("rss_feeds")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRegion: Int = getColumnIndexOrThrow(_stmt, "region")
        val _columnIndexOfPriorityRank: Int = getColumnIndexOrThrow(_stmt, "priorityRank")
        val _result: MutableList<RssFeed> = mutableListOf()
        while (_stmt.step()) {
          val _item: RssFeed
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpCategory: NewsCategory
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfCategory)
          _tmpCategory = __converters.toNewsCategory(_tmp)
          val _tmpRegion: NewsRegion
          val _tmp_1: String
          _tmp_1 = _stmt.getText(_columnIndexOfRegion)
          _tmpRegion = __converters.toNewsRegion(_tmp_1)
          val _tmpPriorityRank: Int
          _tmpPriorityRank = _stmt.getLong(_columnIndexOfPriorityRank).toInt()
          _item = RssFeed(_tmpUrl,_tmpCategory,_tmpRegion,_tmpPriorityRank)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getFilteredFeeds(categories: Set<NewsCategory>, regions: Set<NewsRegion>):
      Flow<List<RssFeed>> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM rss_feeds WHERE category IN (")
    val _inputSize: Int = categories.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") AND region IN (")
    val _inputSize_1: Int = regions.size
    appendPlaceholders(_stringBuilder, _inputSize_1)
    _stringBuilder.append(") ORDER BY priorityRank DESC")
    val _sql: String = _stringBuilder.toString()
    return createFlow(__db, false, arrayOf("rss_feeds")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: NewsCategory in categories) {
          val _tmp: String = __converters.fromNewsCategory(_item)
          _stmt.bindText(_argIndex, _tmp)
          _argIndex++
        }
        _argIndex = 1 + _inputSize
        for (_item_1: NewsRegion in regions) {
          val _tmp_1: String = __converters.fromNewsRegion(_item_1)
          _stmt.bindText(_argIndex, _tmp_1)
          _argIndex++
        }
        val _columnIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRegion: Int = getColumnIndexOrThrow(_stmt, "region")
        val _columnIndexOfPriorityRank: Int = getColumnIndexOrThrow(_stmt, "priorityRank")
        val _result: MutableList<RssFeed> = mutableListOf()
        while (_stmt.step()) {
          val _item_2: RssFeed
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_columnIndexOfUrl)
          val _tmpCategory: NewsCategory
          val _tmp_2: String
          _tmp_2 = _stmt.getText(_columnIndexOfCategory)
          _tmpCategory = __converters.toNewsCategory(_tmp_2)
          val _tmpRegion: NewsRegion
          val _tmp_3: String
          _tmp_3 = _stmt.getText(_columnIndexOfRegion)
          _tmpRegion = __converters.toNewsRegion(_tmp_3)
          val _tmpPriorityRank: Int
          _tmpPriorityRank = _stmt.getLong(_columnIndexOfPriorityRank).toInt()
          _item_2 = RssFeed(_tmpUrl,_tmpCategory,_tmpRegion,_tmpPriorityRank)
          _result.add(_item_2)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteFeedByUrl(url: String) {
    val _sql: String = "DELETE FROM rss_feeds WHERE url = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, url)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearAllFeeds() {
    val _sql: String = "DELETE FROM rss_feeds"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
