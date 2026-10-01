package com.seniormove.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.seniormove.model.Notificacao;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class NotificacaoDao_Impl implements NotificacaoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Notificacao> __insertionAdapterOfNotificacao;

  private final EntityDeletionOrUpdateAdapter<Notificacao> __updateAdapterOfNotificacao;

  public NotificacaoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfNotificacao = new EntityInsertionAdapter<Notificacao>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `notificacao` (`id`,`idosoId`,`idosoNome`,`exercicioId`,`exercicioNome`,`dataHora`,`confirmada`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final Notificacao entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdosoId());
        if (entity.getIdosoNome() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getIdosoNome());
        }
        statement.bindLong(4, entity.getExercicioId());
        if (entity.getExercicioNome() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getExercicioNome());
        }
        if (entity.getDataHora() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDataHora());
        }
        final int _tmp = entity.isConfirmada() ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
    this.__updateAdapterOfNotificacao = new EntityDeletionOrUpdateAdapter<Notificacao>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `notificacao` SET `id` = ?,`idosoId` = ?,`idosoNome` = ?,`exercicioId` = ?,`exercicioNome` = ?,`dataHora` = ?,`confirmada` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final Notificacao entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdosoId());
        if (entity.getIdosoNome() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getIdosoNome());
        }
        statement.bindLong(4, entity.getExercicioId());
        if (entity.getExercicioNome() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getExercicioNome());
        }
        if (entity.getDataHora() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDataHora());
        }
        final int _tmp = entity.isConfirmada() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getId());
      }
    };
  }

  @Override
  public long inserir(final Notificacao notificacao) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfNotificacao.insertAndReturnId(notificacao);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void atualizar(final Notificacao notificacao) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfNotificacao.handle(notificacao);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Notificacao> listarTodas() {
    final String _sql = "SELECT * FROM notificacao ORDER BY dataHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfIdosoId = CursorUtil.getColumnIndexOrThrow(_cursor, "idosoId");
      final int _cursorIndexOfIdosoNome = CursorUtil.getColumnIndexOrThrow(_cursor, "idosoNome");
      final int _cursorIndexOfExercicioId = CursorUtil.getColumnIndexOrThrow(_cursor, "exercicioId");
      final int _cursorIndexOfExercicioNome = CursorUtil.getColumnIndexOrThrow(_cursor, "exercicioNome");
      final int _cursorIndexOfDataHora = CursorUtil.getColumnIndexOrThrow(_cursor, "dataHora");
      final int _cursorIndexOfConfirmada = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmada");
      final List<Notificacao> _result = new ArrayList<Notificacao>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Notificacao _item;
        _item = new Notificacao();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpIdosoId;
        _tmpIdosoId = _cursor.getInt(_cursorIndexOfIdosoId);
        _item.setIdosoId(_tmpIdosoId);
        final String _tmpIdosoNome;
        if (_cursor.isNull(_cursorIndexOfIdosoNome)) {
          _tmpIdosoNome = null;
        } else {
          _tmpIdosoNome = _cursor.getString(_cursorIndexOfIdosoNome);
        }
        _item.setIdosoNome(_tmpIdosoNome);
        final int _tmpExercicioId;
        _tmpExercicioId = _cursor.getInt(_cursorIndexOfExercicioId);
        _item.setExercicioId(_tmpExercicioId);
        final String _tmpExercicioNome;
        if (_cursor.isNull(_cursorIndexOfExercicioNome)) {
          _tmpExercicioNome = null;
        } else {
          _tmpExercicioNome = _cursor.getString(_cursorIndexOfExercicioNome);
        }
        _item.setExercicioNome(_tmpExercicioNome);
        final String _tmpDataHora;
        if (_cursor.isNull(_cursorIndexOfDataHora)) {
          _tmpDataHora = null;
        } else {
          _tmpDataHora = _cursor.getString(_cursorIndexOfDataHora);
        }
        _item.setDataHora(_tmpDataHora);
        final boolean _tmpConfirmada;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfConfirmada);
        _tmpConfirmada = _tmp != 0;
        _item.setConfirmada(_tmpConfirmada);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Notificacao buscarPorId(final int id) {
    final String _sql = "SELECT * FROM notificacao WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfIdosoId = CursorUtil.getColumnIndexOrThrow(_cursor, "idosoId");
      final int _cursorIndexOfIdosoNome = CursorUtil.getColumnIndexOrThrow(_cursor, "idosoNome");
      final int _cursorIndexOfExercicioId = CursorUtil.getColumnIndexOrThrow(_cursor, "exercicioId");
      final int _cursorIndexOfExercicioNome = CursorUtil.getColumnIndexOrThrow(_cursor, "exercicioNome");
      final int _cursorIndexOfDataHora = CursorUtil.getColumnIndexOrThrow(_cursor, "dataHora");
      final int _cursorIndexOfConfirmada = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmada");
      final Notificacao _result;
      if (_cursor.moveToFirst()) {
        _result = new Notificacao();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final int _tmpIdosoId;
        _tmpIdosoId = _cursor.getInt(_cursorIndexOfIdosoId);
        _result.setIdosoId(_tmpIdosoId);
        final String _tmpIdosoNome;
        if (_cursor.isNull(_cursorIndexOfIdosoNome)) {
          _tmpIdosoNome = null;
        } else {
          _tmpIdosoNome = _cursor.getString(_cursorIndexOfIdosoNome);
        }
        _result.setIdosoNome(_tmpIdosoNome);
        final int _tmpExercicioId;
        _tmpExercicioId = _cursor.getInt(_cursorIndexOfExercicioId);
        _result.setExercicioId(_tmpExercicioId);
        final String _tmpExercicioNome;
        if (_cursor.isNull(_cursorIndexOfExercicioNome)) {
          _tmpExercicioNome = null;
        } else {
          _tmpExercicioNome = _cursor.getString(_cursorIndexOfExercicioNome);
        }
        _result.setExercicioNome(_tmpExercicioNome);
        final String _tmpDataHora;
        if (_cursor.isNull(_cursorIndexOfDataHora)) {
          _tmpDataHora = null;
        } else {
          _tmpDataHora = _cursor.getString(_cursorIndexOfDataHora);
        }
        _result.setDataHora(_tmpDataHora);
        final boolean _tmpConfirmada;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfConfirmada);
        _tmpConfirmada = _tmp != 0;
        _result.setConfirmada(_tmpConfirmada);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Notificacao> listarPorIdoso(final int idosoId) {
    final String _sql = "SELECT * FROM notificacao WHERE idosoId = ? ORDER BY dataHora DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idosoId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfIdosoId = CursorUtil.getColumnIndexOrThrow(_cursor, "idosoId");
      final int _cursorIndexOfIdosoNome = CursorUtil.getColumnIndexOrThrow(_cursor, "idosoNome");
      final int _cursorIndexOfExercicioId = CursorUtil.getColumnIndexOrThrow(_cursor, "exercicioId");
      final int _cursorIndexOfExercicioNome = CursorUtil.getColumnIndexOrThrow(_cursor, "exercicioNome");
      final int _cursorIndexOfDataHora = CursorUtil.getColumnIndexOrThrow(_cursor, "dataHora");
      final int _cursorIndexOfConfirmada = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmada");
      final List<Notificacao> _result = new ArrayList<Notificacao>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Notificacao _item;
        _item = new Notificacao();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpIdosoId;
        _tmpIdosoId = _cursor.getInt(_cursorIndexOfIdosoId);
        _item.setIdosoId(_tmpIdosoId);
        final String _tmpIdosoNome;
        if (_cursor.isNull(_cursorIndexOfIdosoNome)) {
          _tmpIdosoNome = null;
        } else {
          _tmpIdosoNome = _cursor.getString(_cursorIndexOfIdosoNome);
        }
        _item.setIdosoNome(_tmpIdosoNome);
        final int _tmpExercicioId;
        _tmpExercicioId = _cursor.getInt(_cursorIndexOfExercicioId);
        _item.setExercicioId(_tmpExercicioId);
        final String _tmpExercicioNome;
        if (_cursor.isNull(_cursorIndexOfExercicioNome)) {
          _tmpExercicioNome = null;
        } else {
          _tmpExercicioNome = _cursor.getString(_cursorIndexOfExercicioNome);
        }
        _item.setExercicioNome(_tmpExercicioNome);
        final String _tmpDataHora;
        if (_cursor.isNull(_cursorIndexOfDataHora)) {
          _tmpDataHora = null;
        } else {
          _tmpDataHora = _cursor.getString(_cursorIndexOfDataHora);
        }
        _item.setDataHora(_tmpDataHora);
        final boolean _tmpConfirmada;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfConfirmada);
        _tmpConfirmada = _tmp != 0;
        _item.setConfirmada(_tmpConfirmada);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
