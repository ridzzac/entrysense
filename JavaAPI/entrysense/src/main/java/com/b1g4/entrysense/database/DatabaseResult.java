package com.b1g4.entrysense.database;

import java.sql.SQLException;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * 
 * A class that takes a {@code Type} value and an {@code SQLException} object.
 * There are only three possible {@code States}: a present value, an empty value without exception, and an exception with an empty value.
 * Create an object by the factory methods: {@link #of(Object)}, {@link #ofNullable(Object)}, {@link #empty()}, and {@link #exception(SQLException)}.
 * 
 * @see State
 * @author Riddell Isaac C. Soriano
 */
public class DatabaseResult<Type> {

    /**
     * {@code State} enum values:
     * <ul>
     * <li>{@code PRESENT_VALUE} the value is present and the exception is empty</li>
     * <li>{@code EMPTY_VALUE} the value is empty and the exception is empty</li>
     * <li>{@code EXCEPTION} the exception is present and the value is empty</li>
     * </ul>
     */
    public enum State {
        PRESENT_VALUE,
        EMPTY_VALUE,
        EXCEPTION
    }

    private Type value;
    private SQLException sqlException;

    protected DatabaseResult(){}

    private DatabaseResult(Type value, SQLException sqlException){
        this.value = value;
        this.sqlException = sqlException;
    }

    /**
     * Gets the state of the current object.
     */
    public State getState(){
        if(sqlException != null) return State.EXCEPTION;
        else return value != null ? State.PRESENT_VALUE : State.EMPTY_VALUE;
    }

    /**
     * Gets the value of the current object. If it is empty, throws {@code NoSuchElementException}.
     * @throws NoSuchElementException
     */
    public Type getValue(){
        if(getState() == State.PRESENT_VALUE)
            return value;
        throw new NoSuchElementException("No value is present from the DatabaseResult");
    }

    /**
     * Gets the value if present, the {@code defaultValue} if empty.
     */
    public Type orElse(Type defaultValue){
        if(getState() == State.PRESENT_VALUE)
            return value;
        return defaultValue;
    }

    /**
     * Throws an {@code SQLException} if it has an exception, the value otherwise.
     * If the value is not present, then it throws {@code NoSuchElementException}.
     * @return
     * @throws SQLException
     * @throws NoSuchElementException
     */
    public Type orThrow() throws SQLException {
        if(getState() == State.EXCEPTION)
            throw sqlException;
        return getValue();
    }

    /**
     * Returns the {@code SQLException} object if it is present, {@code null} otherwise.
     * @return
     */
    public SQLException getException(){
        return sqlException;
    }

    @Override
    public String toString() {
        return switch (getState()){
            case EMPTY_VALUE -> "DatabaseResult.empty";
            case EXCEPTION -> "DatabaseResult.exception[" + sqlException + "]";
            case PRESENT_VALUE -> "DatabaseResult[" + value + "]";
        };
    }

    /**
     * Returns {@code true} if both values are equal, {@code false} otherwise.
     * This does not compare the {@code SQLException} object if it has any.
     */
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(this.getClass() != obj.getClass() || obj == null) return false;
        DatabaseResult<?> other = (DatabaseResult<?>) obj;
        return Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    public static <Type> DatabaseResult<Type> of(Type value){
        return new DatabaseResult<Type>(Objects.requireNonNull(value), null); 
    }

    public static <Type> DatabaseResult<Type> ofNullable(Type value){
        return Objects.isNull(value) ? empty() : new DatabaseResult<>(value, null);
    }

    public static <Type> DatabaseResult<Type> empty(){
        return new DatabaseResult<>(null, null);
    }

    public static <Type> DatabaseResult<Type> exception(SQLException sqlException){
        return new DatabaseResult<>(null, Objects.requireNonNull(sqlException));
    }
}
