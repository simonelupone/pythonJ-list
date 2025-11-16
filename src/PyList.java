public class PyList {
    private int[] elements;
    private int elementsSize;
    private int lastElementValue;
    private int lastElementIndex;

    public PyList(int[] elements) {
        this.elements = elements;
        this.elementsSize = elements.length;
        this.lastElementValue = elements[elements.length - 1];
        this.lastElementIndex = elements.length - 1;

    }

    public int[] getElements() {
        return elements;
    }

    public void setElements(int[] elements) {
        this.elements = elements;
    }

    public int getElementsSize() {
        return elementsSize;
    }

    public void setElementsSize(int elementsSize) {
        this.elementsSize = elementsSize;
    }

    public int getLastElementValue() {
        return lastElementValue;
    }

    public void setLastElementValue(int lastElementValue) {
        this.lastElementValue = lastElementValue;
    }

    public int getLastElementIndex() {
        return lastElementIndex;
    }

    public void setLastElementIndex(int lastElementIndex) {
        this.lastElementIndex = lastElementIndex;
    }

    public void addLast(int element) {
        if (lastElementIndex == elements.length - 1) {
            resize();
        }
        elements[lastElementIndex + 1] = element;
        lastElementIndex++;
    }

    public void removeLast() {
        elements[lastElementIndex] = 0;
        lastElementIndex--;
    }

    public void resize() {
        this.elementsSize = elementsSize * 2;
        int[] resizedArray = new int[elementsSize];
        for (int i = 0; i < elements.length; i++) {
            resizedArray[i] = elements[i];
        }
        this.elements = resizedArray;
    }

}

/*
 * Dobbiamo fare in modo tale che quando element.length è = a elementSize,
 * allora elementSize raddoppia
 */
