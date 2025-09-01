package com.bois.timeundertensionfitprocessor.utils;

import com.bois.timeundertensionfitprocessor.objects.WorkoutRecord;
import com.garmin.fit.RecordMesg;

import java.io.File;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Utils {

    public static Set<String> getFitFileNames(String dir) {
        return Stream.of(new File(dir).listFiles())
                .filter(file -> !file.isDirectory())
                .map(File::getName)
                .collect(Collectors.toSet());
    }

    public static boolean moveSuccessfulFitFiles(String fileName, String fromDir, String toDir) {

        File file = new File(fromDir + "/" + fileName);

        // renaming the file and moving it to a new location
        if(file.renameTo
                (new File(toDir + "/" + fileName)))
        {
            // if file copied successfully then delete the original file
            file.delete();
            System.out.println("File moved successfully");
            return true;
        }
        else
        {
            System.out.println("Failed to move the file");
            return false;
        }

    }

    public static WorkoutRecord fitRecordMesgToWorkoutRecord(RecordMesg mesg) {
        WorkoutRecord.Builder workoutRecord = new WorkoutRecord.Builder();

        if (mesg.getHeartRate() != null) {
            workoutRecord.withHR(mesg.getHeartRate());
        }

        if (mesg.getTimestamp() != null) {
            workoutRecord.withTimeStamp(mesg.getTimestamp());
        }

        if (mesg.getCadence() != null) {
            workoutRecord.withCadence(mesg.getCadence());
        }

        if (mesg.getDistance() != null) {
            workoutRecord.withDistance(mesg.getDistance());
        }

        if (mesg.getEnhancedSpeed() != null) {
            workoutRecord.withSpeed(mesg.getEnhancedSpeed());
        }

        if (mesg.getEnhancedAltitude() != null) {
            workoutRecord.withAltitude(mesg.getEnhancedAltitude());
        }

        return workoutRecord.build();
    }
}
