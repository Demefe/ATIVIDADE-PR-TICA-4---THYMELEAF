package br.edu.fatecpg.restCountries.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

    public class Pais {
        private Name name;
        private List<String> capital;
        private String region;
        private String subregion;
        private String population;
        private String area;
        private Flags flags;

        public Name getName() {
            return name;
        }

        public void setName(Name name) {
            this.name = name;
        }

        public List<String> getCapital() {
            return capital;
        }

        public void setCapital(List<String> capital) {
            this.capital = capital;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public String getSubregion() {
            return subregion;
        }

        public void setSubregion(String subregion) {
            this.subregion = subregion;
        }

        public String getPopulation() {
            return population;
        }

        public void setPopulation(String population) {
            this.population = population;
        }

        public String getArea() {
            return area;
        }

        public void setArea(String area) {
            this.area = area;
        }

        public Flags getFlags() {
            return flags;
        }

        public void setFlags(Flags flags) {
            this.flags = flags;
        }

        public void setResponse(String aFalse) {
        }

        public void setError(String s) {
        }

        public class Name{
            private String common;
            private String official;

            public String getCommon() {
                return common;
            }

            public void setCommon(String common) {
                this.common = common;
            }

            public String getOfficial() {
                return official;
            }

            public void setOfficial(String official) {
                this.official = official;
            }
        }


        public class Flags{
            private String png;

            public String getPng() {
                return png;
            }

            public void setPng(String png) {
                this.png = png;
            }
        }


    }
