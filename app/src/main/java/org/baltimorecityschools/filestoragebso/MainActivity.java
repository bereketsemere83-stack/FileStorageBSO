package org.baltimorecityschools.filestoragebso;


import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;


public class MainActivity extends AppCompatActivity {


    ArrayList<HashMap<String,String>> contactList;
    TextView mainTV;
    Button submitBTN;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contactList = new ArrayList<HashMap<String,String>>();

       // decaler and infilate TV and Button
        submitBTN = (Button) findViewById(R.id.submitBTN);
       mainTV = (TextView) findViewById(R.id.mainTV);


        try {
            createFile();
            readFile();
            String assetContent = readAsset("asset1.json");
            processJSON(assetContent);
        }catch (IOException | JSONException e){
            Log.d("EEEEE", "IOEXception caguht: " + e.toString());
        }




        submitBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                int randNum = (int) (Math.random() * contactList.size());


                HashMap<String, String> contact = contactList.get(randNum);


                Log.d("random contacts", contact.toString());
                mainTV.setText(contact.toString());
            }
        });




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

    protected void processJSON(String jsonString) throws JSONException {
        // get the top level object of our string
        JSONObject root = new JSONObject(jsonString);

        // get the array item named contacts
        JSONArray contacts = root.getJSONArray("contacts");

        // loop through all of the contacts
        for (int i=0; i<contacts.length();  i++) {

            // objects in JSON are annotated with curly braces {}
            // so we retrieve the i-indenxed contact as an object

            JSONObject contact = contacts.getJSONObject(i);

            // we can get a JSONOnject's properties/values using their keys
            String name =  contact.getString("name");

            // get the phone number, first as a JSONOBject, then split into two strings
            JSONObject contactPhones = contact.getJSONObject("phones");
            String personalphone = contactPhones.getString("personal");
            String workphone = contactPhones.getString("work");


            // create a temp key-value hash map for a single contact

            HashMap<String, String> newContact = new HashMap<>();


        newContact.put("name", name);
        newContact.put("home", personalphone);
        newContact.put("work", workphone);
        contactList.add(newContact);



        }
        Log.d("size", "" + contactList.size());


    };


}
