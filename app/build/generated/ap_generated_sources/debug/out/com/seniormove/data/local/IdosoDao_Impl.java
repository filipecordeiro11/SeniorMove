package com.seniormove.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.seniormove.model.Idoso;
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
public final class IdosoDao_Impl implements IdosoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Idoso> __insertionAdapterOfIdoso;

  private final EntityDeletionOrUpdateAdapter<Idoso> __deletionAdapterOfIdoso;

  private final EntityDeletionOrUpdateAdapter<Idoso> __updateAdapterOfIdoso;

  private final SharedSQLiteStatement __preparedStmtOfAtualizarAtivo;

  public IdosoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfIdoso = new EntityInsertionAdapter<Idoso>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `idoso` (`id`,`nome`,`idade`,`telefone`,`ativo`,`doencas`,`restricoes`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Idoso entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNome() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNome());
        }
        statement.bindLong(3, entity.getIdade());
        if (entity.getTelefone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTelefone());
        }
        final int _tmp = entity.isAtivo() ? 1 : 0;
        statement.bindLong(5, _tmp);
        if (entity.getDoencas() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDoencas());
        }
        if (entity.getRestricoes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getRestricoes());
        }
      }
    };
    this.__deletionAdapterOfIdoso = new EntityDeletionOrUpdateAdapter<Idoso>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `idoso` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Idoso entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfIdoso = new EntityDeletionOrUpdateAdapter<Idoso>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `idoso` SET `id` = ?,`nome` = ?,`idade` = ?,`telefone` = ?,`ativo` = ?,`doencas` = ?,`restricoes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Idoso entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNome() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNome());
        }
        statement.bindLong(3, entity.getIdade());
        if (entity.getTelefone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTelefone());
        }
        final int _tmp = entity.isAtivo() ? 1 : 0;
        statement.bindLong(5, _tmp);
        if (entity.getDoencas() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDoencas());
        }
        if (entity.getRestricoes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getRestricoes());
        }
        statement.bindLong(8, entity.getId());
      }
    };
    this.__preparedStmtOfAtualizarAtivo = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE idoso SET ativo = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long inserir(final Idoso idoso) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfIdoso.insertAndReturnId(idoso);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void excluir(final Idoso idoso) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfIdoso.handle(idoso);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void atualizar(final Idoso idoso) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfIdoso.handle(idoso);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void atualizarAtivo(final int id, final boolean ativo) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfAtualizarAtivo.acquire();
    int _argIndex = 1;
    final int _tmp = ativo ? 1 : 0;
    _stmt.bindLong(_argIndex, _tmp);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, id);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfAtualizarAtivo.release(_stmt);
    }
  }

  @Override
  public List<Idoso> listarTodos() {
    final String _sql = "SELECT * FROM idoso ORDER BY nome";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
      final int _cursorIndexOfIdade = CursorUtil.getColumnIndexOrThrow(_cursor, "idade");
      final int _cursorIndexOfTelefone = CursorUtil.getColumnIndexOrThrow(_cursor, "telefone");
      final int _cursorIndexOfAtivo = CursorUtil.getColumnIndexOrThrow(_cursor, "ativo");
      final int _cursorIndexOfDoencas = CursorUtil.getColumnIndexOrThrow(_cursor, "doencas");
      final int _cursorIndexOfRestricoes = CursorUtil.getColumnIndexOrThrow(_cursor, "restricoes");
      final List<Idoso> _result = new ArrayList<Idoso>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Idoso _item;
        _item = new Idoso();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpNome;
        if (_cursor.isNull(_cursorIndexOfNome)) {
          _tmpNome = null;
        } else {
          _tmpNome = _cursor.getString(_cursorIndexOfNome);
        }
        _item.setNome(_tmpNome);
        final int _tmpIdade;
        _tmpIdade = _cursor.getInt(_cursorIndexOfIdade);
        _item.setIdade(_tmpIdade);
        final String _tmpTelefone;
        if (_cursor.isNull(_cursorIndexOfTelefone)) {
          _tmpTelefone = null;
        } else {
          _tmpTelefone = _cursor.getString(_cursorIndexOfTelefone);
        }
        _item.setTelefone(_tmpTelefone);
        final boolean _tmpAtivo;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfAtivo);
        _tmpAtivo = _tmp != 0;
        _item.setAtivo(_tmpAtivo);
        final String _tmpDoencas;
        if (_cursor.isNull(_cursorIndexOfDoencas)) {
          _tmpDoencas = null;
        } else {
          _tmpDoencas = _cursor.getString(_cursorIndexOfDoencas);
        }
        _item.setDoencas(_tmpDoencas);
        final String _tmpRestricoes;
        if (_cursor.isNull(_cursorIndexOfRestricoes)) {
          _tmpRestricoes = null;
        } else {
          _tmpRestricoes = _cursor.getString(_cursorIndexOfRestricoes);
        }
        _item.setRestricoes(_tmpRestricoes);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Idoso buscarPorId(final int id) {
    final String _sql = "SELECT * FROM idoso WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
      final int _cursorIndexOfIdade = CursorUtil.getColumnIndexOrThrow(_cursor, "idade");
      final int _cursorIndexOfTelefone = CursorUtil.getColumnIndexOrThrow(_cursor, "telefone");
      final int _cursorIndexOfAtivo = CursorUtil.getColumnIndexOrThrow(_cursor, "ativo");
      final int _cursorIndexOfDoencas = CursorUtil.getColumnIndexOrThrow(_cursor, "doencas");
      final int _cursorIndexOfRestricoes = CursorUtil.getColumnIndexOrThrow(_cursor, "restricoes");
      final Idoso _result;
      if (_cursor.moveToFirst()) {
        _result = new Idoso();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpNome;
        if (_cursor.isNull(_cursorIndexOfNome)) {
          _tmpNome = null;
        } else {
          _tmpNome = _cursor.getString(_cursorIndexOfNome);
        }
        _result.setNome(_tmpNome);
        final int _tmpIdade;
        _tmpIdade = _cursor.getInt(_cursorIndexOfIdade);
        _result.setIdade(_tmpIdade);
        final String _tmpTelefone;
        if (_cursor.isNull(_cursorIndexOfTelefone)) {
          _tmpTelefone = null;
        } else {
          _tmpTelefone = _cursor.getString(_cursorIndexOfTelefone);
        }
        _result.setTelefone(_tmpTelefone);
        final boolean _tmpAtivo;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfAtivo);
        _tmpAtivo = _tmp != 0;
        _result.setAtivo(_tmpAtivo);
        final String _tmpDoencas;
        if (_cursor.isNull(_cursorIndexOfDoencas)) {
          _tmpDoencas = null;
        } else {
          _tmpDoencas = _cursor.getString(_cursorIndexOfDoencas);
        }
        _result.setDoencas(_tmpDoencas);
        final String _tmpRestricoes;
        if (_cursor.isNull(_cursorIndexOfRestricoes)) {
          _tmpRestricoes = null;
        } else {
          _tmpRestricoes = _cursor.getString(_cursorIndexOfRestricoes);
        }
        _result.setRestricoes(_tmpRestricoes);
      } else {
        _result = null;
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
