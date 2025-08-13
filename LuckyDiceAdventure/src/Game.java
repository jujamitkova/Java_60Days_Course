public class Game {
    private Dice dice1=new Dice();
    private Dice dice2=new Dice();
    private int score;
    private int targetScore;

    public Game(int targetScore){
        this.targetScore=targetScore;
        this.score=0;
        this.dice1=new Dice();
        this.dice2=new Dice();
    }

    public void rollDice(){
        dice1.roll();
        dice2.roll();

        System.out.println("Dice 1: "+dice1.getValue());
        System.out.println("Dice 2: "+dice2.getValue());

        if (dice1.getValue()==dice2.getValue()){
            System.out.println("You rolled a double!Bonus points added");
            score+=4* dice1.getValue();

        }else {
            score+= dice1.getValue()+dice2.getValue();
        }

    }
    public void displayScore(){
        System.out.println("Current score: "+this.score);
        System.out.println("Target score: "+this.targetScore);
    }
    public boolean isTargetReached(){
        return this.score>=this.targetScore;
    }
}
