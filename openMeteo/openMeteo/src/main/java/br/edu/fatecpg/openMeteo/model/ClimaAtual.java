package br.edu.fatecpg.openMeteo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClimaAtual {

    private String latitude;
    private String longitude;
    private String timezone;
    private Current current;


    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public Current getCurrent() {
        return current;
    }

    public void setCurrent(Current current) {
        this.current = current;
    }

    public class Current{
        private String time;
        private String temperature_2m;
        private String windspeed_10m;
        private String weathercode;

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public String getTemperature_2m() {
            return temperature_2m;
        }

        public void setTemperature_2m(String temperature_2m) {
            this.temperature_2m = temperature_2m;
        }

        public String getWindspeed_10m() {
            return windspeed_10m;
        }

        public void setWindspeed_10m(String windspeed_10m) {
            this.windspeed_10m = windspeed_10m;
        }

        public String getWeathercode() {
            return weathercode;
        }

        public void setWeathercode(String weathercode) {
            this.weathercode = weathercode;
        }
    }
}
