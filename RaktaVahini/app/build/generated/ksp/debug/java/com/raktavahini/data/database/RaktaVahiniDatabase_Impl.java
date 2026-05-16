package com.raktavahini.data.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.raktavahini.data.dao.RaktaVahiniDao;
import com.raktavahini.data.dao.RaktaVahiniDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RaktaVahiniDatabase_Impl extends RaktaVahiniDatabase {
  private volatile RaktaVahiniDao _raktaVahiniDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `donors` (`donorId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `phoneNumber` TEXT NOT NULL, `bloodGroup` TEXT NOT NULL, `city` TEXT NOT NULL, `pincode` TEXT NOT NULL, `lastDonationDate` INTEGER NOT NULL, `isManuallyEligible` INTEGER NOT NULL, `registeredAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `donation_log` (`logId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `donorId` INTEGER NOT NULL, `donationDate` INTEGER NOT NULL, `hospital` TEXT NOT NULL, `city` TEXT NOT NULL, `unitsGiven` INTEGER NOT NULL, `recipientNote` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1f9e95b4d1606af466954b712015d3bd')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `donors`");
        db.execSQL("DROP TABLE IF EXISTS `donation_log`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsDonors = new HashMap<String, TableInfo.Column>(9);
        _columnsDonors.put("donorId", new TableInfo.Column("donorId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("bloodGroup", new TableInfo.Column("bloodGroup", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("city", new TableInfo.Column("city", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("pincode", new TableInfo.Column("pincode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("lastDonationDate", new TableInfo.Column("lastDonationDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("isManuallyEligible", new TableInfo.Column("isManuallyEligible", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonors.put("registeredAt", new TableInfo.Column("registeredAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDonors = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDonors = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDonors = new TableInfo("donors", _columnsDonors, _foreignKeysDonors, _indicesDonors);
        final TableInfo _existingDonors = TableInfo.read(db, "donors");
        if (!_infoDonors.equals(_existingDonors)) {
          return new RoomOpenHelper.ValidationResult(false, "donors(com.raktavahini.data.entities.DonorEntity).\n"
                  + " Expected:\n" + _infoDonors + "\n"
                  + " Found:\n" + _existingDonors);
        }
        final HashMap<String, TableInfo.Column> _columnsDonationLog = new HashMap<String, TableInfo.Column>(7);
        _columnsDonationLog.put("logId", new TableInfo.Column("logId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonationLog.put("donorId", new TableInfo.Column("donorId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonationLog.put("donationDate", new TableInfo.Column("donationDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonationLog.put("hospital", new TableInfo.Column("hospital", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonationLog.put("city", new TableInfo.Column("city", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonationLog.put("unitsGiven", new TableInfo.Column("unitsGiven", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDonationLog.put("recipientNote", new TableInfo.Column("recipientNote", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDonationLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDonationLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDonationLog = new TableInfo("donation_log", _columnsDonationLog, _foreignKeysDonationLog, _indicesDonationLog);
        final TableInfo _existingDonationLog = TableInfo.read(db, "donation_log");
        if (!_infoDonationLog.equals(_existingDonationLog)) {
          return new RoomOpenHelper.ValidationResult(false, "donation_log(com.raktavahini.data.entities.DonationLogEntity).\n"
                  + " Expected:\n" + _infoDonationLog + "\n"
                  + " Found:\n" + _existingDonationLog);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "1f9e95b4d1606af466954b712015d3bd", "64382161090419a727d1a5714932ed62");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "donors","donation_log");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `donors`");
      _db.execSQL("DELETE FROM `donation_log`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(RaktaVahiniDao.class, RaktaVahiniDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public RaktaVahiniDao dao() {
    if (_raktaVahiniDao != null) {
      return _raktaVahiniDao;
    } else {
      synchronized(this) {
        if(_raktaVahiniDao == null) {
          _raktaVahiniDao = new RaktaVahiniDao_Impl(this);
        }
        return _raktaVahiniDao;
      }
    }
  }
}
