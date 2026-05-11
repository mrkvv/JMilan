package org.example.jmilan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArgsEngine {
    private Map<String, Option> options = new HashMap();
    private List<String> nonOptions = new ArrayList();
    private boolean parseCalled = false;

    public void add(String shortForm, String longForm) {
        this.add(shortForm, longForm, false);
    }

    public void add(String shortForm, String longForm, boolean valued) {
        Option option = new Option(shortForm, longForm, valued);
        this.options.put(shortForm, option);
        this.options.put(longForm, option);
    }

    public void parse(String[] args) {
        this.parseCalled = true;

        for(int i = 0; i < args.length; ++i) {
            String arg = args[i];
            if ((arg.startsWith("--") || arg.startsWith("-")) && this.options.containsKey(arg)) {
                Option option = (Option)this.options.get(arg);
                if (option.isValued()) {
                    if (i + 1 >= args.length || args[i + 1].startsWith("-")) {
                        throw new RuntimeException("Value required for option " + arg);
                    }

                    ++i;
                    option.setValue(args[i]);
                } else {
                    option.setValue("not-null");
                }
            } else {
                if (arg.startsWith("-")) {
                    throw new RuntimeException("Unrecognized option " + arg);
                }

                this.nonOptions.add(arg);
            }
        }

    }

    public String[] getNonOptions() {
        if (!this.parseCalled) {
            throw new IllegalStateException("Method parse not invoked");
        } else {
            return (String[])this.nonOptions.toArray(new String[this.nonOptions.size()]);
        }
    }

    public String getString(String key) {
        if (!this.parseCalled) {
            throw new IllegalStateException("Method parse not invoked");
        } else {
            Option option = (Option)this.options.get(key);
            return option != null ? (option.isValued() ? option.getValue() : null) : null;
        }
    }

    public boolean getBoolean(String key) {
        if (!this.parseCalled) {
            throw new IllegalStateException("Method parse not invoked");
        } else {
            Option option = (Option)this.options.get(key);
            return option != null ? option.getValue() != null : false;
        }
    }
}