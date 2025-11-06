package ru.itmo.wp.model.repository.impl;

import ru.itmo.wp.model.database.DatabaseUtils;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.RepositoryException;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("SqlNoDataSourceInspection")
public abstract class BaseRepositoryImpl<T> {
    protected final DataSource DATA_SOURCE = DatabaseUtils.getDataSource();
    public T findById(long id) {
        String sql = "SELECT * FROM " + getClassName() +" WHERE id=?";
        Object[] parameters = {id};
        return findBySQL(sql, parameters);
    }

    protected T findByStringParameter(String name, String value) {
        String sql = "SELECT * FROM " + getClassName() + " WHERE " + name + "=?";
        Object[] parameters = {value};
        return findBySQL(sql, parameters);
    }
    protected T findBySQL(String sql, Object[] parameters) {
        ResultParameters resultParameters = getSqlResult(sql, parameters);
        try {
            return toClass(resultParameters.metadata, resultParameters.resultSet);
        } catch (SQLException e) {
            throw new RepositoryException("Can't find " + getClassName(), e);
        }
    }

    protected List<T> findAllOrderedByParameter(String orderParameter) {
        String sql = "SELECT * FROM " + getClassName() + " ORDER BY " + orderParameter + " DESC";
        Object[] parameters = {};
        ResultParameters resultParameters = getSqlResult(sql, parameters);
        List<T> elements = new ArrayList<>();
        T element;
        while (true) {
            try {
                if ((element = toClass(resultParameters.metadata, resultParameters.resultSet)) == null) break;
            } catch (SQLException e) {
                throw new RepositoryException("Can't find " + getClassName() + " count", e);
            }
            elements.add(element);
        }
        return elements;
    }
    protected List<T> findAll() {
        return findAllOrderedByParameter("id");
    }
    public long findCount() {
        String sql = "SELECT COUNT(*) FROM " + getClassName();
        Object[] parameters = {};
        ResultParameters resultParameters = getSqlResult(sql, parameters);
        try {
            if (!resultParameters.resultSet.next()) {
                throw new RepositoryException("Can't find " + getClassName() + " count");
            }
            return resultParameters.resultSet.getLong(1);
        } catch (SQLException e) {
            throw new RepositoryException("Can't find " + getClassName() + " count", e);
        }
    }
    private ResultParameters getSqlResult(String sql, Object[] parameters) {
        try (Connection connection = DATA_SOURCE.getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                for (int i = 0; i < parameters.length; ++i) {
                    statement.setObject(i + 1, parameters[i]);
                }
                try (ResultSet resultSet = statement.executeQuery()) {
                    return new ResultParameters(statement.getMetaData(), resultSet);
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't find " + getClassName(), e);
        }
    }
    protected abstract T toClass(ResultSetMetaData metaData, ResultSet resultSet) throws SQLException;
    protected abstract String getClassName();
    protected abstract void setAutomaticParameters(T element, ResultSet generatedKeys);

    protected void save(T element, String sql, Object[] parameters) {
        try (Connection connection = DATA_SOURCE.getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement (
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            )) {
                for (int i = 0; i < parameters.length; ++i) {
                    statement.setObject(i + 1, parameters[i]);
                }
                if (statement.executeUpdate() != 1) {
                    throw new RepositoryException("Can't save " + getClassName());
                } else {
                    ResultSet generatedKeys = statement.getGeneratedKeys();
                    setAutomaticParameters(element, generatedKeys);
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Can't save " + getClassName(), e);
        }
    }

    private static class ResultParameters {
        ResultSetMetaData metadata;
        ResultSet resultSet;
        private ResultParameters(ResultSetMetaData metadata, ResultSet resultSet) {
            this.metadata = metadata;
            this.resultSet = resultSet;
        }
    }
}


