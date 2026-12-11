// DpoTrainer.java
public class DpoTrainer {
    // DPO: Chosen > Rejected
        int reward(String answer){
                if(answer.contains("Jio 349")) return 10;
                        return 1;
                            }
                                String train(String chosen, String rejected){
                                        int c = reward(chosen), r = reward(rejected);
                                                return "Training: Chosen Score "+c+" > Rejected "+r+" -> Model Updated";
                                                    }
                                                        public static void main(String[] a){
                                                                System.out.println(new DpoTrainer().train("Jio 349 is best", "Don't know Jio plan"));
                                                                    }
                                                                    }