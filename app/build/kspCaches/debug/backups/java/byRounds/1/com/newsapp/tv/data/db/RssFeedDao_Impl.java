package com.newsapp.tv.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.newsapp.tv.data.model.NewsCategory;
import com.newsapp.tv.data.model.NewsRegion;
import com.newsapp.tv.data.model.RssFeed;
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
public final class RssFeedDao_Impl implements RssFeedDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RssFeed> __insertionAdapterOfRssFeed;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<RssFeed> __deletionAdapterOfRssFeed;

  private final SharedSQLiteStatement __preparedStmtOfDeleteFeedByUrl;

  private final SharedSQLiteStatement __preparedStmtOfClearAllFeeds;

  public RssFeedDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRssFeed = new EntityInsertionAdapter<RssFeed>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `rss_feeds` (`url`,`category`,`region`,`priorityRank`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RssFeed entity) {
        statement.bindString(1, entity.getUrl());
        final String _tmp = __converters.fromNewsCategory(entity.getCategory());
        statement.bindString(2, _tmp);
        final String _tmp_1 = __converters.fromNewsRegion(entity.getRegion());
        statement.bindString(3, _tmp_1);
        statement.bindLong(4, entity.getPriorityRank());
      }
    };
    this.__deletionAdapterOfRssFeed = new EntityDeletionOrUpdateAdapter<RssFeed>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `rss_feeds` WHERE `url` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RssFeed entity) {
        statement.bindString(1, entity.getUrl());
      }
    };
    this.__preparedStmtOfDeleteFeedByUrl = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM rss_feeds WHERE url = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAllFeeds = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM rss_feeds";
        return _query;
      }
    };
  }

  @Override
  public Object insertFeed(final RssFeed feed, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRssFeed.insert(feed);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteFeed(final RssFeed feed, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfRssFeed.handle(feed);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteFeedByUrl(final String url, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteFeedByUrl.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, url);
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
          __preparedStmtOfDeleteFeedByUrl.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllFeeds(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllFeeds.acquire();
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
          __preparedStmtOfClearAllFeeds.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RssFeed>> getAllFeeds() {
    final String _sql = "SELECT * FROM rss_feeds ORDER BY priorityRank DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rss_feeds"}, new Callable<List<RssFeed>>() {
      @Override
      @NonNull
      public List<RssFeed> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfPriorityRank = CursorUtil.getColumnIndexOrThrow(_cursor, "priorityRank");
          final List<RssFeed> _result = new ArrayList<RssFeed>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RssFeed _item;
            final String _tmpUrl;
            _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
            final NewsCategory _tmpCategory;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __converters.toNewsCategory(_tmp);
            final NewsRegion _tmpRegion;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfRegion);
            _tmpRegion = __converters.toNewsRegion(_tmp_1);
            final int _tmpPriorityRank;
            _tmpPriorityRank = _cursor.getInt(_cursorIndexOfPriorityRank);
            _item = new RssFeed(_tmpUrl,_tmpCategory,_tmpRegion,_tmpPriorityRank);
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
  public Flow<List<RssFeed>> getFilteredFeeds(final Set<? extends NewsCategory> categories,
      final Set<? extends NewsRegion> regions) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM rss_feeds WHERE category IN (");
    final int _inputSize = categories.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(") AND region IN (");
    final int _inputSize_1 = regions.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize_1);
    _stringBuilder.append(") ORDER BY priorityRank DESC");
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
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rss_feeds"}, new Callable<List<RssFeed>>() {
      @Override
      @NonNull
      public List<RssFeed> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfPriorityRank = CursorUtil.getColumnIndexOrThrow(_cursor, "priorityRank");
          final List<RssFeed> _result = new ArrayList<RssFeed>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RssFeed _item_2;
            final String _tmpUrl;
            _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
            final NewsCategory _tmpCategory;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __converters.toNewsCategory(_tmp_2);
            final NewsRegion _tmpRegion;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfRegion);
            _tmpRegion = __converters.toNewsRegion(_tmp_3);
            final int _tmpPriorityRank;
            _tmpPriorityRank = _cursor.getInt(_cursorIndexOfPriorityRank);
            _item_2 = new RssFeed(_tmpUrl,_tmpCategory,_tmpRegion,_tmpPriorityRank);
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
