package com.newsapp.tv.`data`.db

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.newsapp.tv.`data`.model.NewsCategory
import com.newsapp.tv.`data`.model.NewsItem
import com.newsapp.tv.`data`.model.NewsRegion
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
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
public class NewsItemDao_Impl(
  __db: RoomDatabase,
) : NewsItemDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfNewsItem: EntityInsertAdapter<NewsItem>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__insertAdapterOfNewsItem = object : EntityInsertAdapter<NewsItem>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `news_items` (`id`,`title`,`description`,`link`,`category`,`region`,`publishDate`,`isRead`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: NewsItem) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpDescription)
        }
        val _tmpLink: String? = entity.link
        if (_tmpLink == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpLink)
        }
        val _tmp: String = __converters.fromNewsCategory(entity.category)
        statement.bindText(5, _tmp)
        val _tmp_1: String = __converters.fromNewsRegion(entity.region)
        statement.bindText(6, _tmp_1)
        statement.bindLong(7, entity.publishDate)
        val _tmp_2: Int = if (entity.isRead) 1 else 0
        statement.bindLong(8, _tmp_2.toLong())
      }
    }
  }

  public override suspend fun insertNews(news: NewsItem): Unit = performSuspending(__db, false,
      true) { _connection ->
    __insertAdapterOfNewsItem.insert(_connection, news)
  }

  public override suspend fun insertAllNews(news: List<NewsItem>): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfNewsItem.insert(_connection, news)
  }

  public override fun getAllNews(): Flow<List<NewsItem>> {
    val _sql: String = "SELECT * FROM news_items ORDER BY publishDate DESC"
    return createFlow(__db, false, arrayOf("news_items")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfLink: Int = getColumnIndexOrThrow(_stmt, "link")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRegion: Int = getColumnIndexOrThrow(_stmt, "region")
        val _columnIndexOfPublishDate: Int = getColumnIndexOrThrow(_stmt, "publishDate")
        val _columnIndexOfIsRead: Int = getColumnIndexOrThrow(_stmt, "isRead")
        val _result: MutableList<NewsItem> = mutableListOf()
        while (_stmt.step()) {
          val _item: NewsItem
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpLink: String?
          if (_stmt.isNull(_columnIndexOfLink)) {
            _tmpLink = null
          } else {
            _tmpLink = _stmt.getText(_columnIndexOfLink)
          }
          val _tmpCategory: NewsCategory
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfCategory)
          _tmpCategory = __converters.toNewsCategory(_tmp)
          val _tmpRegion: NewsRegion
          val _tmp_1: String
          _tmp_1 = _stmt.getText(_columnIndexOfRegion)
          _tmpRegion = __converters.toNewsRegion(_tmp_1)
          val _tmpPublishDate: Long
          _tmpPublishDate = _stmt.getLong(_columnIndexOfPublishDate)
          val _tmpIsRead: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsRead).toInt()
          _tmpIsRead = _tmp_2 != 0
          _item =
              NewsItem(_tmpId,_tmpTitle,_tmpDescription,_tmpLink,_tmpCategory,_tmpRegion,_tmpPublishDate,_tmpIsRead)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getFilteredNews(categories: Set<NewsCategory>, regions: Set<NewsRegion>):
      Flow<List<NewsItem>> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT * FROM news_items WHERE category IN (")
    val _inputSize: Int = categories.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") AND region IN (")
    val _inputSize_1: Int = regions.size
    appendPlaceholders(_stringBuilder, _inputSize_1)
    _stringBuilder.append(") ORDER BY publishDate DESC")
    val _sql: String = _stringBuilder.toString()
    return createFlow(__db, false, arrayOf("news_items")) { _connection ->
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
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfLink: Int = getColumnIndexOrThrow(_stmt, "link")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfRegion: Int = getColumnIndexOrThrow(_stmt, "region")
        val _columnIndexOfPublishDate: Int = getColumnIndexOrThrow(_stmt, "publishDate")
        val _columnIndexOfIsRead: Int = getColumnIndexOrThrow(_stmt, "isRead")
        val _result: MutableList<NewsItem> = mutableListOf()
        while (_stmt.step()) {
          val _item_2: NewsItem
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpLink: String?
          if (_stmt.isNull(_columnIndexOfLink)) {
            _tmpLink = null
          } else {
            _tmpLink = _stmt.getText(_columnIndexOfLink)
          }
          val _tmpCategory: NewsCategory
          val _tmp_2: String
          _tmp_2 = _stmt.getText(_columnIndexOfCategory)
          _tmpCategory = __converters.toNewsCategory(_tmp_2)
          val _tmpRegion: NewsRegion
          val _tmp_3: String
          _tmp_3 = _stmt.getText(_columnIndexOfRegion)
          _tmpRegion = __converters.toNewsRegion(_tmp_3)
          val _tmpPublishDate: Long
          _tmpPublishDate = _stmt.getLong(_columnIndexOfPublishDate)
          val _tmpIsRead: Boolean
          val _tmp_4: Int
          _tmp_4 = _stmt.getLong(_columnIndexOfIsRead).toInt()
          _tmpIsRead = _tmp_4 != 0
          _item_2 =
              NewsItem(_tmpId,_tmpTitle,_tmpDescription,_tmpLink,_tmpCategory,_tmpRegion,_tmpPublishDate,_tmpIsRead)
          _result.add(_item_2)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteOldNews(timestamp: Long) {
    val _sql: String = "DELETE FROM news_items WHERE publishDate < ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, timestamp)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateReadStatus(newsId: String, isRead: Boolean) {
    val _sql: String = "UPDATE news_items SET isRead = ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (isRead) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _argIndex = 2
        _stmt.bindText(_argIndex, newsId)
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
