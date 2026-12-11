// SupervisorAgent.java
public class SupervisorAgent {
    String researcher(String q){ return "Research: Jio 349 is 2GB/day"; }
        String coder(String q){ return "Code: API for Jio plan"; }
            String critic(String q){ return "Critic: Price check OK"; }

                String run(String goal){
                        // Supervisor decides who gets which task
                                String r = researcher(goal);
                                        String c = coder(goal);
                                                String check = critic(c);
                                                        return r + "\n" + c + "\n" + check + "\n[Supervisor: DONE]";
                                                            }
                                                                public static void main(String[] a){
                                                                        System.out.println(new SupervisorAgent().run("Build Jio Recharge Bot"));
                                                                            }
                                                                            }