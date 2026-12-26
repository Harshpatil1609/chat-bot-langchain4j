package org.example;


import org.example.sevices.ChatHelpher;

public class App
{
    public static void main( String[] args )
    {
         IO.println("----Welcome to ChatBot----");
         IO.println("Start conversation with ChatBot....");
        IO.println("""
                Press any time 'quit' to exit ...
                """);
         IO.println("");

         while (true)
         {
             String data=IO.readln("You : ");

             if(data.trim().equalsIgnoreCase("quit"))
             {
                 IO.println("Existing Chatbot ... ");
                 IO.println("Thanks yor for using ChatBot!");
                 break;
             }

             String response= ChatHelpher.getResponse(data);

             IO.println("ChatBot : "+response);
         }

    }
}
