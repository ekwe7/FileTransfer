package serialization;


import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class postSerializer {
    public static void serializer(serialization.Post post ){
        try(ObjectOutputStream objectOutputStream = new ObjectOutputStream(System.out);){
            objectOutputStream.writeObject(post);

        } catch (IOException ex) {
            ex.printStackTrace();

        }

    }

    public static void  serialize(Post post, Path path){
        try(OutputStream outputStream = Files.newOutputStream(path);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream)){

            objectOutputStream.writeObject(post);

        }catch (IOException ex){
            ex.printStackTrace();
        }
    }
}
