package com.example.interview_preparation;

public class Employee2 {

    private int id;
    private String name;
    private String skill;

    private Employee2(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.skill = builder.skill;
    }

    public static class Builder {

        private int id;
        private String name;
        private String skill;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder skill(String skill) {
            this.skill = skill;
            return this;
        }

        public Employee2 build() {
            return new Employee2(this);
        }
    }

    @Override
    public String toString() {
        return id + " " + name + " " + skill;
    }
}

