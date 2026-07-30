package com.loops;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MultiplicationTableTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputCapture;

    @BeforeEach
    void setUp() {
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void creaUnaInstanciaCorrectamente() {
        MultiplicationTable table = new MultiplicationTable(5);
        assertEquals(5, table.getNumber());
    }

    @Test
    void generaUnaListaConDiezLineas() {
        MultiplicationTable table = new MultiplicationTable(5);
        List<String> lines = table.generate();
        assertEquals(10, lines.size());
    }

    @Test
    void generaLaTablaDelCincoConElFormatoCorrecto() {
        MultiplicationTable table = new MultiplicationTable(5);
        List<String> lines = table.generate();

        assertEquals(List.of(
                "5 x 1 = 5",
                "5 x 2 = 10",
                "5 x 3 = 15",
                "5 x 4 = 20",
                "5 x 5 = 25",
                "5 x 6 = 30",
                "5 x 7 = 35",
                "5 x 8 = 40",
                "5 x 9 = 45",
                "5 x 10 = 50"
        ), lines);
    }

    @Test
    void funcionaConNumerosNegativos() {
        MultiplicationTable table = new MultiplicationTable(-3);
        List<String> lines = table.generate();

        assertEquals("-3 x 1 = -3", lines.get(0));
        assertEquals("-3 x 10 = -30", lines.get(9));
    }

    @Test
    void funcionaConElCero() {
        MultiplicationTable table = new MultiplicationTable(0);
        List<String> lines = table.generate();

        assertTrue(lines.stream().allMatch(line -> line.endsWith("= 0")));
    }

    @Test
    void getLineDevuelveLaLineaCorrecta() {
        MultiplicationTable table = new MultiplicationTable(7);
        assertEquals("7 x 3 = 21", table.getLine(3));
    }

    @Test
    void printImprimeLasDiezLineasEnConsola() {
        MultiplicationTable table = new MultiplicationTable(2);
        table.print();

        String output = outputCapture.toString();
        String[] outputLines = output.trim().split(System.lineSeparator());

        assertEquals(10, outputLines.length);
        assertEquals("2 x 1 = 2", outputLines[0]);
        assertEquals("2 x 10 = 20", outputLines[9]);
    }
}