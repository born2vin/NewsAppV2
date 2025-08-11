package com.newsapp.tv.`data`.db

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.newsapp.tv.`data`.model.NewsCategory
import com.newsapp.tv.`data`.model.NewsRegion
import com.newsapp.tv.`data`.model.UserPreferences
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.Set
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class UserPreferencesDao_Impl(
  __db: RoomDatabase,
) : UserPreferencesDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfUserPreferences: EntityInsertAdapter<UserPreferences>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__insertAdapterOfUserPreferences = object : EntityInsertAdapter<UserPreferences>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `user_preferences` (`id`,`selectedCategories`,`selectedRegions`,`headlineDuration`,`isDarkMode`,`isAnimationPaused`) VALUES (?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: UserPreferences) {
        statement.bindLong(1, entity.id.toLong())
        val _tmp: String = __converters.fromNewsCategorySet(entity.selectedCategories)
        statement.bindText(2, _tmp)
        val _tmp_1: String = __converters.fromNewsRegionSet(entity.selectedRegions)
        statement.bindText(3, _tmp_1)
        statement.bindLong(4, entity.headlineDuration.toLong())
        val _tmp_2: Int = if (entity.isDarkMode) 1 else 0
        statement.bindLong(5, _tmp_2.toLong())
        val _tmp_3: Int = if (entity.isAnimationPaused) 1 else 0
        statement.bindLong(6, _tmp_3.toLong())
      }
    }
  }

  public override suspend fun insertUserPreferences(preferences: UserPreferences): Unit =
      performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfUserPreferences.insert(_connection, preferences)
  }

  public override fun getUserPreferences(): Flow<UserPreferences?> {
    val _sql: String = "SELECT * FROM user_preferences WHERE id = 1"
    return createFlow(__db, false, arrayOf("user_preferences")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSelectedCategories: Int = getColumnIndexOrThrow(_stmt,
            "selectedCategories")
        val _columnIndexOfSelectedRegions: Int = getColumnIndexOrThrow(_stmt, "selectedRegions")
        val _columnIndexOfHeadlineDuration: Int = getColumnIndexOrThrow(_stmt, "headlineDuration")
        val _columnIndexOfIsDarkMode: Int = getColumnIndexOrThrow(_stmt, "isDarkMode")
        val _columnIndexOfIsAnimationPaused: Int = getColumnIndexOrThrow(_stmt, "isAnimationPaused")
        val _result: UserPreferences?
        if (_stmt.step()) {
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpSelectedCategories: Set<NewsCategory>
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfSelectedCategories)
          _tmpSelectedCategories = __converters.toNewsCategorySet(_tmp)
          val _tmpSelectedRegions: Set<NewsRegion>
          val _tmp_1: String
          _tmp_1 = _stmt.getText(_columnIndexOfSelectedRegions)
          _tmpSelectedRegions = __converters.toNewsRegionSet(_tmp_1)
          val _tmpHeadlineDuration: Int
          _tmpHeadlineDuration = _stmt.getLong(_columnIndexOfHeadlineDuration).toInt()
          val _tmpIsDarkMode: Boolean
          val _tmp_2: Int
          _tmp_2 = _stmt.getLong(_columnIndexOfIsDarkMode).toInt()
          _tmpIsDarkMode = _tmp_2 != 0
          val _tmpIsAnimationPaused: Boolean
          val _tmp_3: Int
          _tmp_3 = _stmt.getLong(_columnIndexOfIsAnimationPaused).toInt()
          _tmpIsAnimationPaused = _tmp_3 != 0
          _result =
              UserPreferences(_tmpId,_tmpSelectedCategories,_tmpSelectedRegions,_tmpHeadlineDuration,_tmpIsDarkMode,_tmpIsAnimationPaused)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateDarkMode(isDarkMode: Boolean) {
    val _sql: String = "UPDATE user_preferences SET isDarkMode = ? WHERE id = 1"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (isDarkMode) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun updateAnimationPause(isPaused: Boolean) {
    val _sql: String = "UPDATE user_preferences SET isAnimationPaused = ? WHERE id = 1"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: Int = if (isPaused) 1 else 0
        _stmt.bindLong(_argIndex, _tmp.toLong())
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
