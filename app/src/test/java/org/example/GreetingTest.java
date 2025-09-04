package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreetingTest {
  @Test
  void helloWorldGreeting() {
    Greeting hello = new Greeting();
    assertEquals(hello.getGreeting(), "Hello World!"); //what does
                                                       //assertEquals() do?
  }
}
