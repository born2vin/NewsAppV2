package com.newsapp.tv.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.newsapp.tv.data.model.NewsCategory;
import com.newsapp.tv.data.model.NewsRegion;
import com.newsapp.tv.data.model.UserPreferences;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserPreferencesDao_Impl implements UserPreferencesDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserPreferences> __insertionAdapterOfUserPreferences;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfUpdateDarkMode;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAnimationPause;

  public UserPreferencesDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserPreferences = new EntityInsertionAdapter<UserPreferences>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `user_preferences` (`id`,`selectedCategories`,`selectedRegions`,`headlineDuration`,`isDarkMode`,`isAnimationPaused`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserPreferences entity) {
        statement.bindLong(1, entity.getId());
        final String _tmp = __converters.fromNewsCategorySet(entity.getSelectedCategories());
        statement.bindString(2, _tmp);
        final String _tmp_1 = __converters.fromNewsRegionSet(entity.getSelectedRegions());
        statement.bindString(3, _tmp_1);
        statement.bindLong(4, entity.getHeadlineDuration());
        final int _tmp_2 = entity.isDarkMode() ? 1 : 0;
        statement.bindLong(5, _tmp_2);
        final int _tmp_3 = entity.isAnimationPaused() ? 1 : 0;
        statement.bindLong(6, _tmp_3);
      }
    };
    this.__preparedStmtOfUpdateDarkMode = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_preferences SET isDarkMode = ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateAnimationPause = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE user_preferences SET isAnimationPaused = ? WHERE id = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertUserPreferences(final UserPreferences preferences,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserPreferences.insert(preferences);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDarkMode(final boolean isDarkMode,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateDarkMode.acquire();
        int _argIndex = 1;
        final int _tmp = isDarkMode ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateDarkMode.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAnimationPause(final boolean isPaused,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAnimationPause.acquire();
        int _argIndex = 1;
        final int _tmp = isPaused ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateAnimationPause.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserPreferences> getUserPreferences() {
    final String _sql = "SELECT * FROM user_preferences WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_preferences"}, new Callable<UserPreferences>() {
      @Override
      @Nullable
      public UserPreferences call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSelectedCategories = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedCategories");
          final int _cursorIndexOfSelectedRegions = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedRegions");
          final int _cursorIndexOfHeadlineDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "headlineDuration");
          final int _cursorIndexOfIsDarkMode = CursorUtil.getColumnIndexOrThrow(_cursor, "isDarkMode");
          final int _cursorIndexOfIsAnimationPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isAnimationPaused");
          final UserPreferences _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final Set<NewsCategory> _tmpSelectedCategories;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfSelectedCategories);
            _tmpSelectedCategories = __converters.toNewsCategorySet(_tmp);
            final Set<NewsRegion> _tmpSelectedRegions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfSelectedRegions);
            _tmpSelectedRegions = __converters.toNewsRegionSet(_tmp_1);
            final int _tmpHeadlineDuration;
            _tmpHeadlineDuration = _cursor.getInt(_cursorIndexOfHeadlineDuration);
            final boolean _tmpIsDarkMode;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsDarkMode);
            _tmpIsDarkMode = _tmp_2 != 0;
            final boolean _tmpIsAnimationPaused;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsAnimationPaused);
            _tmpIsAnimationPaused = _tmp_3 != 0;
            _result = new UserPreferences(_tmpId,_tmpSelectedCategories,_tmpSelectedRegions,_tmpHeadlineDuration,_tmpIsDarkMode,_tmpIsAnimationPaused);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
