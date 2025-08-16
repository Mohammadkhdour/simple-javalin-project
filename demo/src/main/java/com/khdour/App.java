package com.khdour;

import java.util.HashMap;
import java.util.Map;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import io.javalin.util.FileUtil;

/**
 * Hello world!
 *
 */
public class App 


{
      private static final Map<String, String> reservations = new HashMap<>() {{
        put("saturday", "No reservation");
        put("sunday", "No reservation");
    }};
    public static void main( String[] args )
    {
        // System.out.println( "Hello World!" );
        // Javalin app = Javalin.create(config -> {
        //     config.jetty.modifyServer(server -> {
        //         server.setStopTimeout(5_000);
        //     });
        // }).start(7777);
        // app.get("/", ctx -> ctx.result("Hello World!"));
        // app.get("/hello/{name}", ctx -> {
        //     String name = ctx.pathParam("name");
        //     ctx.result("Hello " + name + "!");
        // });

        // app.events(event -> {
        //     event.serverStarting(() -> System.out.println("Server starting on port 7777"));
        //     event.serverStopped(() -> System.out.println("Server stopped"));
        // });  

        // app.stop();


        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
        });

        app.post("/make-reservation", ctx -> {
            reservations.put(ctx.formParam("day"), ctx.formParam("time"));
            ctx.html("Your reservation has been saved");
        });

        app.post("/upload-example", ctx -> {
        ctx.uploadedFiles("files").forEach(file -> {
        FileUtil.streamToFile(file.content(), "upload/" + file.filename());
         });
        ctx.html("Upload successful");
        });

        app.post("/hello", ctx -> {
            String name = ctx.formParam("name");
            String age = ctx.formParam("age");
            ctx.html("Hello " + name + "!, is your age " + age + "?");
        });

        app.get("/check-reservation", ctx -> {
            ctx.html(reservations.get(ctx.queryParam("day")));
        });

        app.start();
    }
    
}
