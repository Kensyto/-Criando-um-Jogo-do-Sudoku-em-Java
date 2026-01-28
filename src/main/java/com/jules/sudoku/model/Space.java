package com.jules.sudoku.model;

public class Space {
    private Integer value;
    private final int expectedValue;
    private final boolean fixed;

    public Space(int expectedValue, boolean fixed) {
        this.expectedValue = expectedValue;
        this.fixed = fixed;
        if (fixed) {
            this.value = expectedValue;
        }
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        if (!fixed) {
            this.value = value;
        }
    }

    public void clear() {
        if (!fixed) {
            this.value = null;
        }
    }

    public int getExpectedValue() {
        return expectedValue;
    }

    public boolean isFixed() {
        return fixed;
    }

    public boolean isValid() {
        return value != null && value.equals(expectedValue);
    }

    public boolean isEmpty() {
        return value == null;
    }
}
