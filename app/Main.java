
package app;

import command.CommandDemo;
import observer.ObserverDemo;
import strategy.StrategyDemo;
import state.StateDemo;
import template.TemplateDemo;
import chain.ChainDemo;
import memento.MementoDemo;
import mediator.MediatorDemo;
import iterator.IteratorDemo;
import visitor.VisitorDemo;
import interpreter.InterpreterDemo;

public class Main {
    public static void main(String[] args) {
        System.out.println("== Behavioral Design Patterns Demos ==");

        CommandDemo.run();
        ObserverDemo.run();
        StrategyDemo.run();
        StateDemo.run();
        TemplateDemo.run();
        ChainDemo.run();
        MementoDemo.run();
        MediatorDemo.run();
        IteratorDemo.run();
        VisitorDemo.run();
        InterpreterDemo.run();
        System.out.println("== Done ==");

    }
}
