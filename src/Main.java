class Main {
    public static void main(String[] args) {


        MyDoubleLinkedList<Track> player = new MyDoubleLinkedList<>();

        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("heavy metal ","bmth", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("bread1","nirvana", 2));
        player.addFirst(new Track("heavy metal ","bmth", 2));
        player.addFirst(new Track("heavy metal ","bmth", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        player.addFirst(new Track("NUMB ","LINKIN PARK", 2));
        System.out.println(player.toDetailedString());;
        System.out.println();

        System.out.println();


        System.out.println(player.getNextTrack(player.get(2)));

//        player.makeCircular();

//        player.removeDuplicates();
//        System.out.println(player.toString() + "  ========================= ФИНАЛЬНЫЙ СПИСОК");

//        player.shuffle();

//        System.out.println(player.removeDuplicates(player));


//        System.out.println(player.toString());




    }
}