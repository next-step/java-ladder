package ladder.domain;

import java.util.Arrays;
import java.util.List;

public class Names {

	private static final String DELIMITER = ",";

	private final List<Name> values;

	public Names(String names) {
		this(Arrays.stream(names.split(DELIMITER))
			.map(String::trim)
			.map(Name::new)
			.toList());
	}

	public Names(List<Name> values) {
		this.values = List.copyOf(values);
	}

	public int size() {
		return values.size();
	}

	public List<Name> getValues() {
		return values;
	}
}
