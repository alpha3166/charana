package alpha3166.charana.cli;

import java.util.ArrayList;
import java.util.List;

import alpha3166.charana.core.Analyzer;
import alpha3166.charana.core.CodePoint;

public class CharanaCLI {
	public static void main(String... args) {
		for (String arg : args) {
			System.out.println("----------------");
			analyze(arg).forEach(System.out::println);
		}
	}

	public static List<String> analyze(String string) {
		List<String> result = new ArrayList<>();
		result.add("Subject: " + string);
		result.add("");

		var analyzer = new Analyzer(string);
		result.addAll(findByName(analyzer));
		result.addAll(parse(analyzer));
		result.addAll(unescape(analyzer));
		result.addAll(decode(analyzer));
		result.addAll(decompose(analyzer));
		result.addAll(escape(analyzer));
		result.addAll(encode(analyzer));

		return result;
	}

	static List<String> findByName(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var foundByName = analyzer.getFoundByName();
		if (foundByName.size() > 0) {
			result.add("Grep:");
			for (CodePoint item : foundByName) {
				result.add("  - " + item);
			}
			result.add("");
		}
		return result;
	}

	static List<String> parse(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var parsedResult = analyzer.getParsed();
		if (parsedResult.size() > 0) {
			result.add("Parse:");
			if (parsedResult.size() == 1) {
				result.add("  - " + parsedResult.get(0));
			} else {
				result.add("  - " + analyzer.getParsedComposed());
				result.add("  - " + analyzer.getParsedFormatted());
				for (CodePoint item : parsedResult) {
					result.add("  - " + item);
				}
			}
			result.add("");
		}
		return result;
	}

	static List<String> unescape(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var unescapedResult = analyzer.getUnescaped();
		if (unescapedResult.size() > 0) {
			result.add("Unescape:");
			for (String type : unescapedResult.keySet()) {
				result.add("  %s: %s".formatted(type, unescapedResult.get(type)));
			}
			result.add("");
		}
		return result;
	}

	static List<String> decode(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var decodedResult = analyzer.getDecoded();
		if (decodedResult.size() > 0) {
			result.add("Decode:");
			for (var charset : decodedResult.keySet()) {
				result.add("  %s: %s".formatted(charset.name(), decodedResult.get(charset)));
			}
			result.add("");
		}
		return result;
	}

	static List<String> decompose(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var decomposedResult = analyzer.getDecomposed();
		if (decomposedResult.size() > 0) {
			result.add("Decompose:");
			if (decomposedResult.size() > 1) {
				result.add("  - " + analyzer.getDecomposedFormatted());
			}
			for (var item : decomposedResult) {
				result.add("  - " + item);
			}
			result.add("");
		}
		return result;
	}

	static List<String> escape(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var escapedResult = analyzer.getEscaped();
		if (escapedResult.size() > 0) {
			result.add("Escape:");
			for (var type : escapedResult.keySet()) {
				result.add("  %s: %s".formatted(type, escapedResult.get(type)));
			}
			result.add("");
		}
		return result;
	}

	static List<String> encode(Analyzer analyzer) {
		List<String> result = new ArrayList<>();
		var encodedResult = analyzer.getEncoded();
		if (encodedResult.size() > 0) {
			result.add("Encode:");
			for (var charset : encodedResult.keySet()) {
				result.add("  %s: %s".formatted(charset.name(), encodedResult.get(charset)));
			}
			result.add("");
		}
		return result;
	}
}
