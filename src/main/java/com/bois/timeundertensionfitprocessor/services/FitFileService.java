package com.bois.timeundertensionfitprocessor.services;

import com.bois.timeundertensionfitprocessor.objects.Workout;
import com.bois.timeundertensionfitprocessor.objects.WorkoutRecord;
import com.bois.timeundertensionfitprocessor.utils.Utils;
import com.garmin.fit.Decoder;
import com.garmin.fit.DeveloperFieldDescriptionListener;
import com.garmin.fit.FitListener;
import com.garmin.fit.FitMessages;
import com.garmin.fit.MesgListener;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FitFileService {

    private List<WorkoutRecord> workoutRecordList;

    public Workout decodeFitFile(String fileName) {
        byte[] bytes;

        try {
            bytes = Files.readAllBytes(Paths.get(fileName));
        }
        catch (java.io.IOException e) {
            throw new RuntimeException("Error opening file " + fileName + " [2]");
        }

        workoutRecordList = new ArrayList<>();

        Decoder decoder = new Decoder(bytes);

        FitListener fitListener = new FitListener();
        decoder.addListener((MesgListener) fitListener);
        decoder.addListener((DeveloperFieldDescriptionListener) fitListener);

        try {
            decoder.read();

            FitMessages fitMessages = fitListener.getFitMessages();
            fitMessages.getRecordMesgs().forEach(mesg -> workoutRecordList.add(Utils.fitRecordMesgToWorkoutRecord(mesg)));

            System.out.println("Decoded FIT file " + fileName + ".");

        }
        catch (Exception e) {
            System.err.print("Exception decoding file: ");
            System.err.println(e.getMessage());
        }
        return new Workout();
    }
}
