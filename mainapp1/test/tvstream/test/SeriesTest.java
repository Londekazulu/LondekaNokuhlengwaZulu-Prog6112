package tvstream.test;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import tvstream.Series;
import tvstream.SeriesModel;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class SeriesTest {

    private Series seriesManager;
    private ByteArrayOutputStream outContent;

    @Before
    public void setUp() {
        seriesManager = new Series();
        seriesManager.seriesList.add(new SeriesModel("S001", "Test Series", 12, 10));
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void tearDown() {
        System.setIn(System.in);
    }

    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @Test
    public void testCaptureSeries() {
        provideInput("S002\nNew Series\n8\n5\n");
        seriesManager.CaptureSeries();
        assertEquals(2, seriesManager.seriesList.size());
        SeriesModel s = seriesManager.seriesList.get(1);
        assertEquals("S002", s.SeriesId);
        assertEquals("New Series", s.SeriesName);
        assertEquals(8, s.SeriesAge);
        assertEquals(5, s.SeriesNumberOfEpisodes);
        assertTrue(outContent.toString().contains("Series added successfully!"));
    }

    @Test
    public void testSearchSeriesFound() {
        provideInput("S001\n");
        seriesManager.SearchSeries();
        String output = outContent.toString();
        assertTrue(output.contains("Found:"));
        assertTrue(output.contains("Test Series"));
    }

    @Test
    public void testSearchSeriesNotFound() {
        provideInput("S999\n");
        seriesManager.SearchSeries();
        assertTrue(outContent.toString().contains("Series not found"));
    }

    @Test
    public void testUpdateSeries() {
        provideInput("S001\n15\n12\n");
        seriesManager.UpdateSeries();
        SeriesModel updated = seriesManager.seriesList.get(0);
        assertEquals(15, updated.SeriesAge);
        assertEquals(12, updated.SeriesNumberOfEpisodes);
        assertTrue(outContent.toString().contains("Series updated successfully!"));
    }

    @Test
    public void testDeleteSeries() {
        provideInput("S001\n");
        seriesManager.DeleteSeries();
        assertEquals(0, seriesManager.seriesList.size());
        assertTrue(outContent.toString().contains("Series deleted!"));
    }

    @Test
    public void testSeriesReport() {
        seriesManager.SeriesReport();
        String output = outContent.toString();
        assertTrue(output.contains("Test Series"));
    }
}
