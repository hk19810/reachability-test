package demo.cross;

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

public final class YamlGateway {
    public Settings read(String yaml) {
        Yaml parser = new Yaml(new Constructor(Settings.class));
        return parser.load(yaml);
    }
}
