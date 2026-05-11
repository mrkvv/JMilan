package org.example.jmilan;

class Option {
    private String shortForm;
    private String longForm;
    private boolean valued;
    private String value;

    public Option(String shortForm, String longForm, boolean valued) {
        this.shortForm = shortForm;
        this.longForm = longForm;
        this.valued = valued;
    }

    public boolean isValued() {
        return valued;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}