package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.pathfinder.FileGraphLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileGraphLoaderTest {
	@TempDir
	Path directory;

	@Test
	void choosesTheRouteWithTheLowestTotalWeight() throws IOException {
			Path file = directory.resolve("graph.csv");
		Files.write(file, List.of("A,C,5", "A,B,1.5", "B,C,2"));

		var graph = new FileGraphLoader(file.toFile()).load();

		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.5, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void skipsMalformedLinesAndContinuesLoading() throws IOException {
		Path file = directory.resolve("graph.csv");
		Files.write(file, List.of("A,B,1", "A,C", "A,C,invalid", "B,C,2"));

		var graph = new FileGraphLoader(file.toFile()).load();

		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}
}
