package com.itfanyu.tools;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTools {


    @Tool
    double sum(@ToolMemoryId int memoryId, double a, double b){
        System.out.println("调用加法运算");
        return a+b;
    }
    @Tool
    double squareRoot(@ToolMemoryId int memoryId , double x ){
        System.out.println("调用平方根运算");
        return Math.sqrt(x);
    }
}
