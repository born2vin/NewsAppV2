package com.newsapp.tv.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.newsapp.tv.data.model.NewsCategory;
import com.newsapp.tv.data.model.NewsItem;
import com.newsapp.tv.data.model.NewsRegion;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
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
public final class NewsItemDao_Impl implements NewsItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<NewsItem> __insertionAdapterOfNewsItem;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldNews;

  private final SharedSQLiteStatement __preparedStmtOfUpdateReadStatus;

  public NewsItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfNewsItem = new EntityInsertionAdapter<NewsItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `news_items` (`id`,`title`,`description`,`link`,`category`,`region`,`publishDate`,`isRead`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final NewsItem entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        if (entity.getDescription() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescription());
        }
        if (entity.getLink() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getLink());
        }
        final String _tmp = __converters.fromNewsCategory(entity.getCategory());
        statement.bindString(5, _tmp);
        final String _tmp_1 = __converters.fromNewsRegion(entity.getRegion());
        statement.bindString(6, _tmp_1);
        statement.bindLong(7, entity.getPublishDate());
        final int _tmp_2 = entity.isRead() ? 1 : 0;
        statement.bindLong(8, _tmp_2);
      }
    };
    this.__preparedStmtOfDeleteOldNews = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM news_items WHERE publishDate < ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateReadStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE news_items SET isRead = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertNews(final NewsItem news, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfNewsItem.insert(news);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAllNews(final List<NewsItem> news,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfNewsItem.insert(news);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOldNews(final long timestamp, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldNews.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, timestamp);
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
          __preparedStmtOfDeleteOldNews.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateReadStatus(final String newsId, final boolean isRead,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateReadStatus.acquire();
        int _argIndex = 1;
        final int _tmp = isRead ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindString(_argIndex, newsId);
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
          __preparedStmtOfUpdateReadStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<NewsItem>> getAllNews() {
    final String _sql = "SELECT * FROM news_items ORDER BY publishDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"news_items"}, new Callable<List<NewsItem>>() {
      @Override
      @NonNull
      public List<NewsItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfLink = CursorUtil.getColumnIndexOrThrow(_cursor, "link");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfPublishDate = CursorUtil.getColumnIndexOrThrow(_cursor, "publishDate");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "isRead");
          final List<NewsItem> _result = new ArrayList<NewsItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NewsItem _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpLink;
            if (_cursor.isNull(_cursorIndexOfLink)) {
              _tmpLink = null;
            } else {
              _tmpLink = _cursor.getString(_cursorIndexOfLink);
            }
            final NewsCategory _tmpCategory;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __converters.toNewsCategory(_tmp);
            final NewsRegion _tmpRegion;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfRegion);
            _tmpRegion = __converters.toNewsRegion(_tmp_1);
            final long _tmpPublishDate;
            _tmpPublishDate = _cursor.getLong(_cursorIndexOfPublishDate);
            final boolean _tmpIsRead;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsRead);
            _tmpIsRead = _tmp_2 != 0;
            _item = new NewsItem(_tmpId,_tmpTitle,_tmpDescription,_tmpLink,_tmpCategory,_tmpRegion,_tmpPublishDate,_tmpIsRead);
            _result.add(_item);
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

  @Override
  public Flow<List<NewsItem>> getFilteredNews(final Set<? extends NewsCategory> categories,
      final Set<? extends NewsRegion> regions) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM news_items WHERE category IN (");
    final int _inputSize = categories.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(") AND region IN (");
    final int _inputSize_1 = regions.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize_1);
    _stringBuilder.append(") ORDER BY publishDate DESC");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize + _inputSize_1;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (NewsCategory _item : categories) {
      final String _tmp = __converters.fromNewsCategory(_item);
      _statement.bindString(_argIndex, _tmp);
      _argIndex++;
    }
    _argIndex = 1 + _inputSize;
    for (NewsRegion _item_1 : regions) {
      final String _tmp_1 = __converters.fromNewsRegion(_item_1);
      _statement.bindString(_argIndex, _tmp_1);
      _argIndex++;
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"news_items"}, new Callable<List<NewsItem>>() {
      @Override
      @NonNull
      public List<NewsItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfLink = CursorUtil.getColumnIndexOrThrow(_cursor, "link");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfPublishDate = CursorUtil.getColumnIndexOrThrow(_cursor, "publishDate");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "isRead");
          final List<NewsItem> _result = new ArrayList<NewsItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NewsItem _item_2;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpLink;
            if (_cursor.isNull(_cursorIndexOfLink)) {
              _tmpLink = null;
            } else {
              _tmpLink = _cursor.getString(_cursorIndexOfLink);
            }
            final NewsCategory _tmpCategory;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __converters.toNewsCategory(_tmp_2);
            final NewsRegion _tmpRegion;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfRegion);
            _tmpRegion = __converters.toNewsRegion(_tmp_3);
            final long _tmpPublishDate;
            _tmpPublishDate = _cursor.getLong(_cursorIndexOfPublishDate);
            final boolean _tmpIsRead;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsRead);
            _tmpIsRead = _tmp_4 != 0;
            _item_2 = new NewsItem(_tmpId,_tmpTitle,_tmpDescription,_tmpLink,_tmpCategory,_tmpRegion,_tmpPublishDate,_tmpIsRead);
            _result.add(_item_2);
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
