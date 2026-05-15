import java.io.File;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class PDFCountGUI{

    public static void main(String[] args){

        //create GUI window with title
        JFrame frame = new JFrame("PDF COUNTER");

        //Create Button with text
        JButton button = new JButton("Upload PDF");

        //set BUtton position and a size
        button.setBounds(100,80,200,40);

        //add button to frame/window
        frame.add(button);

        //set frame width and height
        frame.setSize(400,250);

        //Disable default layout
        frame.setLayout(null);

        //close application when x button is clicked
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //make frane visible on screen;
        frame.setVisible(true);

        //Add click event to button
        button.addActionListener(e-> {

            //create file choose dialog
            JFileChooser chooser = new JFileChooser();

            //OPen dialog and store the use action
            int result = chooser.showOpenDialog(frame);

            //check whether user selected a file
            if (result == JFileChooser.APPROVE_OPTION){

                //get selected pdf file
                File file = chooser.getSelectedFile();

                try{
                    //load the selected pdf document pdf
                    PDDocument document = Loader.loadPDF(file);

                    //create text extracter object
                    PDFTextStripper stripper = new PDFTextStripper();

                    //extract all the text from the pdf;
                    String text = stripper.getText(document);

                    //split the text into the worxs;
                    String[] words = text.trim().split("\\s+");

                    //count thr total words
                    int wordCount = words.length;

                    //count the no of characters
                    int charCount=0;

                    //Looop foe all the characters in text
                    for(int i=0;i<text.length(); i++){

                        //ignore the spaces and the line break;
                        if(text.charAt(i) != ' ' && text.charAt(i) != '\n' && text.charAt(i) !='\r'){

                            //Increase character count
                            charCount++;

                        }

                    }

                    //show result popup message ;
                    JOptionPane.showMessageDialog(frame,"words : " + wordCount + "\nCharacters : "+ charCount);

                    //close opdf document to free the memory
                    document.close();

                }catch (IOException ex){

                    //Show the error message ifb the pdf cannot be read;
                    JOptionPane.showMessageDialog(frame,"Error in reading the PDF");

                }

            }

        });

    }

}