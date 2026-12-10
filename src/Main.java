class Main {
    public static void main(String[] args) {


        MyDoubleLinkedList myDoubleLinkedList = new MyDoubleLinkedList<>();

        for (int i = 0; i < 10; i++) {
            myDoubleLinkedList.addFirst(0+i);
            System.out.println(myDoubleLinkedList.toDetailedString());;
        }

        myDoubleLinkedList.getShuffle(myDoubleLinkedList);

        System.out.println(myDoubleLinkedList.toString());




    }
}