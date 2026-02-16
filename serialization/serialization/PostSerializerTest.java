package serialization;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.Assert.assertNotNull;

class PostSerializerTest {
//    gin-gonic

    @Test
    void serializeTest(){
        String content = "This is a test";
        String id = "abcde";
        String author = "jone deo";

        Post post = new Post(content,  id, author);
        postSerializer.serializer(post);
    }

    @Test
    public void testSerialize() {
        String content = "This is a test";
        String id = "abcde";
        String author = "jone deo";

        Post post = new Post(content, id, author);
        String fileLocation = "/home/ekwe/Documents/ekweh/FileTransfer/serialization/serialization/output";
        String filename = "post";

        Path path = Paths.get(fileLocation, filename);
        postSerializer.serialize(post, path);
    }

    @Test
     void testCanDeserialize() {
        String fileLocation = "/home/ekwe/Documents/ekweh/FileTransfer/serialization/serialization/output";
        String filename = "post";
        Path path = Paths.get(fileLocation, filename);
        Post post = PostDeserializer.deserialize(path);

        assertNotNull(post);
        assertEquals("This is a test", post.getContent());
        assertEquals("abcde", post.getId());
        assertEquals("jone deo", post.getAuthor());

    }

}