package com.github.idemockle.shuffle;

class PoppableElement<T> {
    private final T element;
    private RangeKey key;
    private boolean isAvailable = true;

    public PoppableElement(RangeKey key, T element) {
        this.key = key;
        this.element = element;
    }

    public RangeKey getKey() {
        return key;
    }
    
    public void setKey(RangeKey key) {
        this.key = key;
    }

    public T getElement() {
        return element;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "PoppableElement(element=" + element + ", isAvailable=" + isAvailable + ")";
    }

}
