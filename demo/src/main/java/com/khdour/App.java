package com.khdour;

import java.util.HashMap;
import java.util.Map;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

/**
 * Hello world!
 *
 */
public class App 


{
      private static final Map<String, String> reservations = new HashMap<>() {{
        put("saturday", "No reservation");
        put("sunday", "No reservation");
        put("monday", "No reservation");
    }};
    public static void main( String[] args )
    {

        // configure static file
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
        });

        // end point make reservation and make html response
        app.post("/make-reservation", ctx -> {
            reservations.put(ctx.formParam("day"), ctx.formParam("time"));
            ctx.html("Your reservation has been saved");
        });

        // end point check reservation and return json response
        app.get("/check-reservation", ctx -> {
            ctx.json(reservations.get(ctx.queryParam("day")));
        });

        // end point check all reservations and return json response
        app.get("/check", ctx -> {
            ctx.json(reservations);
        });

        // end point for path matching and returning html response
        app.get("/path/*", ctx -> { 
    ctx.html("You are here because " + ctx.path() + " matches " + ctx.matchedPath());
        });

        // end point for hello form and returning html response
        app.post("/hello", ctx -> {
            String name = ctx.formParam("name");
            String age = ctx.formParam("age");
            ctx.html("Hello " + name + "!, is your age " + age + "?");
        });

        // print user session ID
        app.after(ctx -> {
        String sessionId = ctx.req().getSession().getId();
        System.out.println("User session ID: " + sessionId);
    });

        // print user matched and accessed path
        app.before(ctx -> {
            System.out.println("User matched path: " + ctx.matchedPath());
            System.out.println("User accessed path: " + ctx.path());
        });


        app.post("/echo", ctx -> {
            ctx.html("You said: " + ctx.body());
        });



        app.start(8000);
    }
    
}
