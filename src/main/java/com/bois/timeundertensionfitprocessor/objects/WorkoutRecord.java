package com.bois.timeundertensionfitprocessor.objects;

import com.garmin.fit.DateTime;

public class WorkoutRecord {

    private final DateTime timeStamp;
    private final Short hr;
    private final Short cadence;
    private final Float distance;
    private final Float speed;
    private final Float altitude;

    public WorkoutRecord(Builder builder) {
        this.timeStamp = builder.timeStamp;
        this.hr = builder.hr;
        this.cadence = builder.cadence;
        this.distance = builder.distance;
        this.speed = builder.speed;
        this.altitude = builder.altitude;
    }

    public Float getAltitude() {
        return altitude;
    }

    public Float getSpeed() {
        return speed;
    }

    public Float getDistance() {
        return distance;
    }

    public Short getCadence() {
        return cadence;
    }

    public Short getHr() {
        return hr;
    }

    public DateTime getTimeStamp() {
        return timeStamp;
    }

    public static class Builder {
        private DateTime timeStamp;
        private Short hr;
        private Short cadence;
        private Float distance;
        private Float speed;
        private Float altitude;

        public Builder withTimeStamp(DateTime timeStamp) {
            this.timeStamp = timeStamp;
            return this;
        }
        public Builder withHR(Short hr) {
            this.hr = hr;
            return this;
        }
        public Builder withCadence(Short cadence) {
            this.cadence = cadence;
            return this;
        }
        public Builder withSpeed(Float speed) {
            this.speed = speed;
            return this;
        }
        public Builder withDistance(Float distance) {
            this.distance = distance;
            return this;
        }
        public Builder withAltitude(Float altitude) {
            this.altitude = altitude;
            return this;
        }

        public WorkoutRecord build() {
            return new WorkoutRecord(this);
        }
    }

}
