package org.baltimorecityschools.filestoragebso;


import android.content.Context;
import android.os.Bundle;
import android.util.Log;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;


public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        try {
            createFile();
            readFile();
            readAsset("asset1.json");
        }catch (IOException e){
            Log.d("EEEEE", "IOEXception caguht: " + e.toString());
        }


    }




    protected void createFile() throws IOException {
        //create an empty file in the phone file storage system
        //named
        FileOutputStream fOut = openFileOutput("myFile.txt", Context.MODE_PRIVATE);


        String contentsOfFile = "This is a test of file storge.";


        fOut.write(contentsOfFile.getBytes());


        fOut.close();


    }


    protected void readFile() throws IOException {
        FileInputStream fIn = openFileInput("myFile.txt");
        String fileBody = " ";


        int ch;
        while ((ch = fIn.read()) != -1) {


            fileBody += Character.toString((char) ch);




        }
        Log.d("AAAAAAAAAAAA", "Your file contents were");
        Log.d("aaaaaaaaaa", fileBody);
        fIn.close();
    }

        protected String readAsset(String filename) throws IOException{
            // This method reads a file located in the assets folder
            // and returns the contents of that file as a string


            // temp string to hold our result
            String result = "";


            //open an input stream, and use the getAssets() method
            // to access the assets folder
            InputStream myIS = getAssets().open(filename);


            //number of bytes in our file
            int size = myIS.available();
            Log.d("file size", ""+size);


            // make a new byte array of correct size
            byte[] buffer = new byte[size];


            //read the bytes of our file and copy into array buffer
            myIS.read(buffer);


            // convert buffer array into a string
            result = new String(buffer);
            Log.d("contents of file", result);


            // result the result
            return result;
    }
}
