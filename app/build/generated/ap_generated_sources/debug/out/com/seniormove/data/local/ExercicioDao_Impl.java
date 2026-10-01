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
import com.seniormove.model.Exercicio;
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
public final class ExercicioDao_Impl implements ExercicioDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Exercicio> __insertionAdapterOfExercicio;

  private final EntityDeletionOrUpdateAdapter<Exercicio> __deletionAdapterOfExercicio;

  private final EntityDeletionOrUpdateAdapter<Exercicio> __updateAdapterOfExercicio;

  public ExercicioDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfExercicio = new EntityInsertionAdapter<Exercicio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `exercicio` (`id`,`nome`,`descricao`,`duracaoMinutos`,`categoria`,`restricoesIncompativeis`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Exercicio entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNome() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNome());
        }
        if (entity.getDescricao() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescricao());
        }
        statement.bindLong(4, entity.getDuracaoMinutos());
        if (entity.getCategoria() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCategoria());
        }
        if (entity.getRestricoesIncompativeis() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getRestricoesIncompativeis());
        }
      }
    };
    this.__deletionAdapterOfExercicio = new EntityDeletionOrUpdateAdapter<Exercicio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `exercicio` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Exercicio entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfExercicio = new EntityDeletionOrUpdateAdapter<Exercicio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `exercicio` SET `id` = ?,`nome` = ?,`descricao` = ?,`duracaoMinutos` = ?,`categoria` = ?,`restricoesIncompativeis` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Exercicio entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNome() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNome());
        }
        if (entity.getDescricao() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescricao());
        }
        statement.bindLong(4, entity.getDuracaoMinutos());
        if (entity.getCategoria() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCategoria());
        }
        if (entity.getRestricoesIncompativeis() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getRestricoesIncompativeis());
        }
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public long inserir(final Exercicio exercicio) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfExercicio.insertAndReturnId(exercicio);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void excluir(final Exercicio exercicio) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfExercicio.handle(exercicio);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void atualizar(final Exercicio exercicio) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfExercicio.handle(exercicio);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Exercicio> listarTodos() {
    final String _sql = "SELECT * FROM exercicio ORDER BY nome";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
      final int _cursorIndexOfDescricao = CursorUtil.getColumnIndexOrThrow(_cursor, "descricao");
      final int _cursorIndexOfDuracaoMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracaoMinutos");
      final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
      final int _cursorIndexOfRestricoesIncompativeis = CursorUtil.getColumnIndexOrThrow(_cursor, "restricoesIncompativeis");
      final List<Exercicio> _result = new ArrayList<Exercicio>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Exercicio _item;
        _item = new Exercicio();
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
        final String _tmpDescricao;
        if (_cursor.isNull(_cursorIndexOfDescricao)) {
          _tmpDescricao = null;
        } else {
          _tmpDescricao = _cursor.getString(_cursorIndexOfDescricao);
        }
        _item.setDescricao(_tmpDescricao);
        final int _tmpDuracaoMinutos;
        _tmpDuracaoMinutos = _cursor.getInt(_cursorIndexOfDuracaoMinutos);
        _item.setDuracaoMinutos(_tmpDuracaoMinutos);
        final String _tmpCategoria;
        if (_cursor.isNull(_cursorIndexOfCategoria)) {
          _tmpCategoria = null;
        } else {
          _tmpCategoria = _cursor.getString(_cursorIndexOfCategoria);
        }
        _item.setCategoria(_tmpCategoria);
        final String _tmpRestricoesIncompativeis;
        if (_cursor.isNull(_cursorIndexOfRestricoesIncompativeis)) {
          _tmpRestricoesIncompativeis = null;
        } else {
          _tmpRestricoesIncompativeis = _cursor.getString(_cursorIndexOfRestricoesIncompativeis);
        }
        _item.setRestricoesIncompativeis(_tmpRestricoesIncompativeis);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Exercicio buscarPorId(final int id) {
    final String _sql = "SELECT * FROM exercicio WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
      final int _cursorIndexOfDescricao = CursorUtil.getColumnIndexOrThrow(_cursor, "descricao");
      final int _cursorIndexOfDuracaoMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracaoMinutos");
      final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
      final int _cursorIndexOfRestricoesIncompativeis = CursorUtil.getColumnIndexOrThrow(_cursor, "restricoesIncompativeis");
      final Exercicio _result;
      if (_cursor.moveToFirst()) {
        _result = new Exercicio();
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
        final String _tmpDescricao;
        if (_cursor.isNull(_cursorIndexOfDescricao)) {
          _tmpDescricao = null;
        } else {
          _tmpDescricao = _cursor.getString(_cursorIndexOfDescricao);
        }
        _result.setDescricao(_tmpDescricao);
        final int _tmpDuracaoMinutos;
        _tmpDuracaoMinutos = _cursor.getInt(_cursorIndexOfDuracaoMinutos);
        _result.setDuracaoMinutos(_tmpDuracaoMinutos);
        final String _tmpCategoria;
        if (_cursor.isNull(_cursorIndexOfCategoria)) {
          _tmpCategoria = null;
        } else {
          _tmpCategoria = _cursor.getString(_cursorIndexOfCategoria);
        }
        _result.setCategoria(_tmpCategoria);
        final String _tmpRestricoesIncompativeis;
        if (_cursor.isNull(_cursorIndexOfRestricoesIncompativeis)) {
          _tmpRestricoesIncompativeis = null;
        } else {
          _tmpRestricoesIncompativeis = _cursor.getString(_cursorIndexOfRestricoesIncompativeis);
        }
        _result.setRestricoesIncompativeis(_tmpRestricoesIncompativeis);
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
