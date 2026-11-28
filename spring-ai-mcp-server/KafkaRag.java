// KafkaRag.java
import java.util.*;
public class KafkaRag {
    Queue<String> kafkaTopic = new LinkedList<>();
        void produce(String msg){ kafkaTopic.add(msg); System.out.println("Produced: "+msg); }
            void consume(){
                    while(!kafkaTopic.isEmpty()){
                                String msg = kafkaTopic.poll();
                                            System.out.println("LLM Processing Stream: " + msg + " -> Summary Done");
                                                    }
                                                        }
                                                            public static void main(String[] a){
                                                                    KafkaRag k = new KafkaRag();
                                                                            k.produce("User: Jio recharge failed");
                                                                                    k.produce("User: Need refund");
                                                                                            k.consume();
                                                                                                }
                                                                                                }