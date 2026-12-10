import java.util.*;
import java.util.function.IntBinaryOperator;

public class MyDoubleLinkedList<T> implements Iterable<T> {

    //============================= КЛАСС УЗЛА ==============================
    private static class Node<T> {
        T value;
        Node<T> prev;
        Node<T> next;

        Node(T value) {
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }

    //=================== НАЗНАЧАЕМ НАЧАЛО, КОНЕЦ, РАЗМЕР ===================
    private Node<T> head;
    private Node<T> tail;
    private int size;

    //==================================??=================================
    public MyDoubleLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }


    //=================== ЗАДАНИЕ 1 – (SHUFFLE, АЛГОРИТМ ФИШЕРА-ЙЕТСА) ===================

    public MyDoubleLinkedList<T> getShuffle(MyDoubleLinkedList<T> value){

        T temp;
        int randomIndex;
        Random random = new Random();

        for(int i = value.size() - 1; i > 0; i--) {

            randomIndex = random.nextInt(0, i);
            temp = value.get(i);
            value.remove(i);
            value.add(i, value.get(randomIndex));
            value.add(randomIndex, temp);

        }


        return value;
    };















    /**
     * Добавление элемента в начало списка
     * Временная сложность: O(1)
     */
    public void addFirst(T value) {
        Node<T> newNode = new Node<>(value);

        if (isEmpty()) {
            // Если список пуст, новый узел становится и головой, и хвостом
            head = tail = newNode;
        } else {
            // Связываем новый узел с текущей головой
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }


    /**
     * Добавление элемента в конец списка
     * Временная сложность: O(1)
     */
    public void addLast(T value) {
        Node<T> newNode = new Node<>(value);

        if (isEmpty()) {
            // Если список пуст
            head = tail = newNode;
        } else {
            // Связываем новый узел с текущим хвостом
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }


    /**
     * Добавление элемента по индексу
     * Временная сложность: O(n)
     */
    public void add(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        if (index == 0) {
            addFirst(value);
        } else if (index == size) {
            addLast(value);
        } else {
            Node<T> newNode = new Node<>(value);
            Node<T> current = getNodeAt(index);

            // Встраиваем новый узел перед current
            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
            size++;
        }
    }


    /**
     * Добавление элемента после указанного узла
     * Временная сложность: O(n) для поиска узла + O(1) для вставки
     */
    public void addAfterNode(T afterValue, T newValue) {
        Node<T> targetNode = findNode(afterValue);

        if (targetNode == null) {
            throw new NoSuchElementException("Узел со значением " + afterValue + " не найден");
        }

        Node<T> newNode = new Node<>(newValue);

        if (targetNode == tail) {
            // Если добавляем после хвоста
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        } else {
            // Вставляем между targetNode и targetNode.next
            newNode.next = targetNode.next;
            newNode.prev = targetNode;
            targetNode.next.prev = newNode;
            targetNode.next = newNode;
        }
        size++;
    }


    /**
     * Добавление элемента перед указанным узлом
     * Временная сложность: O(n) для поиска узла + O(1) для вставки
     */
    public void addBeforeNode(T beforeValue, T newValue) {
        Node<T> targetNode = findNode(beforeValue);

        if (targetNode == null) {
            throw new NoSuchElementException("Узел со значением " + beforeValue + " не найден");
        }

        Node<T> newNode = new Node<>(newValue);

        if (targetNode == head) {
            // Если добавляем перед головой
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else {
            // Вставляем между targetNode.prev и targetNode
            newNode.prev = targetNode.prev;
            newNode.next = targetNode;
            targetNode.prev.next = newNode;
            targetNode.prev = newNode;
        }
        size++;
    }


    // =================== УДАЛЕНИЕ ЭЛЕМЕНТОВ ===================


    /**
     * Удаление первого элемента
     * Временная сложность: O(1)
     */
    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }

        T value = head.value;

        if (head == tail) {
            // Единственный элемент в списке
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return value;
    }


    /**
     * Удаление последнего элемента
     * Временная сложность: O(1)
     */
    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }

        T value = tail.value;

        if (head == tail) {
            // Единственный элемент в списке
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return value;
    }


    /**
     * Удаление элемента по индексу
     * Временная сложность: O(n)
     */
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        if (index == 0) {
            return removeFirst();
        } else if (index == size - 1) {
            return removeLast();
        } else {
            Node<T> nodeToRemove = getNodeAt(index);
            T value = nodeToRemove.value;

            // Переподключаем соседние узлы
            nodeToRemove.prev.next = nodeToRemove.next;
            nodeToRemove.next.prev = nodeToRemove.prev;

            size--;
            return value;
        }
    }


    /**
     * Удаление первого найденного элемента по значению
     * Временная сложность: O(n)
     */
    public boolean removeByValue(T value) {
        Node<T> current = head;

        while (current != null) {
            if (Objects.equals(current.value, value)) {
                if (current == head) {
                    removeFirst();
                } else if (current == tail) {
                    removeLast();
                } else {
                    // Узел в середине списка
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    size--;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }


    /**
     * Удаление всех элементов с указанным значением
     * Временная сложность: O(n)
     */
    public int removeAllByValue(T value) {
        int removedCount = 0;
        Node<T> current = head;

        while (current != null) {
            Node<T> nextNode = current.next; // Сохраняем следующий узел

            if (Objects.equals(current.value, value)) {
                if (current == head && current == tail) {
                    // Единственный элемент
                    head = tail = null;
                } else if (current == head) {
                    // Удаляем голову
                    head = head.next;
                    head.prev = null;
                } else if (current == tail) {
                    // Удаляем хвост
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    // Удаляем из середины
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                size--;
                removedCount++;
            }
            current = nextNode;
        }
        return removedCount;
    }



    /**
     * Получение элемента по индексу
     * Временная сложность: O(n)
     */
    public T get(int index) {
        return getNodeAt(index).value;
    }


    /**
     * Получение первого элемента
     * Временная сложность: O(1)
     */
    public T getFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }
        return head.value;
    }


    /**
     * Получение последнего элемента
     * Временная сложность: O(1)
     */
    public T getLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Список пуст");
        }
        return tail.value;
    }


    /**
     * Установка нового значения по индексу
     * Временная сложность: O(n)
     */
    public T set(int index, T newValue) {
        Node<T> node = getNodeAt(index);
        T oldValue = node.value;
        node.value = newValue;
        return oldValue;
    }


    /**
     * Проверка наличия элемента
     * Временная сложность: O(n)
     */
    public boolean contains(T value) {
        return findNode(value) != null;
    }


    /**
     * Поиск индекса первого вхождения элемента
     * Временная сложность: O(n)
     */
    public int indexOf(T value) {
        Node<T> current = head;
        int index = 0;

        while (current != null) {
            if (Objects.equals(current.value, value)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }


    /**
     * Поиск индекса последнего вхождения элемента
     * Временная сложность: O(n)
     */
    public int lastIndexOf(T value) {
        Node<T> current = tail;
        int index = size - 1;

        while (current != null) {
            if (Objects.equals(current.value, value)) {
                return index;
            }
            current = current.prev;
            index--;
        }
        return -1;
    }


    /**
     * Разворот списка
     * Временная сложность: O(n)
     */
    public void reverse() {
        if (isEmpty() || head == tail) {
            return;
        }

        Node<T> current = head;
        Node<T> temp = null;

        // Меняем местами prev и next для каждого узла
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // Двигаемся в обратном направлении
        }

        // Меняем местами head и tail
        temp = head;
        head = tail;
        tail = temp;
    }


    /**
     * Очистка списка
     * Временная сложность: O(1)
     */
    public void clear() {
        head = tail = null;
        size = 0;
    }


    /**
     * Получение узла по индексу (оптимизировано)
     * Выбирает направление обхода в зависимости от позиции
     */
    private Node<T> getNodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        Node<T> current;

        // Оптимизация: выбираем направление обхода
        if (index < size / 2) {
            // Ближе к началу - идем с головы
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            // Ближе к концу - идем с хвоста
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }


    /**
     * Поиск узла по значению
     */
    private Node<T> findNode(T value) {
        Node<T> current = head;

        while (current != null) {
            if (Objects.equals(current.value, value)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }


    /**
     * Проверка на пустоту
     */
    public boolean isEmpty() {
        return size == 0;
    }


    /**
     * Получение размера списка
     */
    public int size() {
        return size;
    }


    /**
     * Итератор для прохода вперед
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T value = current.value;
                current = current.next;
                return value;
            }
        };
    }


    /**
     * Итератор для прохода назад
     */
    public Iterator<T> descendingIterator() {
        return new Iterator<T>() {
            private Node<T> current = tail;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T value = current.value;
                current = current.prev;
                return value;
            }
        };
    }


    /**
     * Преобразование списка в массив
     */
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        T[] array = (T[]) new Object[size];
        Node<T> current = head;
        int index = 0;

        while (current != null) {
            array[index++] = current.value;
            current = current.next;
        }
        return array;
    }


    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;

        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(" <-> ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }


    /**
     * Детальный вывод списка с указанием связей
     */
    public String toDetailedString() {
        if (isEmpty()) {
            return "Пустой список";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Размер: ").append(size).append("\n");
        sb.append("Голова: ").append(head.value).append("\n");
        sb.append("Хвост: ").append(tail.value).append("\n");
        sb.append("Вперед: ");

        Node<T> current = head;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }

        sb.append("\nНазад: ");
        current = tail;
        while (current != null) {
            sb.append(current.value);
            if (current.prev != null) {
                sb.append(" <- ");
            }
            current = current.prev;
        }

        return sb.toString();
    }
}
