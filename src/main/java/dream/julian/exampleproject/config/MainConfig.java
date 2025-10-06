package dream.julian.exampleproject.config;

import gg.drak.thebase.storage.resources.flat.simple.SimpleConfiguration;
import dream.julian.exampleproject.ExampleProject;

public class MainConfig extends SimpleConfiguration {
    public MainConfig() {
        super("config.yml", ExampleProject.getInstance(), false);
    }

    @Override
    public void init() {

    }
}
