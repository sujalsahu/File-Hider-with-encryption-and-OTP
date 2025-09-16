package org.filehide;

import views.Welcome;

public class main
{
    public static void main( String[] args )
    {
        Welcome w = new Welcome();
        do {
            w.welcomeScreen();
        }while (true);
    }
}
