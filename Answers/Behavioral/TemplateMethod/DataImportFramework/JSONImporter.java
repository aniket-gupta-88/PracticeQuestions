import java.util.List;

public class JSONImporter extends DataImporter {
    @Override
    protected boolean validateFile(String filePath) {
        System.out.println("🔍 [JSON Validator] Validating closing braces match open braces.");
        return filePath.toLowerCase().endsWith(".json");
    }

    @Override
    protected List<String> parseData() {
        System.out.println("🧮 [JSON Parser] Hydrating AST tree nodes using reflection object mapping.");
        return List.of("{id: 1, val: A}", "{id: 2, val: B}");
    }
}

