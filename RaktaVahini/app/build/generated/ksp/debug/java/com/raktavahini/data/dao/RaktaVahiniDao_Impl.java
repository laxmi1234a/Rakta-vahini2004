package com.raktavahini.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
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
import com.raktavahini.data.entities.DonationLogEntity;
import com.raktavahini.data.entities.DonorEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RaktaVahiniDao_Impl implements RaktaVahiniDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DonorEntity> __insertionAdapterOfDonorEntity;

  private final EntityInsertionAdapter<DonationLogEntity> __insertionAdapterOfDonationLogEntity;

  private final EntityDeletionOrUpdateAdapter<DonorEntity> __deletionAdapterOfDonorEntity;

  private final EntityDeletionOrUpdateAdapter<DonationLogEntity> __deletionAdapterOfDonationLogEntity;

  private final EntityDeletionOrUpdateAdapter<DonorEntity> __updateAdapterOfDonorEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLastDonationDate;

  private final SharedSQLiteStatement __preparedStmtOfUpdateEligibilityToggle;

  public RaktaVahiniDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDonorEntity = new EntityInsertionAdapter<DonorEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `donors` (`donorId`,`name`,`phoneNumber`,`bloodGroup`,`city`,`pincode`,`lastDonationDate`,`isManuallyEligible`,`registeredAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DonorEntity entity) {
        statement.bindLong(1, entity.getDonorId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getPhoneNumber());
        statement.bindString(4, entity.getBloodGroup());
        statement.bindString(5, entity.getCity());
        statement.bindString(6, entity.getPincode());
        statement.bindLong(7, entity.getLastDonationDate());
        final int _tmp = entity.isManuallyEligible() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindLong(9, entity.getRegisteredAt());
      }
    };
    this.__insertionAdapterOfDonationLogEntity = new EntityInsertionAdapter<DonationLogEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `donation_log` (`logId`,`donorId`,`donationDate`,`hospital`,`city`,`unitsGiven`,`recipientNote`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DonationLogEntity entity) {
        statement.bindLong(1, entity.getLogId());
        statement.bindLong(2, entity.getDonorId());
        statement.bindLong(3, entity.getDonationDate());
        statement.bindString(4, entity.getHospital());
        statement.bindString(5, entity.getCity());
        statement.bindLong(6, entity.getUnitsGiven());
        statement.bindString(7, entity.getRecipientNote());
      }
    };
    this.__deletionAdapterOfDonorEntity = new EntityDeletionOrUpdateAdapter<DonorEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `donors` WHERE `donorId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DonorEntity entity) {
        statement.bindLong(1, entity.getDonorId());
      }
    };
    this.__deletionAdapterOfDonationLogEntity = new EntityDeletionOrUpdateAdapter<DonationLogEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `donation_log` WHERE `logId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DonationLogEntity entity) {
        statement.bindLong(1, entity.getLogId());
      }
    };
    this.__updateAdapterOfDonorEntity = new EntityDeletionOrUpdateAdapter<DonorEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `donors` SET `donorId` = ?,`name` = ?,`phoneNumber` = ?,`bloodGroup` = ?,`city` = ?,`pincode` = ?,`lastDonationDate` = ?,`isManuallyEligible` = ?,`registeredAt` = ? WHERE `donorId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DonorEntity entity) {
        statement.bindLong(1, entity.getDonorId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getPhoneNumber());
        statement.bindString(4, entity.getBloodGroup());
        statement.bindString(5, entity.getCity());
        statement.bindString(6, entity.getPincode());
        statement.bindLong(7, entity.getLastDonationDate());
        final int _tmp = entity.isManuallyEligible() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindLong(9, entity.getRegisteredAt());
        statement.bindLong(10, entity.getDonorId());
      }
    };
    this.__preparedStmtOfUpdateLastDonationDate = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE donors SET lastDonationDate = ? WHERE donorId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateEligibilityToggle = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE donors SET isManuallyEligible = ? WHERE donorId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertDonor(final DonorEntity donor, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDonorEntity.insertAndReturnId(donor);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertDonationLog(final DonationLogEntity log,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDonationLogEntity.insertAndReturnId(log);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteDonor(final DonorEntity donor, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfDonorEntity.handle(donor);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteDonationLog(final DonationLogEntity log,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfDonationLogEntity.handle(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDonor(final DonorEntity donor, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfDonorEntity.handle(donor);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateLastDonationDate(final long id, final long dateMs,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLastDonationDate.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, dateMs);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateLastDonationDate.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateEligibilityToggle(final long id, final boolean eligible,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateEligibilityToggle.acquire();
        int _argIndex = 1;
        final int _tmp = eligible ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateEligibilityToggle.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<DonorEntity>> getAllDonors() {
    final String _sql = "SELECT * FROM donors ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donors"}, false, new Callable<List<DonorEntity>>() {
      @Override
      @Nullable
      public List<DonorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final List<DonorEntity> _result = new ArrayList<DonorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DonorEntity _item;
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _item = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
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
  public Object getDonorById(final long id, final Continuation<? super DonorEntity> $completion) {
    final String _sql = "SELECT * FROM donors WHERE donorId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DonorEntity>() {
      @Override
      @Nullable
      public DonorEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final DonorEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _result = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<DonorEntity> getDonorByIdLive(final long id) {
    final String _sql = "SELECT * FROM donors WHERE donorId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donors"}, false, new Callable<DonorEntity>() {
      @Override
      @Nullable
      public DonorEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final DonorEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _result = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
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

  @Override
  public LiveData<DonorEntity> getMyProfile() {
    final String _sql = "SELECT * FROM donors ORDER BY registeredAt ASC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donors"}, false, new Callable<DonorEntity>() {
      @Override
      @Nullable
      public DonorEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final DonorEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _result = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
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

  @Override
  public Object getMyProfileOnce(final Continuation<? super DonorEntity> $completion) {
    final String _sql = "SELECT * FROM donors ORDER BY registeredAt ASC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DonorEntity>() {
      @Override
      @Nullable
      public DonorEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final DonorEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _result = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object searchEligibleDonors(final List<String> compatibleGroups,
      final Continuation<? super List<DonorEntity>> $completion) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("\n");
    _stringBuilder.append("        SELECT * FROM donors");
    _stringBuilder.append("\n");
    _stringBuilder.append("        WHERE bloodGroup IN (");
    final int _inputSize = compatibleGroups.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    _stringBuilder.append("\n");
    _stringBuilder.append("        AND isManuallyEligible = 1");
    _stringBuilder.append("\n");
    _stringBuilder.append("        ORDER BY name ASC");
    _stringBuilder.append("\n");
    _stringBuilder.append("    ");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : compatibleGroups) {
      _statement.bindString(_argIndex, _item);
      _argIndex++;
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<DonorEntity>>() {
      @Override
      @NonNull
      public List<DonorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final List<DonorEntity> _result = new ArrayList<DonorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DonorEntity _item_1;
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _item_1 = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
            _result.add(_item_1);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object searchEligibleDonorsByLocation(final List<String> compatibleGroups,
      final String location, final Continuation<? super List<DonorEntity>> $completion) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("\n");
    _stringBuilder.append("        SELECT * FROM donors");
    _stringBuilder.append("\n");
    _stringBuilder.append("        WHERE bloodGroup IN (");
    final int _inputSize = compatibleGroups.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    _stringBuilder.append("\n");
    _stringBuilder.append("        AND isManuallyEligible = 1");
    _stringBuilder.append("\n");
    _stringBuilder.append("        AND (city LIKE '%' || ");
    _stringBuilder.append("?");
    _stringBuilder.append(" || '%' OR pincode LIKE '%' || ");
    _stringBuilder.append("?");
    _stringBuilder.append(" || '%')");
    _stringBuilder.append("\n");
    _stringBuilder.append("        ORDER BY name ASC");
    _stringBuilder.append("\n");
    _stringBuilder.append("    ");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 2 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (String _item : compatibleGroups) {
      _statement.bindString(_argIndex, _item);
      _argIndex++;
    }
    _argIndex = 1 + _inputSize;
    _statement.bindString(_argIndex, location);
    _argIndex = 2 + _inputSize;
    _statement.bindString(_argIndex, location);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<DonorEntity>>() {
      @Override
      @NonNull
      public List<DonorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final List<DonorEntity> _result = new ArrayList<DonorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DonorEntity _item_1;
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _item_1 = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
            _result.add(_item_1);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<DonorEntity>> getDonorsByGroup(final String group) {
    final String _sql = "SELECT * FROM donors WHERE bloodGroup = ? ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, group);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donors"}, false, new Callable<List<DonorEntity>>() {
      @Override
      @Nullable
      public List<DonorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPincode = CursorUtil.getColumnIndexOrThrow(_cursor, "pincode");
          final int _cursorIndexOfLastDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastDonationDate");
          final int _cursorIndexOfIsManuallyEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isManuallyEligible");
          final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
          final List<DonorEntity> _result = new ArrayList<DonorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DonorEntity _item;
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpBloodGroup;
            _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpPincode;
            _tmpPincode = _cursor.getString(_cursorIndexOfPincode);
            final long _tmpLastDonationDate;
            _tmpLastDonationDate = _cursor.getLong(_cursorIndexOfLastDonationDate);
            final boolean _tmpIsManuallyEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsManuallyEligible);
            _tmpIsManuallyEligible = _tmp != 0;
            final long _tmpRegisteredAt;
            _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
            _item = new DonorEntity(_tmpDonorId,_tmpName,_tmpPhoneNumber,_tmpBloodGroup,_tmpCity,_tmpPincode,_tmpLastDonationDate,_tmpIsManuallyEligible,_tmpRegisteredAt);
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
  public LiveData<Integer> getTotalDonorCount() {
    final String _sql = "SELECT COUNT(*) FROM donors";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donors"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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

  @Override
  public LiveData<Integer> getEligibleCountForGroup(final String group) {
    final String _sql = "SELECT COUNT(*) FROM donors WHERE bloodGroup = ? AND isManuallyEligible = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, group);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donors"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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

  @Override
  public LiveData<List<DonationLogEntity>> getDonationLogForDonor(final long donorId) {
    final String _sql = "SELECT * FROM donation_log WHERE donorId = ? ORDER BY donationDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, donorId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donation_log"}, false, new Callable<List<DonationLogEntity>>() {
      @Override
      @Nullable
      public List<DonationLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfLogId = CursorUtil.getColumnIndexOrThrow(_cursor, "logId");
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "donationDate");
          final int _cursorIndexOfHospital = CursorUtil.getColumnIndexOrThrow(_cursor, "hospital");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfUnitsGiven = CursorUtil.getColumnIndexOrThrow(_cursor, "unitsGiven");
          final int _cursorIndexOfRecipientNote = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientNote");
          final List<DonationLogEntity> _result = new ArrayList<DonationLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DonationLogEntity _item;
            final long _tmpLogId;
            _tmpLogId = _cursor.getLong(_cursorIndexOfLogId);
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final long _tmpDonationDate;
            _tmpDonationDate = _cursor.getLong(_cursorIndexOfDonationDate);
            final String _tmpHospital;
            _tmpHospital = _cursor.getString(_cursorIndexOfHospital);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final int _tmpUnitsGiven;
            _tmpUnitsGiven = _cursor.getInt(_cursorIndexOfUnitsGiven);
            final String _tmpRecipientNote;
            _tmpRecipientNote = _cursor.getString(_cursorIndexOfRecipientNote);
            _item = new DonationLogEntity(_tmpLogId,_tmpDonorId,_tmpDonationDate,_tmpHospital,_tmpCity,_tmpUnitsGiven,_tmpRecipientNote);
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
  public LiveData<Integer> getTotalDonationsForDonor(final long donorId) {
    final String _sql = "SELECT COUNT(*) FROM donation_log WHERE donorId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, donorId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donation_log"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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

  @Override
  public LiveData<List<DonationLogEntity>> getAllDonationLogs() {
    final String _sql = "SELECT * FROM donation_log ORDER BY donationDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"donation_log"}, false, new Callable<List<DonationLogEntity>>() {
      @Override
      @Nullable
      public List<DonationLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfLogId = CursorUtil.getColumnIndexOrThrow(_cursor, "logId");
          final int _cursorIndexOfDonorId = CursorUtil.getColumnIndexOrThrow(_cursor, "donorId");
          final int _cursorIndexOfDonationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "donationDate");
          final int _cursorIndexOfHospital = CursorUtil.getColumnIndexOrThrow(_cursor, "hospital");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfUnitsGiven = CursorUtil.getColumnIndexOrThrow(_cursor, "unitsGiven");
          final int _cursorIndexOfRecipientNote = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientNote");
          final List<DonationLogEntity> _result = new ArrayList<DonationLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DonationLogEntity _item;
            final long _tmpLogId;
            _tmpLogId = _cursor.getLong(_cursorIndexOfLogId);
            final long _tmpDonorId;
            _tmpDonorId = _cursor.getLong(_cursorIndexOfDonorId);
            final long _tmpDonationDate;
            _tmpDonationDate = _cursor.getLong(_cursorIndexOfDonationDate);
            final String _tmpHospital;
            _tmpHospital = _cursor.getString(_cursorIndexOfHospital);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final int _tmpUnitsGiven;
            _tmpUnitsGiven = _cursor.getInt(_cursorIndexOfUnitsGiven);
            final String _tmpRecipientNote;
            _tmpRecipientNote = _cursor.getString(_cursorIndexOfRecipientNote);
            _item = new DonationLogEntity(_tmpLogId,_tmpDonorId,_tmpDonationDate,_tmpHospital,_tmpCity,_tmpUnitsGiven,_tmpRecipientNote);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
