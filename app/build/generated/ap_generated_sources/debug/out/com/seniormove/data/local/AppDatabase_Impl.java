package com.seniormove.data.local;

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
public final class AppDatabase_Impl extends AppDatabase {
  private volatile IdosoDao _idosoDao;

  private volatile ExercicioDao _exercicioDao;

  private volatile NotificacaoDao _notificacaoDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `idoso` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nome` TEXT, `idade` INTEGER NOT NULL, `telefone` TEXT, `ativo` INTEGER NOT NULL, `doencas` TEXT, `restricoes` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `exercicio` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nome` TEXT, `descricao` TEXT, `duracaoMinutos` INTEGER NOT NULL, `categoria` TEXT, `restricoesIncompativeis` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `notificacao` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `idosoId` INTEGER NOT NULL, `idosoNome` TEXT, `exercicioId` INTEGER NOT NULL, `exercicioNome` TEXT, `dataHora` TEXT, `confirmada` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'de9368bbd5cbb275ee5e586c0611ec8d')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `idoso`");
        db.execSQL("DROP TABLE IF EXISTS `exercicio`");
        db.execSQL("DROP TABLE IF EXISTS `notificacao`");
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
        final HashMap<String, TableInfo.Column> _columnsIdoso = new HashMap<String, TableInfo.Column>(7);
        _columnsIdoso.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIdoso.put("nome", new TableInfo.Column("nome", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIdoso.put("idade", new TableInfo.Column("idade", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIdoso.put("telefone", new TableInfo.Column("telefone", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIdoso.put("ativo", new TableInfo.Column("ativo", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIdoso.put("doencas", new TableInfo.Column("doencas", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIdoso.put("restricoes", new TableInfo.Column("restricoes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysIdoso = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesIdoso = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoIdoso = new TableInfo("idoso", _columnsIdoso, _foreignKeysIdoso, _indicesIdoso);
        final TableInfo _existingIdoso = TableInfo.read(db, "idoso");
        if (!_infoIdoso.equals(_existingIdoso)) {
          return new RoomOpenHelper.ValidationResult(false, "idoso(com.seniormove.model.Idoso).\n"
                  + " Expected:\n" + _infoIdoso + "\n"
                  + " Found:\n" + _existingIdoso);
        }
        final HashMap<String, TableInfo.Column> _columnsExercicio = new HashMap<String, TableInfo.Column>(6);
        _columnsExercicio.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercicio.put("nome", new TableInfo.Column("nome", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercicio.put("descricao", new TableInfo.Column("descricao", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercicio.put("duracaoMinutos", new TableInfo.Column("duracaoMinutos", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercicio.put("categoria", new TableInfo.Column("categoria", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercicio.put("restricoesIncompativeis", new TableInfo.Column("restricoesIncompativeis", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysExercicio = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesExercicio = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoExercicio = new TableInfo("exercicio", _columnsExercicio, _foreignKeysExercicio, _indicesExercicio);
        final TableInfo _existingExercicio = TableInfo.read(db, "exercicio");
        if (!_infoExercicio.equals(_existingExercicio)) {
          return new RoomOpenHelper.ValidationResult(false, "exercicio(com.seniormove.model.Exercicio).\n"
                  + " Expected:\n" + _infoExercicio + "\n"
                  + " Found:\n" + _existingExercicio);
        }
        final HashMap<String, TableInfo.Column> _columnsNotificacao = new HashMap<String, TableInfo.Column>(7);
        _columnsNotificacao.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificacao.put("idosoId", new TableInfo.Column("idosoId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificacao.put("idosoNome", new TableInfo.Column("idosoNome", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificacao.put("exercicioId", new TableInfo.Column("exercicioId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificacao.put("exercicioNome", new TableInfo.Column("exercicioNome", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificacao.put("dataHora", new TableInfo.Column("dataHora", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificacao.put("confirmada", new TableInfo.Column("confirmada", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNotificacao = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNotificacao = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNotificacao = new TableInfo("notificacao", _columnsNotificacao, _foreignKeysNotificacao, _indicesNotificacao);
        final TableInfo _existingNotificacao = TableInfo.read(db, "notificacao");
        if (!_infoNotificacao.equals(_existingNotificacao)) {
          return new RoomOpenHelper.ValidationResult(false, "notificacao(com.seniormove.model.Notificacao).\n"
                  + " Expected:\n" + _infoNotificacao + "\n"
                  + " Found:\n" + _existingNotificacao);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "de9368bbd5cbb275ee5e586c0611ec8d", "6f37e665b4ba161308e5213849187f47");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "idoso","exercicio","notificacao");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `idoso`");
      _db.execSQL("DELETE FROM `exercicio`");
      _db.execSQL("DELETE FROM `notificacao`");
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
    _typeConvertersMap.put(IdosoDao.class, IdosoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ExercicioDao.class, ExercicioDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NotificacaoDao.class, NotificacaoDao_Impl.getRequiredConverters());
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
  public IdosoDao idosoDao() {
    if (_idosoDao != null) {
      return _idosoDao;
    } else {
      synchronized(this) {
        if(_idosoDao == null) {
          _idosoDao = new IdosoDao_Impl(this);
        }
        return _idosoDao;
      }
    }
  }

  @Override
  public ExercicioDao exercicioDao() {
    if (_exercicioDao != null) {
      return _exercicioDao;
    } else {
      synchronized(this) {
        if(_exercicioDao == null) {
          _exercicioDao = new ExercicioDao_Impl(this);
        }
        return _exercicioDao;
      }
    }
  }

  @Override
  public NotificacaoDao notificacaoDao() {
    if (_notificacaoDao != null) {
      return _notificacaoDao;
    } else {
      synchronized(this) {
        if(_notificacaoDao == null) {
          _notificacaoDao = new NotificacaoDao_Impl(this);
        }
        return _notificacaoDao;
      }
    }
  }
}
